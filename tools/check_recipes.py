#!/usr/bin/env python3
"""Check every literal compression recipe and optionally export the Wiki data."""

import argparse
import json
from pathlib import Path
import re
import subprocess


ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "src/main/java/me/jasperchasetoq/compressioncraft"
ITEMS_PATH = SOURCE / "CompressionCraftItems.java"
ITEM_PATTERN = re.compile(
    r'SlimefunItemStack (\w+) = new SlimefunItemStack\("([^"]+)",\s*'
    r'Material\.(\w+),\s*"([^"]+)"'
)
RECIPE_PATTERN = re.compile(
    r"registerRecipe\((\d+),\s*new (?:Slimefun)?ItemStack\s*\[\]\s*"
    r"\{\s*(.*?)\s*\},\s*new (?:Slimefun)?ItemStack\s*\[\]\s*\{\s*(.*?)\s*\}\);"
)
STRING_PATTERN = re.compile(r'"(?:[^"\\]|\\.)*"')
WOODS = ("OAK", "BIRCH", "SPRUCE", "DARK_OAK", "JUNGLE", "ACACIA")


def require(condition, message):
    if not condition:
        raise ValueError(message)


def parse_items(source):
    items = {}
    for field, item_id, material, name in ITEM_PATTERN.findall(source):
        require(field not in items, f"Duplicate field: {field}")
        items[field] = {
            "id": item_id,
            "base": material,
            "name": re.sub(r"&[0-9a-fk-or]", "", name),
        }
    require(len(items) == 318, f"Expected 318 item definitions, found {len(items)}")
    require(len({item['id'] for item in items.values()}) == 318, "Duplicate Slimefun ID")
    return items


def parse_stack(expression, items):
    vanilla = re.fullmatch(r"new ItemStack\(Material\.(\w+),\s*(\d+)\)", expression)
    if vanilla:
        return {"mc": vanilla[1], "n": int(vanilla[2])}
    custom = re.fullmatch(
        r"new SlimefunItemStack\(CompressionCraftItems\.(\w+),\s*(\d+)\)", expression
    )
    if custom:
        return {"sf": items[custom[1]]["id"], "n": int(custom[2])}
    default = re.fullmatch(r"CompressionCraftItems\.(\w+)", expression)
    if default:
        return {"sf": items[default[1]]["id"], "n": 1}
    raise ValueError(f"Unrecognized recipe stack: {expression}")


def parse_recipes(name, items, key):
    source = (SOURCE / "implementation/items/machines" / f"{name}.java").read_text(encoding="utf-8")
    matches = RECIPE_PATTERN.findall(source)
    require(len(matches) == source.count("registerRecipe("), f"Unparsed recipe in {name}")
    recipes = {}
    for ticks, input_stack, output_stack in matches:
        recipe = {
            "ticks": int(ticks),
            "input": parse_stack(input_stack, items),
            "output": parse_stack(output_stack, items),
        }
        item_id = recipe[key]["sf"]
        require(item_id not in recipes, f"Duplicate recipe in {name}: {item_id}")
        recipes[item_id] = recipe
    return recipes


def verify_names(current_source, current_items):
    relative = ITEMS_PATH.relative_to(ROOT).as_posix()
    baseline_source = subprocess.check_output(
        ["git", "show", f"f8d8f1a:{relative}"], cwd=ROOT
    ).decode("utf-8")
    baseline_items = parse_items(baseline_source)
    require(
        STRING_PATTERN.sub('""', baseline_source) == STRING_PATTERN.sub('""', current_source),
        "Localization changed code outside string literals",
    )
    require(
        re.findall(r"\d+", baseline_source) == re.findall(r"\d+", current_source),
        "Localization changed a numeric value",
    )
    changes = []
    for field, item in current_items.items():
        old = baseline_items[field]
        require(item["id"] == old["id"] and item["base"] == old["base"], f"Changed ID/base: {field}")
        if item["name"] != old["name"]:
            changes.append({"id": item["id"], "base": item["base"], "old_name": old["name"], "name": item["name"]})
    return changes


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--baseline", type=Path, help="Existing production recipe JSON from the Wiki")
    parser.add_argument("--registry", type=Path, help="Current registered-items.json for the live-name delta")
    parser.add_argument("--output-dir", type=Path, help="Write verified recipes and name mappings")
    args = parser.parse_args()

    source = ITEMS_PATH.read_text(encoding="utf-8")
    items = parse_items(source)
    compress = parse_recipes("CcItemCompressor", items, "output")
    decompress = parse_recipes("CcItemDecompressor", items, "input")
    require(len(compress) == 306, f"Expected 306 compression recipes, found {len(compress)}")
    require(set(compress) == set(decompress), f"Missing reverse recipes: {sorted(set(compress) ^ set(decompress))}")

    for item_id, forward in compress.items():
        reverse = decompress[item_id]
        require(forward["input"]["n"] == 8 and forward["output"]["n"] == 1, f"Wrong compression ratio: {item_id}")
        require(reverse["input"] == forward["output"], f"Wrong reverse input: {item_id}")
        require(reverse["output"] == forward["input"], f"Wrong reverse output: {item_id}")

    added = {f"JC_{wood}_PLANKS_{level}" for wood in WOODS for level in range(1, 7)}
    for item_id in added:
        require(decompress[item_id]["ticks"] == 8 * int(item_id[-1]), f"Wrong plank processing time: {item_id}")

    if args.baseline:
        old = json.loads(args.baseline.read_text(encoding="utf-8"))["items"]
        require(set(old) == set(compress), "Changed compression inventory")
        old_reverse = set()
        for item_id, previous in old.items():
            require(previous["compress"] == compress[item_id], f"Changed compression recipe: {item_id}")
            if previous.get("decompress"):
                require(previous["decompress"] == decompress[item_id], f"Changed existing reverse recipe: {item_id}")
                old_reverse.add(item_id)
        require(set(decompress) - old_reverse == added, "Added reverse recipes differ from the 36 missing planks")
        print(f"Baseline preserved: {len(old)} compression recipes and {len(old_reverse)} decompression recipes")

    changes = verify_names(source, items)
    source_name_count = len(changes)
    if args.registry:
        registered = {item["id"]: item for item in json.loads(args.registry.read_text(encoding="utf-8"))}
        changes = []
        for item in items.values():
            previous = registered[item["id"]]
            require(previous["base"].upper() == item["base"], f"Changed registered base material: {item['id']}")
            if previous["name"] != item["name"]:
                changes.append({"id": item["id"], "base": item["base"], "old_name": previous["name"], "name": item["name"]})
    names = {item["id"]: item["name"] for item in items.values()}
    result = {
        "source": "CompressionCraft f8d8f1a + tiangong plank reverse recipes; CcItemCompressor/CcItemDecompressor.registerDefaultRecipes",
        "version": "UNOFFICIAL",
        "scope": "插件注册源码；科技层开放后才可运行对应配方",
        "items": {item_id: {"compress": recipe, "decompress": decompress[item_id]} for item_id, recipe in compress.items()},
    }
    if args.output_dir:
        args.output_dir.mkdir(parents=True, exist_ok=True)
        for filename, data in (("compression-recipes.json", result), ("item-names.json", names), ("name-changes.json", changes)):
            (args.output_dir / filename).write_text(json.dumps(data, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"PASS: {len(compress)} compression / {len(decompress)} decompression, all 306 pairs are 8:1 / 1:8")
    print("PASS: six plank families have all six reverse levels with time parameters 8/16/24/32/40/48")
    print(f"PASS: 318 IDs, base materials, code and numeric values preserved; {source_name_count} names differ from f8d8f1a")
    if args.registry:
        print(f"Registry delta: {len(changes)} newly localized names")


if __name__ == "__main__":
    main()

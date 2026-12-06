package me.jasperchasetoq.compressioncraft;

import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.api.items.groups.NestedItemGroup;
import io.github.thebusybiscuit.slimefun4.api.items.groups.SubItemGroup;
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineTier;
import io.github.thebusybiscuit.slimefun4.core.attributes.MachineType;
import io.github.thebusybiscuit.slimefun4.libraries.dough.items.CustomItemStack;
import io.github.thebusybiscuit.slimefun4.utils.LoreBuilder;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;


public class CompressionCraftItems {

    private CompressionCraftItems() {}
    //Machines
    public static final SlimefunItemStack JC_COMPRESSOR_1 = new SlimefunItemStack("JC_COMPRESSOR_1", Material.PISTON, "&e压缩机", "", "&7用于压缩方块", "", LoreBuilder.machine(MachineTier.BASIC, MachineType.MACHINE), LoreBuilder.powerPerSecond(50), LoreBuilder.speed(1), LoreBuilder.powerBuffer(250), "&e压缩工艺");
    public static final SlimefunItemStack JC_COMPRESSOR_2 = new SlimefunItemStack("JC_COMPRESSOR_2", Material.PISTON, "&6压缩机", "", "&7用于压缩方块", "", LoreBuilder.machine(MachineTier.AVERAGE, MachineType.MACHINE), LoreBuilder.powerPerSecond(100), LoreBuilder.speed(2), LoreBuilder.powerBuffer(500), "&6压缩工艺");
    public static final SlimefunItemStack JC_COMPRESSOR_3 = new SlimefunItemStack("JC_COMPRESSOR_3", Material.PISTON, "&a压缩机", "", "&7用于压缩方块", "", LoreBuilder.machine(MachineTier.MEDIUM, MachineType.MACHINE), LoreBuilder.powerPerSecond(150), LoreBuilder.speed(3), LoreBuilder.powerBuffer(750), "&a压缩工艺");
    public static final SlimefunItemStack JC_COMPRESSOR_4 = new SlimefunItemStack("JC_COMPRESSOR_4", Material.PISTON, "&2压缩机", "", "&7用于压缩方块", "", LoreBuilder.machine(MachineTier.GOOD, MachineType.MACHINE), LoreBuilder.powerPerSecond(200), LoreBuilder.speed(4), LoreBuilder.powerBuffer(1000), "&2压缩工艺");
    public static final SlimefunItemStack JC_COMPRESSOR_5 = new SlimefunItemStack("JC_COMPRESSOR_5", Material.PISTON, "&6压缩机", "", "&7用于压缩方块", "", LoreBuilder.machine(MachineTier.ADVANCED, MachineType.MACHINE), LoreBuilder.powerPerSecond(250), LoreBuilder.speed(5), LoreBuilder.powerBuffer(1250), "&6压缩工艺");
    public static final SlimefunItemStack JC_COMPRESSOR_6 = new SlimefunItemStack("JC_COMPRESSOR_6", Material.PISTON, "&4压缩机", "", "&7用于压缩方块", "", LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE), LoreBuilder.powerPerSecond(300), LoreBuilder.speed(6), LoreBuilder.powerBuffer(1500), "&4压缩工艺");
    public static final SlimefunItemStack JC_DECOMPRESSOR_1 = new SlimefunItemStack("JC_DECOMPRESSOR_1", Material.PISTON, "&e解压机", "", "&7用于解压方块", "", LoreBuilder.machine(MachineTier.BASIC, MachineType.MACHINE), LoreBuilder.powerPerSecond(50), LoreBuilder.speed(1), LoreBuilder.powerBuffer(250), "&e压缩工艺");
    public static final SlimefunItemStack JC_DECOMPRESSOR_2 = new SlimefunItemStack("JC_DECOMPRESSOR_2", Material.PISTON, "&6解压机", "", "&7用于解压方块", "", LoreBuilder.machine(MachineTier.AVERAGE, MachineType.MACHINE), LoreBuilder.powerPerSecond(100), LoreBuilder.speed(2), LoreBuilder.powerBuffer(500), "&6压缩工艺");
    public static final SlimefunItemStack JC_DECOMPRESSOR_3 = new SlimefunItemStack("JC_DECOMPRESSOR_3", Material.PISTON, "&a解压机", "", "&7用于解压方块", "", LoreBuilder.machine(MachineTier.MEDIUM, MachineType.MACHINE), LoreBuilder.powerPerSecond(150), LoreBuilder.speed(3), LoreBuilder.powerBuffer(750), "&a压缩工艺");
    public static final SlimefunItemStack JC_DECOMPRESSOR_4 = new SlimefunItemStack("JC_DECOMPRESSOR_4", Material.PISTON, "&2解压机", "", "&7用于解压方块", "", LoreBuilder.machine(MachineTier.GOOD, MachineType.MACHINE), LoreBuilder.powerPerSecond(200), LoreBuilder.speed(4), LoreBuilder.powerBuffer(1000), "&2压缩工艺");
    public static final SlimefunItemStack JC_DECOMPRESSOR_5 = new SlimefunItemStack("JC_DECOMPRESSOR_5", Material.PISTON, "&6解压机", "", "&7用于解压方块", "", LoreBuilder.machine(MachineTier.ADVANCED, MachineType.MACHINE), LoreBuilder.powerPerSecond(250), LoreBuilder.speed(5), LoreBuilder.powerBuffer(1250), "&6压缩工艺");
    public static final SlimefunItemStack JC_DECOMPRESSOR_6 = new SlimefunItemStack("JC_DECOMPRESSOR_6", Material.PISTON, "&4解压机", "", "&7用于解压方块", "", LoreBuilder.machine(MachineTier.END_GAME, MachineType.MACHINE), LoreBuilder.powerPerSecond(300), LoreBuilder.speed(6), LoreBuilder.powerBuffer(1500), "&4压缩工艺");
    //Compressed Items
    //COmpressed Cobblestone
    public static final SlimefunItemStack JC_COBBLESTONE_1 = new SlimefunItemStack("JC_COBBLESTONE_1",
        Material.COBBLESTONE, "&f压缩圆石", "&f8 圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLESTONE_2 = new SlimefunItemStack("JC_COBBLESTONE_2", Material.COBBLESTONE, "&f双重压缩圆石", "&f64圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLESTONE_3 = new SlimefunItemStack("JC_COBBLESTONE_3", Material.COBBLESTONE, "&f三重压缩圆石", "&f512圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLESTONE_4 = new SlimefunItemStack("JC_COBBLESTONE_4", Material.COBBLESTONE, "&f四重压缩圆石", "&f4096圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLESTONE_5 = new SlimefunItemStack("JC_COBBLESTONE_5", Material.COBBLESTONE, "&f五重压缩圆石", "&f32768圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLESTONE_6 = new SlimefunItemStack("JC_COBBLESTONE_6", Material.COBBLESTONE, "&f六重压缩圆石", "&f262144圆石", "&f压缩工艺");

    //Compressed 石头
    public static final SlimefunItemStack JC_STONE_1 = new SlimefunItemStack("JC_STONE_1", Material.STONE, "&f压缩石头", "&f8石头", "&f压缩工艺");
    public static final SlimefunItemStack JC_STONE_2 = new SlimefunItemStack("JC_STONE_2", Material.STONE, "&f双重压缩石头", "&f64石头", "&f压缩工艺");
    public static final SlimefunItemStack JC_STONE_3 = new SlimefunItemStack("JC_STONE_3", Material.STONE, "&f三重压缩石头", "&f512石头", "&f压缩工艺");
    public static final SlimefunItemStack JC_STONE_4 = new SlimefunItemStack("JC_STONE_4", Material.STONE, "&f四重压缩石头", "&f4096石头", "&f压缩工艺");
    public static final SlimefunItemStack JC_STONE_5 = new SlimefunItemStack("JC_STONE_5", Material.STONE, "&f五重压缩石头", "&f32768石头", "&f压缩工艺");
    public static final SlimefunItemStack JC_STONE_6 = new SlimefunItemStack("JC_STONE_6", Material.STONE, "&f六重压缩石头", "&f262144 石头", "&f压缩工艺");

    public static final SlimefunItemStack JC_ANDESITE_1 = new SlimefunItemStack("JC_ANDESITE_1", Material.ANDESITE, "&f压缩安山岩", "&f8 安山岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIORITE_1 = new SlimefunItemStack("JC_DIORITE_1", Material.DIORITE, "&f压缩闪长岩", "&f8 闪长岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRANITE_1 = new SlimefunItemStack("JC_GRANITE_1", Material.GRANITE, "&f压缩花岗岩", "&f8 花岗岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLED_DEEPSLATE_1 = new SlimefunItemStack("JC_COBBLED_DEEPSLATE_1", Material.COBBLED_DEEPSLATE, "&f压缩深板岩圆石", "&f8 深板岩圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DEEPSLATE_1 = new SlimefunItemStack("JC_DEEPSLATE_1", Material.DEEPSLATE, "&f压缩深板岩", "&f8 深板岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_FLINT_1 = new SlimefunItemStack("JC_FLINT_1", Material.FLINT, "&f压缩燧石", "&f8 燧石", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRAVEL_1 = new SlimefunItemStack("JC_GRAVEL_1", Material.GRAVEL, "&f压缩沙砾", "&f8 沙砾", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIRT_1 = new SlimefunItemStack("JC_DIRT_1", Material.DIRT, "&f压缩泥土", "&f8 泥土", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_BALL_1 = new SlimefunItemStack("JC_CLAY_BALL_1", Material.CLAY_BALL, "&f压缩黏土球", "&f8 黏土球", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_1 = new SlimefunItemStack("JC_CLAY_1", Material.CLAY, "&f压缩黏土", "&f8 黏土", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BALL_1 = new SlimefunItemStack("JC_SNOW_BALL_1", Material.SNOWBALL, "&f压缩雪球", "&f8 雪球", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BLOCK_1 = new SlimefunItemStack("JC_SNOW_BLOCK_1", Material.SNOW_BLOCK, "&f压缩雪块", "&f8 雪块", "&f压缩工艺");
    public static final SlimefunItemStack JC_OBSIDIAN_1 = new SlimefunItemStack("JC_OBSIDIAN_1", Material.SNOW_BLOCK, "&f压缩黑曜石", "&f8 黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CRYING_OBSIDIAN_1 = new SlimefunItemStack("JC_CRYING_OBSIDIAN_1", Material.CRYING_OBSIDIAN, "&f压缩哭泣的黑曜石", "&f8 哭泣的黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CHARCOAL_1 = new SlimefunItemStack("JC_CHARCOAL_1", Material.CHARCOAL, "&f压缩木炭", "&f8 木炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_1 = new SlimefunItemStack("JC_COAL_1", Material.COAL, "&f压缩煤炭", "&f8 煤炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_BLOCK_1 = new SlimefunItemStack("JC_COAL_BLOCK_1", Material.COAL_BLOCK, "&f压缩煤炭块", "&f8 煤炭块", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_NUGGET_1 = new SlimefunItemStack("JC_IRON_NUGGET_1", Material.IRON_NUGGET, "&f压缩铁粒", "&f8 铁粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_INGOT_1 = new SlimefunItemStack("JC_IRON_INGOT_1", Material.IRON_INGOT, "&f压缩铁锭", "&f8 铁锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_BLOCk_1 = new SlimefunItemStack("JC_IRON_BLOCK_1", Material.IRON_BLOCK, "&f压缩铁块", "&f8 铁块", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_NUGGET_1 = new SlimefunItemStack("JC_GOLD_NUGGET_1", Material.GOLD_NUGGET, "&f压缩金粒", "&f8 金粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_INGOT_1 = new SlimefunItemStack("JC_GOLD_INGOT_1", Material.GOLD_INGOT, "&f压缩金锭", "&f8 金锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_BLOCK_1 = new SlimefunItemStack("JC_GOLD_BLOCK_1", Material.GOLD_BLOCK, "&f压缩金块", "&f8 金块", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_1 = new SlimefunItemStack("JC_REDSTONE_1", Material.REDSTONE, "&f压缩红石粉", "&f8 红石粉", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_BLOCK_1 = new SlimefunItemStack("JC_REDSTONE_BLOCK_1", Material.REDSTONE_BLOCK, "&f压缩红石块", "&f8 红石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_LAZULI_1 = new SlimefunItemStack("JC_LAPIS_LAZULI_1", Material.LAPIS_LAZULI, "&f压缩青金石", "&f8 青金石", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_BLOCK_1 = new SlimefunItemStack("JC_LAPIS_BLOCK_1", Material.LAPIS_BLOCK, "&f压缩青金石块", "&f8 青金石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_1 = new SlimefunItemStack("JC_DIAMOND_1", Material.DIAMOND, "&f压缩钻石", "&f8 钻石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_BLOCK_1 = new SlimefunItemStack("JC_DIAMOND_BLOCK_1", Material.DIAMOND_BLOCK, "&f压缩钻石块", "&f8 钻石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_1 = new SlimefunItemStack("JC_EMERALD_1", Material.EMERALD, "&f压缩绿宝石", "&f8 绿宝石", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_BLOCK_1 = new SlimefunItemStack("JC_EMERALD_BLOCK_1", Material.EMERALD_BLOCK, "&f压缩绿宝石块", "&f8 绿宝石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_SHARD_1 = new SlimefunItemStack("JC_AMETHYST_SHARD_1", Material.AMETHYST_SHARD, "&f压缩紫水晶碎片", "&f8 紫水晶碎片", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_BLOCK_1 = new SlimefunItemStack("JC_AMETHYST_BLOCK_1", Material.AMETHYST_BLOCK, "&f压缩紫水晶块", "&f8 紫水晶块", "&f压缩工艺");
    public static final SlimefunItemStack JC_SMALL_AMETHYST_BUD_1 = new SlimefunItemStack("JC_SMALL_AMETHYST_BUD_1", Material.SMALL_AMETHYST_BUD, "&f压缩小型紫晶芽", "&f8 小型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_MEDIUM_AMETHYST_BUD_1 = new SlimefunItemStack("JC_MEDIUM_AMETHYST_BUD_1", Material.MEDIUM_AMETHYST_BUD, "&f压缩中型紫晶芽", "&f8 中型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_LARGE_AMETHYST_BUD_1 = new SlimefunItemStack("JC_LARGE_AMETHYST_BUD_1", Material.LARGE_AMETHYST_BUD, "&f压缩大型紫晶芽", "&f8 大型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_CLUSTER_1 = new SlimefunItemStack("JC_AMETHYST_CLUSTER_1", Material.AMETHYST_CLUSTER, "&f压缩紫水晶簇", "&f8 紫水晶簇", "&f压缩工艺");
    public static final SlimefunItemStack JC_ANDESITE_2 = new SlimefunItemStack("JC_ANDESITE_2", Material.ANDESITE, "&f双重压缩安山岩", "&f64 安山岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIORITE_2 = new SlimefunItemStack("JC_DIORITE_2", Material.DIORITE, "&f双重压缩闪长岩", "&f64 闪长岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRANITE_2 = new SlimefunItemStack("JC_GRANITE_2", Material.GRANITE, "&f双重压缩花岗岩", "&f64 花岗岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLED_DEEPSLATE_2 = new SlimefunItemStack("JC_COBBLED_DEEPSLATE_2", Material.COBBLED_DEEPSLATE, "&f双重压缩深板岩圆石", "&f64 深板岩圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DEEPSLATE_2 = new SlimefunItemStack("JC_DEEPSLATE_2", Material.DEEPSLATE, "&f双重压缩深板岩", "&f64 深板岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_FLINT_2 = new SlimefunItemStack("JC_FLINT_2", Material.FLINT, "&f双重压缩燧石", "&f64 燧石", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRAVEL_2 = new SlimefunItemStack("JC_GRAVEL_2", Material.GRAVEL, "&f双重压缩沙砾", "&f64 沙砾", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIRT_2 = new SlimefunItemStack("JC_DIRT_2", Material.DIRT, "&f双重压缩泥土", "&f64 泥土", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_BALL_2 = new SlimefunItemStack("JC_CLAY_BALL_2", Material.CLAY_BALL, "&f双重压缩黏土球", "&f64 黏土球", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_2 = new SlimefunItemStack("JC_CLAY_2", Material.CLAY, "&f双重压缩黏土", "&f64 黏土", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BALL_2 = new SlimefunItemStack("JC_SNOW_BALL_2", Material.SNOWBALL, "&f双重压缩雪球", "&f64 雪球", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BLOCK_2 = new SlimefunItemStack("JC_SNOW_BLOCK_2", Material.SNOW_BLOCK, "&f双重压缩雪块", "&f64 雪块", "&f压缩工艺");
    public static final SlimefunItemStack JC_OBSIDIAN_2 = new SlimefunItemStack("JC_OBSIDIAN_2", Material.OBSIDIAN, "&f双重压缩黑曜石", "&f64 黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CRYING_OBSIDIAN_2 = new SlimefunItemStack("JC_CRYING_OBSIDIAN_2", Material.CRYING_OBSIDIAN, "&f双重压缩哭泣的黑曜石", "&f64 哭泣的黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CHARCOAL_2 = new SlimefunItemStack("JC_CHARCOAL_2", Material.CHARCOAL, "&f双重压缩木炭", "&f64 木炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_2 = new SlimefunItemStack("JC_COAL_2", Material.COAL, "&f双重压缩煤炭", "&f64 煤炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_BLOCK_2 = new SlimefunItemStack("JC_COAL_BLOCK_2", Material.COAL_BLOCK, "&f双重压缩煤炭块", "&f64 煤炭块", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_NUGGET_2 = new SlimefunItemStack("JC_IRON_NUGGET_2", Material.IRON_NUGGET, "&f双重压缩铁粒", "&f64 铁粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_INGOT_2 = new SlimefunItemStack("JC_IRON_INGOT_2", Material.IRON_INGOT, "&f双重压缩铁锭", "&f64 铁锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_BLOCk_2 = new SlimefunItemStack("JC_IRON_BLOCK_2", Material.IRON_BLOCK, "&f双重压缩铁块", "&f64 铁块", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_NUGGET_2 = new SlimefunItemStack("JC_GOLD_NUGGET_2", Material.GOLD_NUGGET, "&f双重压缩金粒", "&f64 金粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_INGOT_2 = new SlimefunItemStack("JC_GOLD_INGOT_2", Material.GOLD_INGOT, "&f双重压缩金锭", "&f64 金锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_BLOCK_2 = new SlimefunItemStack("JC_GOLD_BLOCK_2", Material.GOLD_BLOCK, "&f双重压缩金块", "&f64 金块", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_2 = new SlimefunItemStack("JC_REDSTONE_2", Material.REDSTONE, "&f双重压缩红石粉", "&f64 红石粉", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_BLOCK_2 = new SlimefunItemStack("JC_REDSTONE_BLOCK_2", Material.REDSTONE_BLOCK, "&f双重压缩红石块", "&f64 红石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_LAZULI_2 = new SlimefunItemStack("JC_LAPIS_LAZULI_2", Material.LAPIS_LAZULI, "&f双重压缩青金石", "&f64 青金石", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_BLOCK_2 = new SlimefunItemStack("JC_LAPIS_BLOCK_2", Material.LAPIS_BLOCK, "&f双重压缩青金石块", "&f64 青金石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_2 = new SlimefunItemStack("JC_DIAMOND_2", Material.DIAMOND, "&f双重压缩钻石", "&f64 钻石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_BLOCK_2 = new SlimefunItemStack("JC_DIAMOND_BLOCK_2", Material.DIAMOND_BLOCK, "&f双重压缩钻石块", "&f64 钻石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_2 = new SlimefunItemStack("JC_EMERALD_2", Material.EMERALD, "&f双重压缩绿宝石", "&f64 绿宝石", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_BLOCK_2 = new SlimefunItemStack("JC_EMERALD_BLOCK_2", Material.EMERALD_BLOCK, "&f双重压缩绿宝石块", "&f64 绿宝石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_SHARD_2 = new SlimefunItemStack("JC_AMETHYST_SHARD_2", Material.AMETHYST_SHARD, "&f双重压缩紫水晶碎片", "&f64 紫水晶碎片", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_BLOCK_2 = new SlimefunItemStack("JC_AMETHYST_BLOCK_2", Material.AMETHYST_BLOCK, "&f双重压缩紫水晶块", "&f64 紫水晶块", "&f压缩工艺");
    public static final SlimefunItemStack JC_SMALL_AMETHYST_BUD_2 = new SlimefunItemStack("JC_SMALL_AMETHYST_BUD_2", Material.SMALL_AMETHYST_BUD, "&f双重压缩小型紫晶芽", "&f64 小型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_MEDIUM_AMETHYST_BUD_2 = new SlimefunItemStack("JC_MEDIUM_AMETHYST_BUD_2", Material.MEDIUM_AMETHYST_BUD, "&f双重压缩中型紫晶芽", "&f64 中型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_LARGE_AMETHYST_BUD_2 = new SlimefunItemStack("JC_LARGE_AMETHYST_BUD_2", Material.LARGE_AMETHYST_BUD, "&f双重压缩大型紫晶芽", "&f64 大型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_CLUSTER_2 = new SlimefunItemStack("JC_AMETHYST_CLUSTER_2", Material.AMETHYST_CLUSTER, "&f双重压缩紫水晶簇", "&f64 紫水晶簇", "&f压缩工艺");
    public static final SlimefunItemStack JC_ANDESITE_3 = new SlimefunItemStack("JC_ANDESITE_3", Material.ANDESITE, "&f三重压缩安山岩", "&f512 安山岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIORITE_3 = new SlimefunItemStack("JC_DIORITE_3", Material.DIORITE, "&f三重压缩闪长岩", "&f512 闪长岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRANITE_3 = new SlimefunItemStack("JC_GRANITE_3", Material.GRANITE, "&f三重压缩花岗岩", "&f512 花岗岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLED_DEEPSLATE_3 = new SlimefunItemStack("JC_COBBLED_DEEPSLATE_3", Material.COBBLED_DEEPSLATE, "&f三重压缩深板岩圆石", "&f512 深板岩圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DEEPSLATE_3 = new SlimefunItemStack("JC_DEEPSLATE_3", Material.DEEPSLATE, "&f三重压缩深板岩", "&f512 深板岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_FLINT_3 = new SlimefunItemStack("JC_FLINT_3", Material.FLINT, "&f三重压缩燧石", "&f512 燧石", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRAVEL_3 = new SlimefunItemStack("JC_GRAVEL_3", Material.GRAVEL, "&f三重压缩沙砾", "&f512 沙砾", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIRT_3 = new SlimefunItemStack("JC_DIRT_3", Material.DIRT, "&f三重压缩泥土", "&f512 泥土", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_BALL_3 = new SlimefunItemStack("JC_CLAY_BALL_3", Material.CLAY_BALL, "&f三重压缩黏土球", "&f512 黏土球", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_3 = new SlimefunItemStack("JC_CLAY_3", Material.CLAY, "&f三重压缩黏土", "&f512 黏土", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BALL_3 = new SlimefunItemStack("JC_SNOW_BALL_3", Material.SNOWBALL, "&f三重压缩雪球", "&f512 雪球", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BLOCK_3 = new SlimefunItemStack("JC_SNOW_BLOCK_3", Material.SNOW_BLOCK, "&f三重压缩雪块", "&f512 雪块", "&f压缩工艺");
    public static final SlimefunItemStack JC_OBSIDIAN_3 = new SlimefunItemStack("JC_OBSIDIAN_3", Material.OBSIDIAN, "&f三重压缩黑曜石", "&f512 黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CRYING_OBSIDIAN_3 = new SlimefunItemStack("JC_CRYING_OBSIDIAN_3", Material.CRYING_OBSIDIAN, "&f三重压缩哭泣的黑曜石", "&f512 哭泣的黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CHARCOAL_3 = new SlimefunItemStack("JC_CHARCOAL_3", Material.CHARCOAL, "&f三重压缩木炭", "&f512 木炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_3 = new SlimefunItemStack("JC_COAL_3", Material.COAL, "&f三重压缩煤炭", "&f512 煤炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_BLOCK_3 = new SlimefunItemStack("JC_COAL_BLOCK_3", Material.COAL_BLOCK, "&f三重压缩煤炭块", "&f512 煤炭块", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_NUGGET_3 = new SlimefunItemStack("JC_IRON_NUGGET_3", Material.IRON_NUGGET, "&f三重压缩铁粒", "&f512 铁粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_INGOT_3 = new SlimefunItemStack("JC_IRON_INGOT_3", Material.IRON_INGOT, "&f三重压缩铁锭", "&f512 铁锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_BLOCk_3 = new SlimefunItemStack("JC_IRON_BLOCK_3", Material.IRON_BLOCK, "&f三重压缩铁块", "&f512 铁块", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_NUGGET_3 = new SlimefunItemStack("JC_GOLD_NUGGET_3", Material.GOLD_NUGGET, "&f三重压缩金粒", "&f512 金粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_INGOT_3 = new SlimefunItemStack("JC_GOLD_INGOT_3", Material.GOLD_INGOT, "&f三重压缩金锭", "&f512 金锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_BLOCK_3 = new SlimefunItemStack("JC_GOLD_BLOCK_3", Material.GOLD_BLOCK, "&f三重压缩金块", "&f512 金块", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_3 = new SlimefunItemStack("JC_REDSTONE_3", Material.REDSTONE, "&f三重压缩红石粉", "&f512 红石粉", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_BLOCK_3 = new SlimefunItemStack("JC_REDSTONE_BLOCK_3", Material.REDSTONE_BLOCK, "&f三重压缩红石块", "&f512 红石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_LAZULI_3 = new SlimefunItemStack("JC_LAPIS_LAZULI_3", Material.LAPIS_LAZULI, "&f三重压缩青金石", "&f512 青金石", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_BLOCK_3 = new SlimefunItemStack("JC_LAPIS_BLOCK_3", Material.LAPIS_BLOCK, "&f三重压缩青金石块", "&f512 青金石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_3 = new SlimefunItemStack("JC_DIAMOND_3", Material.DIAMOND, "&f三重压缩钻石", "&f512 钻石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_BLOCK_3 = new SlimefunItemStack("JC_DIAMOND_BLOCK_3", Material.DIAMOND_BLOCK, "&f三重压缩钻石块", "&f512 钻石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_3 = new SlimefunItemStack("JC_EMERALD_3", Material.EMERALD, "&f三重压缩绿宝石", "&f512 绿宝石", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_BLOCK_3 = new SlimefunItemStack("JC_EMERALD_BLOCK_3", Material.EMERALD_BLOCK, "&f三重压缩绿宝石块", "&f512 绿宝石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_SHARD_3 = new SlimefunItemStack("JC_AMETHYST_SHARD_3", Material.AMETHYST_SHARD, "&f三重压缩紫水晶碎片", "&f512 紫水晶碎片", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_BLOCK_3 = new SlimefunItemStack("JC_AMETHYST_BLOCK_3", Material.AMETHYST_BLOCK, "&f三重压缩紫水晶块", "&f512 紫水晶块", "&f压缩工艺");
    public static final SlimefunItemStack JC_SMALL_AMETHYST_BUD_3 = new SlimefunItemStack("JC_SMALL_AMETHYST_BUD_3", Material.SMALL_AMETHYST_BUD, "&f三重压缩小型紫晶芽", "&f512 小型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_MEDIUM_AMETHYST_BUD_3 = new SlimefunItemStack("JC_MEDIUM_AMETHYST_BUD_3", Material.MEDIUM_AMETHYST_BUD, "&f三重压缩中型紫晶芽", "&f512 中型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_LARGE_AMETHYST_BUD_3 = new SlimefunItemStack("JC_LARGE_AMETHYST_BUD_3", Material.LARGE_AMETHYST_BUD, "&f三重压缩大型紫晶芽", "&f512 大型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_CLUSTER_3 = new SlimefunItemStack("JC_AMETHYST_CLUSTER_3", Material.AMETHYST_CLUSTER, "&f三重压缩紫水晶簇", "&f512 紫水晶簇", "&f压缩工艺");
    public static final SlimefunItemStack JC_ANDESITE_4 = new SlimefunItemStack("JC_ANDESITE_4", Material.ANDESITE, "&f四重压缩安山岩", "&f4096 安山岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIORITE_4 = new SlimefunItemStack("JC_DIORITE_4", Material.DIORITE, "&f四重压缩闪长岩", "&f4096 闪长岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRANITE_4 = new SlimefunItemStack("JC_GRANITE_4", Material.GRANITE, "&f四重压缩花岗岩", "&f4096 花岗岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLED_DEEPSLATE_4 = new SlimefunItemStack("JC_COBBLED_DEEPSLATE_4", Material.COBBLED_DEEPSLATE, "&f四重压缩深板岩圆石", "&f4096 深板岩圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DEEPSLATE_4 = new SlimefunItemStack("JC_DEEPSLATE_4", Material.DEEPSLATE, "&f四重压缩深板岩", "&f4096 深板岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_FLINT_4 = new SlimefunItemStack("JC_FLINT_4", Material.FLINT, "&f四重压缩燧石", "&f4096 燧石", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRAVEL_4 = new SlimefunItemStack("JC_GRAVEL_4", Material.GRAVEL, "&f四重压缩沙砾", "&f4096 沙砾", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIRT_4 = new SlimefunItemStack("JC_DIRT_4", Material.DIRT, "&f四重压缩泥土", "&f4096 泥土", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_BALL_4 = new SlimefunItemStack("JC_CLAY_BALL_4", Material.CLAY_BALL, "&f四重压缩黏土球", "&f4096 黏土球", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_4 = new SlimefunItemStack("JC_CLAY_4", Material.CLAY, "&f四重压缩黏土", "&f4096 黏土", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BALL_4 = new SlimefunItemStack("JC_SNOW_BALL_4", Material.SNOWBALL, "&f四重压缩雪球", "&f4096 雪球", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BLOCK_4 = new SlimefunItemStack("JC_SNOW_BLOCK_4", Material.SNOW_BLOCK, "&f四重压缩雪块", "&f4096 雪块", "&f压缩工艺");
    public static final SlimefunItemStack JC_OBSIDIAN_4 = new SlimefunItemStack("JC_OBSIDIAN_4", Material.OBSIDIAN, "&f四重压缩黑曜石", "&f4096 黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CRYING_OBSIDIAN_4 = new SlimefunItemStack("JC_CRYING_OBSIDIAN_4", Material.CRYING_OBSIDIAN, "&f四重压缩哭泣的黑曜石", "&f4096 哭泣的黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CHARCOAL_4 = new SlimefunItemStack("JC_CHARCOAL_4", Material.CHARCOAL, "&f四重压缩木炭", "&f4096 木炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_4 = new SlimefunItemStack("JC_COAL_4", Material.COAL, "&f四重压缩煤炭", "&f4096 煤炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_BLOCK_4 = new SlimefunItemStack("JC_COAL_BLOCK_4", Material.COAL_BLOCK, "&f四重压缩煤炭块", "&f4096 煤炭块", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_NUGGET_4 = new SlimefunItemStack("JC_IRON_NUGGET_4", Material.IRON_NUGGET, "&f四重压缩铁粒", "&f4096 铁粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_INGOT_4 = new SlimefunItemStack("JC_IRON_INGOT_4", Material.IRON_INGOT, "&f四重压缩铁锭", "&f4096 铁锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_BLOCk_4 = new SlimefunItemStack("JC_IRON_BLOCK_4", Material.IRON_BLOCK, "&f四重压缩铁块", "&f4096 铁块", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_NUGGET_4 = new SlimefunItemStack("JC_GOLD_NUGGET_4", Material.GOLD_NUGGET, "&f四重压缩金粒", "&f4096 金粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_INGOT_4 = new SlimefunItemStack("JC_GOLD_INGOT_4", Material.GOLD_INGOT, "&f四重压缩金锭", "&f4096 金锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_BLOCK_4 = new SlimefunItemStack("JC_GOLD_BLOCK_4", Material.GOLD_BLOCK, "&f四重压缩金块", "&f4096 金块", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_4 = new SlimefunItemStack("JC_REDSTONE_4", Material.REDSTONE, "&f四重压缩红石粉", "&f4096 红石粉", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_BLOCK_4 = new SlimefunItemStack("JC_REDSTONE_BLOCK_4", Material.REDSTONE_BLOCK, "&f四重压缩红石块", "&f4096 红石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_LAZULI_4 = new SlimefunItemStack("JC_LAPIS_LAZULI_4", Material.LAPIS_LAZULI, "&f四重压缩青金石", "&f4096 青金石", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_BLOCK_4 = new SlimefunItemStack("JC_LAPIS_BLOCK_4", Material.LAPIS_BLOCK, "&f四重压缩青金石块", "&f4096 青金石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_4 = new SlimefunItemStack("JC_DIAMOND_4", Material.DIAMOND, "&f四重压缩钻石", "&f4096 钻石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_BLOCK_4 = new SlimefunItemStack("JC_DIAMOND_BLOCK_4", Material.DIAMOND_BLOCK, "&f四重压缩钻石块", "&f4096 钻石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_4 = new SlimefunItemStack("JC_EMERALD_4", Material.EMERALD, "&f四重压缩绿宝石", "&f4096 绿宝石", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_BLOCK_4 = new SlimefunItemStack("JC_EMERALD_BLOCK_4", Material.EMERALD_BLOCK, "&f四重压缩绿宝石块", "&f4096 绿宝石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_SHARD_4 = new SlimefunItemStack("JC_AMETHYST_SHARD_4", Material.AMETHYST_SHARD, "&f四重压缩紫水晶碎片", "&f4096 紫水晶碎片", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_BLOCK_4 = new SlimefunItemStack("JC_AMETHYST_BLOCK_4", Material.AMETHYST_BLOCK, "&f四重压缩紫水晶块", "&f4096 紫水晶块", "&f压缩工艺");
    public static final SlimefunItemStack JC_SMALL_AMETHYST_BUD_4 = new SlimefunItemStack("JC_SMALL_AMETHYST_BUD_4", Material.SMALL_AMETHYST_BUD, "&f四重压缩小型紫晶芽", "&f4096 小型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_MEDIUM_AMETHYST_BUD_4 = new SlimefunItemStack("JC_MEDIUM_AMETHYST_BUD_4", Material.MEDIUM_AMETHYST_BUD, "&f四重压缩中型紫晶芽", "&f4096 中型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_LARGE_AMETHYST_BUD_4 = new SlimefunItemStack("JC_LARGE_AMETHYST_BUD_4", Material.LARGE_AMETHYST_BUD, "&f四重压缩大型紫晶芽", "&f4096 大型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_CLUSTER_4 = new SlimefunItemStack("JC_AMETHYST_CLUSTER_4", Material.AMETHYST_CLUSTER, "&f四重压缩紫水晶簇", "&f4096 紫水晶簇", "&f压缩工艺");
    public static final SlimefunItemStack JC_ANDESITE_5 = new SlimefunItemStack("JC_ANDESITE_5", Material.ANDESITE, "&f五重压缩安山岩", "&f32768 安山岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIORITE_5 = new SlimefunItemStack("JC_DIORITE_5", Material.DIORITE, "&f五重压缩闪长岩", "&f32768 闪长岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRANITE_5 = new SlimefunItemStack("JC_GRANITE_5", Material.GRANITE, "&f五重压缩花岗岩", "&f32768 花岗岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLED_DEEPSLATE_5 = new SlimefunItemStack("JC_COBBLED_DEEPSLATE_5", Material.COBBLED_DEEPSLATE, "&f五重压缩深板岩圆石", "&f32768 深板岩圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DEEPSLATE_5 = new SlimefunItemStack("JC_DEEPSLATE_5", Material.DEEPSLATE, "&f五重压缩深板岩", "&f32768 深板岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_FLINT_5 = new SlimefunItemStack("JC_FLINT_5", Material.FLINT, "&f五重压缩燧石", "&f32768 燧石", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRAVEL_5 = new SlimefunItemStack("JC_GRAVEL_5", Material.GRAVEL, "&f五重压缩沙砾", "&f32768 沙砾", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIRT_5 = new SlimefunItemStack("JC_DIRT_5", Material.DIRT, "&f五重压缩泥土", "&f32768 泥土", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_BALL_5 = new SlimefunItemStack("JC_CLAY_BALL_5", Material.CLAY_BALL, "&f五重压缩黏土球", "&f32768 黏土球", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_5 = new SlimefunItemStack("JC_CLAY_5", Material.CLAY, "&f五重压缩黏土", "&f32768 黏土", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BALL_5 = new SlimefunItemStack("JC_SNOW_BALL_5", Material.SNOWBALL, "&f五重压缩雪球", "&f32768 雪球", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BLOCK_5 = new SlimefunItemStack("JC_SNOW_BLOCK_5", Material.SNOW_BLOCK, "&f五重压缩雪块", "&f32768 雪块", "&f压缩工艺");
    public static final SlimefunItemStack JC_OBSIDIAN_5 = new SlimefunItemStack("JC_OBSIDIAN_5", Material.OBSIDIAN, "&f五重压缩黑曜石", "&f32768 黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CRYING_OBSIDIAN_5 = new SlimefunItemStack("JC_CRYING_OBSIDIAN_5", Material.CRYING_OBSIDIAN, "&f五重压缩哭泣的黑曜石", "&f32768 哭泣的黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CHARCOAL_5 = new SlimefunItemStack("JC_CHARCOAL_5", Material.CHARCOAL, "&f五重压缩木炭", "&f32768 木炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_5 = new SlimefunItemStack("JC_COAL_5", Material.COAL, "&f五重压缩煤炭", "&f32768 煤炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_BLOCK_5 = new SlimefunItemStack("JC_COAL_BLOCK_5", Material.COAL_BLOCK, "&f五重压缩煤炭块", "&f32768 煤炭块", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_NUGGET_5 = new SlimefunItemStack("JC_IRON_NUGGET_5", Material.IRON_NUGGET, "&f五重压缩铁粒", "&f32768 铁粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_INGOT_5 = new SlimefunItemStack("JC_IRON_INGOT_5", Material.IRON_INGOT, "&f五重压缩铁锭", "&f32768 铁锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_BLOCk_5 = new SlimefunItemStack("JC_IRON_BLOCK_5", Material.IRON_BLOCK, "&f五重压缩铁块", "&f32768 铁块", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_NUGGET_5 = new SlimefunItemStack("JC_GOLD_NUGGET_5", Material.GOLD_NUGGET, "&f五重压缩金粒", "&f32768 金粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_INGOT_5 = new SlimefunItemStack("JC_GOLD_INGOT_5", Material.GOLD_INGOT, "&f五重压缩金锭", "&f32768 金锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_BLOCK_5 = new SlimefunItemStack("JC_GOLD_BLOCK_5", Material.GOLD_BLOCK, "&f五重压缩金块", "&f32768 金块", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_5 = new SlimefunItemStack("JC_REDSTONE_5", Material.REDSTONE, "&f五重压缩红石粉", "&f32768 红石粉", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_BLOCK_5 = new SlimefunItemStack("JC_REDSTONE_BLOCK_5", Material.REDSTONE_BLOCK, "&f五重压缩红石块", "&f32768 红石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_LAZULI_5 = new SlimefunItemStack("JC_LAPIS_LAZULI_5", Material.LAPIS_LAZULI, "&f五重压缩青金石", "&f32768 青金石", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_BLOCK_5 = new SlimefunItemStack("JC_LAPIS_BLOCK_5", Material.LAPIS_BLOCK, "&f五重压缩青金石块", "&f32768 青金石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_5 = new SlimefunItemStack("JC_DIAMOND_5", Material.DIAMOND, "&f五重压缩钻石", "&f32768 钻石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_BLOCK_5 = new SlimefunItemStack("JC_DIAMOND_BLOCK_5", Material.DIAMOND_BLOCK, "&f五重压缩钻石块", "&f32768 钻石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_5 = new SlimefunItemStack("JC_EMERALD_5", Material.EMERALD, "&f五重压缩绿宝石", "&f32768 绿宝石", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_BLOCK_5 = new SlimefunItemStack("JC_EMERALD_BLOCK_5", Material.EMERALD_BLOCK, "&f五重压缩绿宝石块", "&f32768 绿宝石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_SHARD_5 = new SlimefunItemStack("JC_AMETHYST_SHARD_5", Material.AMETHYST_SHARD, "&f五重压缩紫水晶碎片", "&f32768 紫水晶碎片", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_BLOCK_5 = new SlimefunItemStack("JC_AMETHYST_BLOCK_5", Material.AMETHYST_BLOCK, "&f五重压缩紫水晶块", "&f32768 紫水晶块", "&f压缩工艺");
    public static final SlimefunItemStack JC_SMALL_AMETHYST_BUD_5 = new SlimefunItemStack("JC_SMALL_AMETHYST_BUD_5", Material.SMALL_AMETHYST_BUD, "&f五重压缩小型紫晶芽", "&f32768 小型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_MEDIUM_AMETHYST_BUD_5 = new SlimefunItemStack("JC_MEDIUM_AMETHYST_BUD_5", Material.MEDIUM_AMETHYST_BUD, "&f五重压缩中型紫晶芽", "&f32768 中型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_LARGE_AMETHYST_BUD_5 = new SlimefunItemStack("JC_LARGE_AMETHYST_BUD_5", Material.LARGE_AMETHYST_BUD, "&f五重压缩大型紫晶芽", "&f32768 大型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_CLUSTER_5 = new SlimefunItemStack("JC_AMETHYST_CLUSTER_5", Material.AMETHYST_CLUSTER, "&f五重压缩紫水晶簇", "&f32768 紫水晶簇", "&f压缩工艺");
    public static final SlimefunItemStack JC_ANDESITE_6 = new SlimefunItemStack("JC_ANDESITE_6", Material.ANDESITE, "&f六重压缩安山岩", "&f262144 安山岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIORITE_6 = new SlimefunItemStack("JC_DIORITE_6", Material.DIORITE, "&f六重压缩闪长岩", "&f262144 闪长岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRANITE_6 = new SlimefunItemStack("JC_GRANITE_6", Material.GRANITE, "&f六重压缩花岗岩", "&f262144 花岗岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_COBBLED_DEEPSLATE_6 = new SlimefunItemStack("JC_COBBLED_DEEPSLATE_6", Material.COBBLED_DEEPSLATE, "&f六重压缩深板岩圆石", "&f262144 深板岩圆石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DEEPSLATE_6 = new SlimefunItemStack("JC_DEEPSLATE_6", Material.DEEPSLATE, "&f六重压缩深板岩", "&f262144 深板岩", "&f压缩工艺");
    public static final SlimefunItemStack JC_FLINT_6 = new SlimefunItemStack("JC_FLINT_6", Material.FLINT, "&f六重压缩燧石", "&f262144 燧石", "&f压缩工艺");
    public static final SlimefunItemStack JC_GRAVEL_6 = new SlimefunItemStack("JC_GRAVEL_6", Material.GRAVEL, "&f六重压缩沙砾", "&f262144 沙砾", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIRT_6 = new SlimefunItemStack("JC_DIRT_6", Material.DIRT, "&f六重压缩泥土", "&f262144 泥土", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_BALL_6 = new SlimefunItemStack("JC_CLAY_BALL_6", Material.CLAY_BALL, "&f六重压缩黏土球", "&f262144 黏土球", "&f压缩工艺");
    public static final SlimefunItemStack JC_CLAY_6 = new SlimefunItemStack("JC_CLAY_6", Material.CLAY, "&f六重压缩黏土", "&f262144 黏土", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BALL_6 = new SlimefunItemStack("JC_SNOW_BALL_6", Material.SNOWBALL, "&f六重压缩雪球", "&f262144 雪球", "&f压缩工艺");
    public static final SlimefunItemStack JC_SNOW_BLOCK_6 = new SlimefunItemStack("JC_SNOW_BLOCK_6", Material.SNOW_BLOCK, "&f六重压缩雪块", "&f262144 雪块", "&f压缩工艺");
    public static final SlimefunItemStack JC_OBSIDIAN_6 = new SlimefunItemStack("JC_OBSIDIAN_6", Material.OBSIDIAN, "&f六重压缩黑曜石", "&f262144 黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CRYING_OBSIDIAN_6 = new SlimefunItemStack("JC_CRYING_OBSIDIAN", Material.CRYING_OBSIDIAN, "&f六重压缩哭泣的黑曜石", "&f262144 哭泣的黑曜石", "&f压缩工艺");
    public static final SlimefunItemStack JC_CHARCOAL_6 = new SlimefunItemStack("JC_CHARCOAL_6", Material.CHARCOAL, "&f六重压缩木炭", "&f262144 木炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_6 = new SlimefunItemStack("JC_COAL_6", Material.COAL, "&f六重压缩煤炭", "&f262144 煤炭", "&f压缩工艺");
    public static final SlimefunItemStack JC_COAL_BLOCK_6 = new SlimefunItemStack("JC_COAL_BLOCK_6", Material.COAL_BLOCK, "&f六重压缩煤炭块", "&f262144 煤炭块", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_NUGGET_6 = new SlimefunItemStack("JC_IRON_NUGGET_6", Material.IRON_NUGGET, "&f六重压缩铁粒", "&f262144 铁粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_INGOT_6 = new SlimefunItemStack("JC_IRON_INGOT_6", Material.IRON_INGOT, "&f六重压缩铁锭", "&f262144 铁锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_IRON_BLOCk_6 = new SlimefunItemStack("JC_IRON_BLOCK_6", Material.IRON_BLOCK, "&f六重压缩铁块", "&f262144 铁块", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_NUGGET_6 = new SlimefunItemStack("JC_GOLD_NUGGET_6", Material.GOLD_NUGGET, "&f六重压缩金粒", "&f262144 金粒", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_INGOT_6 = new SlimefunItemStack("JC_GOLD_INGOT_6", Material.GOLD_INGOT, "&f六重压缩金锭", "&f262144 金锭", "&f压缩工艺");
    public static final SlimefunItemStack JC_GOLD_BLOCK_6 = new SlimefunItemStack("JC_GOLD_BLOCK_6", Material.GOLD_BLOCK, "&f六重压缩金块", "&f262144 金块", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_6 = new SlimefunItemStack("JC_REDSTONE_6", Material.REDSTONE, "&f六重压缩红石粉", "&f262144 红石粉", "&f压缩工艺");
    public static final SlimefunItemStack JC_REDSTONE_BLOCK_6 = new SlimefunItemStack("JC_REDSTONE_BLOCK_6", Material.REDSTONE_BLOCK, "&f六重压缩红石块", "&f262144 红石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_LAZULI_6 = new SlimefunItemStack("JC_LAPIS_LAZULI_6", Material.LAPIS_LAZULI, "&f六重压缩青金石", "&f262144 青金石", "&f压缩工艺");
    public static final SlimefunItemStack JC_LAPIS_BLOCK_6 = new SlimefunItemStack("JC_LAPIS_BLOCK_6", Material.LAPIS_BLOCK, "&f六重压缩青金石块", "&f262144 青金石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_6 = new SlimefunItemStack("JC_DIAMOND_6", Material.DIAMOND, "&f六重压缩钻石", "&f262144 钻石", "&f压缩工艺");
    public static final SlimefunItemStack JC_DIAMOND_BLOCK_6 = new SlimefunItemStack("JC_DIAMOND_BLOCK_6", Material.DIAMOND_BLOCK, "&f六重压缩钻石块", "&f262144 钻石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_6 = new SlimefunItemStack("JC_EMERALD_6", Material.EMERALD, "&f六重压缩绿宝石", "&f262144 绿宝石", "&f压缩工艺");
    public static final SlimefunItemStack JC_EMERALD_BLOCK_6 = new SlimefunItemStack("JC_EMERALD_BLOCK_6", Material.EMERALD_BLOCK, "&f六重压缩绿宝石块", "&f262144 绿宝石块", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_SHARD_6 = new SlimefunItemStack("JC_AMETHYST_SHARD_6", Material.AMETHYST_SHARD, "&f六重压缩紫水晶碎片", "&f262144 紫水晶碎片", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_BLOCK_6 = new SlimefunItemStack("JC_AMETHYST_BLOCK_6", Material.AMETHYST_BLOCK, "&f六重压缩紫水晶块", "&f262144 紫水晶块", "&f压缩工艺");
    public static final SlimefunItemStack JC_SMALL_AMETHYST_BUD_6 = new SlimefunItemStack("JC_SMALL_AMETHYST_BUD_6", Material.SMALL_AMETHYST_BUD, "&f六重压缩小型紫晶芽", "&f262144 小型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_MEDIUM_AMETHYST_BUD_6 = new SlimefunItemStack("JC_MEDIUM_AMETHYST_BUD_6", Material.MEDIUM_AMETHYST_BUD, "&f六重压缩中型紫晶芽", "&f262144 中型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_LARGE_AMETHYST_BUD_6 = new SlimefunItemStack("JC_LARGE_AMETHYST_BUD_6", Material.LARGE_AMETHYST_BUD, "&f六重压缩大型紫晶芽", "&f262144 大型紫晶芽", "&f压缩工艺");
    public static final SlimefunItemStack JC_AMETHYST_CLUSTER_6 = new SlimefunItemStack("JC_AMETHYST_CLUSTER_6", Material.AMETHYST_CLUSTER, "&f六重压缩紫水晶簇", "&f262144 紫水晶簇", "&f压缩工艺");



    //CC2

    public static final SlimefunItemStack JC_OAK_LOG_1 = new SlimefunItemStack("JC_OAK_LOG_1", Material.OAK_LOG, "&f压缩橡木原木", "&f8 橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_LOG_2 = new SlimefunItemStack("JC_OAK_LOG_2", Material.OAK_LOG, "&f双重压缩橡木原木", "&f64 橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_LOG_3 = new SlimefunItemStack("JC_OAK_LOG_3", Material.OAK_LOG, "&f三重压缩橡木原木", "&f512 橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_LOG_4 = new SlimefunItemStack("JC_OAK_LOG_4", Material.OAK_LOG, "&f四重压缩橡木原木", "&f4096 橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_LOG_5 = new SlimefunItemStack("JC_OAK_LOG_5", Material.OAK_LOG, "&f五重压缩橡木原木", "&f32768 橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_LOG_6 = new SlimefunItemStack("JC_OAK_LOG_6", Material.OAK_LOG, "&f六重压缩橡木原木", "&f262144 橡木原木", "&f压缩工艺");

    public static final SlimefunItemStack JC_BIRCH_LOG_1 = new SlimefunItemStack("JC_BIRCH_LOG_1", Material.BIRCH_LOG, "&f压缩白桦原木", "&f8 白桦原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_LOG_2 = new SlimefunItemStack("JC_BIRCH_LOG_2", Material.BIRCH_LOG, "&f双重压缩白桦原木", "&f64 白桦原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_LOG_3 = new SlimefunItemStack("JC_BIRCH_LOG_3", Material.BIRCH_LOG, "&f三重压缩白桦原木", "&f512 白桦原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_LOG_4 = new SlimefunItemStack("JC_BIRCH_LOG_4", Material.BIRCH_LOG, "&f四重压缩白桦原木", "&f4096 白桦原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_LOG_5 = new SlimefunItemStack("JC_BIRCH_LOG_5", Material.BIRCH_LOG, "&f五重压缩白桦原木", "&f32768 白桦原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_LOG_6 = new SlimefunItemStack("JC_BIRCH_LOG_6", Material.BIRCH_LOG, "&f六重压缩白桦原木", "&f262144 白桦原木", "&f压缩工艺");

    public static final SlimefunItemStack JC_SPRUCE_LOG_1 = new SlimefunItemStack("JC_SPRUCE_LOG_1", Material.SPRUCE_LOG, "&f压缩云杉原木", "&f8 云杉原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_LOG_2 = new SlimefunItemStack("JC_SPRUCE_LOG_2", Material.SPRUCE_LOG, "&f双重压缩云杉原木", "&f64 云杉原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_LOG_3 = new SlimefunItemStack("JC_SPRUCE_LOG_3", Material.SPRUCE_LOG, "&f三重压缩云杉原木", "&f512 云杉原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_LOG_4 = new SlimefunItemStack("JC_SPRUCE_LOG_4", Material.SPRUCE_LOG, "&f四重压缩云杉原木", "&f4096 云杉原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_LOG_5 = new SlimefunItemStack("JC_SPRUCE_LOG_5", Material.SPRUCE_LOG, "&f五重压缩云杉原木", "&f32768 云杉原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_LOG_6 = new SlimefunItemStack("JC_SPRUCE_LOG_6", Material.SPRUCE_LOG, "&f六重压缩云杉原木", "&f262144 云杉原木", "&f压缩工艺");

    public static final SlimefunItemStack JC_DARK_OAK_LOG_1 = new SlimefunItemStack("JC_DARK_OAK_LOG_1", Material.DARK_OAK_LOG, "&f压缩深色橡木原木", "&f8 深色橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_LOG_2 = new SlimefunItemStack("JC_DARK_OAK_LOG_2", Material.DARK_OAK_LOG, "&f双重压缩深色橡木原木", "&f64 深色橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_LOG_3 = new SlimefunItemStack("JC_DARK_OAK_LOG_3", Material.DARK_OAK_LOG, "&f三重压缩深色橡木原木", "&f512 深色橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_LOG_4 = new SlimefunItemStack("JC_DARK_OAK_LOG_4", Material.DARK_OAK_LOG, "&f四重压缩深色橡木原木", "&f4096 深色橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_LOG_5 = new SlimefunItemStack("JC_DARK_OAK_LOG_5", Material.DARK_OAK_LOG, "&f五重压缩深色橡木原木", "&f32768 深色橡木原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_LOG_6 = new SlimefunItemStack("JC_DARK_OAK_LOG_6", Material.DARK_OAK_LOG, "&f六重压缩深色橡木原木", "&f262144 深色橡木原木", "&f压缩工艺");

    public static final SlimefunItemStack JC_JUNGLE_LOG_1 = new SlimefunItemStack("JC_JUNGLE_LOG_1", Material.JUNGLE_LOG, "&f压缩丛林原木", "&f8 丛林原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_LOG_2 = new SlimefunItemStack("JC_JUNGLE_LOG_2", Material.JUNGLE_LOG, "&f双重压缩丛林原木", "&f64 丛林原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_LOG_3 = new SlimefunItemStack("JC_JUNGLE_LOG_3", Material.JUNGLE_LOG, "&f三重压缩丛林原木", "&f512 丛林原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_LOG_4 = new SlimefunItemStack("JC_JUNGLE_LOG_4", Material.JUNGLE_LOG, "&f四重压缩丛林原木", "&f4096 丛林原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_LOG_5 = new SlimefunItemStack("JC_JUNGLE_LOG_5", Material.JUNGLE_LOG, "&f五重压缩丛林原木", "&f32768 丛林原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_LOG_6 = new SlimefunItemStack("JC_JUNGLE_LOG_6", Material.JUNGLE_LOG, "&f六重压缩丛林原木", "&f262144 丛林原木", "&f压缩工艺");

    public static final SlimefunItemStack JC_ACACIA_LOG_1 = new SlimefunItemStack("JC_ACACIA_LOG_1", Material.ACACIA_LOG, "&f压缩金合欢原木", "&f8 金合欢原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_LOG_2 = new SlimefunItemStack("JC_ACACIA_LOG_2", Material.ACACIA_LOG, "&f双重压缩金合欢原木", "&f64 金合欢原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_LOG_3 = new SlimefunItemStack("JC_ACACIA_LOG_3", Material.ACACIA_LOG, "&f三重压缩金合欢原木", "&f512 金合欢原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_LOG_4 = new SlimefunItemStack("JC_ACACIA_LOG_4", Material.ACACIA_LOG, "&f四重压缩金合欢原木", "&f4096 金合欢原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_LOG_5 = new SlimefunItemStack("JC_ACACIA_LOG_5", Material.ACACIA_LOG, "&f五重压缩金合欢原木", "&f32768 金合欢原木", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_LOG_6 = new SlimefunItemStack("JC_ACACIA_LOG_6", Material.ACACIA_LOG, "&f六重压缩金合欢原木", "&f262144 金合欢原木", "&f压缩工艺");

    public static final SlimefunItemStack JC_OAK_PLANKS_1 = new SlimefunItemStack("JC_OAK_PLANKS_1", Material.OAK_PLANKS, "&f压缩橡木木板", "&f8 橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_PLANKS_2 = new SlimefunItemStack("JC_OAK_PLANKS_2", Material.OAK_PLANKS, "&f双重压缩橡木木板", "&f64 橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_PLANKS_3 = new SlimefunItemStack("JC_OAK_PLANKS_3", Material.OAK_PLANKS, "&f三重压缩橡木木板", "&f512 橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_PLANKS_4 = new SlimefunItemStack("JC_OAK_PLANKS_4", Material.OAK_PLANKS, "&f四重压缩橡木木板", "&f4096 橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_PLANKS_5 = new SlimefunItemStack("JC_OAK_PLANKS_5", Material.OAK_PLANKS, "&f五重压缩橡木木板", "&f32768 橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_OAK_PLANKS_6 = new SlimefunItemStack("JC_OAK_PLANKS_6", Material.OAK_PLANKS, "&f六重压缩橡木木板", "&f262144 橡木木板", "&f压缩工艺");

    public static final SlimefunItemStack JC_BIRCH_PLANKS_1 = new SlimefunItemStack("JC_BIRCH_PLANKS_1", Material.BIRCH_PLANKS, "&f压缩白桦木板", "&f8 白桦木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_PLANKS_2 = new SlimefunItemStack("JC_BIRCH_PLANKS_2", Material.BIRCH_PLANKS, "&f双重压缩白桦木板", "&f64 白桦木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_PLANKS_3 = new SlimefunItemStack("JC_BIRCH_PLANKS_3", Material.BIRCH_PLANKS, "&f三重压缩白桦木板", "&f512 白桦木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_PLANKS_4 = new SlimefunItemStack("JC_BIRCH_PLANKS_4", Material.BIRCH_PLANKS, "&f四重压缩白桦木板", "&f4096 白桦木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_PLANKS_5 = new SlimefunItemStack("JC_BIRCH_PLANKS_5", Material.BIRCH_PLANKS, "&f五重压缩白桦木板", "&f32768 白桦木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_BIRCH_PLANKS_6 = new SlimefunItemStack("JC_BIRCH_PLANKS_6", Material.BIRCH_PLANKS, "&f六重压缩白桦木板", "&f262144 白桦木板", "&f压缩工艺");

    public static final SlimefunItemStack JC_SPRUCE_PLANKS_1 = new SlimefunItemStack("JC_SPRUCE_PLANKS_1", Material.SPRUCE_PLANKS, "&f压缩云杉木板", "&f8 云杉木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_PLANKS_2 = new SlimefunItemStack("JC_SPRUCE_PLANKS_2", Material.SPRUCE_PLANKS, "&f双重压缩云杉木板", "&f64 云杉木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_PLANKS_3 = new SlimefunItemStack("JC_SPRUCE_PLANKS_3", Material.SPRUCE_PLANKS, "&f三重压缩云杉木板", "&f512 云杉木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_PLANKS_4 = new SlimefunItemStack("JC_SPRUCE_PLANKS_4", Material.SPRUCE_PLANKS, "&f四重压缩云杉木板", "&f4096 云杉木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_PLANKS_5 = new SlimefunItemStack("JC_SPRUCE_PLANKS_5", Material.SPRUCE_PLANKS, "&f五重压缩云杉木板", "&f32768 云杉木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_SPRUCE_PLANKS_6 = new SlimefunItemStack("JC_SPRUCE_PLANKS_6", Material.SPRUCE_PLANKS, "&f六重压缩云杉木板", "&f262144 云杉木板", "&f压缩工艺");

    public static final SlimefunItemStack JC_DARK_OAK_PLANKS_1 = new SlimefunItemStack("JC_DARK_OAK_PLANKS_1", Material.DARK_OAK_PLANKS, "&f压缩深色橡木木板", "&f8 深色橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_PLANKS_2 = new SlimefunItemStack("JC_DARK_OAK_PLANKS_2", Material.DARK_OAK_PLANKS, "&f双重压缩深色橡木木板", "&f64 深色橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_PLANKS_3 = new SlimefunItemStack("JC_DARK_OAK_PLANKS_3", Material.DARK_OAK_PLANKS, "&f三重压缩深色橡木木板", "&f512 深色橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_PLANKS_4 = new SlimefunItemStack("JC_DARK_OAK_PLANKS_4", Material.DARK_OAK_PLANKS, "&f四重压缩深色橡木木板", "&f4096 深色橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_PLANKS_5 = new SlimefunItemStack("JC_DARK_OAK_PLANKS_5", Material.DARK_OAK_PLANKS, "&f五重压缩深色橡木木板", "&f32768 深色橡木木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_DARK_OAK_PLANKS_6 = new SlimefunItemStack("JC_DARK_OAK_PLANKS_6", Material.DARK_OAK_PLANKS, "&f六重压缩深色橡木木板", "&f262144 深色橡木木板", "&f压缩工艺");

    public static final SlimefunItemStack JC_JUNGLE_PLANKS_1 = new SlimefunItemStack("JC_JUNGLE_PLANKS_1", Material.JUNGLE_PLANKS, "&f压缩丛林木板", "&f8 丛林木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_PLANKS_2 = new SlimefunItemStack("JC_JUNGLE_PLANKS_2", Material.JUNGLE_PLANKS, "&f双重压缩丛林木板", "&f64 丛林木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_PLANKS_3 = new SlimefunItemStack("JC_JUNGLE_PLANKS_3", Material.JUNGLE_PLANKS, "&f三重压缩丛林木板", "&f512 丛林木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_PLANKS_4 = new SlimefunItemStack("JC_JUNGLE_PLANKS_4", Material.JUNGLE_PLANKS, "&f四重压缩丛林木板", "&f4096 丛林木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_PLANKS_5 = new SlimefunItemStack("JC_JUNGLE_PLANKS_5", Material.JUNGLE_PLANKS, "&f五重压缩丛林木板", "&f32768 丛林木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_JUNGLE_PLANKS_6 = new SlimefunItemStack("JC_JUNGLE_PLANKS_6", Material.JUNGLE_PLANKS, "&f六重压缩丛林木板", "&f262144 丛林木板", "&f压缩工艺");

    public static final SlimefunItemStack JC_ACACIA_PLANKS_1 = new SlimefunItemStack("JC_ACACIA_PLANKS_1", Material.ACACIA_PLANKS, "&f压缩金合欢木板", "&f8 金合欢木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_PLANKS_2 = new SlimefunItemStack("JC_ACACIA_PLANKS_2", Material.ACACIA_PLANKS, "&f双重压缩金合欢木板", "&f64 金合欢木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_PLANKS_3 = new SlimefunItemStack("JC_ACACIA_PLANKS_3", Material.ACACIA_PLANKS, "&f三重压缩金合欢木板", "&f512 金合欢木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_PLANKS_4 = new SlimefunItemStack("JC_ACACIA_PLANKS_4", Material.ACACIA_PLANKS, "&f四重压缩金合欢木板", "&f4096 金合欢木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_PLANKS_5 = new SlimefunItemStack("JC_ACACIA_PLANKS_5", Material.ACACIA_PLANKS, "&f五重压缩金合欢木板", "&f32768 金合欢木板", "&f压缩工艺");
    public static final SlimefunItemStack JC_ACACIA_PLANKS_6 = new SlimefunItemStack("JC_ACACIA_PLANKS_6", Material.ACACIA_PLANKS, "&f六重压缩金合欢木板", "&f262144 金合欢木板", "&f压缩工艺");
    //Item Groups
    public static final NestedItemGroup JC_CC_GENERAL = new NestedItemGroup(new NamespacedKey(CompressionCraft.getInstance(), "JC_CC_GENERAL"), new CustomItemStack(Material.PISTON, "&b压缩工艺"));
    public static final SubItemGroup JC_CC_ITEM_COMPRESSION =
        new SubItemGroup(new NamespacedKey(CompressionCraft.getInstance(), "JC_CC_ITEM_COMPRESSION"), JC_CC_GENERAL,
            new CustomItemStack(Material.PISTON, "&b压缩物品"));
    public static final SubItemGroup JC_CC_MACHINES =
        new SubItemGroup(new NamespacedKey(CompressionCraft.getInstance(), "JC_CC_MACHINES"), JC_CC_GENERAL,
            new CustomItemStack(Material.BLAST_FURNACE, "&b机器"));
}


# 木板压缩物可以逐级解压

橡木、桦木、云杉、深色橡木、丛林木和金合欢木板的 1–6 重压缩物现在都有逆配方：1 个压缩物解出 8 个低一级物品，第 1 重还原为 8 个原版木板。

新增 36 条解压配方，解压机与压缩机现在各有 306 条配方。新增配方沿用同级木材的耗时参数 `8/16/24/32/40/48`；原有配方耗时、机器耗电、速度、储电与物品 ID 不变。本服 CompressionCraft 仍在 S2 开放。

## 检查所有配方

```sh
python tools/check_recipes.py
mvn package
```

脚本完整解析两台机器的注册表，逐条检查 306 对配方的物品 ID、数量、8:1 / 1:8 比例、木板六级耗时，以及既有汉化没有改变 318 个 ID、基础材质或数值。传入生产基线还会逐条核对原来的 306 条压缩与 270 条解压配方：

```sh
python tools/check_recipes.py --baseline /path/to/compression-recipes.json \
  --registry /path/to/registered-items.json --output-dir /path/to/export
```

输出 `compression-recipes.json`、`item-names.json`、`name-changes.json`，供 Wiki 和全量目录同步。`item-names.json` 包含全部 318 项；相比本轮初始注册表，222 项采用既有汉化，另将六级解压机从“压缩机”纠正为“解压机”，共 228 项名称变化。第一季 JEI 搜索包不增加 S2 项目。

## 隔离服验收

在已开放 S2 的测试环境给解压机供电，依次测试以下六个系列。使用 `/sf give 玩家名 JC_OAK_PLANKS_6 1` 等命令取得样品；把系列名依次换成 `BIRCH`、`SPRUCE`、`DARK_OAK`、`JUNGLE`、`ACACIA`。

1. 输入 1 个第 6 重，完成后输出 8 个第 5 重；逐级取其中 1 个继续解压，直到第 1 重还原为 8 个对应原版木板。
2. 输入 8 个同级低一级物品回到压缩机，得到 1 个高一级物品；数量闭合，不出现异种木板。
3. 解压机输出栏装满后放入样品，不应丢失输入；空出输出栏后正常完成。
4. 查看六种木板及安山岩等材料的名称，与导出的 `item-names.json` 一致。

## 本次运行验收

整合服实际运行已逐一验证六种第 1 重木板均以 1:8 解压，输入只扣一次；受 S2 产出锁定影响，当前层级没有执行回压和高阶解压。实际注册全集包含六级压缩机与六级解压机各 306 条，3672 条输入/输出/数量/速度换算均与源码一致。运行证据在 `tiangong/deploy/update-20261204/compressioncraft/runtime-registration-check.json` 与 `addon-checks/runtime-compression.jsonl`。

## 恢复源码时保留已有工作

基线为旧审计提交 `f8d8f1a`。构建沿用 `assemble/addons-build/CompressionCraft` 的 Paper 仓库地址和 Slimefun Gugu `2025.1` 依赖；中文名称与说明恢复自 `guide/CompressionCraft` 的既有版本。本次新增的功能代码仅为解压机的 36 条配方。

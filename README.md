# CompressionCraft · 天工开物维护版

本仓库 fork 自 [SlimefunGuguProject/CompressionCraft](https://github.com/SlimefunGuguProject/CompressionCraft)（原作者项目：[JasperChaseTOQ/CompressionCraft](https://github.com/JasperChaseTOQ/CompressionCraft)），基于上游 `f8d8f1a`。`tiangong` 分支是 MiaoMC「天工开物」服务器使用的版本，下方保留上游原有说明。

## 相对上游的改动

### 修复
- **木板压缩物无法解压**：橡木、桦木、云杉、深色橡木、丛林木与金合欢木板各有 1–6 重压缩物，但解压机没有对应配方，压缩后只能作为材料占用空间。补 36 条逆配方：1 个第 n 重解出 8 个第 n−1 重，第 1 重还原为 8 个原版木板；耗时沿用同级木材的 `8/16/24/32/40/48`。
- **解压机显示为「压缩机」**：六级解压机的名称与压缩机完全相同，玩家无法区分两类机器。改为「解压机」，物品 ID、材质、耗电、速度与储电不变。

### 调整
- 318 个物品的名称与说明均为中文：相对初始注册表共 228 项名称变化，其中 222 项沿用既有汉化，另将六级解压机由“压缩机”改为“解压机”；物品 ID、基础材质与数值不变。

### 兼容与构建
- Slimefun 依赖由 `com.github.Slimefun:Slimefun4:RC-32` 换为 `com.github.SlimefunGuguProject:Slimefun4:2025.1`（provided）。
- Paper 仓库地址由 `repo.destroystokyo.com` 换为 `repo.papermc.io`（旧地址已停用）。

## 验证
本版未附自动化测试。`tools/check_recipes.py` 解析压缩与解压两台机器的注册表，逐条检查 306 对配方的物品 ID、数量、8:1 / 1:8 比例、六级木板耗时，并确认汉化没有改动 318 个 ID、基础材质与数值；传入生产基线数据时还会逐条核对原有的 306 条压缩与 270 条解压配方，并导出 `compression-recipes.json`、`item-names.json`、`name-changes.json`。说明见 [docs/recipe-closure.md](docs/recipe-closure.md)。

## 构建
需要 JDK 17 与 Maven：

```sh
python tools/check_recipes.py
mvn clean package
```

产物为 `target/CompressionCraft vUNOFFICIAL.jar`。编译依赖 `com.github.SlimefunGuguProject:Slimefun4:2025.1`（provided）、`InfinityLib:1.3.10` 与 `GuizhanLibPlugin:1.2.2`（provided）。

## 许可证
沿用上游 GPL-3.0，见 `License`。

---

> 以下为上游原 README。

# CompressionCraft - 压缩工艺

一个可以将物品压缩的附属

## 下载

[下载 CompressionCraft](https://resources.guizhanss.com/plugin/CompressionCraft)

## 机器

6个等级的压缩机与解压机。
宝石压缩机与解压机。
可以压缩原版粘液物品的粘液压缩机。

## 压缩材料

一些原版物品被压缩了，它们更便于携带。

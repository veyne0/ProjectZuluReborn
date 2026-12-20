# Project Zulu: Reborn

Project Zulu 的非官方 **Minecraft 1.21.1 / NeoForge** 移植版。

> 当前为早期版本（0.1.0），内容仍在持续完善中，部分方块的完整功能尚未实现。

## 当前内容

- **生物**：木乃伊（Mummy）、宝箱怪（Mimic / `box_monster`）、盔甲幽灵（Haunted Armor）、牛头人（Minotaur）
- **自然结构**：绿洲（Oasis）、金字塔（Pyramid）、迷宫（Labyrinth）、墓地（Cemetery）、大教堂（Cathedral）
- **方块与物品**：棕榈树系列、芦荟、夜绽花、苦力怕花、风滚草、流沙、水田土、碧玉、尖刺、生物头颅（18 种变体）、墓碑、通用花盆、酿造台、受限刷怪笼，以及椰子物品
- 结构战利品表、生物群系生成配置及对应模型、贴图、音效和语言文件

## 环境要求

| 项目 | 版本 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.266 及以上 |
| GeckoLib（前置） | 4.9.6 及以上 |
| Java | 21 |

## 安装

1. 安装 Minecraft 1.21.1 和 NeoForge 21.1.266 及以上版本。
2. 将 GeckoLib 和本模组放入 `mods/` 目录。
3. 启动游戏。

## 从源码构建

需要 JDK 21：

```bat
gradlew.bat build
```

Linux / macOS：

```bash
./gradlew build
```

构建产物位于 `build/libs/`。

## 许可证与署名

本项目是 **Project Zulu** 的非官方 Minecraft 1.21.1 / NeoForge 移植版，基于原作修改而来：

- 原 Project Zulu 版权：Copyright 2012 Tarion
- 原作者：Tarion、Crudedragos（见原项目 `mcmod.info`）
- 原项目许可证：Apache License 2.0
- 本项目许可证：Apache License 2.0

原始版权与归属声明见 [NOTICE](NOTICE)，许可证全文见 [LICENSE](LICENSE)。

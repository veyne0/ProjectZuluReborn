# Project Zulu: Reborn

Project Zulu 的非官方 **Minecraft 1.21.1 / NeoForge** 移植版。

> 当前为早期版本（0.1.1），内容仍在持续完善中，部分方块的完整功能尚未实现。

## 当前内容

- **生物**：木乃伊（Mummy）、宝箱怪（Mimic / `box_monster`）、盔甲幽灵（Haunted Armor）、牛头人（Minotaur）
- **自然结构**：绿洲（Oasis）、金字塔（Pyramid）、迷宫（Labyrinth）、墓地（Cemetery）、大教堂（Cathedral）
- **方块与物品**：棕榈树系列、芦荟、夜绽花、苦力怕花、风滚草、流沙、水田土、碧玉、尖刺、生物头颅（18 种变体）、墓碑、通用花盆、酿造台、受限刷怪笼，以及椰子物品
- 结构战利品表、生物群系生成配置及对应模型、贴图、音效和语言文件

## 与原版的区别

当前版本是早期部分移植，并非原版的完整复刻：

- **目标版本与加载器**：原版为 Minecraft 1.7.10 / Forge，本项目为 Minecraft 1.21.1 / NeoForge 21.1.266+。
- **内容范围**：原版包含 60 多种动物和更多方块、物品与地牢；当前版本只包含 4 种生物、5 种结构及上列方块和物品。
- **结构**：5 个结构使用数据包拼图结构重新搭建，布局和尺寸为新实现，并非原版的 `Architect*` / `Blueprint*` 生成代码。
- **生物**：行为、掉落、战利品和数值经过简化，部分细节仍在完善中。
- **方块**：通用花盆、酿造台、受限刷怪笼、墓碑、生物头颅等尚未恢复全部原版功能，例如 18 种生物头颅变体共用同一个头部模型。
- **兼容性**：使用 `project_zulu_reborn` 命名空间，与原版的存档、配置和 ID 不兼容。
- **代码与资源**：为 NeoForge 1.21.1 进行了适配和格式转换；部分贴图、音效、模型和设计沿用或修改自原 Project Zulu 资源（Apache License 2.0）。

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
- 原作者：Tarion、Crudedragos 及 Project Zulu 贡献者
- 原项目许可证：Apache License 2.0
- 本项目许可证：Apache License 2.0

原项目链接与许可证依据：

- 原 CurseForge 页面：<https://www.curseforge.com/minecraft/mc-mods/project-zulu>
- 原项目源码：<https://github.com/ProjectZulu/Project-Zulu>
- 原项目许可证声明：<https://github.com/ProjectZulu/Project-Zulu/blob/master/README.md>
- Apache License 2.0：<https://www.apache.org/licenses/LICENSE-2.0>
- 原 MC百科页面：<https://www.mcmod.cn/class/451.html>

原始版权与归属声明见 [NOTICE](NOTICE)，许可证全文见 [LICENSE](LICENSE)。

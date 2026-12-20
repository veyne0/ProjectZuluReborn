# Project Zulu: Reborn

Minecraft **1.21.1** / NeoForge **21.1.266** 的 ModDevGradle MDK 工程，构建依赖已配置为**国内镜像优先**。

前置模组：**GeckoLib 4.9.6**（`geckolib`，必需）。

## 环境要求

- JDK 21（NeoForge 1.21.1 必需）
- 已包含 Gradle Wrapper（Gradle 9.2.1），无需单独安装 Gradle
- 推荐 IntelliJ IDEA（直接打开本目录，等待 Gradle 同步完成）

## 版本信息

| 项目 | 版本 |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.266 |
| ModDevGradle | 2.0.150 |
| Gradle | 9.2.1 |
| Java | 21 |
| GeckoLib（前置） | 4.9.6 |

模组信息：

- 模组名：Project Zulu: Reborn
- 模组 ID：`project_zulu_reborn`
- 包名：`com.projectzulu.reborn`
- 版本号：`0.1.0`
- 许可证：All Rights Reserved（可在 `gradle.properties` 和 `neoforge.mods.toml` 中修改）
- 前置模组：`geckolib` 4.9.6 及以上（已在 `neoforge.mods.toml` 中声明为 `required`）

## 国内镜像说明

镜像配置集中在 `settings.gradle`：

- **Gradle 插件**：腾讯云 Gradle 插件镜像、阿里云 Gradle 插件镜像
- **Gradle 分发包**：`gradle/wrapper/gradle-wrapper.properties` 指向腾讯云镜像
- **NeoForge / NeoForm / FML**：BMCLAPI 国内镜像（齐鲁工业大学镜像站 + bmclapi2）
- **Minecraft 原版依赖库**：BMCLAPI libraries 镜像
- **Maven Central 依赖**：腾讯云 Maven 镜像、阿里云公共仓库
- **GeckoLib**：GeckoLib 官方 Cloudsmith 仓库（阿里云/腾讯云国内镜像均未收录 `software.bernie.geckolib` 构件）

> 说明：BMCLAPI 目前没有镜像少数 NeoForged 构件（例如 `neoform-runtime:2.0.31`、部分 FML 的 POM 和 `minecraft-dependencies` 元数据），
> 因此工程把 **ForgeCDN**（`neoforged.forgecdn.net`）和 NeoForged 官方仓库作为最后回退源。
> 构建时绝大多数依赖走国内镜像；GeckoLib 需要从 Cloudsmith 获取一次（之后会缓存在 Gradle 本地缓存中）。
> 如果你需要完全离线/纯国内构建，可以把这些少量构件同步到本地私服，再在 `settings.gradle` 中把本地仓库放到最前面。

## 常用命令

Windows：

```bat
gradlew.bat runClient     :: 启动带模组的客户端
gradlew.bat runServer     :: 启动服务端
gradlew.bat runData       :: 运行数据生成器
gradlew.bat build         :: 构建模组 jar
```

Linux / macOS：

```bash
./gradlew runClient
./gradlew runServer
./gradlew runData
./gradlew build
```

构建产物位于 `build/libs/`。

## 目录结构

```
ProjectZuluReborn/
├─ build.gradle                        Gradle 构建脚本（ModDevGradle 配置）
├─ settings.gradle                     国内镜像仓库配置
├─ gradle.properties                   版本与模组信息
├─ gradlew / gradlew.bat               Gradle Wrapper 脚本
├─ gradle/wrapper/                     Gradle Wrapper 文件
└─ src/main/
   ├─ java/com/projectzulu/reborn/
   │  └─ ProjectZuluReborn.java        模组主类
   ├─ resources/
   │  └─ pack.mcmeta                   资源包元数据
   └─ templates/META-INF/
      └─ neoforge.mods.toml            模组元数据模板（构建时替换占位符）
```

## 开始开发

1. 用 IntelliJ IDEA 打开本目录，等待 Gradle 同步。
2. 在 `src/main/java/com/projectzulu/reborn/` 下按包结构添加代码。
3. 资源文件放到 `src/main/resources/`（例如 `assets/project_zulu_reborn/...`）。
4. 运行 `runClient` 即可在开发环境中测试模组（GeckoLib 前置会自动进入开发环境运行时）。

发布/正式运行时，需要把 GeckoLib 4.9.6 及以上版本的 jar 一起放进游戏的 `mods/` 目录。

## 验证记录

已在当前机器上使用 JDK 21 完成：

- `gradlew compileJava`：成功
- `gradlew build`：成功，生成 `build/libs/project_zulu_reborn-0.1.0.jar`
- GeckoLib `4.9.6`：成功解析并缓存；生成的 `neoforge.mods.toml` 已包含 `geckolib` 的 `required` 前置声明（版本范围 `[4.9.6,)`）

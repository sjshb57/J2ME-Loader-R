# J2ME-Loader-R

这是 [J2ME-Loader](https://github.com/nikita36078/J2ME-Loader) 的个人 Fork，主要进行项目现代化、构建优化及资源精简。

## 更新内容

- **构建系统调整**
  - 将 Gradle 构建脚本迁移至 Kotlin DSL，并使用 Version Catalog 统一管理依赖。
  - 更新 Android Gradle Plugin、Gradle、NDK 及相关依赖。
  - 将 `compileSdk` 升级至 37.2，`targetSdk` 升级至 37，`minSdk` 提升至 23。

- **原生库优化**
  - 使用 [FFmpeg-Kit-R](https://github.com/sjshb57/FFmpeg-Kit-R) 替换原有 FFmpegKit 依赖，将 FFmpeg 各组件整合至单个 `libffmpegkit.so`，支持 16 KB 内存页大小。
  - 仅保留 `arm64-v8a` 和 `armeabi-v7a` 架构。

- **代码与资源精简**
  - 移除多余的产品风味及 MIDlet 独立打包配置，统一构建完整模拟器。
  - 移除 `FULL_EMULATOR` 构建字段及相关判断。
  - 使用 Java Record 等现代语法优化部分代码结构。
  - 精简语言资源，保留默认语言、简体中文及繁体中文。

## 上游项目

- 原项目：[nikita36078/J2ME-Loader](https://github.com/nikita36078/J2ME-Loader)

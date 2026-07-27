# LuminanceWall

Forked from [hdrd13/LuminanceWall](https://github.com/hdrd13/LuminanceWall)

一个安卓上的 "Pride Luminance" 主题壁纸生成器，
使用 Jetpack Compose 构建。

A "Pride Luminance" Themed Wallpaper Generator on Android，
Built with Jetpack Compose.

## 功能 Features

- 🎨 **实时颜色编辑** - 内置编辑器可自定义颜色
- 📱 **Liquid Glass UI** - 基于Jetpack Compose
- 🎯 **适配屏幕大小** - 沉浸式全屏体验
- ⚡ **高性能渲染** - 优化的AGSL着色器引擎

## For Developers

- **SDK**: Kotlin
- **UI**: Jetpack Compose
- **Minimum SDK**: 26 (Android 8.0)
- **Target SDK**: 37

## 构建说明 Build Guide

### 前置要求 Requirements

- Android Studio Hedgehog or Higher
- JDK 21
- Android SDK 26+

### 配置签名（Release）Signature

创建 `local.properties` 文件并配置签名信息：

```properties
storeFile=/path/to/keystore.jks
storePassword=your_store_password
keyAlias=your_key_alias
keyPassword=your_key_password
```

### 构建命令 Commands

```bash
# Debug
./gradlew assembleDebug

# Release
./gradlew assembleRelease
```

APK Generated in `app/build/outputs/apk/`

## 许可证 License

MIT License

## 贡献 Contribute

Welcome Issues & Pull Requests！

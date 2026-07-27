# LuminanceWall

一个基于 Android 的动态壁纸应用，使用 Jetpack Compose 构建，支持实时着色器编辑和预设效果。

## 功能特性

- 🎨 **实时着色器编辑** - 内置编辑器可自定义着色器效果
- 🌈 **预设效果库** - 提供多种精美的动态壁纸预设
- 📱 **Jetpack Compose UI** - 现代化 Material Design 3 界面
- 🎯 **边缘到边缘显示** - 沉浸式全屏体验
- 🌓 **动态主题** - 支持系统深色/浅色模式
- ⚡ **高性能渲染** - 优化的着色器引擎

## 技术栈

- **语言**: Kotlin
- **UI 框架**: Jetpack Compose
- **架构**: Navigation Compose
- **最低 SDK**: 26 (Android 8.0)
- **目标 SDK**: 37
- **依赖库**:
  - AndroidX Core KTX
  - AndroidX Lifecycle Runtime
  - AndroidX Activity Compose
  - AndroidX Compose Material3
  - AndroidX Navigation Compose
  - Kyant Liquid Glass & Shapes

## 项目结构

```
app/
├── src/main/java/com/hdrd13/luminancewall/
│   ├── MainActivity.kt          # 主活动入口
│   ├── HomeScreen.kt            # 主屏幕界面
│   ├── EditorScreen.kt          # 着色器编辑器界面
│   ├── ShaderEngine.kt          # 着色器渲染引擎
│   ├── PresetData.kt            # 预设效果数据
│   ├── WallpaperUtils.kt        # 壁纸工具类
│   └── ui/theme/                # 主题定义
```

## 构建说明

### 前置要求

- Android Studio Hedgehog 或更高版本
- JDK 21
- Android SDK 26+

### 配置签名（Release 版本）

创建 `local.properties` 文件并配置签名信息：

```properties
storeFile=/path/to/keystore.jks
storePassword=your_store_password
keyAlias=your_key_alias
keyPassword=your_key_password
```

### 构建命令

```bash
# 调试版本
./gradlew assembleDebug

# 发布版本
./gradlew assembleRelease
```

生成的 APK 文件位于 `app/build/outputs/apk/`

## 使用说明

1. 安装应用后打开
2. 浏览预设效果或点击编辑创建自定义壁纸
3. 选择满意的效果后设置为壁纸

## 许可证

本项目采用 MIT 许可证

## 贡献

欢迎提交 Issue 和 Pull Request！

---

**LuminanceWall** - 让你的手机屏幕焕发光芒 ✨

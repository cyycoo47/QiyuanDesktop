# 启源车机桌面 (QiyuanDesktop)

基于启源A06 OpenSDK开发的Android原生车机桌面应用，适配长安启源A06车型。  
**本项目已配置 GitHub Actions CI，上传到 GitHub 后可自动编译生成 APK。**

---

## 🚀 GitHub 一键构建 APK 步骤

### 方法一：直接上传压缩包（推荐）

1. 在 GitHub 创建一个新的**空仓库**（不要勾选 Initialize，不要添加 README）
2. 解压 `QiyuanDesktop.zip` 到本地文件夹
3. 打开终端，进入解压目录，执行：
   ```bash
   git init
   git add .
   git commit -m "init: 启源车机桌面初始提交"
   git branch -M main
   git remote add origin https://github.com/<你的用户名>/<仓库名>.git
   git push -u origin main
   ```
4. 推送完成后，打开 GitHub 仓库 → **Actions 标签** → 等待 `Build APK` 工作流完成
5. 点击构建记录 → 下滑找到 **Artifacts** → 下载 `QiyuanDesktop-debug-xxx.zip`，解压即得 APK

### 方法二：手动触发构建

在 GitHub Actions 页面，选择 `Build APK` 工作流 → 点击 `Run workflow` 按钮即可手动触发。

### 方法三：打 Tag 发布 Release APK

```bash
git tag v1.0.0
git push origin v1.0.0
```
打 `v*.*.*` 格式的 Tag 后，Actions 会自动编译并创建 GitHub Release，Release 页面直接提供 APK 下载。

---

## 📱 功能概览

| 页面 | 功能 |
|------|------|
| 🏠 桌面主界面 | 应用网格启动、顶部车辆状态栏、快捷控制卡片 |
| 📊 行车仪表盘 | 车速弧形表、电量圆环、续航/里程/驾驶模式 |
| ❄️ 空调控制 | 左右独立温度、风速、除雾、座椅加热/通风 |
| 🚗 车辆控制 | 车窗升降、后视镜折叠、车门锁状态、灯光 |
| 🔵 胎压监测 | 四轮胎压/胎温实时显示，异常高亮告警 |
| ⚙️ 设置 | SDK连接状态、版本信息、权限说明 |

---

## 🛠️ 技术栈

- **语言**: Kotlin 2.0.0
- **UI**: Jetpack Compose + Material3
- **架构**: MVVM (ViewModel + StateFlow + Repository)
- **导航**: Navigation Compose
- **SDK**: 启源A06 OpenSDK (`opensdk-client_V1.0.0.0.aar`)
- **最低API**: Android 9.0 (API 28)，目标 API 34

---

## 📁 项目结构

```
QiyuanDesktop/
├── .github/workflows/build.yml     ← GitHub Actions CI 配置
├── app/
│   ├── libs/
│   │   └── opensdk-client_V1.0.0.0.aar  ← 启源 A06 OpenSDK
│   └── src/main/java/com/changan/qiyuan/desktop/
│       ├── App.kt                  ← Application（SDK 初始化）
│       ├── MainActivity.kt         ← 主 Activity（Launcher HOME）
│       ├── data/
│       │   ├── model/VehicleModels.kt     ← 数据模型
│       │   └── repository/VehicleRepository.kt  ← SDK 封装 + Mock 数据
│       ├── viewmodel/VehicleViewModel.kt  ← 共享 ViewModel
│       └── ui/compose/
│           ├── QYTheme.kt          ← 配色系统（暗色 + 青蓝）
│           ├── AppNavigation.kt    ← 导航 + 底部 NavBar
│           ├── HomeScreen.kt       ← 桌面主界面
│           ├── dashboard/          ← 行车仪表盘
│           ├── hvac/               ← 空调控制
│           ├── vehicle/            ← 车辆控制
│           ├── tyre/               ← 胎压监测
│           └── settings/           ← 设置页面
└── gradle/wrapper/
    ├── gradle-wrapper.jar          ← Gradle Wrapper（已内置，无需额外安装）
    └── gradle-wrapper.properties
```

---

## 🔧 本地编译（可选）

### 环境要求
- Android Studio Hedgehog 2023.1+ 或更新版本
- JDK 17（Android Studio 内置）
- Android SDK API 28 ~ 34

### 命令行编译

```bash
# Linux / macOS
./gradlew assembleDebug

# Windows
gradlew.bat assembleDebug

# 输出路径
# app/build/outputs/apk/debug/app-debug.apk
```

### 安装到车机

```bash
# 通过 USB 调试安装
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## ⚠️ 注意事项

1. **SDK 连接**：启源 OpenSDK 仅在真实启源A06车机上可连接；普通手机/模拟器运行时显示"SDK初始化失败"横幅，界面可正常展示（使用默认值）。
2. **系统权限**：车机端需授予 `android.car.permission.*` 权限，通常需要系统预装或签名授权。
3. **Launcher 配置**：已声明 `HOME` intent-filter，安装后可在"选择默认桌面"中选定为车机桌面。
4. **屏幕方向**：已锁定横屏 `screenOrientation="landscape"`，适配车机 1280×720 显示屏。

---

## 🎨 配色系统

| 色值 | 用途 |
|------|------|
| `#0D1117` | 主背景 |
| `#1E2530` | 卡片背景 |
| `#00BCD4` | 主色调（青蓝） |
| `#FF9800` | 强调色（橙） |
| `#4CAF50` | 正常状态 |
| `#F44336` | 错误/告警 |

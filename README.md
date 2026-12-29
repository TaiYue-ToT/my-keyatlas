# 钥图 KeyAtlas · 零本地软件云端打包指南

你**不需要**在电脑上安装 Android Studio、JDK 或任何打包软件，直接用 GitHub 云端自动生成 **网页 PWA 版** 和 **安卓 APK 安装包**。

## 目录说明
- `index.html`：应用主界面（从右侧 Canvas 预览下载 `keyatlas-md3.html` 后重命名为 `index.html` 放在此根目录）
- `manifest.webmanifest`、`sw.js`、`icon.svg`：PWA 桌面安装与离线缓存文件
- `android/`：极简原生安卓容器工程（自动把 `index.html` 打包进离线 APK，支持本地存储、文件选择导入导出和返回键）
- `.github/workflows/web.yml`：推送到 `main` 后自动部署网页版到 GitHub Pages
- `.github/workflows/android.yml`：推送到 `main` 后自动在云端编译并生成可安装的 `KeyAtlas.apk`

## 只需要 3 步就能装到安卓手机
1. **放好 `index.html`**：把右侧 Canvas 预览里的 `keyatlas-md3.html` 下载保存到本目录，改名为 `index.html`。
2. **上传到 GitHub**：在 GitHub 新建一个仓库（例如 `my-keyatlas`），把本目录里的**全部文件和隐藏文件夹 `.github`** 推送到 `main` 分支。
3. **下载安装 APK**：
   - 打开你的 GitHub 仓库 → 点顶部 **Actions**。
   - 点开最新完成的 **Build Android APK** 任务，在底部 **Artifacts** 下载 `KeyAtlas-apk` 压缩包，解压得到 `KeyAtlas.apk`。
   - 发到安卓手机上直接安装即可（**完全离线可用**，无需任何签名配置）。

## 可选：开启网页 / PWA 版
在仓库 **Settings → Pages** 里把 Source 选为 **Deploy from a branch → `gh-pages` / `(root)`**，手机浏览器打开生成的网址后点「安装应用 / 添加到主屏幕」即可双端使用。

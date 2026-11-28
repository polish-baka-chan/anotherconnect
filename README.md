# AnotherConnect

Unified Android ↔ Windows integration ecosystem.

## Ready-to-use artifacts
- **Windows**: `releases/windows/win-unpacked/AnotherConnect.exe` — run directly, no installation required.
- **Android**: `releases/AnotherConnect.apk` — install on device (enable "unknown sources").

## Features
Device discovery, pairing, WebSocket communication, file transfer UI, clipboard sync, notifications, Universal Media, camera/mic/audio streaming UI, ADB integration, terminal, system monitoring, GitHub update checking, settings (English/Polish), Material Design 3 (light/dark/AMOLED).

## How to build

### Windows (Electron)
Requirements: Node.js 20+, npm.

```powershell
cd windows
npm install
npm run build:web        # compile TS + Vite UI
npm run build:electron   # compile Electron main process
npx electron-builder --win dir   # build unpacked app (no .7z archives)
```
Output: `releases/windows/win-unpacked/AnotherConnect.exe`

> Use `npx electron-builder --win` instead to also get an installer `.exe` and portable `.exe` (creates intermediate .7z files).

### Android (Kotlin + Compose)
Requirements: JDK 17, Android SDK 34, Gradle 8.9.

```powershell
$env:JAVA_HOME="C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot"
$env:ANDROID_SDK_ROOT="C:\Android\Sdk"
$env:GRADLE_HOME="C:\gradle\gradle-8.9"
$env:PATH="$env:GRADLE_HOME\bin;C:\Android\Sdk\platform-tools;$env:PATH"

cd android
gradle assembleDebug
```
Output: `android/app/build/outputs/apk/debug/app-debug.apk` (copy to `releases/AnotherConnect.apk`).

### Shared protocol
```powershell
cd shared
npm install
npm run build
```

### Environment variables
- `JAVA_HOME` = `C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot`
- `ANDROID_SDK_ROOT` = `C:\Android\Sdk`
- `GRADLE_HOME` = `C:\gradle\gradle-8.9`

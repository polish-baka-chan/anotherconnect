# Build

Windows: Node 20+, npm. cd windows && npm install && npm run build:web && npm run build:electron && npx electron-builder --win dir. Output: releases/windows/win-unpacked/

Android: JDK 17, Android SDK 34, Gradle 8.9. cd android && gradle assembleDebug. Output: app/build/outputs/apk/debug/app-debug.apk

Environment: JAVA_HOME, ANDROID_SDK_ROOT=C:\Android\Sdk, GRADLE_HOME=C:\gradle\gradle-8.9

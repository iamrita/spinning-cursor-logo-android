# Spinning Cursor Logo - Android

An Android application that displays a continuously spinning Cursor logo, built with Jetpack Compose and Material 3.

## Features

- Animated spinning Cursor logo with a 2-second rotation cycle
- Custom vector logo drawn with Compose Canvas
- Material 3 dark theme using Cursor brand colors
- Edge-to-edge display
- Adaptive launcher icon

## Requirements

- **Android Studio** Hedgehog (2023.1.1) or later
- **JDK 17**
- **Android SDK 34** (compileSdk / targetSdk)
- **Minimum SDK**: 24 (Android 7.0)

## Setup

### Android Studio (recommended)

1. Open Android Studio.
2. Select **File > Open** and navigate to the `SpinningCursorLogoAndroid` directory.
3. Android Studio will automatically sync Gradle and download dependencies.
4. If prompted, install the required SDK components.

### Command Line

1. Ensure `ANDROID_HOME` (or `ANDROID_SDK_ROOT`) points to your Android SDK installation:
   ```bash
   export ANDROID_HOME=$HOME/Android/Sdk
   ```

2. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```

3. The APK is generated at:
   ```
   app/build/outputs/apk/debug/app-debug.apk
   ```

## Running the App

### On an Emulator

1. In Android Studio, open **Device Manager** and create an AVD (API 24+).
2. Click **Run** (green play button) or press `Shift+F10`.

### On a Physical Device

1. Enable **Developer Options** and **USB Debugging** on the device.
2. Connect the device via USB.
3. Run from Android Studio or use:
   ```bash
   ./gradlew installDebug
   ```

## Project Structure

```
SpinningCursorLogoAndroid/
├── app/
│   ├── src/main/
│   │   ├── java/com/cursor/spinninglogo/
│   │   │   ├── MainActivity.kt          # Main activity with Compose UI
│   │   │   └── ui/theme/Theme.kt        # Material 3 theme configuration
│   │   ├── res/                          # Android resources
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts                  # App-level build configuration
├── build.gradle.kts                      # Root build configuration
├── settings.gradle.kts                   # Project settings
├── gradle.properties                     # Gradle JVM settings
└── gradle/wrapper/                       # Gradle wrapper
```

## Tech Stack

| Component | Version |
|-----------|---------|
| Kotlin | 1.9.20 |
| Compose BOM | 2023.10.01 |
| Compose Compiler | 1.5.5 |
| Android Gradle Plugin | 8.2.0 |
| Gradle | 8.2 |
| Material 3 | latest via BOM |

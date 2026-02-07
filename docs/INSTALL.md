# Installation Guide – Android Calculator App

Detailed steps to get the project running on your machine.

**Developer:** RSK World · **Website:** https://rskworld.in

---

## 1. Prerequisites

| Requirement        | Details |
|--------------------|--------|
| **Android Studio** | Arctic Fox (2020.3.1) or newer; recommended: latest stable. [Download](https://developer.android.com/studio) |
| **JDK**            | JDK 11 or higher (Android Studio often bundles JDK 17) |
| **Android SDK**    | API level 24 or higher; API 34/36 recommended for compile/target |
| **Device/Emulator**| Physical device with USB debugging, or AVD with API 24+ |

---

## 2. Get the project

- Download or clone the project so the **root folder** is the one that contains:
  - `app/`
  - `build.gradle`
  - `settings.gradle`
  - `gradlew` and `gradlew.bat`
- Open this root folder in Android Studio (do not open a subfolder).

---

## 3. Open in Android Studio

1. Launch **Android Studio**.
2. **File → Open** (or “Open an existing project”).
3. Select the **project root** folder → **OK**.
4. Wait for **Gradle Sync** to finish (first run may download dependencies and SDK components).
5. If prompted, accept the suggested **Gradle JDK** (e.g. JDK 17).
6. If sync fails, ensure **Android SDK** is installed (see Section 4).

---

## 4. SDK Manager (if needed)

1. **File → Settings** (Windows/Linux) or **Android Studio → Preferences** (macOS).
2. **Languages & Frameworks → Android SDK**.
3. **SDK Platforms:** Install at least one platform with **API 24+** (e.g. Android 14.0 (API 34)).
4. **SDK Tools:** Ensure these are installed:
   - Android SDK Build-Tools  
   - Android SDK Platform-Tools  
   - Android Emulator  
5. **Apply** / **OK** and wait for installation to finish.

---

## 5. Run on device or emulator

### Physical device

1. On the phone: **Settings → Developer options → USB debugging** (enable).
2. Connect the device via USB.
3. Allow USB debugging when prompted.
4. In Android Studio, select the device from the dropdown and click **Run** (green play button).

### Emulator

1. **Tools → Device Manager → Create Device**.
2. Pick a phone (e.g. Pixel 6) → **Next**.
3. Select a system image with **API 24+** (download if needed) → **Next** → **Finish**.
4. Start the AVD, then in Android Studio select it and click **Run**.

---

## 6. Build from command line

From the **project root** (where `gradlew` or `gradlew.bat` is):

```bash
# Build debug APK (output: app/build/outputs/apk/debug/app-debug.apk)
./gradlew assembleDebug          # macOS / Linux
gradlew.bat assembleDebug        # Windows

# Install debug on connected device/emulator
./gradlew installDebug
gradlew.bat installDebug

# Clean and build
./gradlew clean assembleDebug
gradlew.bat clean assembleDebug

# Release build (unsigned unless signing is configured)
./gradlew assembleRelease
gradlew.bat assembleRelease
```

---

## 7. Troubleshooting

| Issue | What to try |
|-------|-------------|
| Gradle sync failed | Check internet; use JDK 11+; set correct Android SDK path in SDK Manager. |
| SDK not found | In SDK Manager, install “Android SDK Platform” for API 24+ and “Android SDK Build-Tools”. |
| Device not listed | Install USB drivers (Windows); confirm USB debugging is on; try another cable/port; for emulator, start the AVD. |
| App crashes on launch | Check **Logcat** for stack trace; ensure device/emulator API is **minSdk 24** or higher. |
| Unity Ads “no fill” | Normal if the app is not published in Unity Ads dashboard. For testing, set `TEST_MODE = true` in `CalculatorApp.java`. |

---

## 8. Next steps

- See [FEATURES.md](FEATURES.md) for a list of app features.
- See [README.md](../README.md) for project overview and usage.
- See [CHANGELOG.md](../CHANGELOG.md) for version history.

---

**RSK World** – https://rskworld.in · info@rskworld.com

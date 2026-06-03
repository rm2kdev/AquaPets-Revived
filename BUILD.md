# Building Aqua Pets Revived

This guide explains how to clone the repository and produce a playable debug APK on your machine. All game assets required to build are included in git; you do not need the original APK to compile.

## Prerequisites

| Requirement | Notes |
|-------------|-------|
| **JDK 8+** | Gradle uses Java 8 source/target compatibility. JDK 17 is recommended for modern Android Gradle Plugin. |
| **Android SDK** | API **34** (`compileSdk 34`). Install via [Android Studio](https://developer.android.com/studio) or the [command-line tools](https://developer.android.com/studio#command-tools). |
| **Android SDK Platform-Tools** | Needed to install the APK on a device or emulator. |

Optional: **Python 3** if you need to re-extract assets from a local copy of the original APK (see [Asset provenance](#asset-provenance)).

## Quick start

```bat
git clone https://github.com/Dartagnanu/AquaPets-Revived.git
cd AquaPets-Revived
```

Create `local.properties` in the project root (Android Studio creates this automatically when you open the project):

```properties
sdk.dir=C\:\\Users\\YourName\\AppData\\Local\\Android\\Sdk
```

Use your actual SDK path. On macOS/Linux, escape colons in the path the same way Gradle expects (e.g. `/Users/you/Library/Android/sdk`).

Build a debug APK:

```bat
.\gradlew.bat assembleDebug
```

On macOS/Linux:

```bash
./gradlew assembleDebug
```

The APK is written to:

```
app/build/outputs/apk/debug/app-debug.apk
```

Install on a connected device or running emulator:

```bat
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

## Opening in Android Studio

1. **File → Open** and select the repository root (the folder containing `settings.gradle`).
2. Let Gradle sync. If prompted, accept the Android SDK 34 platform and build tools.
3. **Run** (green triangle) or **Build → Make Project**.

The app id is `com.bionicpanda.aquapets` (version **1.3.22**).

### Android 15+ install compatibility

The debug/release build targets **API 34** (`targetSdkVersion 34`, matching `compileSdk 34`). Older manifests used `targetSdkVersion 13`, which Android 15 blocks for sideload/install (`targetSdk` must be at least 24). The manifest no longer declares `<compatible-screens>` (xhdpi-only), so foldables and high-density phones are not filtered out at install time.

`minSdkVersion` remains **7** for broad device support; runtime behavior on Android 10+ follows modern permission rules (e.g. `READ_PHONE_STATE` is optional—device id falls back to a local placeholder if denied).

## What is in the repository

A clone contains everything needed to compile and run offline:

| Path | Purpose | Tracked count (approx.) |
|------|---------|-------------------------|
| `app/src/main/java/` | Deobfuscated Java sources, AndEngine, minimal social SDK stubs | — |
| `app/src/main/assets/` | AndEngine textures, XML game data, fonts | ~637 files (~16 MB) |
| `app/src/main/assets/gfx/` | In-game sprite atlases and HUD art | ~636 PNGs |
| `app/src/main/res/drawable-*-v4/` | Density-qualified UI PNGs | ~1000+ PNGs |
| `app/src/main/res/raw/` | Sound effects and music | ~32 files |
| `app/src/main/res/values/` | Strings, themes, dimensions | XML |
| `tools/` | Python maintenance scripts (deobfuscation, optional APK extract) | ~61 scripts |

Gradle wrapper, `settings.gradle`, and dependencies are configured for **AGP 8.8.1** and **compileSdk 34**.

## Asset provenance

Game art and audio were extracted from the original retail APK (`aqua-pets1-3-22.apk`, version 1.3.22) and committed to this repository. Cloning is sufficient for a full build.

If you have a local copy of that APK and need to refresh assets (for example after a bad merge), use the bundled script:

```bat
python tools/chunk17_extract_assets.py
```

By default the script reads `aqua-pets1-3-22.apk` from the repo root. Override with `--apk path\to\file.apk`. Use `--dry-run` to preview counts without writing files.

The APK itself is **gitignored** and is not redistributed. Obtain it from your own backup or purchase history if you need to re-run extraction.

## Known limitations (offline revived build)

This project intentionally runs **without live backend or social services**:

- **Cloud save / Heroku API** — Disabled (`SocialUnavailableHelper.CLOUD_API_ENABLED = false`). `ApiRequestTask` short-circuits network calls; progress is stored locally in `PlayerData`.
- **Facebook, Twitter, Tapjoy, Tinidream, Flurry** — Replaced with minimal compile stubs. UI entry points remain but show a “unavailable” toast instead of connecting.
- **Amazon IAP / Google Play billing** — Stubbed; in-app purchase flows may not complete real transactions.
- **AndEngine (`org.anddev.andengine.*`)** — Still largely obfuscated; only `com.bionicpanda.aquapets.*` was deobfuscated.

Local gameplay (tank, feeding, fishing minigame, shops with local currency, fishopedia) is the focus of this revival.

## Troubleshooting

| Problem | What to try |
|---------|-------------|
| `SDK location not found` | Create `local.properties` with `sdk.dir=...` (see above). |
| Gradle / JDK errors | Use JDK 17; ensure `JAVA_HOME` points to it. |
| Missing drawables at runtime | Confirm `app/src/main/res/drawable-*-v4/` and `app/src/main/assets/gfx/` exist after clone (`git ls-files app/src/main/assets \| find /c /v ""` on Windows). |
| `assembleDebug` succeeds but app crashes on launch | Install a fresh debug APK; clear app data. Check logcat for missing asset paths. |
| Release build | `minifyEnabled` is `false`; `app/proguard-rules.pro` is a stub for future use. |

## Verification

After clone, confirm assets are present:

```bat
git ls-files app/src/main/assets
git ls-files app/src/main/res/raw
```

Both commands should list hundreds of files. Then run `.\gradlew.bat assembleDebug` and confirm **BUILD SUCCESSFUL**.

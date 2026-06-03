# Aqua Pets Revived

An open-source effort to revive **Aqua Pets**, a beloved childhood virtual-pet fishing game for Android. This repository contains deobfuscated game logic, bundled assets, and a Gradle build that produces a playable offline APK.

## Status

- **Build:** `assembleDebug` succeeds with Android SDK 34.
- **Playable offline:** Tank, fishing, shops, and local save data work without a server.
- **Not restored:** Live cloud save, Facebook/Twitter login, analytics, and original in-app purchase backends (see [BUILD.md](BUILD.md#known-limitations-offline-revived-build)).

## Quick build

```bat
git clone https://github.com/Dartagnanu/AquaPets-Revived.git
cd AquaPets-Revived
```

Set `sdk.dir` in `local.properties`, then:

```bat
.\gradlew.bat assembleDebug
```

Full prerequisites, asset layout, troubleshooting, and limitation details are in **[BUILD.md](BUILD.md)**.

## Download

Pre-built debug APK (version **1.3.22**, offline revival build): **[Latest release](https://github.com/Dartagnanu/AquaPets-Revived/releases/latest)** — download `AquaPets-Revived-1.3.22-debug.apk`, enable **Install from unknown sources** on your device, then sideload the APK. To build from source instead, see [BUILD.md](BUILD.md).

## Project layout

| Directory | Contents |
|-----------|----------|
| `app/src/main/java/com/bionicpanda/aquapets/` | Game code (activities, tank/fishing, catalogs, widgets) |
| `app/src/main/assets/` | AndEngine graphics and XML data |
| `app/src/main/res/` | Android resources (drawables, layouts, audio) |
| `tools/` | Python scripts used during deobfuscation and optional APK asset extraction |
| `AGENTS.md` | Contributor/agent notes on deobfuscation batches |

## License and assets

Source code in this repository is maintained for preservation and education. Game art, audio, and trademarks belong to the original rights holders. Do not use extracted assets outside personal/local builds without appropriate permission.

## Contributing

Deobfuscation work follows the conventions in `AGENTS.md` and `.cursor/rules/deobfuscation.mdc`. Run `.\gradlew.bat assembleDebug` before submitting changes.

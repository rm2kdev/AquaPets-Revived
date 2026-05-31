# Aqua Pets Revived — agent onboarding

Decompiled Android game being deobfuscated on branch **`deobfuscation`**.

## Project

- **Repo:** AquaPets-Revived (Gradle Android app)
- **Package focus:** `com.bionicpanda.aquapets.game`
- **Build:** Open in Android Studio and sync Gradle, or add `gradlew` wrapper then run `.\gradlew.bat assembleDebug` (requires Android SDK). This repo currently has no Gradle wrapper checked in.

## Key classes (obfuscated → target names)

| Was | Target | Role |
|-----|--------|------|
| `game.l` | `TankSceneController` | Tank scene, engine setup, touch/feed/HUD |
| `game.q` | `FishSprite` | Swimming fish entity |
| `game.v` | `FishDefinition` | Fish species record (fishopedia XML) |
| `game.ax` | `FishFoodSprite` | Food pellet sprite |
| `BaseGameCanvas.h` | `tankSceneController` | Field holding tank controller instance |

## Entry points

- Launcher: `activity.BPLauncher`
- Fishing UI: `activity.GameMainMenuActivity`
- Tank (AndEngine): `activity.GameCanvasActivity` → `game.BaseGameCanvas`

## Rules

Read `.cursor/rules/deobfuscation.mdc` before any rename batch.

## Cursor agent setup (Part 0)

### Permissions (configure once in Cursor Settings → Agent)

| Setting | Recommended |
|---------|-------------|
| Auto-run mode | Start with **Ask before running**; move to **Run in sandbox** after a few good batches |
| Terminal allowlist | `git status`, `git diff`, `git log`, `rg`, `grep` (not `git push` / `git reset --hard`) |
| Java: Import Gradle | Enabled (Extension Pack for Java) |

Approve **network** / **all** when Gradle or SDK paths are blocked in sandbox.

### Bootstrap verification (completed)

- Branch: `deobfuscation`
- No remaining `com.bionicpanda.aquapets.game.v|ax|q|l` type references in aquapets code
- Core classes renamed: `FishDefinition`, `FishFoodSprite`, `FishSprite`, `TankSceneController`

### Workflow (L2 supervised)

1. Agent executes one batch (class + fields + references + grep).
2. You review diff in Source Control.
3. Say **commit** when satisfied (agent does not commit unless asked).

Suggested commit messages (one batch per commit):

- `deobfuscate: rename game.v to FishDefinition`
- `deobfuscate: rename game.ax to FishFoodSprite`
- `deobfuscate: rename game.q to FishSprite`
- `deobfuscate: rename game.l to TankSceneController`
- `deobfuscate: wire BaseGameCanvas tankSceneController field`

## Batch status

### Batch 1 — FishDefinition (`game.v`) — **complete**

Fields: `f326a`→`id`, `b`→`name`, `c`→`category`, `d`→`graphicPath`, `e`→`iconName`, `f`→`maxSpeed`, `g`→`acceleration`, `h`→`parallaxLayer`, `i`→`isStationary`, `j`→`tankZonePreferred`, `k`→`prefersUpperZone`, `l`→`tankZoneElasticity`, `m`→`description`, `n`→`isNew`, `o`→`flockSize`, `p`→`avoidFishId`, `q`→`harassFishId`, `r`→`rarity`, `s`→`displaySize`, `t`→`acceptedFoodIds`, `u`→`schoolMateIds`. Method: `a()` → `getRarityBaseValue()`.

### Batch 2 — FishFoodSprite (`game.ax`) — **complete**

Class `ax` → `FishFoodSprite`. Fields: `f279a`→`pulsePhase`, `b`→`floatDistance`, `c`→`onFloatDownFinished`, `d`→`onFloatUpFinished`. Methods: `a()`→`startBobbingCycle`, private `b()`→`animateFloatUp`, private `c()`→`animateFloatDown`. Skip: `a(float f)` AndEngine override.

### Batch 3 — FishSprite (`game.q`) — **complete**

Class `q` → `FishSprite`. Key fields: `f312a`→`targetX`, `b`→`targetY`, `e`→`swimSpeed`, `s`→`isBusy`, `u`→`fishId`, `v`→`acceptedFoodIds`, etc. Key methods: `b()`→`wanderToRandomPoint`, `a(f,f,f)`→`reactToNearbyTap`, `a(f,f,f,f,String)`→`swimToFoodPellet`, `f()`→`isGlowing()`. Skip AndEngine overrides.

### Batch 4 — TankSceneController (`game.l`) — **complete (first pass)**

Class `l` → `TankSceneController`. High-confidence fields: `f291a`→`camera`, `h`→`fishSprites`, `aX`→`fishFoodSprite`, `aG`→`fishCatalog`, `G`/`H`→`touchScaleX`/`touchScaleY`, etc. Public API: `createEngine`, `loadFishIntoTank`, `onTouchFeedFish`, `onAccelerometerShake`, etc. Second pass (~80 remaining single-letter fields) deferred.

### Batch 5 — BaseGameCanvas wiring — **complete**

Field `h` → `tankSceneController` (type `TankSceneController`). Updated `GameCanvasActivity`, `FriendTankActivity`, `LiveWallpaperActivity` call sites.

## Baseline build

No `gradlew` in repo. Run **Android Studio → Sync Project with Gradle Files → Build → Make Project** to verify compile. Record any pre-existing decompilation stub errors separately from rename regressions.

## Do not touch (yet)

- `org.anddev.andengine.*`
- Decompilation stub method bodies (`UnsupportedOperationException`)
- Static `BaseGameCanvas.f255a` → `musicPlayer` (later phase)

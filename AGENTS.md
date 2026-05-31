# Aqua Pets Revived — agent onboarding

Decompiled Android game being deobfuscated on branch **`deobfuscation`**.

## Project

- **Repo:** AquaPets-Revived (Gradle Android app)
- **Package focus:** `com.bionicpanda.aquapets.game`
- **Build:** `.\gradlew.bat assembleDebug` (requires Android SDK). Gradle 8.9 wrapper in repo.

## Key classes (obfuscated → target names)

| Was | Now | Role |
|-----|-----|------|
| `game.l` | `TankSceneController` | Tank scene, engine setup, touch/feed/HUD |
| `game.q` | `FishSprite` | Swimming fish entity |
| `game.v` | `FishDefinition` | Fish species record (fishopedia XML) |
| `game.ax` | `FishFoodSprite` | Food pellet sprite |
| `game.am` | `TiledAnimatedSprite` | Tiled animation base |
| `game.m` | `TankFishSlot` | Fish slot in tank load queue |
| `game.x` | `FoodPelletProjectile` | Dropped food pellet |
| `game.w` | `FishCatalog` | Fishopedia loader |
| `game.ab` | `FishFoodItem` | Food shop item |
| `game.ac` | `FishFoodCatalog` | Food XML loader |
| `game.k` | `BaitCatalog` | Bait shop loader |
| `game.aq` | `RodCatalog` | Rod shop loader |
| `game.ar` / `as` | `TankBackgroundDefinition` / `TankBackgroundCatalog` | Tank store items |
| `game.ad` / `ae` | `FriendProfile` / `FriendList` | Social friends |
| `game.a` / `b` / `s` / `t` / `u` | `PlayerAchievementDefinition` / `PlayerAchievementCatalog` / `CategoryAchievementDefinition` / `CategoryAchievementCatalog` / `CategoryFishRequirement` | Achievements |
| `game.ay` / `aw` / `av` / `aj` | `TutorialTipState` / `DailyTipCatalog` / `DailyTipDefinition` / `RodLootTableRegistry` | Tutorial tips + rod loot tables |
| `game.h` / `i` / `g` | `GlScreenshotCapture` / `ScreenshotCaptureCallback` / `RenderHelper` | Tank screenshot capture |
| `game.o` / `p` / `n` / `az` | `InviteContact` / `InviteContactDirectory` / `TankWallComment` / `TankWallCommentStore` | Invites + tank wall |
| `BaseGameCanvas.h` | `tankSceneController` | Tank controller instance |

## Entry points

- Launcher: `activity.BPLauncher`
- Fishing UI: `activity.GameMainMenuActivity`
- Tank (AndEngine): `activity.GameCanvasActivity` → `game.BaseGameCanvas`

## Rules

Read `.cursor/rules/deobfuscation.mdc` before any rename batch.

## Batch status (Full Program Roadmap)

### Section 0 — Core anchors — **complete**

`FishDefinition`, `FishFoodSprite`, `FishSprite`, `TankSceneController` (first pass), `BaseGameCanvas.tankSceneController`.

### Section 1 — Sprite support — **complete**

`TiledAnimatedSprite`, `AnimationFinishedListener`, `TankFishSlot`, `FoodPelletProjectile`; inherited fields `parallaxDepth`, `parallaxOffsetX`, `mirrorHorizontally`.

### Section 2 — Catalogs — **complete**

`FishCatalog`, `FishFoodItem`, `FishFoodCatalog`, `BaitDefinition`, `BaitCatalog`, `RodDefinition`, `RodLootEntry`, `RodCatalog`, `TankBackgroundDefinition`, `TankBackgroundCatalog`, `FriendProfile`, `FriendList`. BPApplication getters: `getFishCatalog()`, `getFoodCatalog()`, `getBaitCatalog()`, `getRodCatalog()`, `getTankBackgroundCatalog()`, etc.

### Section 3 — TankSceneController deep pass — **complete (high-confidence)**

Touch/pellet: `lastTouchX/Y`, `lastTapTime`, `pelletFishIndex`…`pelletDuration`. Layers: `fishEntityLayer`, `renderHelper`, `hudSceneLayer`, `pelletEntityLayer`. `BaseGameCanvas`: `musicPlayer`, `salesTracker`, `application`, `wasPaused`.

### Section 4 — Scene helpers — **complete**

`ParallaxScroller`, `ParallaxLayer`, `EntityLayer`, `TextureLoader`, `TextureAtlas`, `ScreenshotHelper`, `RenderHelper`.

### Section 5 — Fishing minigame — **complete (class/symbol pass)**

`FishingMinigame`, `FishingCatchState`, `FishingRodState`, `FishingIconResolver`, comparators `FishRarityComparator`, `FishNameComparator`, `FishIdComparator`, `FishCategoryComparator`. Bodies with decompilation stubs unchanged.

### Section 6 — Named activities — **partial**

High-confidence UI fields renamed in `GameMainMenuActivity`, `ManageTankActivity`, `TankShopActivity`, `SocialActivity`. Many fields/methods remain obfuscated.

### Section 7 — Activity helpers — **partial**

Renamed: `BPLauncherInitTask`, `SalesDataLoadTask`, `AmazonPurchaseTask`, `FishAchievementFishAdapter`, `AchievementGiftAdapter`. ~20+ obfuscated `activity/*.java` helpers remain.

### Section 8 — Widgets — **complete**

16 widget classes → `FishopediaRowWidget`, `AquaPetsDialog`, `FishFoodShopRowWidget`, etc.

### Section 9 — Utilities — **partial**

Callback interfaces: `FinishListener`, `TankEventListener`, `CoinListener`, `GameCanvasListener`, `OwnTankSceneListener`, etc. Batch a–e: `FlurryAnalytics`, `LogUtil`, `FacebookLoginHelper`, … Many utility letter classes remain.

### Section 10 — Server communication — **complete**

`ApiClient`, `SessionState`, `ServerEvent`, `ApiRequestTask`, `HttpMethod`, event model classes, etc.

### Section 11 — Decompilation repair — **deferred**

~20 methods still throw `UnsupportedOperationException("Method not decompiled…")` (e.g. `FishingMinigame`, `GameCanvasActivity.onResume`, `GameMainMenuActivity`). Requires JADX/smali re-decompile; separate commits per method.

### Section 12 — AndEngine — **skipped (optional)**

`org.anddev.andengine.*` left obfuscated per roadmap scope.

## Ongoing chunk deobfuscation (uncommitted)

### Chunk 1 — Achievements — **complete**

Renamed `a/b/s/t/u` achievement types; `BPApplication.getAchievementCatalog()`, `getCategoryCatalog()`, `pendingPlayerAchievement`, `pendingCategoryAchievement`. Scripts: `tools/chunk1_achievements.py`, `tools/fix_achievement_calls.py`. Use boundary-safe FQN replace (`game.a(?![a-z])`) to avoid corrupting `aq`, `ad`, etc.

### Chunk 2 — Tips + rod loot — **complete**

Renamed `ay/aw/av/aj`; `BPApplication.getDailyTipCatalog()`, `getRodLootTableRegistry()`. Script: `tools/chunk2_tips_loot.py`. Do **not** blindly replace `.r()` — it corrupts `game.r` comparator references.

### Chunk 3 — Screenshot capture — **complete**

Renamed `h`→`GlScreenshotCapture`, `i`→`ScreenshotCaptureCallback`; fixed `RenderHelper` callback wiring (`utilities.g`). Script: `tools/chunk3_screenshot.py`.

### Chunk 4 — Social + tank wall — **complete**

Renamed `o/p/n/az`→`InviteContact`, `InviteContactDirectory`, `TankWallComment`, `TankWallCommentStore`. Script: `tools/chunk4_social_wall.py`.

### Chunk 5+ — **pending**

Activity helpers (~21 obfuscated `activity/*.java` files).

## Verification

1. Grep for stale short class names under `com.bionicpanda.aquapets.*`
2. `.\gradlew.bat assembleDebug` or Android Studio Make Project
3. Do **not** commit unless user says **commit**

## Helper scripts (`tools/`)

- `deobfuscate_roadmap.py` — Sections 2, 4, 5 class renames
- `deobfuscate_sections_8_10.py` — Widgets, utilities, server
- `cleanup_deobfuscation.py` — Remove duplicate obfuscated files
- `fix_stale_refs.py` — TankSceneController / BaseGameCanvas reference repair
- `chunk1_achievements.py` / `fix_achievement_calls.py` — Achievement batch
- `chunk2_tips_loot.py` — Tutorial tips + rod loot batch
- `chunk3_screenshot.py` — GL screenshot capture batch
- `chunk4_social_wall.py` — Invite + tank wall batch

# Aqua Pets Revived — agent onboarding

Decompiled Android game being deobfuscated on branch **`deobfuscation`**.

## Project

- **Repo:** AquaPets-Revived (Gradle Android app)
- **Package focus:** `com.bionicpanda.aquapets.game`
- **Build:** `.\gradlew.bat assembleDebug` (requires Android SDK). Gradle 8.9 + AGP 8.7.2.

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

### Section 6 — Named activities — **partial (fields/methods)**

Class-level wiring is done. High-confidence UI fields renamed in `GameMainMenuActivity`, `ManageTankActivity`, `TankShopActivity`, `SocialActivity`; `TankSceneController` / `BaseGameCanvas` fields patched via `fix_stale_refs.py`. Many activity **field and method names** (e.g. `GameMainMenuActivity` single-letter locals) remain obfuscated — cosmetic, not blocking compilation once stubs are fixed.

### Section 7 — Activity helpers — **complete**

All letter-class helpers renamed (chunks 5–6). See chunk scripts.

### Section 8 — Widgets — **complete**

16 widget classes → `FishopediaRowWidget`, `AquaPetsDialog`, `FishFoodShopRowWidget`, etc.

### Section 9 — Utilities — **complete**

All letter-class utilities renamed (chunks 7 + earlier section 9 batch). Use boundary-safe FQN replace; do not word-boundary-replace multi-char symbols across all of `utilities/` (collides with `BPActivity` field names `al`/`an`/etc.).

### Section 10 — Server communication — **complete**

`ApiClient`, `SessionState`, `ServerEvent`, `ApiRequestTask`, `HttpMethod`, event model classes, etc.

### Section 11 — Decompilation repair — **deferred**

~3 methods still throw `UnsupportedOperationException("Method not decompiled…")` in `GameMainMenuActivity` (`onCreateDialog`, `onPrepareDialog`). Chunk 13 restored referrer handling, fishing texture upload, GL wallpaper thread, and main-menu Twitter OAuth verify.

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

### Chunk 5 — Activity helpers (social/gifting/wall) — **complete**

Renamed `q/r/k/ab/ac/ae/aa/s/t` activity adapters and async tasks. Script: `tools/chunk5_activity_helpers.py`.

### Chunk 6 — Activity helpers (Amazon, Facebook, main menu, wallpaper) — **complete**

Renamed `ad/c/d/e/g/i/l/m/n/o/p/u/v/w/x/y/z` → `TankShareFacebookCallback`, `AmazonPurchasingObserver`, `AmazonGetUserIdTask`, `AmazonItemDataTask`, `AmazonPurchaseUpdatesTask`, `FishopediaFishListAdapter`, `BragAlbumFacebookCallback`, `GameMainMenuMessengerHandler`, `GameMainMenuAnimationSetupTask`, `BragPostFacebookCallback`, `GameMainMenuServerEventsLoadTask`, `LiveWallpaperEngine`, `LiveWallpaperGlEngine`, `ManageTankFishAdapter`, `TwitterOAuthVerifierTask`, `SettingsMessengerHandler`, `SocialRefreshTask`. Script: `tools/chunk6_activity_helpers.py`. Verified `game.ad`, `servercommunication.n`, and `utilities.x` untouched.

### Chunk 7 — Utilities letter classes — **complete**

Renamed 35 utilities classes: IAB stack (`IabHelper`, `IabResult`, `IabPurchaseInfo`, …), EGL/GL (`EglConfigChooserBase`, `GlRenderThread`, `GlRenderThreadGuard`, …), Facebook helpers (`GameMainMenuFacebookHelper`, `GiftingFacebookHelper`, …), plus `ApiResponseCallback`, `ScreenshotCaptureCallback`, `Base64Util`, `StringUtil`, `Sha1HashUtil`, `SoundEffectPlayer`, `PlayerDataSaveHelper`, `NotificationApiCallback`, etc. Script: `tools/chunk7_utilities.py`. Do **not** word-boundary-replace multi-char symbols across all of `utilities/` — field names like `al`/`an` in `BPActivity` collide with class renames.

### Chunk 8 — Final class sweep — **complete** (P0 body repair **partial**)

Stale `game.*` FQN references updated project-wide; renamed `game/al`→`TwitterOAuthRequestTask`, `game/ao`→`PlayerDataXmlHandler`, `servercommunication/n`→`VersionUpdateEvent`, `a/a`→`LoopingAnimationDrawable`, `a/b`→`PausableRotateAnimation`; fixed enum `FishingRodState`, `FishSprite extends TiledAnimatedSprite`, catalog return types, duplicate stub cleanup. Scripts: `tools/chunk8_complete.py`, `tools/chunk8_fix_short_types.py`, `tools/fix_stale_refs.py`, `tools/cleanup_deobfuscation.py`.

**P0 repair (2026-05):** `tools/fix_chunk8_p0_corruption.py` — restored `FishSprite` float param `f` (not `ScreenshotHelper`), `TankSceneController` field decls (`aa`–`ar`, `finishListenerRef`, `lastShakeTimeMs`), `showFloatingRewardText` / `createSceneWithParams`, `BaseGameCanvas` touch types; FQN `game.ad`/`ae`/`j` → `FriendProfile`/`FriendList`/`BaitDefinition` in GMM + BaitShop.

### Chunk 15 — Gradle + chunk-8 expression fallout — **partial (2026-05-31)**

- **Gradle:** AGP 4.2.2 → 8.7.2 (settings pluginManagement), `compileSdk 34`, `namespace`, `gradle.properties`. Fixes `IncrementalTaskInputs` / Gradle 8.9 mismatch.
- **ScreenshotCaptureCallback loop-index corruption:** per-file repair via `tools/fix_chunk8_screenshot_corruption.py` (~20 files: `PlayerData`, widgets, activities, `FishingCatchState`, `TutorialTipState`, etc.). Legitimate interface usages in `RenderHelper` / `GlScreenshotCapture` / `GameCanvasActivity` untouched.
- **Constructor-name corruption:** `tools/fix_constructor_names.py` + manual fixes (`BragAlbumFacebookCallback`, EGL choosers, social adapters, `FishNameComparator` class decl, …).
- **TankSceneController second pass:** parallax local vars in `setupParallaxLayers()`, `this.au` pearl-fish list (was `ParallaxLayer`), renamed `l/m/n` → `initializeSceneRuntime` / `setupParallaxLayers` / `spawnFishFromSlots`.
- **Structural:** `GameCanvasActivity`, `LiveWallpaperActivity`, `GiftingActivity` extra braces; `AquaPetsDialogBuilder` assignment corruption.
- **Build result:** `com.bionicpanda.aquapets.*` compiles cleanly; **45 errors remain** in bundled SDK sources (`com.facebook.*`, `com.flurry.*`, Jackson) — `??` JADX artifacts, pre-existing.
- **Still blocked:** third-party `??` decompilation repair (OAuth, Amazon, Jackson, Flurry).

### Chunk 16 — GMM dialogs from APK — **partial (2026-05-31)**

Original APK `aqua-pets1-3-22.apk` (repo root, gitignored). JADX restructure decompiles GMM `onCreateDialog` / `onPrepareDialog` where default mode stubs them:

```bat
tools\jadx\bin\jadx.bat --single-class com.bionicpanda.aquapets.activity.GameMainMenuActivity -m restructure --show-bad-code -d tools\jadx_gmm_restructure aqua-pets1-3-22.apk
```

Script: `tools/chunk16_gmm_dialogs_from_apk.py` — merges dialog methods, maps widgets/server/game types, `playSoundEffect()` (GMM `Handler ar` shadows BPActivity sound player; script maps `ak.a(` / `ar.a(` → `playSoundEffect(`), `BPApplication.pendingPlayerAchievement` / `pendingCategoryAchievement`, `ApiClient` / `FriendRequestEvent` / `MessageEvent` / `SessionState`, `TutorialTipState` static tip methods, `FishingRodState` enum refs, `DailyTipDefinition` + `getDailyTipCatalog().getRandomTip()`. **Pitfall:** apply `f338a.b`→`name` before `f338a.n`→`isNew` or `name` becomes `isNewame`. **Also:** `BPApplication.v()` returns `FishingIconResolver` (`game.ah`), not IAB. Manual follow-up in GMM: removed dead `al = BPApplication.b()` in `onPrepareDialog`, `giftCatalog.a()` for gift case 29.

**Status:** GMM dialog stubs gone; stale obfuscated refs in dialog blocks fixed. `com.bionicpanda.aquapets.*` reaches 0 errors in compile output (build still fails on third-party SDK 100-error cap).

### Chunk 17 — asset extraction + compile-unblock — **partial (2026-06-01)**

- **Branch:** `chunk17-assets-compile`
- **Commits:** `3b5c6be` (assets/deps), `8051cc9` (stale refs/prune/AndEngine), batch 3–5 (compile blockers, support-v4, GMM/catalog/Facebook stubs).
- **Asset extraction:** `tools/chunk17_extract_assets.py` — unzips `aqua-pets1-3-22.apk` (repo root, gitignored) via Python `zipfile`; copies drawables into existing `drawable-*-v4` folders and `assets/**` → `app/src/main/assets/`. Idempotent re-run safe.
- **Compile blockers cleared (prior pass):** `CurrencyShopActivity` Amazon grant + AnonymousClass6 static; `PlayerData` JADX artifacts; `android.support.v4` bundled-source corruption (`chunk17_fix_support_v4_corruption.py` — Fragment/FragmentActivity/ViewPager/q.java); Amazon `PurchasingManager` observer capture; `IabHelper` billing symbols; OAuth `URISyntaxException`.
- **Batch 4–5 (2026-06-01):** GMM ServerEvent/Gift dialog/`maxLevelText`/catalog getters; `FishCatalog.getFish()`; Facebook SDK static inner classes (`FileLruCache`, `GraphObject.Factory`, `RequestAsyncTask` static init, `FacebookRequestError.Range`); `FishAchievementActivity` adapter type restore; `FishFoodCatalog`, `BPLauncher`, `BragAlbumFacebookCallback` access fixes.
- **Third-party strategy:** **hybrid Option B + stubs** — bundled `android.support.v4` kept (Facebook imports obfuscated `android.support.v4.a.*`; Maven jar resolves to AndroidX). Prune Flurry/Jackson/`com/google/ads`; stub OAuth/Amazon/IAB as needed.
- **AndEngine:** MUST compile — `_` subpackage clash fix + ongoing JADX corruption in `BaseGameActivity`, `g/k.java`, `c/a_/a.java` (float/boolean dereference).
- **Gradle:** AGP 8.7.2, HttpClient deps, `packaging { excludes META-INF/DEPENDENCIES }`.
- **assembleDebug (2026-06-01 batch 6–7):** **resource merge passes** (nine-patch demotion + duplicate PNG dedupe); javac cap **100 errors** (~83 bionicpanda, ~16 AndEngine, 0 Facebook in cap). Fixed: TSC `R` field shadow, HUD labels, touch-feed food fields, `GameCanvasActivity`/`GiftingActivity` `R`/`d` shadows, sprite `cVar`/`PlayerAchievementCatalog`, `ParallaxScroller`/`FloatMath`, Facebook `FeedDialogBuilder` static + `WebDialog.setTheme` cast, OAuth `IOException` stub.
- **Batch 8 (2026-06-01):** **TankSceneController + AndEngine compile clean** (0 errors each in javac output). GiftingActivity `afVar`/`at`/R-shadow repair; `FishSprite`/`FishFoodItem` legacy aliases; OAuth HttpRequest/Response adapters; rbgrn GL wallpaper engines merged as inner classes (`GLWallpaperService.i`, `BaseLiveWallpaperService.a`, `LiveWallpaperActivity.LiveWallpaperGlEngine`); ManageTankActivity achievement/sell-price; SocialActivity R→`shopBadgeIcon`, package-visible fields; `-Xmaxerrs 500` in `app/build.gradle`.
- **Batch 9 (2026-06-01):** **Gson bundled → Maven** (`com.google.code.gson:gson:2.2.4`, exclude `com/google/b/**`); `AquaPetsDialog` package-visible fields; `ApiClient`/`ApiRequestTask` SessionState/HttpMethod/`StringUtil`/`Sha1HashUtil` FQN repair (use `(?<![a-zA-Z])g\.` regex — naive `g.` replace corrupts `org.`); `FriendList` `adVar` fix; Facebook `ImageRequest.Builder`/`LoginButtonProperties` static; `TwitterAPIMonitor` compile stub; TankShop achievement-if + food catalog getters. **assembleDebug javac: ~190 errors** (bionicpanda **27**, Facebook 38, AndEngine 36, tinidream 37, twitter4j ~38).
- **Scripts added:** `chunk17_fix_ninepatch.py`, `chunk17_fix_compile_batch6.py`, `batch6b.py`, `batch7.py`, `batch8.py`–`batch8e.py`, `batch9.py`, `batch9f.py` (plus prior batch2–5).

### Chunk 18 — social/analytics stub layer — **complete (2026-06-01)**

- **Branch:** `chunk17-assets-compile`
- **Goal:** Offline revived build — no dead Facebook/Twitter/Tinidream/Tapjoy/Flurry network calls; UI shells remain with user-facing unavailable messaging.
- **Prune:** `tools/chunk18_social_stubs.py` deletes ~292 bundled SDK sources (`com/facebook/**` except minimal stubs, `com/tapjoy/**` except `TapjoyConstants` + stub `TapjoyConnect`, `com/tinidream/**` except `nGage`/`nGageListener` stubs, `twitter4j/**` → in-tree stubs, `com/b/a/a/**` Flurry analytics impl).
- **Stubs:** Minimal compile-only types in original packages (`Session`, `Request`, `Twitter`, `FlurryAgent`, `StatsTracker`, …) plus `com.bionicpanda.aquapets.stubs.SocialUnavailableHelper` (`CLOUD_API_ENABLED=false`, `SOCIAL_SDK_ENABLED=false`).
- **Aquapets no-ops:** `FlurryAnalytics`, `TinidreamStatsHelper`, `FacebookLoginHelper` (+ `GameMainMenuFacebookHelper`), `TwitterOAuthVerifierTask`, `PrepareTwitterOAuthActivity` (finish + toast). `ApiRequestTask.doInBackground` short-circuits all Heroku calls with cloud-unavailable toast.
- **UI messaging:** `strings.xml` — `social_unavailable_message`, `cloud_save_unavailable_message`; toasts on `SocialActivity`, `RegistrationActivity`, `GiftingActivity`, `TankShareActivity` open; helper-boundary toasts for FB/Twitter actions.
- **Gradle:** Removed Maven `twitter4j-*` (in-tree stubs). Deleted bundled `com/bionicpanda/aquapets/R.java` (duplicate dex with AGP-generated R). `gradle.properties`: `android.nonFinalResIds=false` for legacy `switch` on `R.id`.
- **assembleDebug:** **BUILD SUCCESSFUL** (`clean assembleDebug --no-daemon`).
- **Still live:** Signpost OAuth (`a.a.*`), Amazon IAP stubs, local `PlayerData`, tank/fishing/AndEngine.

### Chunk 14 — GMM showDialog corruption fix — **partial**

Fixed chunk9 field-rename corruption in `GameMainMenuActivity`: `achievementButtonContainer(n)` → `f(n)`, `sideIconsContainer(3)` → `h(3)`, `notificationContainer(100)` → `g(100)`, `baitButtonImg()` → `j()`. Script: `tools/chunk14_gmm_showdialog_fix.py`. Dialog bodies restored in chunk 16 from APK.

### Chunk 13 — Core stubs + GL/referrer repair — **partial**

Restored `ReferrerReceiver.onReceive()` (Play install referrer → SharedPreferences + `PlayerData` + `ApiClient.a()`), `FishingMinigame.a(GL10)` / constructor / `TextureAtlas` wiring, `GlRenderThread.e()` (ported from rbgrn GLWallpaperService), and `GameMainMenuActivity.AnonymousClass55.run()` (Twitter token verify → `aO()` or `PrepareTwitterOAuthActivity`). Fixed `EglHelper` constructor name and `GlRenderThread` pause/resume/`a(int)` corruption.

### Chunk 12 — Shop stubs + corruption fixes — **partial**

Restored `RodShopActivity` rod purchase confirm (`AnonymousClass4.onClick`), `TankShopActivity` fish-food purchase confirm (`AnonymousClass6.onClick`), and `TankShareActivity` Twitter token verify thread (`AnonymousClass5.run()`). Fixed `FishFoodItem` field/compareTo corruption, `TankShareActivity` Facebook helper type (`U` was wrongly `RodDefinition`), and `al`→`playerData` in Rod/Tank/TankShare shop activities. Script: `tools/chunk12_shop_stubs.py` (boundary-safe `al` replace only — never global `al` replace).

### Chunk 11 — BPApplication + stub repair — **partial**

Fixed `BPApplication` catalog type corruption (`currentRod`, `rodCatalog`, `tankBackgroundCatalog`, `billingSetupListener`), device ID null checks, bait timer math, and utilities `LogUtil`/`Sha1HashUtil`/`Base64Util` call sites. Restored `GiftingActivity.a(String)`, `LiveWallpaperActivity.e()`, `GameCanvasActivity.onResume()`. Script: `tools/chunk11_bpapplication_stubs.py`.

Fixed `animationctivity` package corruption (bad `a`→`animation` replace on `.activity`), `FishNameComparator` misused as Honeycomb flag / focus param, `BPActivity`/`BPListActivity` logging (`LogUtil`/`FlurryAnalytics`), `SocialRefreshTask` constructor, stale `utilities.at` import. Added `PlatformUtil.IS_HONEYCOMB_OR_NEWER`. Script: `tools/chunk10_fix_corruption.py`.

- Fixed chunk7 corruption: `BPActivity` static `PlayerData` field → `playerData` (was wrongly `TwitterOAuthRequestTask`)
- `GameMainMenuActivity` findViewById UI fields renamed (main menu, currency bar, fishing meters, side icons, etc.)
- Package `com.bionicpanda.aquapets.a` → `com.bionicpanda.aquapets.animation`
- Repaired `Base64Util` encode/decode stubs; restored `AmazonPurchaseTask.doInBackground`
- Scripts: `tools/chunk9_activity_fields.py`, `tools/chunk9_animation_package.py`

## Deobfuscation status (class level)

**Complete** for `com.bionicpanda.aquapets.*` letter-class renames (game, activity helpers, utilities, widgets, server, animation drawables). No obfuscated single/double-letter **class files** remain.

**Not in scope / still obfuscated:**

| Area | Status |
|------|--------|
| Activity/field method names (`a()`, `f(int)`, …) | Partial — large activities only |
| `UnsupportedOperationException` decompilation stubs (~3 in 1 file: GMM dialogs) | Needs JADX/smali re-decompile (Section 11) |
| `org.anddev.andengine.*` | Skipped per roadmap (Section 12) |
| Package name `com.bionicpanda.aquapets.a` | Renamed to `.animation` (chunk 9) |

## Godot port (`godot/`)

Godot 4.8 re-implementation (title, fishing loop, tank, shops, fishopedia) using the original assets/data. `python3 tools/godot_sync_assets.py` copies art/audio and converts XML to `godot/data/*.json`; `godot --path godot` plays; `godot --headless --path godot -- --run-tests` runs the smoke test. See `godot/README.md`.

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
- `chunk5_activity_helpers.py` — Social/gifting activity adapters and tasks
- `chunk6_activity_helpers.py` — Amazon IAP, Facebook, main menu, wallpaper helpers
- `chunk7_utilities.py` — Utilities IAB, EGL, Facebook, and helper classes
- `chunk8_complete.py` — Final FQN sweep + last letter classes + duplicate cleanup
- `chunk8_fix_short_types.py` — Unqualified game type reference cleanup
- `chunk9_activity_fields.py` — BPActivity playerData + GameMainMenuActivity UI fields
- `chunk9_animation_package.py` — Rename package `a` → `animation`
- `chunk10_fix_corruption.py` — Fix animationctivity corruption + PlatformUtil flag
- `chunk11_bpapplication_stubs.py` — BPApplication catalog fixes + stub method repair
- `fix_chunk8_screenshot_corruption.py` — per-file `ScreenshotCaptureCallback` loop-index repair
- `fix_constructor_names.py` — restore constructors whose name ≠ enclosing class
- `chunk16_gmm_dialogs_from_apk.py` — restore GMM `onCreateDialog`/`onPrepareDialog` from APK JADX restructure output
- `chunk17_extract_assets.py` — unzip APK drawables/assets into `app/src/main/res` and `assets/`
- `chunk17_fix_oauth_clash.py` — rename Signpost OAuth parent types to fix package/class clashes
- `chunk17_fix_oauth_imports.py` — add imports for ambiguous `a.a.*` FQN references
- `chunk17_fix_support_v4_corruption.py` — Fragment/FragmentActivity/ViewPager/q.java JADX repair (bundled support-v4)
- `chunk17_fix_compile_blockers.py` — CurrencyShop, PlayerData, IabHelper, PurchasingManager
- `chunk17_fix_compile_batch2.py` — ApiClient callbacks, catalogs, Sha1HashUtil stubs
- `chunk17_fix_compile_batch3.py` — Rod/Bait/GMM/FishingIconResolver
- `chunk17_fix_compile_batch4.py` — BPApplication getter aliases, GMM animation fields
- `chunk17_fix_compile_batch5.py` — GMM deep fixes, Facebook SDK static inners, FishAchievement adapters
- `chunk17_fix_compile_batch8.py` / `batch8b`–`batch8e.py` — TSC/AndEngine/Gifting/Social/wallpaper inner-class merge
- `chunk17_fix_compile_batch9.py` / `batch9f.py` — Gson Maven migration, ApiClient SessionState, dialog/Facebook static inners
- `chunk17_fix_stale_utility_imports.py` — fix missed chunk7 IAB utility import names
- `chunk18_social_stubs.py` — prune dead SDK trees, write minimal facebook/twitter4j/tapjoy/tinidream/flurry stubs, `SocialUnavailableHelper`

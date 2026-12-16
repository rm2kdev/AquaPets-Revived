# Aqua Pets — original UI spec (for the Godot port)

Source of truth: decompiled `app/src/main` (paths below are relative to it). Canvas: **800×1280 px portrait = xhdpi, 1 dp = 1 sp = 2 px**.
Bitmaps in `res/drawable-xhdpi-v4/` are used **1:1** (their pixel size is their on-screen size).

Conventions used here:
- `L:` = layout XML cite, `J:` = Java cite. "px" = design-canvas pixels.
- **Text size rule (important):**
  - XML `android:textSize="@dimen/x"` → px = dimen × 2.
  - Java `tv.setTextSize(res.getDimension(R.dimen.x))` is **double-scaled** (getDimension returns px, setTextSize treats it as sp) → px = dimen × 4. That's why `values-xhdpi-v4/dimens.xml` holds tiny values like `5sp`.
  - `TextProgressBar.setTextSize(getDimension(..))` sets Paint size in raw px → px = dimen × 2 (`widgets/TextProgressBar.java:64-66`).
- Font: **all game text uses `assets/fonts/wonkers.ttf`** (`BPApplication.a()`, `utilities/BPApplication.java:70,131`). The few TextViews never given the typeface are noted.
- Dimens come from `res/values-xhdpi-v4/dimens.xml` (overrides `res/values/dimens.xml`); several (`sub_bar_*`, `progressbarCorner`, `currency_*`) exist **only** there.
- Positions marked *(computed)* are derived from the RelativeLayout rules + bitmap sizes; text-height-dependent values are ±10 px (wonkers line height not measured).

---

## 0. Shared building blocks

### 0.1 Colours

| Use | ARGB | Source |
|---|---|---|
| Rarity common / default text | `#FFFFFFFF` | `widgets/FishopediaRowWidget.java:79-89` |
| Rarity uncommon | `#FFB4D8A3` (-4925277) | same |
| Rarity rare | `#FF6F68AF` (-9475921) | same |
| Rarity legendary | `#FFEAC344` (-1391804) | same |
| Rarity gift | `#FFF4C6E5` (-735515) | same |
| Locked / disabled grey (text + MULTIPLY tint on squares) | `#FF888888` (-7829368) | `FishopediaRowWidget.java:45,89` |
| Uncaught fish silhouette (SRC_ATOP over icon) | `#DD000000` (-587202560) | `FishopediaRowWidget.java:55` |
| Sale strike-through line | `#FFFF0000` | `RodShopRowWidget.java:221` |
| HUD numbers (coins/pearls/energy/bait qty) | black `#FF000000` | `L: main_game_menu.xml:62-111` |
| Level number on star, shop titles, row item names | white | `GameMainMenuActivity.java:961`, `RodShopActivity.java:68` |

### 0.2 Progress-bar skins (`res/drawable/*.xml`)
All are `layer-list`s with **no layer ids**, so `ProgressBar.setLevel` clips *both* clip-layers to the progress fraction; layer 0 is the always-full frame. Corner radius `progressbarCorner` = 5 dp → **10 px** (`values-xhdpi-v4/dimens.xml:66`).

| Skin | Frame (layer 0) | Fill (clipped) | Stroke width | Corner | Cite |
|---|---|---|---|---|---|
| `level_progress_bar_skin` | stroke `#EAA947`, fill transparent | `#FECA64` + same stroke | `levelprogressWidth` 4 dp = **8 px** | 10 px | `drawable/level_progress_bar_skin.xml:4-46` |
| `energy_progress_bar_skin` | stroke `#C19F2F`, transparent | `#FBEA64` + stroke | `subprogressWidth` 2 dp = **4 px** | 10 px | `drawable/energy_progress_bar_skin.xml` |
| `luck_progress_bar_skin` | stroke `#6A8A3B`, transparent | `#BCD571` + stroke | 4 px | 10 px | `drawable/luck_progress_bar_skin.xml` |
| `game_fishing_bar_skin` | solid `#545EA2C8` (alpha 0x54) | same colour ×2 (2nd inset 2 dp=4 px) | none | 0 (square) | `drawable/game_fishing_bar_skin.xml` |

Godot recipe: StyleBoxFlat bg = frame (border only), fill StyleBoxFlat = fill colour + same border, both radius 10. Game bar is always 1000/1000 (`GameMainMenuActivity.java:1059-1060`), so render it as a static translucent strip: outer 4 px band ≈ `#5EA2C8` @ 55 % alpha, interior ≈ `#5EA2C8` @ 70 % alpha (three stacked 33 % layers).

### 0.3 Buttons (`res/drawable/*_skin.xml`, `res/values/styles.xml`)

| Style | Normal | Pressed | Text | Cite |
|---|---|---|---|---|
| `launcher_button` (dialog YES/NO, settings toggles) | `button_dialog.png` 125×80 | `button_dialog_press.png` | bold, colour overridden to white in layouts | `styles.xml:21-30`, `drawable/launcher_button_skin.xml` |
| `gray_launcher_button` (dark dialog) | `button_gray_dialog.png` 54×54 | `button_gray_dialog_press.png` | width 270 dp | `styles.xml:31-40` |
| `blue_button_skin` | `button_dialog_blue.png` 37×37 (all states) | — | — | `drawable/blue_button_skin.xml` |
| Shop BUY | `button_buy_or_sell.png` 125×80 static (no pressed state wired) | — | "BUY" white | `RodShopRowWidget.java:89` |

Note: `button_dialog*` / `button_gray_dialog*` were nine-patches in the APK; chunk-17 demoted nine-patches to plain PNGs, so stretch them with a NinePatchRect (≈20 px margins) rather than scaling.

### 0.4 Shared shop/sub-screen top bar (rodshop/baitshop/fish_achievements/settings)
`L: rodshop.xml:7-102` (identical in `baitshop.xml:8-103`, `fish_achievements.xml:7-102`, `settings.xml:8-103`). Background whole screen `background_shops.png` 800×1280.

| Element | Asset / text | Position (px) | Notes |
|---|---|---|---|
| Back arrow | `button_back_arrow.png` 112×84 | x 10, y 30 | marginLeft 5 dp, marginTop 15 dp |
| Level star | `icon_level_star.png` forced 80×80 | group right of back arrow; marginLeft 20, marginTop 40 → ≈ x 142, y 40 *(computed)* | |
| Level number | `level+1`, white, 28 px, paddingTop 14 | centred on star | `RodShopActivity.java:134` |
| Help `?` | `icon_question_mark.png` forced 80×80 | right edge 782 (marginRight 10), vertically centred in bar (bar h ≈120) → y≈20 | |
| Currency bar | `icon_coin_plus` 58×58 (mR 10) · coin text (minW 80, mR 14) · `icon_pearl_plus` 58×58 (mR 10) · pearl text (minW 80) · paddingRight 8 | right edge = help.left (702); ≈ x 394–702, vert-centred | text black 28 px, wonkers; maxLength 6. Tap → CurrencyShop (**online, skip**) |

Currency change animation (all shops & main menu): number fades out 700 ms → shows "+N"/"-N", fade in/out 700 ms (reverse repeat once) → fades back in with new total 700 ms (`RodShopActivity.java:79-106, 458-508`).

---

## 1. Main fishing screen (`res/layout/main_game_menu.xml`, `activity/GameMainMenuActivity.java`)

Root background by local hour (`J: 1968-2005`): 06–09 `background_main_morning`, 10–16 `background_main_day`, 17–20 `background_main_evening`, else `background_main_night` (all 800×1280). Same time slot selects rod loot table (`J: 1228`).

### 1.1 Element table, top → bottom

| # | Element (id) | Asset / content | Rect / anchor (px) | Text | Cite |
|---|---|---|---|---|---|
| 1 | StatusBar | container, padding L/R 8 | y 0–80 | | `L:18-23` |
| 1a | Level progress (`LevelProgress`) | level skin, max=`XP_TO_NEXT_LEVEL[level]` (or `(level/10)*100` past table), progress=`experience` | x ≈56 → ≈392 (right of star group −52 px; ends 10 px left of currency bar), y 22–72 (h 50) | — | `L:24-35`, `J:1040-1048` |
| 1b | Level star (`levelStar`) | `icon_level_star` forced 80×80, drawn **over** bar's left end | x 28–108, y 0–80 | | `L:40-47` |
| 1c | Level text (`leveltext`) | `level+1` | centred on star, paddingTop 14 | white 28 px | `L:48-58`, `J:960-962,1241` |
| 1d | `maxLevel` "MAX" | shown when level ≥ table end / ≥998 | right of star, v-centred | white 28 px (XML black, code sets white) | `L:60-72`, `J:967-969,1301-1303` |
| 1e | Currency bar | `icon_coin_plus`(mL 10) · coins (minW 80, mR 14) · `icon_pearl_plus` (mL 14, mR 10) · pearls (minW 50) · padR 8 | right edge 702; y 16–74 (marginTop 8 dp) ; ≈ x 400–702 | black 28 px, paddingTop 14, max 6 digits | `L:73-125` |
| 1f | Help `?` (`helpButton`) | `icon_question_mark` forced 80×80 | x 702–782, y 0–80 | tap → sound 5, tip #0 dialog | `L:126-133`, `J:1592-1596` |
| 2 | EnergyLuckBars | horizontal, 2 equal halves; luck half has margins L/R 20 | y 80 → ≈160 (height includes the INVISIBLE timer row) | | `L:135-243` |
| 2a | Energy bar | energy skin, max=`level+30`, progress=`energy` | x 24–380, y 90–124 (h 34; mL 12 dp, mT 5 dp) | | `L:157-167`, `J:1049-1050`, `PlayerData.java:317` |
| 2b | Energy icon | `icon_energy` 66×60 | x 0, y 80 (over bar's left end) | | `L:168-173` |
| 2c | `EnergyCounter` | "`energy`/`max`" | x 66, y 90 | black 28 px | `L:174-183`, `J:999` |
| 2d | `EnergyTimer` | "More in %02d:%02d" (5-min regen countdown) | below energy bar (y 124), centred in half (cx 190); **invisible when energy is max** (space still reserved) | black 28 px | `L:184-193`, `J:1277-1284`, `strings.xml:267` |
| 2e | Luck bar | luck skin, max 10, progress=`luck` | x 424–780, y 90–124 | | `L:203-213`, `J:1052-1053` |
| 2f | Luck icon | `icon_luck` 66×60; swaps to `icon_luck_shining` when `luckyCastsLeft>0` | x 400, y 80 | | `L:214-219`, `J:1312-1314` |
| 2g | `LuckAmount` / `LuckTimer` | "n/1", "Gone in mm:ss" | right-aligned / below | **never visible in this build** (gated by static `ax`/`aw`, always false) | `L:220-241`, `J:166-167,1011-1018` |
| 3 | GameBar (`TextProgressBar`) | game skin; full width; h 70; marginTop 30 | y ≈190–260 *(computed)* | white **48 px** wonkers, centred via text bounds; tap = same as screen tap | `L:244-265`, `J:1054-1061`, `TextProgressBar.java:42-47` |
| 4 | ThrowMeter (`meter_throw` 448×242) | GONE until cast | centred: x 176–624, y ≈270–512 (below game bar +10) | | `L:266-293`, `J:1071,1653` |
| 4a | Throw cursor | `meter_throw_cursor` 224×64, left+bottom aligned to meter → x 176–400, y 448–512 | **pivot = (100 %, 50 %) of cursor = meter (224,210) → canvas (400,480)**; rotates 0→+180° (clockwise; 0° = pointing left, 180° = pointing right), reverse-repeat forever | | `L:284-292`, `J:1024,1654-1661` |
| 4b | Throw period | half-sweep duration = `rod.meterSpeed>>1` − `rand(rod.meterVariance)`; grading on tap: ≥175° PERFECT, >160° EXCELLENT, >125° GREAT, else GOOD | | | `J:1656-1700` |
| 5 | PullMeter (`meter_pull` 448×242) | same rect as throw meter; GONE until hooked | x 176–624, y ≈270–512 | | `L:341-368` |
| 5a | Pull cursor | `meter_pull_cursor` 224×64 right+bottom aligned → x 400–624, y 448–512 | **pivot (0 %, 50 %) → canvas (400,480)**; rotates 0→−180° (counter-clockwise, 0° = pointing right), reverse-repeat | duration `meterSpeed>>1 − rand(variance>>1)` − 50/100/150 ms for uncommon/rare/legendary | `L:359-367`, `J:1036,1735-1747` |
| 6 | `notificationContainer` | vertical list of 0–3 icons (food/gift/friend/pearl) each paddingBottom 5, pulsing alpha 1→0.7 700 ms | x 16, y ≈260 | only "food / happy fish" icon (`notification_food_icon`, tap → HAPPY FISH dialog) is offline; rest **online-skip** | `L:294-301`, `J:512-531` |
| 7 | `sideIconsContainer` | `icon_social`, `icon_sendgift`, `icon_message_board`, `icon_setting`, each 98×98, gap 10 | x 686–784; y 260/368/476/584 *(computed)* | social/gift/message **online-skip**; settings → SettingsActivity (no sound) | `L:302-340`, `J:1600-1642` |
| 8 | FishermanLayout | spans below game bar → above MenuOptions; marginLeft 80, marginBottom 76 | bottom edge y 1069 | (ThrowMeter is GONE so "below ThrowMeter" resolves to GameBar) | `L:369-377` |
| 8a | Raft (`fishermanBoatImg`) | `icon_raft` 238×125 | x 120–358, y 944–1069 | | `L:378-386` |
| 8b | Fisherman (`fishermanImg`) | animation frames, view resizes to frame; **anchor = left x 160, bottom y 1029** (raft bottom − 40) | idle 182×157 → y 872–1029 | brought to front; tap = cast | `L:387-396`, `J:1062-1068` |
| 9 | MenuOptions (bottom buttons) | 4 containers, mR 20 between; centred; marginBottom 16 | y 1145–1264; container x: rod 126, bait 265 (w 131 incl. badge), tank 416, achievement 555 *(computed)* | | `L:398-542` |
| 9a | Rod button | `icon_gray_square` 119×119 + current rod icon (87×87, centred; layout default `rod_icon_gray`) | | tap → sound 5 → RodShop | `L:406-434`, `J:978,1580-1583` |
| 9b | Bait button | gray square + current bait icon 115×115 at left/v-centre | | tap → sound 5 → BaitShop | `L:435-482`, `J:979,1584-1587` |
| 9c | `mainBaitQuantity` | qty of current bait | bottom-left of bait icon | black **30 px** wonkers | `L:456-464`, `J:989` |
| 9d | `mainBaitTimer` | "%d:%02d" free-bait countdown (4:59…), only when current bait = `bait_icon_bug01` and qty < 10 | top-left of square, −10 px | black 30 px | `L:465-473`, `J:983-988,1260-1266` |
| 9e | Tank button | gray square + `icon_tank` 119×119 | | tap → sound 5 → tank (GameCanvasActivity) | `L:483-513`, `J:1576-1579` |
| 9f | `mainTankQuantity` | "`tankContentsSize`/`maxTank`" | bottom-left of tank icon | black 30 px | `L:504-512`, `J:1022` |
| 9g | Achievement button | gray square + `icon_achievement` 119×119 | | tap → sound 5 → FishAchievementActivity | `L:514-541`, `J:1588-1591` |
| 9h | "new" badges (`newIcon`) | `front_new_icon` forced 40×40 on rod, bait, achievement buttons; offset: x = icon.right − 24 (achv: −40), y = −20 | **static: always visible; no code ever touches them** (verified in original decompile `e1ba869` too). Container clipping in Android cuts the top 20 px; draw unclipped or clip to taste | | `L:426-433,474-481,533-540` |

### 1.2 Game-bar text states (white 48 px)
| State | Text | Cite |
|---|---|---|
| idle | `TAP TO START` | `strings.xml:42`, `J:1057,2025` |
| casting | `HIT THE TARGET!` | `J:1662` |
| cast result | `PERFECT! %s` / `EXCELLENT! %s` / `GREAT! %s` / `GOOD! %s` (+ `+%s RARITY!` if bonus) | `strings.xml:256-260`, `J:1670-1700` |
| waiting | `WAIT FOR A BITE!` | `strings.xml:48`, `J:1344` |
| bite | `TAP TO HOOK THE FISH!` (+ 500 ms vibrate if vibration on) | `J:307-316` |
| hooked | `DON'T LET IT GET AWAY!` / `THIS ONE LOOKS DIFFERENT!` / `THIS ONE FEELS SPECIAL!` / `WHAT IS THAT?!` by rarity | `strings.xml:261-264`, `J:1748-1759` |
| online loading | `LOADING FRIENDS LIST...` etc. — skip | `J:1604-1630` |

Tapping anywhere on the root (not a button), the game bar, or the fisherman casts (`J:1643-1664`); blocked with dialog #7/#5 if out of default bait, #12 if energy 0.

### 1.3 Fisherman animations (`activity/GameMainMenuAnimationSetupTask.java:79-182`)
| idx | Frames | ms/frame | Loop | Frame px |
|---|---|---|---|---|
| 0 idle | `anim_idle01–09` | 500 | loop | 182×157 |
| 1 throwing | `anim_throwing01–11` | 80 | one-shot | 318×172 |
| 2 waiting | `anim_waiting01–05` | 200 | loop | 364×160 |
| 3 nibble | `anim_nibble01–05` | 100 | one-shot | 364×182 |
| 4 bite | `anim_bite01–05` ×4 repeats (20 frames) | 100 | one-shot | 365×182 |
| 5 pulling | `anim_pulling01–08` | 100 | loop | 364×249 |
One-shot end → `aD()` advances state (`GameMainMenuActivity.java:1896-1914, 1337-1381`).

---

## 2. Rod shop & bait shop

### 2.1 Screen layout (`res/layout/rodshop.xml`, `baitshop.xml`)
| Element | Detail | Cite |
|---|---|---|
| Top bar | §0.4 | `rodshop.xml:7-102` |
| Title | "RODS" / "BAIT", **white** (code) 50 px, paddingTop 14, centred (−7 px offset) at y≈120–194 | `rodshop.xml:103-119`, `RodShopActivity.java:66-68`, `BaitShopActivity.java:64-66` |
| Up arrow | `icon_arrow_small_up` 92×66 at x 30, top of list area (decorative, no handler) | `rodshop.xml:125-130` |
| List | vertical ScrollView, no scrollbar, rows stacked with no gap, between arrows | `rodshop.xml:131-142` |
| Down arrow | `icon_arrow_small_down` 92×60 at x 30, y 1220–1280 | `rodshop.xml:143-149` |

### 2.2 Row widget (built in code: `widgets/RodShopRowWidget.java`, `widgets/BaitShopRowWidget.java`)
Row = full width, height = icon square (133 px) + bottom margins.

| Part | Asset / text | Placement | Size / colour | Cite (Rod / Bait) |
|---|---|---|---|---|
| Square | `icon_blue_shop_square` 140×133 | left, v-centred; **tap target (id 3000)** | | R:117-121 / B:104-108 |
| Item icon | rod `rod_icon_*` 87×87 / bait `bait_icon_*` 115×115 | centred in square | | R:125-128 / B:112-115 |
| NEW badge | `new_icon` 53×67 top-left of square when `<new>true` | | | R:132-138 / B:119-125 |
| SALE badge | `sale_icon` 53×67, replaces NEW when on sale (server-driven, **online**) | top-left | | R:217-229 / B:214-227 |
| Equipped check | `icon_checkmark` 84×78, bottom-right of square; only on current rod/bait | | | R:142-148 / B:129-136 |
| Bait quantity | owned count | inside square: left+10, **bottom at 133−88 = y 45** (icon_quantity_margin_bottom 44 dp) | black 20 px | — / B:137-147 |
| Name | `<name>` | right of square (x 140), top | white **32 px** | R:153-162 / B:152-161 |
| Level-req star (not owned & reqLevel>1) | `icon_level_star` 52×52 + number white 20 px centred | below name, right of square, mB 20 | | R:163-190 / B:162-187 |
| Currency icon | `icon_coin` 42×55 or `icon_pearl_small` 52×50 | right of level star (or square), bottom aligned to square bottom −20 | | R:191-202 / B:188-199 |
| Price | rod: cost; bait: `"%1$d (%2$d pack)"` (cost, purchaseQuantity) | right of currency icon, bottom aligned | black 20 px | R:209-215 / B:206-212, `strings.xml:233` |
| Sale price (online) | red strike line w = digits×12 px, h 2 px over old price; new price black 24 px | | | R:217-238 / B:214-236 |
| BUY button | `button_buy_or_sell` 125×80 + "BUY" white 20 px; right-aligned, v-centred; (id 4000) | rods: only if not owned; bait: all except default bait | | R:85-110 / B:70-95 |
| OWNED (rods) | "OWNED" black 20 px right of square, bottom −20 | replaces level/price/BUY after purchase (`c()`) | | R:58-76, 244-253 |
| Default bait text | "FREE (awarded every 5 minutes)" black 20 px | | | B:242-251, `strings.xml:234` |

### 2.3 Ordering
- Rods: all `isNew` rods first, then the rest; each group sorted coins-before-pearls, then by cost ascending (`RodShopActivity.java:140-155`, `game/RodDefinition.java:28-37`).
- Bait: single list, same comparator (`BaitShopActivity.java:132-137`, `game/BaitDefinition.java:23-32`).

### 2.4 Interaction rules
| Action | Rod shop | Bait shop |
|---|---|---|
| Tap square, item owned/purchased | select: move checkmark, set `currentRod`; sound 5 (`RodShopActivity.java:204-215`) | `isBaitPurchased` → select, set `currentBait`, sound 5 (`BaitShopActivity.java:203-219`) |
| Tap square, not owned | info dialog #2 (title=name, msg=`<description>`, image=icon); sound 6 | same (`:220-222`) |
| Long-press square | info dialog #2 (owned or not) (`:180-189`) | same (`:438-446`) |
| BUY, `requiredLevel > level+1` | dialog #9 "LEVEL TOO LOW!" / "You need to be level %d to use this rod!" + `icon_character_crying`; no sound (`:223-226`) | "LEVEL TOO LOW!" / "You need to be level %d to use this bait!!" (`:228-231`) |
| BUY, can afford (cost ≤ balance in `purchaseCurrency`) | sound 5 → confirm #1 | same |
| BUY, can't afford | sound 6 + 7 → dialog #0 "You do not have enough %s!" / "Get more %s!" + crying; on dismiss opens CurrencyShop (**online — show dialog only**) | `baitshop_currency_notenough/getmore` (same text) |
| Confirm #1 | title "Buy %s?", message "Buy %1$s for %2$d %3$s?" (name, cost, currency), image = item icon; buttons **NO (left) / YES (right)** (`onPrepareDialog` text wins: `RodShopActivity.java:422-425`, `BaitShopActivity.java:401-404`) | same |
| YES | sounds 5 + 10; deduct; unlock rod; row → OWNED; equip it; save; check player achievements → reward + "GOAL REACHED" dialog #3 (`:300-353`) | sounds **6** + 10; deduct; `addBaitToInventory(id, purchaseQuantity)`; update qty; equip; no achievement check (`:297-335`) |
| NO | sound 6 | sound 6 |
| Help `?` | sound 5, tip #4 dialog (`:198-202`) | sound 5, tip #5 (`:197-201`) |
| Back arrow | sound 6, close (`:193-196`) | same |
| Currency bar | CurrencyShop — **online skip** | same |
Double-tap guard: a purchase is only processed once per dialog (`H`/`t` flags).

Music while in either shop: `aquapets_shopping_v1`, volume 0.2, looping (`RodShopActivity.java:122-128`, `BaitShopActivity.java:114-120`).

---

## 3. Fishopedia / achievements (`res/layout/fish_achievements.xml`, `activity/FishAchievementActivity.java`)

### 3.1 Layout
| Element | Detail | Cite |
|---|---|---|
| Top bar | §0.4 (no title text) | `fish_achievements.xml:7-102` |
| Tab row | 3 equal-weight tabs ≈266 px each (bg art 314–332 px wide is shrunk fit-centre): **ACHIEVEMENTS** (text 28 px) · **COLLECTION** (32 px) · **FISH-O-PEDIA** (32 px); bg marginTop 20, marginRight 10; text black, paddingTop 14, centred | `fish_achievements.xml:103-183` |
| Tab art | selected = `button_submenu_yellow` 332×95, unselected = `button_submenu_blue` 314×90 (gray never shown) | `FishAchievementActivity.java:162-167,248-294` |
| Counters (Fish-o-pedia tab only) | right-aligned, paddingRight 14, black 28 px: "Fish Caught: %d" (lifetime) then "Fish Found: %1$d / %2$d" (unlocked / total) | `fish_achievements.xml:195-220`, `J:154-160`, `strings.xml:252-253` |
| List | transparent ListView, no dividers, between `icon_arrow_small_up` (x 30) and `icon_arrow_small_down` (x 30, bottom) | `fish_achievements.xml:221-239` |

Default tab on open: **ACHIEVEMENTS** (`J:118-122`). Music `aquapets_shopping_v1` @0.2 (`J:136-142`).

### 3.2 Tabs and list contents
| Tab | Rows | Sort | Tap |
|---|---|---|---|
| ACHIEVEMENTS (`AchievementRowWidget`) | every player achievement | by `<Order>` | none |
| COLLECTION (`CategoryRowWidget`) | every collection category | by `<Order>` | opens that category's fish list (sub-view; back arrow / Back returns to COLLECTION). First visit shows tip #22 |
| (sub) category fish (`CategoryFishRowWidget`) | category's required fish | XML order (comparator returns 0) | fish detail dialog (**even if never caught**) |
| FISH-O-PEDIA (`FishopediaRowWidget`) | all fish; `isNew` fish first, then rest; each by name (case-insensitive) | `J:169-194`, `game/FishDefinition.java:42-44` | detail dialog **only if caught** (also on long-press) |
Cites: `J:230-304, 306-324, 468-497`.

### 3.3 Row contents (all rows: square `icon_blue_shop_square` 140×133 at left with icon centred)
| Row | Square / icon | Line 1 | Line 2 | Right side |
|---|---|---|---|---|
| Achievement | locked: square + icon MULTIPLY `#888888` | name (`<name>`/c) 20 px, white if earned else `#888888` | reward icon (`icon_coin`/`icon_pearl_small`) + amount black 20 px (mB 20) | — ; counter in square (x+10, bottom y 45): earned → target qty (black 16 px); locked → "%d more" (white 16 px) | 
| Collection | never tinted | name white 20 px | reward icon + amount | completed: `tick_icon` 100×100, right margin 25, v-centred. Else: "%d%" black 20 px (right margin 20) **and** bar `bar_back` 199×22 + `bar_filler` scaleX = pct/100 (pivot x 3.5), right margin 100, v-centred |
| Category fish | never tinted | fish name white 20 px | "owned/required" black 20 px aligned to square bottom (hidden once category complete) | — |
| Fish-o-pedia | uncaught: square MULTIPLY `#888888`, fish icon silhouetted `#DD000000`; `new_icon` top-left if `isNew` | name 32 px, rarity colour if caught else `#888888` (names are shown even when uncaught) | "Total caught: %d" black 32 px | — |
Cites: `widgets/AchievementRowWidget.java:27-135`, `widgets/CategoryRowWidget.java:37-181`, `widgets/CategoryFishRowWidget.java:26-78`, `widgets/FishopediaRowWidget.java:27-106`.

Collection % = Σ min(owned_in_tank+storage, required) × 100 / **number of requirement entries** (integer division; faithful quirk) (`CategoryRowWidget.java:159-176`). Achievement progress source per `<Action>` type: `AchievementRowWidget.java:56-80`.

### 3.4 Fish detail popup (dialog #2)
Standard AquaPetsDialog: header = fish name in **rarity colour**; image = fish `iconName` drawable; message = "Rarity: %1$s\n\n%2$s" (rarity, description); no buttons, tap anywhere/outside dismisses (`FishAchievementActivity.java:345-366, 405-421`, `strings.xml:254`).

---

## 4. Settings (`res/layout/settings.xml`, `activity/SettingsActivity.java`)
Top bar §0.4; title "Game Settings" black 50 px centred (`settings.xml:104-119`). Rows: label left (x 26, black 32 px, 2 lines) + toggle button right (`launcher_button`, min width 114, marginRight 40, text white 28 px). Section headers black 40 px at x 10.

| Row | Default text | Effect | Offline? | Cite |
|---|---|---|---|---|
| **Status Bar Notifications** (header) | | | | `settings.xml:143-151` |
| Check For Notifications | 15m→30m→60m→12h→24h→15m cycle | background poll interval | skip (online service) | `J:334-353` |
| Happy Fish (fed them yesterday) | ON/OFF | Android notif when fish happy | optional (local) | `J:355-366` |
| Friend Requests / Friend Acceptances / Gifts/Refunds / New Message(s) | ON/OFF | server notifs | **skip** | `J:405-436` |
| **Audio** (header) | | | | `settings.xml:332-342` |
| Music | ON/OFF | toggles `musicOn`; ON → sound 5 + start music; OFF → sound 6 + stop | keep | `J:367-380` |
| Sound Effects | ON/OFF | toggles `soundOn` (enables SoundPool); ON plays sound 5 | keep | `J:381-392` |
| **Vibration** (header + button on same line) | ON/OFF | toggles `vibrationOn` (500 ms buzz on bite); ON sound 5, OFF sound 6 | keep | `J:393-404`, `GameMainMenuActivity.java:164,313-315` |
| Bottom: "Game linked to: %s" (hidden if not registered) / **Contact Support** (email intent) / **Save Game** (Link/Load/Save by session) + spinner | | | **skip** | `settings.xml:444-493`, `J:437-470` |
Back: sound 6; help: sound 5 + tip #0. Toggle values re-read on resume (`J:215-271`). Music `aquapets_shopping_v1` @0.2.
Legacy hardware menu `res/layout/menu_options.xml` (a `<menu>` file) (Music/Sound/Vibration on/off, Feedback) is not inflated anywhere in Java — ignore.

---

## 5. AquaPetsDialog (`widgets/AquaPetsDialogBuilder.java`, `widgets/AquaPetsDialog.java`, `res/layout/aquapets_dialog.xml`)

### 5.1 Visual style (default mode)
| Part | Spec | Cite |
|---|---|---|
| Window | floating, no title, no window bg; system dim behind (Android default ≈60 % black); cancelable + cancel on outside touch | `styles.xml:84-88`, e.g. `RodShopActivity.java:404-409` |
| Panel | min width 280 dp = **560 px**, height wraps; solid `#5FA3C9`, **24 px** border `#3E70B7`, square corners | `aquapets_dialog.xml:5-8`, `drawable/dialog_background.xml` |
| Close X | `icon_x_mark` 77×78 top-right; **only for tip dialogs** (`a(true)`); otherwise tapping anywhere on panel dismisses | `aquapets_dialog.xml:9-14`, `AquaPetsDialogBuilder.java:372-383` |
| NEW badge | `new_icon` forced 80×80 top-left; hidden unless set (catch dialog for `isNew` fish) | `aquapets_dialog.xml:106-112`, `GameMainMenuActivity.java:3116` |
| Header | marginTop 64, padding L/R 16, centred, **62 px** wonkers, colour = builder `c(int)` (default white) | `aquapets_dialog.xml:15-26`, `Builder:389-399` |
| Image | marginTop 20 below header, centred, natural size (`setBackground`) | `aquapets_dialog.xml:27-34` |
| Sub-header | GONE unless set; marginTop 10, padding L/R 30, 40 px, colour `d(int)` | `:35-50`, `Builder:400-414` |
| Message | marginTop 10, padding L/R 30 + bottom 20, centred, **40 px** white wonkers | `:51-65` |
| Buttons | one row: NEGATIVE (left) · POSITIVE (right), each weight 0.25 ⇒ equal halves, margins L/R 60, top 20, bottom 30; `launcher_button` skin; text **36 px** white wonkers, ≤2 lines. A button with no label is GONE (other one fills width) | `:66-105`, `Builder:437-480` |
Dark variant (`aquapets_dialog_dark.xml`, mode 1): black panel, 16 px white border, gray buttons — used by online flows only. Note mode (4, `aquapets_dialog_note.xml`) and brag (2) / tank-wall (3) are **online-only**.

### 5.2 Catch dialog (GMM dialog #2) — standard dialog, NOT `dialog_pop_out_fishinfo.png`
`dialog_pop_out_fishinfo.png` (560×836) exists only in `res/values/public.xml`; **no layout or Java references it** → unused in 1.3.22.

| Part | Content | Cite |
|---|---|---|
| Header (white) | GOOD CATCH! / GREAT CATCH! / EXCELLENT CATCH! / AMAZING CATCH! (common/uncommon/rare/legendary) | `GameMainMenuActivity.java:2355-2376`, `strings.xml:281-284` |
| NEW badge | if fish `isNew` | `J:3116` |
| Image | fish drawable; min size so the **longer side ≥ 200 px** (screen width / 4), aspect kept | `J:2387-2389,3124-3125`, `AquaPetsDialog.java:176-186` |
| Sub-header | fish name, rarity colour | `J:2383,3117-3118` |
| Message | line 1: first catch → "This is the first time catching this %s creature!" else "This %1$s fish has been caught %2$d times!" (label = common/uncommon/rare/legendary, count = previous+1); line 2: "You can now see it in your tank!" or "Your tank doesn't have room for it! Don't worry, we put it in your storage!" | `J:2377-2387`, `strings.xml:289-292` |
| Buttons | none (tap to dismiss) | |
Port note: `resolveFishCatchDrawable` (graphicPath → iconName fallback) is a Revived helper (`J:1497-1520`); the original image source could not be re-verified (no APK/JADX in workspace).

### 5.3 Other offline dialogs (all standard style, image = `icon_character_crying` unless noted)
| id | Title / message (strings.xml) | Image | Cite |
|---|---|---|---|
| GMM 0 | TOO EARLY! / That was just a nibble!… | crying | `J:2335-2342` |
| GMM 1 | ALMOST! / Don't worry! Try again! | crying | `J:2343-2346` |
| GMM 3, shops 3 | GOAL REACHED / "You %1$s and have been awarded %2$d %3$s!" | achievement icon | `J:2398-2401` |
| GMM 4 | CONGRATULATIONS! / You're now level %d! | `icon_level_star` | `J:2402-2405` (sound 12 on level up, `J:2048`) |
| GMM 5 | OUT OF BAIT! / You've run out of %1$ss! … just use %2$ss. | bait icon | `J:2406-2410` |
| GMM 6 | IT GOT AWAY! / You need to tap the screen sooner… | crying | `J:2411-2418` |
| GMM 7 | OUT OF BAIT! / black-bugs text; YES → BaitShop | crying | `J:2419-2440` |
| GMM 10 | HAPPY FISH / …Go to your tank now? YES → tank | `notification_food_icon_big` | `J:2462-2480` |
| GMM 12 | OUT OF ENERGY! / refill for one pearl? YES/NO | crying | `J:2489-2515` |
| GMM 37 | COLLECTION COMPLETED / "You have completed a collection %1$s and have been awarded %2$d %3$s!" | category icon | `strings.xml:319-321`, `J:2073-2085` |
| any 99 | Tutorial tip: title/body/`icon_tipNN`, close X, PREVIOUS (left) / NEXT (right) | tip icon | `game/TutorialTipState.java:7-9` |
Tip text corruption to fix when porting `TutorialTipState.c[]`: "TankBackgroundCatalog"→"as", "ParallaxScroller"→"at", "AnimationFinishedListener"→"the" (deobfuscation rename collateral).

---

## 6. Screen transitions, music, sounds

### 6.1 Transitions
All in-game navigations use `FLAG_ACTIVITY_NO_ANIMATION` (65536) → **instant cut, no transition** (`GameMainMenuActivity.java:1578-1601`, shops' currency bar). Back = `finish()` (instant). Exceptions with default system slide: dialog-driven jumps to BaitShop/Tank (`J:2299,2428,2467`) and Registration (online). All activities portrait.

### 6.2 Music (`game/ScreenshotHelper.java` is actually the MediaPlayer wrapper: looping, start/pause)
| Screen | Track (`res/raw`) | Volume | Cite |
|---|---|---|---|
| Main fishing | `aquapets1_v2` | 0.2 | `GameMainMenuActivity.java:1304-1310` |
| Rod/Bait shop, Fishopedia, Settings, Tank shop, Manage tank, Currency/Social/etc. | `aquapets_shopping_v1` | 0.2 | `RodShopActivity.java:123`, `BaitShopActivity.java:115`, `FishAchievementActivity.java:137`, `SettingsActivity.java:193` |
| Tank (AndEngine) | `aquapets_tank_v2` | **0.8** | `game/BaseGameCanvas.java:111-117` |
Plays only if `musicOn` and window focused; one shared player (switching screens replaces the track).

### 6.3 Sound-effect ids (`utilities/SoundLoaderTask.java:19-43`; played via SoundPool at media volume, gated by `soundOn`)
| id | file | typical use |
|---|---|---|
| 4 | event_achievement_reached | achievement / collection complete |
| 5 | event_button_tap | positive tap (open screen, select, YES, help) |
| 6 | event_button_tap2 | back / NO / negative / locked item |
| 7 | event_fail | can't afford, fishing fail |
| 8 | event_gift_claimed | (online gifts) |
| 9 | event_hooked | |
| 10 | event_item_purchased | purchase confirmed |
| 11 | event_item_sold | sell fish |
| 12 | event_level_up | level up |
| 13–16 | event_pull_minigame_end_good/excellent/amazing/perfect | pull grade |
| 17–20 | event_success_common/uncommon/rare/**rare** (20 reuses rare; legendary file unused) | catch by rarity |
| 21–24 | event_throw_minigame_end_good/excellent/amazing/perfect | cast grade |
| 25 | event_wait_bite | bite |
| 26 | event_wait_nibble | nibble |
| 27 | reel_reeling_in | pull tap |
| 28 | reel_spinning_out | after cast |
Main-menu bottom buttons and help use 5; settings icon and currency bar play no sound (`GameMainMenuActivity.java:1576-1602`).

---

## 7. Online-only UI (mark SKIP in port)
| Element | Where | Cite |
|---|---|---|
| Social icon → SocialActivity / registration | main side icons | `GameMainMenuActivity.java:1603-1615` |
| Gifting icon → gifts | main side icons | `:1616-1628` |
| Message-board icon → tank wall | main side icons | `:1629-1642` |
| Notification icons for gifts / friend requests / pearls (server events) | `notificationContainer` | `:533-700` |
| Currency bar tap → CurrencyShopActivity (IAP, PayPal, Tapjoy, Amazon) | all screens; also auto-opened after "not enough currency" dialogs | `RodShopActivity.java:250-262` |
| Sale prices / SALE badge (server sales) | shop rows | `RodShopRowWidget.java:217-238` |
| Registration / link account / Save-Load game / "Game linked to" / Contact Support | settings bottom | `SettingsActivity.java:437-470` |
| Server notification toggles + check interval | settings | `SettingsActivity.java:334-436` |
| Brag (FB/Twitter share) dialog, tank-wall dialog, thank-you note dialog | dialogs modes 2/3/4 | `AquaPetsDialogBuilder.java:231-360` |
| Ads (`main_game_menu_admob.xml`), nGage/Tapjoy achievements popup, rate/review/FB-like prompts | main | `GameMainMenuActivity.java:927-929,1120-1137` |
`Username` TextView is GONE in layout — skip (`main_game_menu.xml:141-150`).

---

## Unrecoverable / uncertain
- Exact text line heights of wonkers.ttf (affects EnergyLuckBars height and every y below it by a few px) — measure in Godot.
- Original nine-patch stretch regions of `button_dialog*.png` (demoted by chunk-17); APK/JADX not present in this workspace to re-extract.
- Original catch-dialog image resource (port uses `resolveFishCatchDrawable`).
- Main-menu "new" badge visibility logic: none exists in decompiled source (original obfuscated decompile `e1ba869` also never references them) — treated as always visible.

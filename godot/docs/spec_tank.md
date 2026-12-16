# Aqua Pets 1.3.22: tank mechanics spec (feeding, glow, coins, pearls, storage, store)

The spec comes from the decompiled Java in `app/src/main/java/com/bionicpanda/aquapets/`, written as `TSC` = `game/TankSceneController.java`, `FS` = `game/FishSprite.java`, `GCA` = `activity/GameCanvasActivity.java`, `PD` = `game/PlayerData.java`, `TSA` = `activity/TankShopActivity.java`, `MTA` = `activity/ManageTankActivity.java`, `MTFA` = `activity/ManageTankFishAdapter.java`.
Where the working-tree file is corrupted by a rename script, the citation is to the **original JADX output in git commit `e1ba869`**, given as `e1ba869:<path>:<line>`. Read it with `git show e1ba869:app/src/main/java/com/bionicpanda/aquapets/<path>`. Obfuscated names there: `game/l`=TSC, `game/q`=FS, `game/x`=FoodPelletProjectile, `game/am`=TiledAnimatedSprite, `game/au`=ParallaxLayer.
The APK and JADX are **not** present in this workspace, so nothing could be re-decompiled. Everything below was cross-checked against `e1ba869` where possible.

Units: "px" means AndEngine scene units. `sw`,`sh` are the screen width and height in pixels. `s` is `touchScaleX` = `touchScaleY` (§3.4). Fish coordinates are stored **pre-divided by `s`**.

---

## 1. Feeding, the daily cycle, and which fish glow

### 1.1 Food item = unlimited pellets until the next day rollover (no quantity, no duration)
| Fact | Detail | Cite |
|---|---|---|
| Buying food | Pay `Cost` in `CostCurrency`, then `addPurchasedFood(id)` and `setCurrentFood(id)`. Nothing is counted or timed. | TSA:598-611 (body reconstructed, see §10), PD:790-794, PD:1000-1003 |
| Choosing owned food | In the store's FOOD tab, tap an owned row (view id 6000) → `setCurrentFood(id)`. An unowned row shows its description (dialog 10). There is no picker in ManageTank. | TSA:316-331 |
| Tank uses it | On load, `enterFishFoodMode(food(currentFood))`, which loads `gfx/fish_food/<Graphic>` as the pellet texture. If `currentFood` is null or "" the pellet item is null and double-taps never drop food. | GCA:68-74, TSC:486-493 |
| Food expires | At the day rollover, `clearCurrentFood()` empties the purchased list and sets `currentFishFood=null`. The player must buy food again each day. | PD:658-661, GCA:199-202 |
| What counts as "fed" | Each pellet dropped **with an assigned target fish** calls `OwnTankSceneListener.b(foodId)`, which runs `addFoodFed(foodId)` (a de-duplicated list). The first feed of the day also stamps `lastFeedCheckTime` with server time (`bpapi_success_get_time_set`). A pellet with no target fish does **not** count. | TSC:1171-1176, GCA:285-291, GCA:151-156, PD:784-788 |
| Fish eating | This has **no** effect on glow or rewards. The only effect is a visual "happy pulse" when the fish accepts the food (§3.3). | FS:244-286 |

### 1.2 Day rollover: how glow is assigned
Trigger: `GCA.onResume`. The original method is undecompiled smali in `e1ba869:activity/GameCanvasActivity.java:100-176`; the working tree has a reconstruction at GCA:98-118. A rollover check runs when **`now - application.q > 3 600 000 ms`** (one hour since the last successful server call) **and** the current calendar date is later than the date of `lastLocalFeedCheckTime`. It then requests server time, and `a(serverMs)` runs (GCA:170-229).

"Date is later" (GCA:31-43, GCA:176-182) is true if any of these holds:
- `day > prevDay && month >= prevMonth && year >= prevYear`
- `month > prevMonth && year == prevYear`
- `year > prevYear`

If the date is not later, there is no rollover. A clock more than 30 min ahead of the server time shows the toast `time_inconsistency_detected`. That check is online-only; skip it.

When the rollover fires:
1. `lastFeedCheckTime = lastLocalFeedCheckTime = serverTime`.
2. **Only if `foodCurrentFed` is non-empty**:
   - `setLastFed()`: `foodLastFed = foodCurrentFed`, then `foodCurrentFed = []` (PD:641-644).
   - `clearCurrentFood()`.
   - **`markGlowingFish()`**: `fishGlowing = copy of the current tank map {fishId: count}` (PD:598-600). This **replaces** the map; it is not cumulative.
   - Pick the **most expensive** food in `foodLastFed` (highest `coinCost`; ties go to the first in list order). Then `dailyPearlClaim = random() < food.DailyPearlChance`.
   - Set `tankChanged = wallpaperChanged = true` and reload the scene.
3. If nothing was fed that day, glow, `foodLastFed` and `dailyPearlClaim` are left unchanged. Unclaimed glowing fish stay glowing.

So **glow = "you fed the tank yesterday"**. Every fish in the tank at rollover glows, and each stays glowing until tapped or removed from the tank.
Offline Godot port: run this on tank open whenever the local date of the last stamp is earlier than today. Stamp `lastFeedCheckTime=now` on the first feed of each day.

### 1.3 Which individual sprites glow
`fishGlowing` is `{fishId: n}`. For each species, the **first `n` spawned instances** (`i7 < n`) glow (TSC:1352-1363, e1ba869:game/l.java:1008-1020).
- `removeGlowingFish(id)` decrements `n` and deletes the key at 0 (PD:588-596). It is called on tap reward (GCA:275-278) and by `removeFishFromTank` (PD:978).
- `clearTank()` clears all glow (PD:602-607).
- Adding more of a species after rollover does not increase `n`.

### 1.4 Glow visual (FS:363-373, FS:330-338)
- While glowing (or while "startled", see §3.3), every frame: `phase = (phase + 1.4*dt) % 3`, `c = 0.5 + |phase - 1.5|` (range 0.5–2.0). This sets sprite RGB to `(c,c,c)` and alpha to 10. `phase` starts at 1.0.
- GLES1 clamps colors to 1, so the visible effect is that the fish **dims to 50% and back** once every 2.143 s. Its color is ≥1, i.e. full brightness, for 2/3 of the cycle.
- `stopGlowing()` restores RGB 1 and alpha 1.
- There is no separate glow texture. For Godot, a modulate pulse with the same curve reproduces it exactly. A brighter additive glow would be a deviation.

---

## 2. Tapping a glowing fish: coins and the daily pearl (`TSC.onTouchFeedFish`, TSC:920-1018)
This runs on touch **UP** (BaseGameCanvas:82-94), and only if the touch was not a scroll (`aM`, §3.5). Every fish whose sprite contains the point (after parallax compensation, §3.4) and is not `isBusy` is processed:

| Case | Effect |
|---|---|
| Fish not glowing | Added to the flee list → `fleeHorizontally(rand-0.5)` and a new frame time `320+rand*60` ms (TSC:1012, 1203-1217) |
| Glowing, and this sprite is the **daily pearl fish** | `stopGlowing()`. `pearls += food[maxCost(lastFed)].DailyPearlAmount`, which is 1 for every food. Then `dailyPearlClaim=false`. Floating "+1 pearl!" (grey). **No coins.** (TSC:966-972, GCA:265-273) |
| Glowing, any other fish | `stopGlowing()`. `F` = the most expensive food in `foodLastFed` **that is in the fish's `eatsFood` list**. If such an `F` exists: `base = randInt[F.MinSpecialReturn .. F.MaxSpecialReturn]`. Otherwise: `base = randInt[M.MinNormalReturn .. M.MaxNormalReturn]`, where `M` = the most expensive food in `foodLastFed`. **`coins = base × fish.size`**, where `size` is the fishopedia `size` field (1–5, `displaySize` = `coinRewardMultiplier`). Floating "+N coin!" (gold). (TSC:974-1003) |
| Both glowing cases | `removeGlowingFish(fishId)` (persisted), `wallpaperChanged=true`, play sound 11 `event_item_sold` (TSC:1004-1010) |

- `randInt[a..b]` = `nextInt(b-a+1)+a`, inclusive.
- Every DOWN also plays sound 6 `event_button_tap2` (TSC:801-803).
- Coins are added to `PlayerData` immediately (`BaseGameCanvas.a(int)`, BaseGameCanvas:231-233). Pearls are added in GCA:265-268. Both are saved on stop.
- "Most expensive" is always strict `>` on `coinCost`, so the first food in list order wins ties.

**Choosing the daily pearl fish** (TSC:1364-1374): at scene build, if `dailyPearlClaim` is true, every sprite spawned glowing is a candidate, and one is chosen uniformly at random → `dailyPearlFishIndex`. It is re-rolled on every scene build until claimed.

**Food reward table** (res/xml/food.xml). All prices are in coins; there is no level requirement; DailyPearlAmount is 1 for every food.

| ID | Name | Cost | Normal min–max | Special min–max | DailyPearlChance |
|---|---|---|---|---|---|
| food01 | Basic Food Pellet | 20 | 1–3 | 1–3 | 0.25 |
| food02 | Fancy Treats | 30 | 1–4 | 1–4 | 0.25 |
| food03 | Organic Morsels | 40 | 2–4 | 2–4 | 0.25 |
| food04–food17 | Marimo, Popcorn, Jelly Beans, Chicken Nuggets, Flavored Ice, Gummy Note, Crystal Pellets, Sesame Balls, Meatballs, Metal Bits, Red Seeds, Paw Cookies, Ectoplasm, Holiday Cookies | 45 | 2–4 | **3–7** | 0.27 |

Only food04–food17 appear in fishopedia `eatsFood` lists, so special returns only ever come from those foods.

### Floating reward text (`showFloatingRewardText`, TSC:1057-1095)
| Property | Coin | Pearl |
|---|---|---|
| String | `+1 coin!` / `+%d coin!` (sic) | `+1 pearl!` / `+%d pearls!` (strings.xml:352-355) |
| Color (RGB) | (1.0, 0.843, 0.0) | (0.853, 0.853, 0.853) |
| Scale | 0.8 → 1.0 | 1.0 → 1.2 |
| Alpha | 1 → 0 | 1 → 0 |
| Y | y → y−8 | y → y−8 |

- All tweens are linear, run in parallel, and last **3.0 s**. The text entity is removed when they finish.
- Blend mode is SRC_ALPHA / ONE_MINUS_SRC_ALPHA.
- The text's **top-left** is at `x = fish.x + depth*(camX - vw/2) + fishW/2`, `y = fish.y - 10`. It is in scene space, drawn in the pellet layer above the fish.
- Font: `fonts/wonkers.ttf`, white, size 24 if `min(sw,sh) >= 480`, else 16 (TSC:706-746).

---

## 3. Touch, feeding, pellets, fish movement, parallax

### 3.1 Touch routing (BaseGameCanvas:82-94, identical in e1ba869:game/BaseGameCanvas.java:68-80)
| Event | Call |
|---|---|
| DOWN | `onTouchFeed(sceneX, sceneY, rawScreenX)` |
| MOVE | `onTouchScroll(rawScreenX)` |
| UP | `onTouchFeedFish(sceneX, sceneY, foodLastFed)` |

`onTouchDown` (TSC:1020-1045) is never called; treat it as dead code.

### 3.2 Double-tap feeding rule (TSC:792-898)
- **DOWN:** if `now - lastTapTime < 500 ms` **and** a food is selected → drop a pellet (`b()`) and set `lastTapTime = 0`. Otherwise → `c()`: set `lastTapTime = now`, store the tap point, and queue **every non-busy fish** for `reactToNearbyTap` (they all swim toward the tap).
  - The first tap therefore always attracts fish, and the second tap within 500 ms drops food. A third tap starts the cycle again.
- DOWN also resets the scroll tracking (`aK=rawX`, `aM=false`, `aN=0`).

**Pellet target selection (`b()`, TSC:806-885).** Use this de-garbled form. JADX lost a `continue`, so the double `i4++` in the source is an artifact.
```
best=-1; bestDist=+inf; t=60.0          # t = travel time, default 60 s
for each fish i not busy:
    off  = fish.depth * (camX - vw/2)
    dist = hypot((tapX - off)/s - fish.x, tapY/s - fish.y)
    if dist < bestDist:
        bestDist = dist; t = dist / (fish.swimSpeed * 2)
        if fish.above or fish.zone < 0.85:  best = i
        else:   # bottom dweller: only if the pellet will reach its zone
            yT = min((sh - fish.h/2)/s, (tapY - fish.h/2)/s + 10*t)
            if yT >= fish.zone * sh / s:  best = i
```
Note that `bestDist` and `t` are updated even when a bottom dweller is rejected. The source does this (TSC:820-838), so a bottom dweller that is nearer than the chosen fish can block farther fish.

- **Pellet slot:** there is a pool of **5** pellets. The first slot that is null or inactive is used. If all 5 are active, nothing is dropped and no fish is dispatched (TSC:850-879).
- **Pellet start position:** `x = (tapX - (camX - vw/2)*depthBest)/s` and `y = tapY/s`, where `depthBest` is the chosen fish's depth, or 0 if there is none. The pellet carries the same parallax depth.
- **Fish target:**
  - `tx = (tapX - depth*(camX - vw/2))/s`
  - `ty = min((sh - fishH/2)/s, (tapY - fishH/2)/s + 10*t)`
- **On the next scene update** (TSC:1153-1186): the pellet runs `drop(t)`. If a fish was assigned, it clears its tweens, runs `swimToFoodPellet(tx, ty, t, pelletW, foodId)`, and the food is recorded as fed (§1.1).

**Pellet fall (`FoodPelletProjectile.drop`).** Use the original, e1ba869:game/x.java:54-69. The working-tree line 57 `if (f < f)` is corrupted.
```
bottom = sh/s;  tb = (bottom - y - h)/10      # time to reach the floor at 10 px/s
D = max(t, rand*3 + 0.5)
if tb < t:   # fish is slower than the floor
    tween over D: y -> bottom - h (linear), then sit still for (t - tb) s, then hide
else:
    tween over D: y -> y + 10*D (linear), then hide
all branches, over D: rotation 0 -> rand*100 deg (quad-out), alpha 1 -> 0.8 (linear), scale 1 -> 1.2
```
"Hide" means moving the pellet to (−100,−100) and marking it inactive. The pellet is **not** removed when the fish arrives; it is purely cosmetic. If no fish is chosen, `t=60`, giving a very slow 60 s fall.

### 3.3 Fish movement (FishSprite; matches e1ba869:game/q.java)

**Per-fish constants**
- `swimSpeed = (1 + (depth-1)*0.25) * maxspeed * K` (FS:40, TSC:1359).
  - `K = 5.0` if `min(sw,sh) >= 480`, else `3.3333333` (TSC:706-746).
  - `maxspeed` is the fishopedia value (1–10).
  - A bottom dweller (depth 0) gets the factor 0.75.
- `zone = tankZonePreferred` and `above = tankZoneAbove`.
- `tankW = sw`, `tankH = sh`, `worldW = vw`. In the started-landscape/now-landscape case `worldW = sw` (TSC:1355-1358).

**Tween `moveTo(target, mult)`** (FS:231-242)
- Duration = `dist / (swimSpeed*mult)` in seconds.
- X uses a **sine-in** ease (`1 - cos(t·π/2)`); Y uses a **sine-out** ease (`sin(t·π/2)`). Both run in parallel and the callback fires on completion.
- The fish faces right when `targetX > x`. The art faces **left**; facing right means a horizontal flip.
- If `targetX == x` exactly, no tween is started and the fish stalls. This is an original quirk.

**Behaviours**

| Behaviour | Trigger | Rule |
|---|---|---|
| `wanderToRandomPoint` (FS:65-89) | After spawn and after every other behaviour | `x = rand*(worldW - w)/s`. If `above`: `y = rand*(tankH*zone - h)/s`; else `y = (rand*(tankH*(1-zone) - h) + tankH*zone)/s`. Speed ×1, then repeat. |
| `reactToNearbyTap(tapX, tapY, camX)` (FS:91-143) | Single tap on water: all non-busy fish | **Leg 1:** move 5–30% (`r*0.25+0.05`, the same r for x and y) of the way from the current position toward the fish's *current* wander target, speed ×1. **Leg 2**, normal fish: go to `nx = (tapX-8+rand*16)/s - depth*(camX - vw/2)`, minus the fish width `w` if the tap is to the right of the fish; `ny = (tapY-4+rand*8)/s`; speed ×1, then wander. **Bottom dweller** (`!above && zone >= 0.85`): if `tapY <= tankH*0.85` it just wanders; otherwise leg 2 uses the same `nx` with `ny = current y`. |
| `fleeHorizontally(dir=rand-0.5)` (FS:145-229) | Tap UP on a non-glowing fish, or shake | `R = 0.375*tankW/s`. If `dir < 0`: `fleeMax = min((worldW-w)/s, x+R)`, `tx = x + rand*(fleeMax-x)`, `fleeMin = max(0, tx-R)`, `nx = tx - rand*(tx-fleeMin)`. Otherwise mirror it: `fleeMin = max(0, x-R)`, `tx = x - rand*(x-fleeMin)`, `fleeMax = min((worldW-w)/s, tx+R)`, `nx = tx + rand*(fleeMax-tx)`. **Y for a bottom dweller:** `ty = ny = y`. **Y otherwise:** `ty = max(-y, -Q) + rand*(maxY-minY) + y`, where `Q = 0.25*tankH/s`, `maxY = min(y+Q, (tankH-h)/s)` and `minY = max(y-Q, 0)`; `ny` is computed the same way from `ty`. Three legs, all at speed **×4**: (1) `(tx,ty)`; (2) `(nx,ny)` plus a newly computed third point. For the third point, if facing left: `fleeMin = max(0, tx-0.375*tankW/s)` and `nx = tx - rand*(tx-fleeMin)`; else `nx = tx + rand*(min((worldW-w)/s, tx+0.375*tankW) - tx)`. Y uses the same formula **without `/s`**, an original bug that only matters when s≠1. (3) Go there, then wander. `isFleeingFromTap` stays true until the end. |
| `swimToFoodPellet(tx, ty, t, pw, food)` (FS:244-286) | A pellet was assigned | `isBusy = true`. Going right: `xEnd = tx - 0.75*w + 0.2*pw`. Going left: `xEnd = tx - 0.25*w + 0.8*pw`. `yEnd = ty`. Duration `t` (the same time as the pellet). On arrival `isBusy = false`; then `startleAndFlee` if `food ∈ eatsFood`, otherwise wander. |
| `startleAndFlee` (FS:288-328) | The fish ate a favourite food | `isStartled = true`, which runs the same dim pulse as glow (§1.4). Move to a random wander point at speed ×1. Alongside it runs a no-op alpha tween (1→1) of `min(dur, 2.2)` s; when that ends, `isStartled = false`, the color resets unless the fish is glowing, and the fish wanders. |

**Animation** (TiledAnimatedSprite; original e1ba869:game/am.java)
- Each fish PNG is a 3×1 strip. The animation **ping-pongs 0,1,2,1** and loops forever.
- Every frame lasts the same `320 + rand*60` ms. The value is set per fish at scene build (TSC:1231) and re-rolled on every flee (TSC:1212).
- Working-tree TiledAnimatedSprite:76 (`IS_HONEYCOMB ? -1 : 0`) is corrupted. The original is `a(j, true)` → loop −1, i.e. infinite.

### 3.4 World, camera, parallax (TSC:245-273, 1254-1324; ParallaxLayer; TiledAnimatedSprite:116-124)

**World and touch scale**

| Quantity | Value |
|---|---|
| `vw` (virtual world width) | Portrait: `max(sw,sh) * sh / sw`. Landscape: `max(sw,sh)`, i.e. no horizontal scroll. Example: 480×800 portrait gives vw = 1333.3. |
| Camera | Size sw×sh, start center X = `vw/2` (`centerCamera`, TSC:916-918, 1245). Y is fixed. |
| `s` (touchScale) | Portrait with `densityDpi > 320`: 2.0. Portrait otherwise: 1.0. Landscape: 0.75. If the orientation changed after start, `sx *= sw/sh` and `sy *= sh/sw`. The scene is scaled by `s`. |

**Fish depth and on-screen position**
- Fish `depth = 1 + parallaxLayer*0.4`, with `parallaxLayer = 5 - parallaxHome`. This gives depths 1.0–2.6 (parallaxHome 5 → 1.0, parallaxHome 1 → 2.6).
- **Bottom dwellers** (`zone >= 0.85 && !above`) have depth **0** (TSC:1336-1340).
- The fish draw offset applies **only in portrait**: `glTranslate((camX - vw/2)*depth)` inside the scaled scene.
- On-screen X = `s*(x + depth*(camX - vw/2)) - (camX - sw/2)`. So as the camera moves:
  - depth 0 moves with the world (and the front background);
  - depth 1 stays fixed on screen;
  - depth > 1 moves by `(depth-1)` times the camera delta in the **opposite** direction to world content.
- This is derived from the GL transform order. It is consistent with the hit-test compensation `x - depth*(camX-vw/2)*s` (TSC:948). The pellet code divides the offset by `s` instead (TSC:820, 857, 881); that is an inconsistency only when s≠1.

**Background layers**
- Drawn in **screen space**, tiled horizontally, scaled by `s`, behind all fish.

| Layer | File | Factor | Effective screen shift | y position |
|---|---|---|---|---|
| far | `_top` (512×125 for tank01) | 0 | none | `-H*(1-s)/2` |
| mid | `_mid` (512×254) | 1/6 | `0.5*(vw/2 - camX)` | `sh - H*(1-(1-s)/2)` (bottom-aligned when s=1) |
| near | `_front` (512×123) | 1/3 | `1.0*(vw/2 - camX)` | `sh - H*(1-(1-s)/2)` |

- The ParallaxScroller multiplier is **3.0** (TSC:1322), so the effective shift is factor × 3.
- Each layer's offset is `((vw/2 - camX)*factor*3) % tileW`. The tiles then repeat across the camera width. The offset is applied only in portrait (ParallaxLayer:45-49).
- The clear colour is the background's `bgColor`, default `2a6ab4` (TSC:28, 432-452).

**Draw order:** clear color → far → mid → near → fish (layers 0→4 in that order, so parallaxHome 1 is in front) → pellets and floating text → HUD (TSC:1218-1245).

### 3.5 Scrolling (`onTouchScroll`, TSC:900-914)
- `delta = rawX - lastRawX`. If `aN >= 6` or `|delta| > 10` → `aM = true`, and UP will not tap fish.
- Proposed `camX = camX - delta`. If it falls outside `[sw/2, vw - sw/2]`, the move is **rejected**: the camera keeps its old position rather than being clamped to the edge.
- `aN++` whenever `|delta| >= 1`.

---

## 4. Spawning (TSC:530-574, 1326-1387; identical to e1ba869:game/l.java:980-1046)
- Fish are spawned per tank entry `{fishId: count}`. They are grouped into `fishSlotsByLayer[parallaxLayer]` and spawned from layer 0 to 4.
- An unknown fish ID becomes the `anthias01` definition with `silhouette.png` on layer 0. Extra unknowns add to its count.
- `texW` and `texH` are the size of the whole 3-frame strip.
- **Spawn X** (pre-scale): `rand*(sw - texW/10) + vw/2 - sw/2`, i.e. inside the initially visible screen. Then `/s`.
- **Spawn Y:** if `above`: `rand*(sh*zone - texH)`; else `rand*(sh*(1-zone) - texH) + sh*zone`. Then `/s`.
- **Speed:** `maxspeed * K`, then the depth factor (§3.3).
- **Glow:** per §1.3. Daily pearl candidates per §2.
- All fish then `wanderToRandomPoint()` and start animating.

---

## 5. HUD (own tank)
All HUD elements are in camera/screen space and unscaled. The font is wonkers.ttf at size `F = 24` (if `min(sw,sh) >= 480`) or 16. The label offset is `an = 25` (≥480), 16 (≥320), or 15. Icon sizes: back 80×60, star 83×78, coin 30×39, pearl 37×36, buttons 84×78 (gfx/HUD).

**Top bar** (`p()`, TSC:1571-1604)

| Element | Position |
|---|---|
| Back arrow | (22, 19). Tap → finish. |
| Level star | (14 + backW + 10, 6) = (104, 6). Text `level+1` centered in the star. |
| Pearl icon | x = `sw - 14 - 100 - pearlTextW`, y = 19. Text at `iconX + iconW + 5`, y = 29.5. |
| Coin icon | x = `pearlIconX - coinTextW - coinIconW - 15`, y = 19. Text at `iconX + iconW + 5`, y = 29.5. |

Texts are left-aligned with a maximum of 6 chars. Their widths are measured from the initial string.

**Own-tank buttons** (`e(showWallpaper)`, TSC:1408-1493)
`btnW,btnH` = the storage icon size (84×78). Each label's top-left Y is `btn.y + btn.h - an`, and it is centered horizontally on its button.

| Button (icon) | Position | Label | Action |
|---|---|---|---|
| Store (`icon_tank_shop`) | (14, sh - btnH - 14) | STORE | open Tank Shop |
| Storage (`icon_storage`) | (sw - btnW - 22, sh - btnH - 14) | STORAGE | open ManageTank |
| Share (`icon_camera`) | (14, backH + 29) = (14, 89) | SHARE | screenshot → share (online, skip) |
| Wallpaper (`icon_wallpaper`) | ((sw - btnW)/2, 89) | WALLPAPER | live-wallpaper chooser. Shown only when `hudMode==1` (device has a live wallpaper picker) and not Kindle (GCA:86-96). |
| Message (`icon_message`) | (sw - btnW - 22, 89) | MESSAGE | tank wall (online, skip) |

Desktop recommendation: use hudMode 2 (no wallpaper button). SHARE and MESSAGE are online-only.

---

## 6. Storage / ManageTank (MTA, MTFA)
| Rule | Detail | Cite |
|---|---|---|
| Inventory model | `fishOwned{id:n}` holds all owned fish. The tank map `{id:n}` is a **subset** of it, so storage count = owned − in tank. | MTFA:117-124 |
| Capacity | `contentsSize` is the sum of fishopedia `size` (1–5) over the fish in the tank. It is **not** a fish count. `maxTank` starts at 20; `getMaxTank() = min(maxTank, 50)`. | PD:820-851, PD:441 |
| Move to tank (id 3000) | Allowed if `contentsSize + size <= getMaxTank()` **and** in-tank < owned. Then `addFishToTank(id, 1, size)` (also checks raw `maxTank`), sound 25. If it doesn't fit and a storage copy exists: dialog 2 "NOT ENOUGH ROOM!" (`managetank_noroom_copy_default`, or `_maxed` at 50). Otherwise sound 6. | MTFA:95-140, PD:832-847 |
| Move to storage (id 3008) | If the fish is in the tank: `removeFishFromTank(id, size)`, which also removes one glow, then sound 26. | MTFA:141-170, PD:967-984 |
| Sell (id 1051) | Requires owning the fish. Rare or legendary fish (case-insensitive) first show the "ARE YOU SURE?" dialog. Selling takes the storage copy first; it removes from the tank only when every copy is in the tank. `coins += sellValue`, `lifetimeFishSold++`, sound 11, then the achievement check. | MTFA:171-190, MTA:336-362, PD:940-951 |
| Sell value (`FishDefinition.a()`) | common 1, uncommon 5, rare 25, gift 0, anything else 75 (legendary, including "Legendary"). | FishDefinition:29-40 = e1ba869:game/v.java:31-45 |
| Empty tank | Confirm dialog, then `clearTank()`: the tank map is cleared and all glow is removed. | MTA:377-400, PD:602-607 |
| Sort button | Cycles 0..3: name comparator ("Rarity ⇩"), rarity ("Rarity ⇧"), rarity ("ABC ⇩"), category ("ABC ⇧"). The labels and comparators are mismatched in the original. | MTA:245-262 |
| Fill text | "Your tank is %d/%d full." plus a progress bar showing size/max. | MTA:225-234 |

---

## 7. Tank store (TSA; tankstore.xml, food.xml)
- **Tabs:** TANK (backgrounds and upgrades) and FOOD. The first time FOOD is opened, tutorial tip 17 is shown (TSA:364-376).
- **Purchase flow (all items):**
  - If `levelRequired > level+1` → "LEVEL TOO LOW!" (backgrounds only; food has no level field).
  - Else if the price exceeds the matching currency → "You do not have enough %s!".
  - Else a confirm dialog "Buy %1$s for %2$d %3$s?". Yes → deduct the currency, sound 10 (TSA:288-315, 332-355, 469-552).
- **Tank upgrades** (`type=tank_upgrade`): the list shows only the one upgrade whose name contains `maxTank+5`, or "(50)" once maxed (TSA:168-189). Buying it: `unlockTankUpgrade(id)`, `maxTank += 5`, `tankUpgradesBought++`.
  - Original guard: `if (paid && !unlocked)` (e1ba869:activity/TankShopActivity.java:500). Working-tree TSA:506 (`PlatformUtil.IS_HONEYCOMB_OR_NEWER && …`) is corrupted.

| id | Name (new max) | Cost |
|---|---|---|
| tank_upgrade01 | Bigger Size (25) | 500 coins |
| tank_upgrade02 | Bigger Size (30) | 10 pearls |
| tank_upgrade03 | Bigger Size (35) | 10 pearls |
| tank_upgrade04 | Bigger Size (40) | 10 pearls |
| tank_upgrade05 | Bigger Size (45) | 15 pearls |
| tank_upgrade06 | Bigger Size (50) | 20 pearls |

- **Backgrounds:**
  - Owned backgrounds are stored in the unlocked-upgrades list. `tank_background01` is unlocked by default (PD:443-444).
  - Tapping an owned row (id 3000) selects it. Buying a background selects it immediately and increments `tankBackgroundsBought`.
  - Prices: background01 is free (L1). 05: 500c (L5). 02: 1000c (L10). 10: 1500c (L15). 09: 2000c (L20). 11: 2500c (L25). 13: 5000c (L30). 03, 04, 06, 07, 08, 12, 14, 15, 16: 10 pearls each (L1).
- **Sort order:** upgrades → additional_tank (none exist in the XML) → backgrounds. Within each group, coins sort before pearls, then by ascending cost (TankBackgroundDefinition:28-53). Food sorts coins-first, then by cost (FishFoodItem:47-55).
- **Food:** see the §2 table. A purchase allows feeding with that food until the next rollover (§1.1).
- **Starting currency:** `coins=0`, `pearls=5`, `maxTank=20` (PD:436-442).
- Server "sale" prices are online-only; skip them.

---

## 8. Shake (TSC:1621-1648, BaseGameCanvas:119-124)
- The listener uses sensor **type 2 = TYPE_MAGNETIC_FIELD**, not the accelerometer. Samples are taken at most once every 100 ms.
- `speed = |Δx+Δy+Δz| / dt_ms * 10000`. If `speed > 1000`, every fish that is not already fleeing runs `fleeHorizontally(rand-0.5)` with a new frame time of 320–380 ms.
- Desktop equivalent: optional. For example, a "shake" key or a fast mouse shake could queue the same flee for all non-fleeing fish.

## 9. Online-only (skip)
- Friend tanks and the friend-tank gift chest: `FishFoodSprite`, `enableDailyPearlChest`, which gives 1–10 coins and bobs ±(5–25) px at `d/5` s per leg, with a 0.7/s pulse (TSC:933-944, 1565-1569, FriendTankActivity:51).
- Gifts, add-friend and next-tank buttons, the tank wall / MESSAGE, SHARE (screenshot upload), live wallpaper, server sale prices, server time check and anti-cheat, and multiple tanks (`additional_tank`; no such items exist in tankstore.xml).

## 10. Unrecoverable or uncertain
- **`TSA` food-purchase confirm (dialog 4, AnonymousClass6):** this was undecompiled in the original (e1ba869:activity/TankShopActivity.java:567). The working-tree body (TSA:562-635) was reconstructed by analogy with dialog 1. The deduct → `addPurchasedFood` → `setCurrentFood` behaviour is consistent with the other call sites, but it cannot be verified byte-for-byte.
- **`GCA.onResume`:** the original is smali only. The control flow shown in it (the 1 h gate plus the date check) matches the reconstruction.
- **Parallax direction for depth > 1:** this is derived from the GL matrix order and could not be checked against a running build.
- **Glow brightness:** the exact appearance depends on GLES1 color clamping. A dim-pulse is assumed.
- **Fish x on pellet tap when s≠1:** the original code is internally inconsistent here (§3.4).

# Aqua Pets 1.3.22 — Progression & Fishing Spec (extracted from decompiled Java)

Sources (paths relative to `app/src/main/java/com/bionicpanda/aquapets/`):
- **PD** = `game/PlayerData.java`, **GMM** = `activity/GameMainMenuActivity.java`, **BPA** = `utilities/BPApplication.java`
- **ORIG** = the untouched JADX output in git commit `e1ba869` (`git show e1ba869:app/src/main/java/com/bionicpanda/aquapets/activity/GameMainMenuActivity.java`). The working-tree GMM has had robustness edits made to it (fallback fish, a one-shot animation timer, time-of-day loot). Where they differ, **ORIG wins** and the difference is noted.
- XML data: `app/src/main/res/xml/*.xml`. Strings: `res/values/strings.xml`.
- JADX/Java were **not available** on this host, so nothing was re-decompiled. Every method this spec needs was already decompiled. The XP table is a plain static initializer (PD:240-271), so no recovery was needed.

Conventions: `level` is **0-based internally**. The UI shows `level+1` (GMM:1241, 2031). One "tick" = 1 s Handler post.

---

## 1. New-player defaults (`PlayerData()` → `setDefaults()`, PD:373-470)

| Field | Value | Cite |
|---|---|---|
| coins | 0 | PD:436 |
| pearls | 5 | PD:437 |
| level / experience | 0 / 0 (shows "Level 1") | PD:458, int default |
| energy | 30 (= maxEnergy at level 0) | PD:463 |
| luck / luckyCastsLeft / luckTimeCutoff | 0 / 0 / 0 | PD:462, 465 |
| maxTank | 20 (`MAX_TANK_START`); hard cap 50 via `getMaxTank()` | PD:96, 442, 850 |
| currentRod | `rod_icon_wood` (unlocked) | PD:44, 438-441 |
| currentBait | `bait_icon_bug01`, quantity **10** | PD:43, 439, 448 |
| lastBaitAwarded / lastEnergyAwarded | now | PD:449, 464 |
| tanks | 1 tank, background `tank_background01` (also unlocked as tank upgrade), **empty, no fish** | PD:418-422, 443-444 |
| currentFishFood | "" (none) | PD:440 |
| fish inventory / unlocks / achievements / categories | empty | PD:403-409 |
| playerTutorialState | 0 | PD:389 |
| tipLastDisplayed | 0, so the daily tip shows on the first resume | PD:447 |
| music/sound/vibration | on | PD:450-453 |

---

## 2. XP and levels

### XP_TO_NEXT_LEVEL (PD:141, 240-269), indexed by internal level

| internal level | shown level | XP needed |
|---|---|---|
| 0, 1 | 1, 2 | 5 |
| 2 | 3 | 15 |
| 3, 4, 5 | 4-6 | 25 |
| 6, 7 | 7-8 | 30 |
| 8 | 9 | 40 |
| 9 | 10 | 100 |
| 10-99 | 11-100 | `(i/10)*100` (int division): 10-19→100, 20-29→200, … 90-99→900 |

Total XP to reach internal level 99 (shown 100) = 44,400.

### XP per catch (GMM:1814-1822)
common +1, uncommon +2, rare +3, legendary +4. XP is only given on a successful landing. Nothing else gives XP.

### Level-up check: `aG()`, runs when **any** dialog is dismissed and in `onResume` (GMM:2073-2157, 2301, 1328)
Priority chain. Only **one** item fires per call (it is an else-if chain):
1. Category (collection) achievement completed → dialog 37
2. else if `level < 99 && experience >= XP[level] && level < 100` → `aF()` level-up (GMM:2086)
3. else if `level >= 99 && level < 99 + FriendList.b() && level < 998 && experience >= (level/10)*100` → `aF()` (GMM:2088). `FriendList.b()` = friend count (`game/FriendList.java:20`). **Offline it is 0, so the hard cap is internal level 99 (shown 100).** XP keeps accumulating past that; the bar max is 900.
4. else player achievement → dialog 3
5. else current non-default bait is exhausted → dialog 5 and switch to default bait
6. tutorials, luck dialog 13, no-pearls dialog 14, max-level label, rate/review/FB prompts (online/store, skip), server events (online, skip)

### `aF()` level-up effects (GMM:2028-2071)
- `experience = 0`. **Excess XP is discarded.**
- `level++`
- `aH()`: `fillEnergy()` sets energy to the **new** maxEnergy, and the energy timer stops (GMM:2160-2168)
- sound 12, dialog **4**: title "CONGRATULATIONS!", text "You're now level %d!" with `level+1`, icon `icon_level_star` (GMM:2403)
- **No coins or pearls, and no maxTank change.** Rods/baits have `requiredLevel` gates enforced in the shops.
- Max-level label shows when `level >= 99+friends || level >= 998` (GMM:1301, 2131).
- Online/3rd-party side effects to skip: Tapjoy at level 2, nGage `levelUp`, Flurry, ask-for-rate (level≥9), review (≥14), FB like (≥2).

### maxEnergy
`maxEnergy() = level + 30` (PD:317-319), i.e. shown level + 29.

---

## 3. Energy

| Item | Value | Cite |
|---|---|---|
| Start | 30 | PD:54, 463 |
| Max | `level + 30` | PD:318 |
| Regen | +1 every 300 s (`ENERGY_AWARDED_INCREMENT=300000`, `ENERGY_AWARD_STEP=1`), capped at max | PD:51-53, 305-307 |
| Cost | −1 per cast, charged when the cast **lands** (end of throw animation), not at the first tap | GMM:1354 |
| Check | at the idle tap: `energy <= 0` → dialog 12 | GMM:1648-1650 |

Timer behaviour:
- Runnable `bn` (GMM:264-282): ticks 1/s, `bk++`. At `bk >= 300` it adds 1 energy, sets `lastEnergyAwarded = now` and `bk -= 300`. If energy is now max, the timer hides and stops. The label is `"More in %02d:%02d"` with `4-bk/60`, `59-bk%60`.
- On load (`postProcessSave`, PD:290-303): `n = floor((now-lastEnergyAwarded)/300000)`. If `n>0`: add n and set `lastEnergyAwarded = now`. **The remainder is dropped.**
- `onResume` (GMM:1267-1284): same catch-up using `bk/300`, keeping the remainder in `bk`. Starts the timer if not max.
- The cast while energy is full starts the timer: `bk=0`, `lastEnergyAwarded=now` (GMM:1357-1363).
- Pause/stop removes all timers (GMM:3472-3477).

At 0 energy, dialog **12** (GMM:2484-2515): title "OUT OF ENERGY!", text "You've run out of energy! You can wait until it recharges, or you can refill your energy for one pearl. Would you like to refill your energy now?". It has Yes/No buttons.
- Yes: if `pearls >= 1`: pearls −1 and full refill via `aH()`.
- Yes with no pearls: sets `bA`. On dismiss, `aG` shows dialog 14 "You do not have enough pearls!" / "Get more pearls!". That sets `by`, and the next dismiss opens the currency shop (IAP, online, skip).
- The dialog also resets the fishing state (`ay=0`).

---

## 4. Default-bait regeneration and bait use

| Item | Value | Cite |
|---|---|---|
| Regen | +1 `bait_icon_bug01` every 300 s (`BAIT_AWARDED_INCREMENT`) | PD:31-32 |
| Cap | `MAX_DEFAULT_BAIT=10`; `addBaitToInventory` clamps the default bait to 10 for **all** sources | PD:93, 762-776 |
| Load catch-up | `floor((now-lastBaitAwarded)/300000)` added, then `lastBaitAwarded=now` (remainder dropped) | PD:293-298 |
| Timer `bm` | 1/s, `bj++`. At ≥300: +1 bait, `lastBaitAwarded=now`, `bj-=300`. Stops when the default bait is current and qty ≥10. Label `"%d:%02d"` with `4-bj/60`, `59-bj%60` | GMM:244-263 |
| Timer runs | only when the current bait is the default bait and qty <10 (onResume GMM:1259-1266). The load-time catch-up applies regardless of the selected bait | |
| Use | −1 of the **current** bait (any type) when the cast lands (`aD` case 1) | GMM:1353 |
| Restart | casting with default bait at ≥10 restarts the timer at 4:59 and sets `lastBaitAwarded=now` | GMM:1347-1352 |
| Default bait at 0 | idle tap → dialog **7**: "OUT OF BAIT!" / "You've run out of black bugs! Wait until you find more, or buy different bait at the bait shop.\nWould you like to go to the bait store now?" Yes opens the Bait shop | GMM:1645-1647, 2419-2439 |
| Purchased bait at 0 | `isBaitUnlocked` is false, so on the next dialog dismiss `aG` shows dialog **5**: "OUT OF BAIT!" / "You've run out of %ss! Buy or select a new bait, or just use %ss." (current bait name, default bait name). `currentBait = DEFAULT_BAIT`, and its dismiss opens the Bait shop (`bw`) | GMM:2104-2107, 2406-2410, 2297-2299 |

---

## 5. Luck

| Item | Value | Cite |
|---|---|---|
| Bar | `luck`, max 10, persisted | GMM:1052-1053 |
| Increment | `e()`: on every **successful landing**, if `luckyCastsLeft <= 0 && !aI`, then `luck++` | GMM:1845-1853, 1828 |
| Trigger | when `luck >= 10`, `f()` sets `luckyCastsLeft = 1`, shows the shining luck icon and sets `bz`. On the next dismiss, `aG` shows dialog **13** "YOU ARE LUCKY!" / "You have successfully caught something 10 times in a row! We'll add a secret rarity bonus to your next cast!" | GMM:1855-1870, 2123-2126 |
| Reset `d()` | `luck = 0` on: too-early tap (dialog 0), pull fail (dialog 1), bite timeout (dialog 6) | GMM:1720, 1832, 1377 |
| Lucky cast | at the throw tap, if `luckyCastsLeft > 0` then `W += currentBait.luckBonus` and `luckyCastsLeft--`. If it reaches 0, `aI = true`. Used up even if the cast later fails | GMM:1702-1709 |
| After lucky cast | on the next dialog dismiss with `aI`: `d()` (luck=0), icon reset, `aI=false`. `luck` stays at 10 between the trigger and this point. While `aI` is set, `e()` does not increment | GMM:2290-2296 |
| Flags `aw`/`ax` | `static false` and **never set true** anywhere (ORIG:157-158). So the 15-min expiry (`PAID_APP_TIME=900000`, `bl=900`, runnable `bo`) and the "1/1" counter are **dead code**. A lucky cast never expires | GMM:166-167, 1861-1867 |

Bait `luckBonus` (baits.xml): bug01 100, bug02 25, bug03 30, worm01 50, worm02 80, pellet01-03 60, pellet04 100.

---

## 6. Fishing state machine

Statics: `ay` = input state, `av` = current fisherman animation index, `W` = rarity bonus.

### Fisherman animations (`GameMainMenuAnimationSetupTask.java`)

| av | anim | frames × ms | loop | total |
|---|---|---|---|---|
| 0 | idle | 9 × 500 | loop | 4500 |
| 1 | throwing | 11 × 80 | one-shot | **880 ms** |
| 2 | waiting | 5 × 200 | loop | 1000 |
| 3 | nibble | 5 × 100 | one-shot | **500 ms** |
| 4 | bite | (5 frames ×4) = 20 × 100 | one-shot | **2000 ms** |
| 5 | pulling | 8 × 100 | loop | 800 |

`LoopingAnimationDrawable` (ORIG `a/a.java`) schedules runnable `bt` → `aD()` once the last frame has played for its duration, i.e. about one full pass after `start()`. `aD()` (GMM:1337-1381):
- av 1 (throw done): cast lands (see below)
- av 3 (nibble done): back to waiting `a(2)`
- av 4 (bite anim finished untapped): `d()`, dialog 6
- others: nothing

The working tree's extra `postDelayed(bt, total+50)` in `a(int)` (GMM:1905-1913) is a port shim; ORIG `a(int)` only swaps the animation.

### States and taps (`onClick` GMM:1570-1838; ORIG:1457-1715)

Tap target: the game bar or the fisherman. Any view that isn't a menu button counts as a fishing tap. Taps are ignored until the animations have loaded (`ao`).

| ay | meaning | tap effect |
|---|---|---|
| 0 | idle "TAP TO START" | Checks dialog 7 (default bait 0), then dialog 12 (energy ≤0). Otherwise `ay=1`, show the throw meter, duration `D = (meterSpeed>>1) - rand[0, meterVariance)`, start it, text "HIT THE TARGET!" (GMM:1652-1662) |
| 1 | throw meter running | Read angle `a`, `W=0`, grade the cast (table below), apply luck, `g()`: av0→pick fish `c()`, `a(1)` throw anim. Sound 28, freeze the meter, `ay=2` (GMM:1666-1714) |
| 2 | throw anim / pull resolved | no-op |
| 3 | waiting for bite (includes nibbles) | cancel pending nibble/bite, `d()`, sound 7, dialog **0** (GMM:1715-1723) |
| 4 | never assigned (shares the case with 3) | — |
| 5 | bite active | `g()`: av4 → `a(5)` pulling, `ay=6`, show the pull meter, duration `P = (meterSpeed>>1) - rand[0, meterVariance>>1) - {legendary 150, rare 100, uncommon 50, common 0}`. Text by rarity: legendary "WHAT IS THAT?!", rare "THIS ONE FEELS SPECIAL!", uncommon "THIS ONE LOOKS DIFFERENT!", common "DON'T LET IT GET AWAY!" (GMM:1724-1760) |
| 6 | pull meter running | freeze, sound 27, `ay=2`. If `abs(angle) >= 165`: success (§7). Else `System.gc`, sound 7, `d()`, dialog **1**. Stop the pulling anim (GMM:1761-1835) |

### Cast landing (`aD` av==1, GMM:1341-1372)
1. Hide the throw meter, `a(2)` waiting, text "WAIT FOR A BITE!", `ay=3`.
2. Use 1 current bait and 1 energy, and start the regen timers (§3, §4).
3. `n = rand.nextInt(3)` nibbles (0-2). Cumulative `t += 1000 + nextInt(1500)` for each nibble. Each nibble runs `bp`: `a(3)` + sound 26. `ay` stays 3, so tapping during a nibble = TOO EARLY.
4. Bite `bq` at `t + 1000 + nextInt(1500)` ms: `ay=5`, sound 25, `a(4)`, text "TAP TO HOOK THE FISH!", 500 ms vibration.

So the bite comes 1.0–2.5 s after landing with 0 nibbles, and up to ≈7.5 s with 2 nibbles.

**Bite window** = the bite animation length, **≈2000 ms**. Untapped, `aD` case 4 shows dialog 6.

### Meters (`animation/PausableRotateAnimation`, ORIG `a/b.java`)
- They are `RotateAnimation`s with `REPEAT_MODE=REVERSE` and infinite repeats. **No interpolator is set, so Android's default AccelerateDecelerate applies**: `frac = 0.5 - 0.5·cos(π·t)`. `a()` returns the current angle and `c()` freezes it.
- Throw meter (`C`): 0° → +180° (pivot x=1.0, y=0.5). `D` is the duration of one sweep. Wood rod: 2000>>1 = 1000 − [0,200) ms.
- Pull meter (`M`): 0° → **−180°** (pivot x=0.0, y=0.5).

Throw grading (GMM:1670-1701), where `m` = rod `maxBonus`:

| angle a | grade | sound | W bonus | text |
|---|---|---|---|---|
| ≥ 175 | PERFECT | 24 | m | "PERFECT! +%s RARITY!" |
| > 160 | EXCELLENT | 23 | (m·2)/3 (int) | "EXCELLENT! …" |
| > 125 | GREAT | 22 | m/3 (int) | "GREAT! …" |
| else | GOOD | 21 | 0 | "GOOD! " |

The bonus suffix only shows if W>0. The lucky bonus is added after the text is set.

Derived (from the interpolator): in normalized time per sweep, PERFECT means t ≥ 0.893, EXCELLENT t ≥ 0.784, GREAT t ≥ 0.627, near the 180° end.

Pull success: `abs(angle) >= 165`, i.e. the last ≈18.6% of each sweep toward −180° (t ≥ 0.8136), ≈37% of a full back-and-forth cycle. The "quality" sounds 13-16 test **positive** angles (`>=180`, `>170`, `>160`, `>137`) on a negative angle, so they **never play** in the original. Reproduce that silently.

### Rarity roll `c()` (GMM:1397-1463; ORIG:1381-1440)
Bait rates (baits.xml): `C=rateCommon, U=rateUncommon, R=rateRare, L=rateLegendary`, total `T=C+U+R+L` (=1000 for all baits).

```
roll = nextInt(T) + W
if roll < C                      -> common
elif roll < C+U   or R == 0      -> uncommon
elif roll < C+U+R or L == 0      -> rare
elif roll < T + W                -> legendary   (always true)
downgrade: legendary & L<=0 -> rare; rare & R<=0 -> uncommon; uncommon & U<=0 -> common
```

Then the candidate list = fish in the current loot table whose `rarity` matches. If it is empty, step down legendary→rare→uncommon→common. The pick is uniform `nextInt(size)`. ORIG returns `null` if even common is empty (crash, ORIG:1429). The working tree falls back to `anthias01`. Not reachable with the shipped tables.

W = cast bonus + lucky bonus. Example, black bug (900/100/0/0): P(uncommon) = (100+W)/1000, otherwise common. Rare/legendary are impossible.

### Bait table (baits.xml)

| id | name | lvl | cost | qty | C/U/R/L | luck |
|---|---|---|---|---|---|---|
| bait_icon_bug01 | black bug | 1 | 15 coins | 0 (default, regen) | 900/100/0/0 | 100 |
| bait_icon_bug02 | yellow bug | 1 | 20 coins | 10 | 800/195/5/0 | 25 |
| bait_icon_bug03 | green bug | 3 | 25 coins | 10 | 700/285/15/0 | 30 |
| bait_icon_worm01 | orange worm | 6 | 35 coins | 10 | 600/370/30/0 | 50 |
| bait_icon_worm02 | spotted worm | 10 | 45 coins | 10 | 520/430/50/0 | 80 |
| bait_icon_pellet01 | blue glowing pellet | 1 | 2 pearls | 10 | 300/400/200/100 | 60 |
| bait_icon_pellet02 | red glowing pellet | 1 | 3 pearls | 10 | 250/300/250/200 | 60 |
| bait_icon_pellet03 | rainbow glowing pellet | 1 | 4 pearls | 10 | 200/200/300/300 | 60 |
| bait_icon_pellet04 | platinum glowing pellet | 1 | 5 pearls | 10 | 50/100/450/400 | 100 |

### Rod table (rods.xml): meterSpeed / meterVariance / maxBonus / loot table

| rod | spd | var | maxBonus | lvl | cost | loot |
|---|---|---|---|---|---|---|
| rod_icon_wood | 2000 | 200 | 0 | 1 | 0 c | loot_rod_01 |
| rod_icon_red | 1900 | 200 | 10 | 2 | 25 c | 02 |
| rod_icon_blue | 1800 | 200 | 10 | 5 | 100 c | 03 |
| rod_icon_purple | 1700 | 200 | 10 | 10 | 250 c | 04 |
| rod_icon_bamboo | 1600 | 200 | 10 | 15 | 500 c | 05 |
| rod_icon_spoon | 1600 | 200 | 10 | 20 | 750 c | 06 |
| rod_icon_snowflake | 1600 | 200 | 10 | 25 | 1000 c | 10 |
| rod_icon_bone | 1600 | 200 | 10 | 30 | 1500 c | 12 |
| rod_icon_vine | 1500 | 200 | 15 | 35 | 4000 c | 15 |
| furry/wand/key02/musicnote/golf/antenna/catteaser/scarybranch/candycane/sniper | 1500 | 200 | 15 | 1 | 10 p (sniper 5 p) | 07/08/09/11/13/14/16/17/18/21 |
| rod_icon_skeleton | 1700 | 200 | 15 | 1 | 5 p | 19 |
| rod_icon_green | 1700 | 200 | 15 | 1 | 2 p | 20 |

### Loot table and time of day
- ORIG `onResume` loads **`currentRod.lootTablesMorning[0].id` always** (ORIG:1214), then resets `aH="morning"` before `h()`. Weights are parsed but never used.
- The working tree picks by time of day (BPA:392-432). That has no effect, because every rod lists the **same single table** in all four time slots (rods.xml, verified).
- **Time of day does not affect catches.** It only changes the background (§10).
- Trim whitespace from the XML ids.

### Fail dialogs
- 0 "TOO EARLY!" / "That was just a nibble! Wait until you really feel a tug!" (GMM:2335-2342)
- 1 "ALMOST!" / "Don't worry! Try again!" (GMM:2343-2346)
- 6 "IT GOT AWAY!" / "You need to tap the screen sooner after you feel a bite!" (GMM:2411-2418)

All use the `icon_character_crying` icon.

Any dialog dismiss/cancel runs `aI()` → `aG()` then `j()`: `ay=0`, idle anim, meters hidden/reset, "TAP TO START", and the background re-check (GMM:2279-2304, 2007-2026). Leaving the screen (`onPause`) also runs `i()`, which resets to idle. Bait/energy already spent are not refunded (GMM:3469-3471).

### Non-fish catches
**Fishing can only yield fish.** `FishingCatchState`/`FishingRodState {UNKNOWN,BAIT,FISH,PEARL,COIN}` are **gift items** (gifts.xml via `BPApplication.v()`). They are granted only by server gift/refund events (GMM:3547-3568, dialogs 28/29). Online-only, skip.

---

## 7. Successful catch (GMM:1774-1828; ORIG:1650-1704)

Order of operations:
1. Rarity sound: 17 common / 18 uncommon / 19 rare / 20 legendary.
2. Dialog: **2** (catch), or **21** (brag) for rare/legendary once per calendar day. Brag is social: skip it and show dialog 2.
3. `addFishToInventory(id, dataTags)` (PD:895-908):
   - `fishOwned[id]++` (owned total = storage+tank)
   - `incrementFishTypes(tags)`: `fishOfType[tag]++` for each tag
   - `unlockFish`: `fishUnlocked[id]++`, which is the "times caught" count. On the first catch of that id, `distinctFishOfType[tag]++`.
   - `schoolMateIds` is a misnomer for the fishopedia `<data>` field: comma-separated type tags (e.g. `supernatural`) used by the type achievements.
4. `incrementFishRarity(rarity)`: `lifetime{Common,Uncommon,Rare,Legendary}FishCaught++` and `lifetimeFishCaught++` (PD:663-674).
5. XP +1/+2/+3/+4 (§2).
6. If `tankContentsSize + fish.size <= maxTank` → `addFishToTank(id,1,size)` (tank contents use the fish `size` units). Otherwise it just stays in storage. There is no other penalty (GMM:1824-1827).
7. `e()` luck++.
8. **No coins or pearls per catch.**

Catch dialog **2** (GMM:2347-2397, prepare 3083-3130):

| Part | Content |
|---|---|
| Title by rarity | common "GOOD CATCH!" (white `#FFFFFFFF`); uncommon "GREAT CATCH!" (`#FFB4D8A3`); rare "EXCELLENT CATCH!" (`#FF6F68AF`); legendary "AMAZING CATCH!" (`#FFEAC344`). The colour is applied to the fish-name line |
| Name | fish name |
| "NEW" badge | if fishopedia `new` = TRUE |
| Body | `"%s\n%s"` |
| Body line 1, previously caught | "This %1$s fish has been caught %2$d times!" with label (common/uncommon/rare/legendary) and `getFishCaught(id)+1`, evaluated **before** the inventory update |
| Body line 1, first catch | "This is the first time catching this %s creature!" |
| Body line 2, has space | "You can now see it in your tank!" |
| Body line 2, no space | "Your tank doesn't have room for it! Don't worry, we put it in your storage!" (also arms the Full-Tank tutorial, §9) |
| Image | fish graphic, sized to screen width/4 |

Tank capacity: start 20, +5 per tank upgrade (TankShopActivity:510), capped at 50 (PD:95, 850).

---

## 8. Achievements

Evaluation happens only inside `aG()` (dialog dismiss / onResume), **one award per call**. Each award shows a dialog, and dismissing it calls `aG` again, so the awards chain.

### Category / "Collection" — `checkForCategoryAchievements` (PD:480-505)
- Only checks the category of `BPApplication.f338a` = the last caught fish. On resume this is reset to `anthias01` (GMM:1230).
- Unlocks if not yet unlocked and every `(fishID, count)` has `inventory(id) + tank(id) >= count`. `inventory` already includes tank fish, so tank fish are double-counted; all counts are 1, so this is harmless.
- Reward: `pearls|coins += reward` (GMM:2079-2085). Sound 4. Dialog **37** "COLLECTION COMPLETED" / "You have completed a collection %1$s and have been awarded %2$d %3$s!".

fishcategorylist.xml:

| Collection | #fish | reward |
|---|---|---|
| Angel Fish | 6 | 10 pearls |
| Bionic Panda Fish | 1 | 5 pearls |
| Butterfly Fish | 6 | 10 pearls |
| Clown Fish | 6 | 10 pearls |
| Country Fish | 8 | 200 coins |
| Goby Fish | 3 | 100 coins |
| Music Fish | 5 | 8 pearls |
| Plant Fish | 4 | 10 pearls |
| Tang Fish | 3 | 1 pearl |

### Player achievements — `checkForPlayerAchievements` (PD:511-578), 156 rows in achievements.xml
- Iterates a `HashMap` and returns the **first** unmet-but-satisfied one. The order is unspecified; a port may use `order`.
- Rewards: `RewardQuantity` of `RewardType` (coins/pearls) (GMM:2091-2103). Sound 4. Dialog **3** "GOAL REACHED" / "You %1$s and have been awarded %2$d %3$s!" (achievement Name, qty, type), with the achievement icon.

| Action | Compared stat | thresholds → reward |
|---|---|---|
| catch_common_fish | lifetimeCommonFishCaught | 1→10c, 10→50c, 100→100c, 250→150c, 500→200c, 1000→250c |
| catch_uncommon_fish | lifetimeUncommon | 1→20c, 10→100c, 100→200c, 250→300c, 500→400c, 1000→1p |
| catch_rare_fish | lifetimeRare | 1→100c, 10→1p, 100→2p, 250→2p, 500→2p, 1000→3p |
| catch_legendary_fish | lifetimeLegendary | 1→200c, 10→2p, 100→4p, 250→4p, 500→4p, 1000→6p |
| catch_different_fish | `fishUnlocked.size()` | 10→100c, 50→200c, 100→300c, 150→400c, 200→500c, 250→1p, 300→1p |
| catch_fish_type_total (Type=tag) | `fishOfType[tag]` | each of 13 tags: 10→100c, 50→200c, 100→300c, 250→1p, 500→1p |
| catch_fish_type_distinct (Type=tag) | `distinctFishOfType[tag]` | see achievements.xml (e.g. shark 4→100c, 8→1p; mammal 5/10/15/20 → 100c/200c/300c/1p) |
| sell_any_fish | lifetimeFishSold | 1→50c, 10→100c, 100→1p, 1000→5p |
| buy_rod | `rodsUnlocked.size()` (includes the wood rod) | 2→200c, 5→5p, 9→10p |
| buy_tank_background | tankBackgroundsBought | 1→200c, 3→5p, 5→10p |
| buy_tank_upgrade | tankUpgradesBought | 1→200c, 2→2p, 3→5p |
| share_tank_facebook | facebookNumPosts | online-only, skip |

The type checks only run when a fish id is passed, which is always the case in `aG`. `fishOfType` / `distinctFishOfType` are rebuilt from `fishUnlocked` at load (PD:1126-1152).

---

## 9. Daily tips and tutorial tips

- **Daily tip** (dialog 9): in `onResume`, if `now - tipLastDisplayed >= 21,600,000 ms` (**6 h**), set `tipLastDisplayed=now` and show a uniformly random tip from dailytips.xml (17 tips: title/description/icon) (GMM:1233-1237, DailyTipCatalog:22-26). New players see one on the first resume.
- **Tutorial tips** (dialog 99) come from the `TutorialTipState` static arrays (23 tips). Use the ORIG strings: the working-tree strings were corrupted by renames ("as"→"TankBackgroundCatalog", "an"→"AnimationFinishedListener", "at"→"ParallaxScroller").
  - "Next" advances the tip index (wrapping at 22→0, skipping 16 "Live Wallpaper" if the flag is set) and re-opens dialog 99 via `bx` on dismiss. Dismissing without Next ends the tour.
  - `TutorialTipState.a(i)` only sets the index for 1..22; `a(0)` keeps the current index.

Tutorial triggers (bit flags in `playerTutorialState`, PD:128-132):

| Trigger | Condition | Tip | Cite |
|---|---|---|---|
| First open | `TUTORIAL_FIRST_OPEN(1)` not set | starts at index 0 "The HELP icon" | GMM:1106-1109 |
| Help button | always | current index | GMM:1592-1596 |
| First catch | after dismiss, `fishUnlocked.size()==1` and flag 8 not set | index 8 "The Tank" | GMM:2108-2111 |
| First full tank | catch dialog showed "no room" and flag 2 not set | index 9 "Full Tank" | GMM:2390-2396, 2112-2116 |

---

## 10. Day/night background (`h()`, GMM:1968-2005), uses the device local hour

| hours | background |
|---|---|
| 6 ≤ h < 10 | `background_main_morning` |
| 10 ≤ h < 17 | `background_main_day` |
| 17 ≤ h < 21 | `background_main_evening` |
| otherwise (21-5) | `background_main_night` |

Re-evaluated on resume and every time fishing resets to idle (`i()`). It has no gameplay effect (§6 loot note).

---

## 11. Brag dialog (21), social, skip
Shown instead of dialog 2 for rare/legendary when the "new calendar day since lastBraggedTime" flag `U` is set (GMM:1793-1810). It offers Facebook/Twitter posting. In the port, always show dialog 2.

---

## Online-only / 3rd-party (skip)
- Server notifications/news/gifts/refunds/wall/friend requests (dialogs 15, 17, 18, 28, 29, 34)
- `FriendList` size (only affects levels beyond 100)
- Tapjoy (dialog 11, level-2 action), nGage rewards (dialog 35)
- Rate/review/FB-like prompts (dialogs 19, 20, 33)
- New-APK dialog 8
- Brag 21-27, Flurry, the currency shop (IAP)

## Known original quirks to reproduce (or consciously fix)
1. Pull-quality sounds 13-16 never play (sign bug).
2. Excess XP is lost on level-up.
3. Regen remainders are dropped on load.
4. The lucky cast never expires (`aw`/`ax` are false).
5. Loot is always the morning table.
6. Category completion is only checked for the last caught fish's category (or `anthias01`'s on resume).
7. If the rarity has no candidates and the common list is empty, ORIG crashes. Fall back to `anthias01`.

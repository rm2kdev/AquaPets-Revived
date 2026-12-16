# Audit A: gameplay completeness (original 1.3.22 vs Godot port)

Scope: every offline gameplay feature of the decompiled game compared with `godot/`.
Online-only features (Facebook, Twitter, gifting, social, message board, IAP, Tapjoy,
nGage, server events) are intentionally omitted and are only listed where an offline
equivalent is possible.

Paths: Java is relative to `app/src/main/java/com/bionicpanda/aquapets/`
(GMM = `activity/GameMainMenuActivity.java`, PD = `game/PlayerData.java`,
MTA = `activity/ManageTankActivity.java`, TSA = `activity/TankShopActivity.java`,
FAA = `activity/FishAchievementActivity.java`, TSC = `game/TankSceneController.java`).
`ORIG` = untouched JADX output in git commit `e1ba869`. Godot paths are relative to `godot/`.

Method: read every Godot script and the cited Java; reproduced behaviour with probe
scripts run from a scratch copy of `godot/` (`tests/audit_gameplay.gd` is kept in the
repo; run it by adding a `--run-audit` branch to a scratch copy of `main.gd`).
Baseline smoke test: `RESULT: OK (0 failures)`.

Probe output used below (scratch copy, Godot 4.8 headless):

```
PROBE save_v1_coins_after_load 0          (save had coins 999, version 1)
PROBE green_rod_mermaids_caught 0         (4000 picks, rod_icon_green, platinum pellet)
PROBE gift_fish_caught_any_rod_sample 0
PROBE fish_total_vs_catchable 532/505
PROBE share_ach_progress -1
PROBE collection_awarded_but_tick_shown false
PROBE luck_dialog_icon res://assets/ui/icon_luck_shining.png
PROBE storage_first_visit_tip false
PROBE storage_tutorial_bit4_set false
PROBE zero_qty_bought_bait_selected false
PROBE daily_tip_shown_with_hints_off false
SCRIPT ERROR: Invalid access to property or key 'bait_icon_removed' ... fishing_screen.gd:320
PROBE tank_music aquapets_tank_v2 db=0.0
PROBE after_store_music aquapets_tank_v2 db=-12.04
PROBE tip_on_close_ran_after_real_esc true
PROBE tip_on_close_ran_after_timer_close false  (+ SCRIPT ERROR ui.gd:365)
```

**No P0 (crash/softlock/data loss) was reproduced in normal play.** Two latent P0-class
risks are listed as P1 (#4, #5) because they need a save from another version or an
edited save.

---

## 1. Findings

### P1: wrong behaviour vs original, or broken feature

**1. Tank music drops to 25% volume after closing the Tank Store or Storage.**
- Godot: `scripts/shop_frame.gd:48` restores the previous track with a hard-coded `Game.music(_prev_music, 0.2)`; `Game.music` (`scripts/game.gd:899-904`) applies the volume first, so the tank track keeps playing at the shop level.
- Java: `game/BaseGameCanvas.java:111-117` (tank track at 0.8 on every resume); spec_ui §6.2.
- Observed: probe `tank_music db=0.0` then `after_store_music db=-12.04` (same track, 0.2 level). Expected: back to 0.8 (0 dB in the port's scale).
- Fix: in `ShopFrame._build` also save `_prev_volume` (add `var _music_volume` to `Game.music` and read it), and restore with `Game.music(_prev_music, _prev_volume)`.
- Offline-portable: yes.

**2. The four "Shared Tank" achievements (32 pearls) can never be earned, although the port has a photo button.**
- Godot: `scripts/game.gd:734` returns -1 for `share_tank_facebook`; `scripts/shops.gd:578-579` hides those rows; `scripts/tank_screen.gd:653-667` already saves a tank photo.
- Java: `PD:571-573` (achievement check), `activity/TankShareActivity.java:390-399` and `activity/TankShareFacebookCallback.java:28-39` (`facebookNumPosts++` at most once per calendar day, stamped in `facebookLastPost`). Data: achievements 34-37 (1/5/10/20 shares, 2/5/10/15 pearls).
- Expected (offline equivalent): a successful PHOTO save counts as one share per calendar day.
- Fix: add `photos_saved` and `photo_last` to `new_player()`; in `_screenshot()` on `OK`, if `local_date(now) > local_date(photo_last)` increment and stamp; map `share_tank_facebook` to `player.photos_saved` in `_achievement_progress`; rename the visible text only if wanted ("Shared" can stay). The achievement dialog then fires on return to the fishing screen through `next_event`.
- Offline-portable: yes.

**3. First visit to Storage does not show the "Tank Storage" tutorial tip.**
- Godot: `scripts/shops.gd:432-531` (storage opens with help tip 10 only; no one-time trigger). Probe: `storage_first_visit_tip false`, `storage_tutorial_bit4_set false`.
- Java: `MTA:156-161` (`needRunOneTimeTutorial(4)` → `TutorialTipState.a(10)`, `setTutorialState(4)`, dialog 99); flag `TUTORIAL_FIRST_STORAGE_VISIT = 4` (`PD:131`).
- Fix: add `const TUT_STORAGE_VISIT := 4` in `game.gd` and at the end of `Shops.storage()`: `if Settings.get_v("hints") and not Game.tutorial_done(4): Game.set_tutorial(4); UI.tip(frame, 10)`.
- Offline-portable: yes.

**4. A save whose `version` is not exactly 2 is silently replaced by a new player (latent data loss).**
- Godot: `scripts/game.gd:262-267` copies saved keys only when `version == SAVE_VERSION`; otherwise `player = new_player()`, and the 10 s autosave (`game.gd:111-116`) overwrites the file. Probe: a `{"version": 1, "coins": 999, "level": 5}` save loads as coins 0, level 0.
- Java: n/a (PlayerData loads every field it finds, `game/PlayerDataXmlHandler.java`).
- Impact: any future `SAVE_VERSION` bump (or a v1 save from an earlier port build, UNVERIFIED whether one was ever distributed) wipes progress with no backup.
- Fix: always merge known keys, then run per-version migrations (`if v < 2: ...`); before writing a migrated save, copy the old file to `user://aquapets_save.v<old>.bak`. Never discard an unknown-version save; refuse to overwrite one with a *newer* version.

**5. A save that names a rod or bait missing from the catalog breaks the fishing screen.**
- Godot: `scripts/fishing_screen.gd:320-321`, `:554`, `scripts/game.gd:835` index `Game.baits[...]` / `Game.rods[...]` directly. Probe: `current_bait = "bait_icon_removed"` gives `SCRIPT ERROR ... fishing_screen.gd:320` on every HUD refresh (icons, quantities and the dialog chain stop updating).
- Java: `utilities/BPApplication.java:334-386` (`resolveCurrentRod` / `resolveCurrentBait` fall back to the default rod/bait).
- Fix: in `Game._normalise()`, reset `current_rod` / `current_bait` to the defaults when unknown, drop unknown ids from `rods`, `bait`, `unlocked_items`, `food_purchased`, and reset `tank_bg` to `tank_background01` if missing.
- Offline-portable: yes.

### P2: polish, minor divergences, or optional offline additions

**6. Daily tips and tutorial tips advertise features the port does not have.**
- Godot: `scripts/fishing_screen.gd:751` picks from all of `data/dailytips.json`; `scripts/ui.gd:349-369` shows all 23 tutorial tips.
- Data: daily `tip03` "Facebook" (share to Facebook), `tip13` "Shake It" (shake your phone), `tip15` "Rate Us!", `tip17` "Link Your Account"; tutorial 13 "Settings" (notifications, vibration, "send us a note"), 14 "Buying Coins/Pearls", 15 "Take a Picture" (Facebook), 20 "Link Your Account" (`game/TutorialTipState.java` / ORIG `game/ay.java`).
- Fix: add an override table in `tools/godot_sync_assets.py` (or a `data/tip_overrides.json`) that rewrites tip13 ("Press S to spook your fish"), tip03 / tutorial 15 ("Tap PHOTO to save a picture of your tank"), tutorial 14 ("Tap the coin or pearl icons to open the exchange"), tutorial 13 (audio/display settings), and drops tip15, tip17 and tutorial 20 (skip index 20 like 16 in `UI.tip`).

**7. Collection tick and per-fish counts follow current ownership, not the awarded flag.**
- Godot: `scripts/shops.gd:599` and `:621` use `Game.collection_complete(c)`. Probe: after the Tang Fish collection is awarded and one fish is sold, the tab shows 66% and the counts again.
- Java: `widgets/CategoryRowWidget.java:146-157` and `widgets/CategoryFishRowWidget.java:64-65` use `isCategoryUnlocked` (awarded).
- Fix: use `c.id in Game.player.collections` for the tick and for hiding the counts.

**8. "YOU ARE LUCKY!" dialog has no sound and the wrong icon.**
- Godot: `scripts/game.gd:849-853` (no `sfx(4)`, icon `icon_luck_shining.png`).
- Java: `GMM:2123-2126` (`playSoundEffect(4)`), `GMM:2516-2518` (icon `icon_luck`).
- Fix: `sfx(4)` and `ui_tex("icon_luck.png")`.

**9. Out-of-bait (dialog 5) and no-pearls (dialog 14) dialogs are silent.**
- Godot: `scripts/game.gd:834-840`; `scripts/fishing_screen.gd:497-502`.
- Java: `GMM:2104-2107` and `GMM:2127-2130` (`playSoundEffect(7)` before each).
- Fix: `sfx(7)` in both places.

**10. A bought bait at quantity 0 cannot be selected in the Bait Shop.**
- Godot: `scripts/shops.gd:229-237` (`usable = is_default or qty > 0`, else info dialog). Probe: `zero_qty_bought_bait_selected false`.
- Java: `PD:796-804` `isBaitPurchased` = key present in `baitOwned` (any quantity); `BaitShopActivity.java:203-219` selects it; back on the main screen `GMM:2104-2107` immediately shows dialog 5 and reverts to black bugs.
- Fix (fidelity only, low value): treat `player.bait.has(id)` as purchased. Keeping the port behaviour is also defensible; document it if kept.

**11. Tapping an unowned tank background shows an invented info dialog.**
- Godot: `scripts/shops.gd:364` ("Level %d tank background.").
- Java: `TSA:266-286` (owned background: select + sound 5; otherwise sound 6 only); `TSA:384-391` long-press only handles food.
- Fix: play sound 6 only, or keep the dialog but use the real name and price instead of a level-only text.

**12. Fish-o-pedia help opens tip 12; the original opens tip 7 (tip 22 on the Collection tab).**
- Godot: `scripts/shops.gd:549` (`ShopFrame.open(parent, "", 12)`).
- Java: `FAA:163, 242-245, 249, 264, 283` (`B = 7` default and on Achievements/Fish-o-pedia, `B = 22` on Collection).
- Fix: set `frame.help_tip` to 22 when tab 1 is selected and 7 otherwise (or keep 12 deliberately, since tip 7 "Item Descriptions" is a quirk).

**13. Back from a collection's fish list closes the whole screen.**
- Godot: back arrow `scripts/shop_frame.gd:64` and Esc (`scripts/main.gd:102-105`) close the frame; only the in-list "< BACK TO COLLECTIONS" button (`scripts/shops.gd:595`) returns.
- Java: `FAA:222-240` (back arrow and hardware back return to the Collection list while `A` is set).
- Fix: give `ShopFrame` an optional `on_back: Callable` that returns `true` when it handled the back press; fishopedia sets it while `sub_cat[0] != ""`.

**14. No quit confirmation.**
- Godot: `scripts/fishing_screen.gd:94-95` (Esc on the fishing screen opens Settings); window close quits immediately (`scripts/game.gd:119-122`).
- Java: `GMM:3587-3589` back → dialog 36 "Quit / Are you sure you want to quit?" (`GMM:2887-2897`).
- Offline-portable: yes; optional on desktop. Fix: a "Quit game" button in the settings menu that shows the dialog-36 text, rather than intercepting the window close.

**15. MAX level shows "MAX" instead of the level number.**
- Godot: `scripts/fishing_screen.gd:306`, `scripts/shop_frame.gd:118`, `scripts/tank_screen.gd:627`.
- Java: `GMM:1241, 1301-1303, 2131-2132` (star keeps `level+1` = 100; a separate `maxLevel` "MAX" label appears beside it).
- Fix: keep the number on the star and add a small white "MAX" label to the right on the fishing screen.

**16. Daily tip is gated by the "Show hints" setting and has a close X.**
- Godot: `scripts/fishing_screen.gd:749-753`. Probe: `daily_tip_shown_with_hints_off false`.
- Java: `GMM:1233-1237` (always, every 6 h), `GMM:2457-2461` (no `a(true)`, so no close X).
- Intentional port choice; document in README "Offline differences" or drop `close_x`.

**17. Achievement dialog lower-cases the achievement name.**
- Godot: `scripts/game.gd:830` (`String(a.name).to_lower()`), e.g. "You caught your first common pet ...".
- Java: `GMM:2399` uses the name as-is ("You Caught Your First Common Pet and have been awarded 10 coins!").
- Fix: drop `.to_lower()` for fidelity, or keep it as a deliberate readability fix and note it.

**18. Storage sort modes differ from the original.**
- Godot: `scripts/shops.gd:429` (ABC, RARITY, SIZE, CATEGORY with sensible comparators).
- Java: `MTA:245-262` (4 states: name "Rarity ⇩", rarity "Rarity ⇧", rarity "ABC ⇩", category "ABC ⇧"; labels and comparators mismatched).
- Deliberate improvement; keep, but list it in README "Offline differences".

**19. Tip dialogs lose their close callback when closed programmatically.**
- Godot: `scripts/ui.gd:364-366`: the `on_close` lambda captures the dialog `d`; `UI.close` frees it before the deferred call. Probe: closing via `UI.close` from a timer prints `Lambda capture at index 0 was freed` + `SCRIPT ERROR ui.gd:365` and the chain (`_resume_daily` / `_after_dialog`) never runs, leaving the fishing state `BUSY` (a softlock). Closing with a real Esc key press works (`tip_on_close_ran_after_real_esc true`), so normal play is not affected today.
- Fix: replace the `d.has_meta("navigating")` capture with a holder array (`var nav := [false]`; buttons set `nav[0] = true`; `on_close` checks `nav[0]`), the pattern already used elsewhere.

**20. Fishing-screen buttons are ignored mid-cast instead of counting as a fishing tap.**
- Godot: `scripts/fishing_screen.gd:437-439` (`_menu` returns when not idle), help `:156-159`.
- Java: `GMM:1574-1666` handles menu/help/currency buttons only in state 0; in every other state the click falls through to the state handler, so tapping the rod button while waiting is "TOO EARLY" and during a bite it hooks.
- Port behaviour is friendlier; keep, optionally route non-idle clicks on the bottom menu to `_tap()` for fidelity.

**21. 22 gift-rarity fish are uncatchable offline; Fish Found tops out at 505 / 532.**
- Godot: `scripts/game.gd:610-620` (rarity pools exclude `gift`, same as ORIG); probe `fish_total_vs_catchable 532/505`, `gift_fish_caught_any_rod_sample 0`.
- Java/data: `res/xml/gifts.xml` (26 records: 22 gift fish entries, 2 bait gifts, 1 coin and 1 pearl refund); gift costs `GiftingActivity.java:621-624, 1133-1140` (`currency_type` coins 1000 / 6000, pearls 1 / 2, "friends" 50 / 100, `none` = free). Gift fish were only obtained from friends.
- Offline-portable: yes, as a design addition. Options: (a) a GIFTS section in the exchange that sells each `is_visible` gift fish once at its `currency_amount` (free and "friends" ones for a pearl price from `economy.json`); (b) a daily "gift" from the fed tank. Either keeps Fish Found reachable. Not required for fidelity.

**22. Faithful data quirks that hide content.**
- `res/xml/loot_rod_20.xml` (green rod) lists 9 mermaids as `mermaid01.png` ... `mermaid12.png`; the ids never match a fish (ORIG `b(String)` skips unknown ids, ORIG GMM:1442-1453), so the green rod never yields them (probe `green_rod_mermaids_caught 0`). Most are still catchable via `loot_rod_08` (Magic Sceptre).
- 5 fish are in no loot table: `mermaid13`, `butterflyfish12`, `goldfish07`, `ray08`, `ribbonfish04`.
- Daily tip08 says the tank maxes at 40 (real cap 50, `PD:850`).
- Fix (optional): strip `.png` from loot ids in `tools/godot_sync_assets.py` behind a "fix data bugs" flag, and correct tip08; decide fidelity vs content and record the decision in README.

**23. Happy-fish system notification and its setting are missing.**
- Java: `utilities/NotificationService.java:170-183` (ORIG `:169-176`): when glowing fish exist, or a new day started after a feed, it posts "You have happy fish!" if `notifyHappyFish` (toggle `SettingsActivity.java:355-366`). This was the only offline notification. The in-game food icon was effectively dead in 1.3.22 (the main menu handler only reacts to `what == 1`, `GameMainMenuMessengerHandler.java:21-27`, while the service sends `what == 3`, `NotificationService.java:241`).
- Godot: no OS notification; the in-game icon shows whenever fish glow (`scripts/fishing_screen.gd:322`), which is a sensible improvement; keep.
- Offline-portable: partially (only while the game runs). Optional: a "Happy fish reminder" toggle that, while the window is unfocused and the local day has rolled over with fed fish, calls `DisplayServer.window_request_attention()` (and on macOS optionally `osascript -e 'display notification ...'`). Low value.

**24. Settings differences.**
- Java: `SettingsActivity.java:334-470` toggles: check interval (online), Happy Fish (see #23), Friend/Gift/Message notifications (online), Music on/off, Sound on/off, Vibration on/off, Contact Support, Save/Link/Load Game (online); music `aquapets_shopping_v1` (`:193`).
- Godot: `scripts/settings_menu.gd` has volume sliders (cover music/sound on/off), no vibration (desktop), no music change while open.
- Offline-portable additions: "Export save" / "Import save" buttons (copy `user://aquapets_save.json` to/from a chosen file) as the offline replacement for Save/Load Game; play `aquapets_shopping_v1` while the settings menu is open (optional).

**25. Empty-tank dialog has no image.**
- Godot: `scripts/shops.gd:451` (no `icon`). Java: `MTA:378` (`icon_tank`). Fix: add `"icon": Game.ui_tex("icon_tank.png")`.

**26. Not portable or intentionally skipped (no action).**
- Live wallpaper button and service (`TSC:1437-1456`, `activity/LiveWallpaperActivity.java`): mobile only. Optional desktop idea: a HUD-less fullscreen "aquarium mode" toggle in the tank.
- Multiple tanks (`additional_tank`, ManageTank selector `MTA:166-170, 298-304`): no such items in `tankstore.xml`.
- Brag dialog 21 (rare/legendary once per day, `GMM:1793-1810`): social; port always shows dialog 2. Correct.
- Tank wall comments, friend tanks and their daily treasure chest, referrals (`servercommunication/ReferrerReceiver.java`), rate/review/FB-like prompts: online only. No gift codes or promo codes exist in the original.

---

## 2. Coverage matrix

### GameMainMenuActivity dialogs (`onCreateDialog` GMM:2324-2942, `onPrepareDialog` GMM:3077-3460)

| id | Original | Godot | Status |
|---|---|---|---|
| 0 | TOO EARLY (GMM:2335) | `fishing_screen.gd:679-695` | OK |
| 1 | ALMOST (GMM:2343) | same | OK |
| 2 | catch dialog (GMM:2347, 3083) | `fishing_screen.gd:665-675` | OK (+ port pearl-drop line) |
| 3 | GOAL REACHED (GMM:2398) | `game.gd:824-831` | OK, see #17 |
| 4 | level up (GMM:2402) | `game.gd:805-823` | OK (+ economy reward line) |
| 5 | out of bait, purchased bait (GMM:2406) | `game.gd:834-840` | sound missing #9 |
| 6 | IT GOT AWAY (GMM:2411) | `fishing_screen.gd:679-695` | OK |
| 7 | out of black bugs, YES → bait shop (GMM:2419) | `fishing_screen.gd:473-480` | OK |
| 8, 16 | new APK | - | online, skip |
| 9 | daily tip (GMM:2457) | `fishing_screen.gd:746-755` | #16 |
| 10 | HAPPY FISH → tank (GMM:2462) | `fishing_screen.gd:218-226` | OK |
| 11 | Tapjoy pearls | - | online, skip |
| 12 | OUT OF ENERGY (GMM:2484) | `fishing_screen.gd:481-505` | OK (cost from economy.json) |
| 13 | YOU ARE LUCKY (GMM:2516) | `game.gd:849-853` | #8 |
| 14 | not enough pearls (GMM:2520) | `fishing_screen.gd:497` → exchange | #9 |
| 15, 17, 18, 28, 29, 34 | server events, friends, gifts, refunds, messages | - | online, skip |
| 19, 20, 33 | rate / review / FB like | - | store, skip |
| 21-27 | brag + share results | - | social, skip (#26) |
| 32 | server unavailable | - | online, skip |
| 35 | nGage reward | - | online, skip |
| 36 | Quit (GMM:2887, back key 3587) | - | missing #14 |
| 37 | COLLECTION COMPLETED (GMM:2898) | `game.gd:797-804` | OK |
| 99 | tutorial tip, NEXT/PREVIOUS, close X (GMM:2902) | `ui.gd:349-369` | OK, see #6, #19 |

### `aG()` chain order (GMM:2073-2157)
Collection → level-up → player achievement → purchased bait exhausted → first-catch tip 8 → full-tank tip 9 → tip "Next" (`bx`) → currency shop (`by`) → luck 13 → no pearls 14 → MAX label → online prompts. Godot `game.gd:796-854` keeps the same order for all offline steps; dialog 14 is shown directly from the energy dialog instead of through the chain (same visible result). Tutorial steps are additionally gated by the "Show hints" setting (port option).

### Tutorial triggers

| Trigger | Original | Godot | Status |
|---|---|---|---|
| First open, tip 0 (flag 1) | GMM:1106-1109 | `fishing_screen.gd:739-742` | OK |
| First catch, tip 8 (flag 8) | GMM:2108-2111 | `game.gd:842-844` | OK |
| First full tank, tip 9 (flag 2) | GMM:2112-2116, 3126 | `game.gd:845-848`, `fishing_screen.gd:653` | OK |
| First Storage visit, tip 10 (flag 4) | MTA:156-161 | - | missing #3 |
| First FOOD tab, tip 17 (flag 16) | TSA:364-376 | `shops.gd:316-318, 421-423` | OK |
| First Collection tab, tip 22 (`isCollectionTutorialEnabled`) | FAA:263-269 | `shops.gd:565-567` (bit 32) | OK |
| Tank feed tip 18 / glow tip 19 | none in original | `tank_screen.gd:642-650` (bits 64/128) | port addition, keep |
| Help buttons: main 0 (keeps index), rod 4, bait 5, storage 10, tank store 11, fishopedia 7/22, settings 0 | GMM:1592-1596, RodShop:200, BaitShop:199, MTA:273, TSA:262, FAA:244, SettingsActivity:326 | main/rod/bait/storage/store OK; fishopedia 12 (#12); settings menu has no help | minor |
| Live Wallpaper tip 16 skipped only on Kindle | ORIG `game/ay.java` `f()/g()`, `BPLauncher.java:156` | always skipped | correct for desktop |

### Verified parity (no action)
- XP table, XP per rarity, excess XP discarded, level cap 100, energy max `level+30`, energy and black-bug regen (300 s, remainder dropped on load), refill on level-up (`game.gd:313-327, 451-468, 805-823`; PD:240-319, GMM:2028-2168).
- Throw/pull meters, grading, rarity roll, uniform pick, nibble/bite timings, fail dialogs, luck build/trigger/reset and the never-expiring lucky cast (`fishing_screen.gd:471-695`; GMM:1337-1870).
- Loot tables by time of day: every rod lists the same table in all four slots (checked all of `data/rods.json`), so `Game.current_loot_table()` using the morning slot is exact.
- Catch flow: inventory, unlock count, rarity totals, auto-add to tank only if it fits, otherwise storage + "no room" text (`fishing_screen.gd:639-675`; GMM:1812-1827).
- Bait rules: default bait cap 10, cast consumes current bait, dialog 7 / dialog 5 paths, bait shop pack purchase and equip, YES sounds 6 + 10 (`shops.gd:217-261`).
- Rod shop ordering (new first, coins before pearls, cost), level gate, confirm, equip, achievement check (`shops.gd:169-212`).
- Tank store: next-upgrade-only listing, upgrade +5 to 50, background purchase/selection, food purchase/selection, achievement checks (`shops.gd:307-424`).
- Storage: move to tank / storage with sounds 25 / 26, size-based capacity, rare/legendary sell confirm, storage copy sold first, sell values, empty tank (`shops.gd:432-531`; MTA:336-400, PD:832-984).
- Achievements: all 12 action types in `achievements.xml` are evaluated (`game.gd:709-735`); 152 of 156 reachable offline (the 4 share ones are #2); every `catch_fish_type_distinct` threshold is reachable with catchable fish (checked against the loot tables).
- Collections: last-caught-category quirk, reset to `anthias01` on resume, percent formula (`game.gd:759-784`).
- Tank: double-tap feeding with 5 pellets, pellet target choice, feed recording, day rollover → glow, daily pearl fish, glow coin formula, flee on tap, shake (S key), parallax layers, spawn rules, HUD buttons (`tank_screen.gd`; spec_tank). Tapping a fish never showed its name in the original (TSC:920-1018), so no gap there.
- Music per screen: main 0.2, shops / fishopedia / storage / tank store 0.2, tank 0.8 (except #1). Sound ids 4-28 mapped as in `utilities/SoundLoaderTask.java:19-43`.

---

## 3. Prioritised implementation plan

1. **Save robustness (#4, #5).** Version-tolerant `apply_save` with migrations and a `.bak` copy; validate rod/bait/background/food ids in `_normalise()`. Add smoke tests: v1 save keeps coins; unknown bait falls back to black bugs. Small, protects every player.
2. **Tank music volume (#1).** Remember the previous volume in `ShopFrame`; test: open/close Tank Store from the tank, assert `Game._music.volume_db` is back to the tank level.
3. **Storage first-visit tip (#3)** and **tip close robustness (#19).** One-line trigger with flag 4; replace the captured `d` with a holder. Test: `UI.close()` of a tip from a timer still runs `on_close`.
4. **Share achievements via PHOTO (#2).** Once-per-day counter, map `share_tank_facebook`, un-hide the rows. Test: two photos on one day count once; a photo on the next day counts again; achievement34 awards 2 pearls.
5. **Small fidelity fixes (#7, #8, #9, #11, #12, #13, #15, #17, #25).** Each is a few lines in `game.gd`, `shops.gd`, `shop_frame.gd` or `fishing_screen.gd`; batch them with one test that checks the luck dialog icon/sound id and the collection tick after a sale.
6. **Tip text overrides (#6)** in the asset sync step, so re-running `tools/godot_sync_assets.py` keeps them.
7. **Decisions to record in README "Offline differences" (#10, #14, #16, #18, #20, #22, #23).** Either keep the port behaviour and document it, or apply the small fidelity change listed.
8. **Optional offline content (#21, #24, #26).** Gift fish in the exchange (or a daily gift), Export/Import save, quit button, aquarium mode. Run `tools/economy_sim.py` after adding any new faucet so the pearl pacing in `docs/economy.md` stays valid.


## Resolution

Fixed in `godot/` (December 2026); verified by `tests/smoke_test.gd` (`RESULT: OK`), the
fuzz harness (4,500 steps, 0 issues) and screenshots. See `audit_bugs.md` "Resolution" for
the overlapping save/music/tip fixes.

| # | Status | Fix |
|---|---|---|
| 1 (P1) | FIXED | Shop frames restore the previous track and volume (`Game._music_volume`). |
| 2 (P1) | FIXED | `photos_saved` / `photo_day`: a saved tank PHOTO counts once per local day (`Game.record_photo`), `share_tank_facebook` maps to it, the rows are shown, and the achievement dialog appears right away in the tank (`Shops.run_events`). |
| 3 (P1) | FIXED | First Storage visit shows tip 10 once (`TUT_STORAGE_VISIT = 4`, hints on). |
| 4 (P1) | FIXED | Version-tolerant `apply_save` + `_migrate`, `.v<N>.bak` copy, `.bak` fallback, corrupt file kept aside. |
| 5 (P1) | FIXED | `_normalise()` resets unknown rod/bait/background/food ids to the defaults and drops unknown ids from `rods`, `bait`, `unlocked_items`, `food_*`. |
| 6 | FIXED | `tools/godot_sync_assets.py` `DAILY_TIP_OVERRIDES` rewrites tip03 (PHOTO), tip13 (S key), tip08 (cap 50) and drops tip15/tip17; `data/tutorial.json` rewrites tips 8, 13, 14 (Exchange), 15 (PHOTO); `UI.SKIP_TIPS` skips 16 and 20. |
| 7 | FIXED | Collection tick and counts use `c.id in player.collections` (awarded). |
| 8 | FIXED | Luck dialog plays sound 4 and uses `icon_luck.png`. |
| 9 | FIXED | Dialog 5 and dialog 14 play sound 7. |
| 10 | FIXED | A bait that was ever bought (`player.bait.has(id)`) is selectable at 0; the chain then shows OUT OF BAIT and reverts. |
| 11 | FIXED | An unowned background only plays sound 6. |
| 12 | FIXED | Help tip 7 on Achievements / Fish-o-pedia, 22 on Collection. |
| 13 | FIXED | `ShopFrame.on_back`: back arrow and Esc return from a collection's fish list to the collections. |
| 14 | FIXED | Window close (and Cmd+Q) shows "Quit / Are you sure you want to quit?" (dialog 36); a second close request quits. |
| 15 | FIXED | Star always shows the level number (100 at max); a "MAX" label appears beside it on the fishing screen. |
| 16 | FIXED (partly) | Daily tip has no close X (tap to dismiss), like dialog 9. Kept behind "Show hints" deliberately (documented in README). |
| 17 | FIXED | Achievement name used as-is. |
| 18 | WONTFIX | Port sort modes are a deliberate improvement; documented in README "Offline differences". |
| 19 | FIXED | Tip `on_close` uses a holder, not the freed dialog. |
| 20 | WONTFIX | Friendlier port behaviour kept (buttons ignored mid-cast); documented in README. |
| 21 | FIXED | Gift fish keep their Fish-o-pedia rows with a GIFT tag and "Gift from a friend (not catchable offline)", and are excluded from "Fish Found x / y" (now `/ 510`). No offline gift source was added. |
| 22 | FIXED | Converter strips `.png` from loot ids (green rod mermaids catchable, deliberate data fix noted in README); tip08 says 50. The 5 fish in no loot table stay uncatchable (documented). |
| 23 | WONTFIX | OS notifications are out of scope for the desktop port; the in-game happy-fish icon covers it. |
| 24 | FIXED (partly) | Settings plays `aquapets_shopping_v1` while open and restores the previous track. Export/Import save: WONTFIX (needs file dialogs; the save path is shown in Settings and `.bak` copies are kept). |
| 25 | FIXED | EMPTY TANK? dialog shows `icon_tank.png`. |
| 26 | n/a | No action (not portable / online). |

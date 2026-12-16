# Audit B: bugs and QA (Godot port)

Scope: every script in `godot/scripts/`, plus dynamic testing in a scratch copy
(`~/.hermes/cache/scratch/aq_audit_bugs/`, project renamed so `user://` never touched the real save).

## How this was tested

- **Code review** of `game.gd`, `main.gd`, `fishing_screen.gd`, `tank_screen.gd`, `shops.gd`, `shop_frame.gd`, `ui.gd`, `settings.gd`, `settings_menu.gd`, `title_screen.gd`, `backdrop.gd`.
- **Scenario tests** (27 scenarios). The script is saved as `godot/tests/audit_bugs.gd`. It is not wired into `main.gd`. To run it, use a scratch copy whose `main.gd` loads `res://tests/audit_<name>.gd` for `--audit=<name>`. Errors are captured with an `OS.add_logger` Logger and attributed per scenario. Clicks and keys go through `Input.parse_input_event`, so they follow the same path as real input.
- **Monkey/fuzz test**: 5 seeds x 900 steps headless, plus shorter runs. Each step is a weighted random choice: click a random visible button, tap or double-tap a random point, drag, keys (Space/Enter/Esc/arrows/S/Home/F3), window resize across 7 sizes, simulated time passing (1 to 49 h), screen switch, simulated restart (save round-trip), money/XP grants, energy/bait drain, settings toggles, waits, and a scripted "competent fishing round" so catches and the dialog chain happen. After every step it checks for engine/script errors, negative currency, `tank > owned`, `glowing > tank`, tank over capacity, duplicate entries in rods/items/achievements, `energy > max`, fishing stuck in BUSY with no overlay for >4 s, active phases stuck for >14 s, an active fishing phase under an overlay, fishing IDLE under a shop, NaN fish positions, and overlay depth >5.
  - Result: no crash, no stuck BUSY, no NaN, and no inventory invariant broken. Three distinct issues recurred: #6 (all 5 seeds), #3 (2 of 5 seeds) and #11 (every run). One `energy -1` hit was caused by the harness (it drained energy mid-cast) and is not reportable.
- **Screenshots** (non-headless) of 38 screens/dialogs at 800x928 (an 800x1280 request is clamped to 928 high by this display), 1280x720 and 420x900, plus resize-with-overlay cases. All were inspected visually.

## Findings

### 1. P0: Save is silently wiped on a version mismatch or a corrupt/truncated file, and the wipe is persisted within 10 s
- Godot: `scripts/game.gd:252-257` (load), `:262-268` (`apply_save` ignores every key unless `version == SAVE_VERSION`), `:295-300` (non-atomic `FileAccess.WRITE`), `:111-116` (autosave every 10 s).
- Observed (scenarios `save_old_version_wipes`, `save_future_version_wipes`, `save_corrupt_overwritten`):
  - A save with `version: 1` and 777 coins loads as a brand-new player (coins 0, no fish). `version: 3` behaves the same.
  - A truncated JSON (`{"version": 2, "coins": 99`) loads as a fresh player, and the next `save_game()` overwrites the file with the fresh player. No backup is kept.
  - `save_game` truncates and rewrites in place, so a crash or power loss mid-write produces exactly that truncated file.
  - If the file exists but cannot be opened, `f.get_as_text()` is called on null (`game.gd:255-256`), `player` stays `{}`, and every screen breaks. This last case was verified by reading the code only, not reproduced.
- Expected: progress is never lost silently. The original `PlayerData` loads per field and falls back to defaults per key.
- Fix:
  1. Write to `aquapets_save.json.tmp`, then `DirAccess.rename_absolute` it over the real file. Keep the previous file as `.bak`.
  2. On a parse failure, try `.bak`. If that fails too, rename the bad file to `.corrupt-<timestamp>` before starting fresh. Then set `saving_enabled` only after a successful load or an explicit new game.
  3. Replace the strict version check with migrations: `if version < SAVE_VERSION: migrate(parsed)`, and always merge known keys. For a future version, load what is understood and do not overwrite (disable autosave and warn).
  4. Null-check `FileAccess.open`.

### 2. P1: Malformed or stale save fields cause script errors; an unknown rod/bait id breaks the HUD on every refresh
- Godot: `scripts/game.gd:272-279` (`var d: Dictionary = player[dk]` with no type check), `:710-733` (`lt.uncommon` etc.), `:660` (`player.food_fed as Array`), `scripts/fishing_screen.gd:320-321` (`Game.baits[p.current_bait]`, `Game.rods[p.current_rod]`).
- Observed (scenarios `save_types_*`):
  - `"bait": []` gives 23 errors (`bait_qty` on an Array).
  - `"lifetime": {"common": 1}` gives 37 errors (`Invalid access to key 'uncommon'`) every time achievements are evaluated.
  - `"rods": "rod_icon_wood"` and `"food_fed": null` give invalid-cast errors.
  - `"current_rod": "rod_removed"` or `"current_bait": "bait_removed"` give `_refresh_hud` errors on every `currency_changed`, so the bottom menu never updates.
  - A renamed id in `tools/godot_sync_assets.py` output would trigger this for real players.
- Expected: the save is normalised at load.
- Fix: in `_normalise()`, coerce each key to the type in `new_player()`. If the type differs, use the default. Merge nested dicts such as `lifetime` with the defaults. Drop unknown ids from `rods`/`bait`/`owned`/`tank`/`glowing`. Reset `current_rod`/`current_bait`/`tank_bg`/`current_food` to defaults when the id is not in the catalog.

### 3. P1: "OUT OF BAIT" then YES leaves the fishing screen IDLE under the bait shop; Space/Enter then casts behind the shop
- Godot: `scripts/fishing_screen.gd:478-479`. The YES callback defers `_open_bait_shop`, then `UI.close` defers `on_close = _after_dialog`. `_after_dialog` runs second and sets `state = IDLE` (`:715-716`) while the shop is open.
- Original: `GameMainMenuActivity.java:2419-2433` (dialog 7). YES starts `BaitShopActivity`, which pauses the menu, so no fishing input is possible.
- Observed (scenario `out_of_bait_yes_state`, and the fuzz issue `IDLE_under_shop` with seeds 11 and 33): after YES, the bait shop is open and the fishing state is `IDLE`. Pressing Space behind the shop:
  - with 0 bait, stacks a second "OUT OF BAIT!" popup (with its own YES and another shop) above the shop;
  - with bait, starts the throw meter and can land a cast invisibly, spending bait and energy and possibly failing, which resets luck.
- Fix: do not navigate in the button callback. Set a flag in YES (`go_shop[0] = true`). In `on_close`, call `_open_bait_shop()` if the flag is set, else `_after_dialog()`. This is the same pattern already used for the no-pearls energy path at `:494-504`.

### 4. P1: "HAPPY FISH" then YES runs the dialog chain on the dying fishing screen; pending rewards are granted but their dialogs are never shown
- Godot: `scripts/fishing_screen.gd:225-226`. YES defers `main.go("tank")`, and `on_close` defers `_after_dialog`. `_after_dialog` (`:701-729`) runs after `go()` has queued the screen for freeing but while `is_inside_tree()` is still true. `Game.next_event("main")` therefore consumes the next event (level-up, achievement, collection, luck dialog, tutorial flag) and shows it on a screen that is freed the same frame.
- Original: `GameMainMenuActivity.java:2463-2468` (dialog 10). The menu activity stays alive under `GameCanvasActivity`, so any dialog raised on dismiss is still there when you come back.
- Observed (scenario `food_note_yes_event_lost`): with a pending level-up, tapping HAPPY FISH then YES lands on the tank with the level already raised (0 to 1), the level-up rewards paid, and no dialog ever shown. Tutorial tips 8/9 are marked done the same way without being seen.
- Fix: same pattern as #3. Set a flag in YES and in `on_close` do `if flag: main.go("tank") else: _after_dialog()`. Also guard `_after_dialog` with `if is_queued_for_deletion(): return`.

### 5. P1: Tank music drops by 12 dB after closing any shop opened from the tank
- Godot: `scripts/shop_frame.gd:48` (`Game.music(_prev_music, 0.2)`), `scripts/game.gd:899-903` (`music()` applies the new volume even when the track is unchanged), `scripts/tank_screen.gd:123` (the tank plays at 0.8).
- Observed (scenario `tank_music_after_shop`): tank music is 0.0 dB, then after opening and closing Storage it is -12.0 dB, and it stays there until the screen is re-entered. The same happens with the Tank Store and with nested exchanges.
- Expected: the original volume ratio is kept (tank 0.8, `GameCanvasActivity`).
- Fix: store `_prev_music_volume` alongside `_prev_music` (expose `Game._music_volume`) and restore both. Alternatively, have the owning screen re-apply its music in `on_closed`.

### 6. P1: Settings is not modal for the keyboard and does not pause fishing
- Godot: `scripts/fishing_screen.gd:431-434` and `scripts/title_screen.gd:36-38` (`_unhandled_key_input` ignores overlays), `scripts/main.gd:102-109`, `scripts/fishing_screen.gd:233` (the gear opens Settings in any state), `scripts/settings_menu.gd:6-8`.
- Observed (scenario `settings_space_casts`, and the fuzz issue `active_phase_under_overlay` with all 5 seeds):
  - With Settings open (Esc or gear), Space or Enter starts the throw meter, releases a cast, hooks and reels behind the panel.
  - Opening Settings while waiting for a bite does not pause the timers: 9 s later "IT GOT AWAY!" pops over Settings and luck is reset to 0 (scenario `settings_does_not_pause`).
  - On the title, Space/Enter with Settings open jumps to the fishing screen.
- Fix:
  - In `_unhandled_key_input` of the fishing and title screens, return early when `get_meta("main").top_overlay() != null`.
  - Let the gear/Esc open Settings only in `State.IDLE`, or pause the fishing screen while Settings is open: set `process_mode = PROCESS_MODE_DISABLED` on the screen and use `create_timer(..., false)` timers tied to pause, or track `gen` and re-arm.

### 7. P1: The "photo saved" toast renders as an empty, oversized purple box
- Godot: `scripts/ui.gd:384-403`. The autowrap label's minimum height is computed at near-zero width, so the `PanelContainer` grows to 1857 units tall and never shrinks. `top_level` also draws it above shop frames.
- Observed (screenshots `*_31_tank_reward_toast`, `probe_toast`): measured panel 620x1857 with the label 572x73. The text is not visible, and the box runs off the bottom of the window. It also covers the Tank Store/Storage opened during the next ~2.4 s (screenshots `*_32..35`). The PHOTO button (`tank_screen.gd:654-667`) therefore gives no readable feedback.
- Fix: give the label a fixed width (`l.custom_minimum_size.x = w - 48`), then `p.reset_size()` before placing it. Alternatively, build the toast inside a full-rect `CenterContainer` like the dialogs. Add it under a `CanvasLayer` that sits below modal overlays, or free it when an overlay opens.

### 8. P1: The "Interface scale" setting (and Cmd/Ctrl +, -, 0) has no visible effect
- Godot: `scripts/settings.gd:120-121` sets `content_scale_factor`. Every screen, dialog and shop then re-normalises to an 800-unit design through `UI.layout_scale()` (`scripts/ui.gd:40-43`; `fishing_screen.gd:106-115`, `tank_screen.gd:139-147`, `shop_frame.gd:121-127`, `ui.gd:168-184`), which cancels the factor.
- Observed (`audit_probe`): the fishing level star measures 54x54 screen px at ui_scale 0.6, 1.0 and 1.6. Only the label positions in design units change. The slider and hotkeys do nothing.
- Fix: multiply the result of `UI.layout_scale()` by `Settings.get_v("ui_scale")`, clamped so the 800-unit HUD still fits (`min(k * ui_scale, vp.x / 800.0)` for clusters that must fit). Drop `content_scale_factor`, or keep it only for the FPS label.

### 9. P2: The Settings panel does not re-fit after a window resize; the close X can end up off-screen
- Godot: `scripts/settings_menu.gd:14` (panel size computed once from the viewport at open time), `:41-48` (the "Window size" label is also captured at open).
- Observed (screenshot `resize_settings_land_to_portrait`): open Settings at 1280x720, then resize to 420x900. The panel stays 1000 units wide in an 800-unit viewport, so the right third, including the X button, is clipped. The "Window size" option still reads "Landscape 720p". Plain dialogs are fine because they are capped at 680 and the design width is at least 800.
- Fix: recompute `panel.custom_minimum_size` in a `dim.resized` handler (as `scaled_center` already does for the holder), and refresh the size option from `get_tree().root.size_changed`.

### 10. P2: Fish-o-pedia "batching" is ineffective, and its deferred batches can leak into another tab
- Godot: `scripts/shops.gd:656-677`. `call_deferred` chains queued during a flush run in the same flush, so all 532 rows are built in one frame. Batches only check that the `HFlowContainer` is valid, not that the tab is still the fish-o-pedia.
- Observed (scenario `fishopedia_tab_race`, `fishopedia_batching`): building the tab took 11-25 ms synchronously plus 66-98 ms in the first frame, which is a visible hitch. Switching FISH-O-PEDIA to ACHIEVEMENTS within one frame left 624 rows in the achievements list instead of 152. Real clicks cannot hit the one-frame window, so the race is latent. It becomes real once the batching is fixed to span frames.
- Fix: spread batches with `await get_tree().process_frame` (or a timer). Carry a generation token (`tab_gen`) captured by the batch and stop when it changes.

### 11. P2: Error on every fishing-screen open (non-finite `set_size`)
- Godot: `scripts/fishing_screen.gd:106-112`. During `set_anchors_and_offsets_preset` (`main.gd:60`) the screen is briefly `(W, 0)`. `size.x > 0` passes, `layout_scale` returns 0, and `gb.size = Vector2(vp.x / k, 70)` is infinite. The engine logs `Condition "!std::isfinite(p_size.x) ...` once or twice per open (seen in every fuzz run and in non-headless runs).
- Fix: `var vp := size if size.x > 0 and size.y > 0 else get_viewport_rect().size`, and return early if `k <= 0`. Apply the same guard in `Backdrop._layout`/`art_rect` (`backdrop.gd:47,65`) and `ShopFrame._layout`.

### 12. P2: "Reset all progress" keeps transient session flags
- Godot: `scripts/game.gd:303-307` resets `player` and `tip_index` only. `pending_luck_dialog`, `pending_full_tank_tip`, `lucky_cast_used` and `last_fish_id` (`:68-72`) survive.
- Observed (scenario `reset_keeps_transient_flags`): reset with a pending luck dialog, and the brand-new save opens with "YOU ARE LUCKY!".
- Fix: clear those four fields in `reset_game()`.

### 13. P2: Moving the clock backwards freezes energy and bait regen; the countdown sticks at 4:59
- Godot: `scripts/game.gd:451-468` (`now - energy_time >= REGEN_SEC` never holds while `energy_time` is in the future; `seconds_left` clamps to 299).
- Original: `GameMainMenuActivity.java:244-282` (runnables `bm`/`bn` count elapsed seconds with `bj`/`bk++`, independent of the wall clock while running; spec_progression §3-4).
- Observed (scenario `clock_backwards_stall`): `energy_time` is 2 h ahead, energy is 0, and the timer shows 4:59 with no regen until the wall clock passes it. Rollover is likewise blocked until the future date (`clock_backwards_rollover`, which matches the original date check).
- Fix: in `tick_regen` and `_load_catch_up`, if `energy_time > now` (or `bait_time > now`), clamp the stamp to `now`.

### 14. P2: Quitting during a lucky cast grants a free extra lucky cast
- Godot: `scripts/fishing_screen.gd:553-557` (the lucky cast is consumed and `Game.lucky_cast_used` is set, a transient var), `:656-660`, `:710-712` (luck is reset only in `_after_dialog`), `scripts/game.gd:72`.
- Observed (code trace): `luck` stays 10 and is saved. After a restart `lucky_cast_used` is false, so the next successful landing does `luck = 11`, which is ≥10, and a new lucky cast and luck dialog follow. The original also keeps `aI` in memory, but on Android the process rarely dies mid-cast.
- Fix: when the lucky cast is consumed (`_release_cast`), set `p.luck = 0` immediately, or persist `lucky_cast_used` in the save.

### 15. P2: Exchange wording and unvalidated economy packs
- Godot: `scripts/shops.gd:63`, `:124-126` (TRADE reuses the buy confirm), `scripts/game.gd:366-385`.
- Observed (scenario `exchange_text`): the TRADE confirm reads "Buy 25 COINS? / Buy 25 COINS for 1 pearls?". The verb is wrong for a sale, and "1 pearls" is wrong (the same pluralisation is used for every price).
  - `economy.json` packs are not validated (`exchange_bad_packs`). A `0` pack offers "0 PEARLS for 0 coins". A negative pack has a negative price, so `spend(-250)` adds 250 coins: a coin faucet from a config typo.
- Fix: give `_purchase` a `verb` parameter ("Trade %d pearl%s for %s?") and a singular/plural helper. In `exchange_packs()`, keep only `int(n) > 0`.

### 16. P2 (latent softlock): a tip's `on_close` lambda captures the dialog node, so a non-input close never runs `on_close`
- Godot: `scripts/ui.gd:364-366`. The lambda reads `d.has_meta("navigating")`. `UI.close` defers the call, and when the close happens outside input handling (a timer, tween or coroutine), `d` is already freed: "Lambda capture at index 0 was freed", then "Cannot call method 'has_meta' on a null value", and `on_close` never runs.
- Observed: with the scenario harness closing overlays from a coroutine, the first-open tip and tip 9 left fishing in `BUSY`. Through real input (the X button or Esc) it works (scenarios `tip_close_x`, `tip_close_esc`, `tip_close_help_x` all OK). So this is not user-facing today. It is a trap for any future programmatic close, and `tests/smoke_test.gd:_close_all` would softlock fishing if hints were on.
- Fix: keep the flag in a captured holder instead of on the node (`var nav := [false]`; buttons set `nav[0] = true`; `on_close` checks `nav[0]`), or check `is_instance_valid(d)`.

### 17. P2: Dialogs cannot be operated from the keyboard (except Esc = NO/close)
- Godot: `scripts/ui.gd:233-337` (buttons have `FOCUS_NONE`, and no key handling), `scripts/main.gd:102-109`.
- Observed: Enter and Space do nothing on dialogs, so YES (refill energy, go to bait store, buy, sell rare, reset) cannot be reached without a mouse, although Space/Enter drive fishing.
- Fix: in `UI.popup`, connect a key handler on `dim`. Enter/Space press the last (affirmative) button, or dismiss when there are no buttons. Alternatively, give the YES button focus with a visible focus style.

### 18. P2: Settings is unreachable from the tank, while the Controls page says "Esc: Settings / close panel"
- Godot: `scripts/tank_screen.gd:132-134` (`on_back` returns to fishing), `scripts/settings_menu.gd:112`, `scripts/main.gd:106-107`.
- Fix: add a gear to the tank HUD (or open Settings on Esc when already at the root of the tank), and make the Controls text say "Esc: back / close panel".

### 19. P2: Six-digit-plus currency counts overlap the next HUD icon
- Godot: `scripts/fishing_screen.gd:151-155` (coin label box 84 units, pearl label 66 units, no clipping or shrinking). `shop_frame.gd:73-76` is similar.
- Observed (screenshot `420x900_01_fishing`, coins 1234577 and pearls 98765): the coin digits touch the pearl "+" icon, and the pearl digits run into the "?" help icon. A long play session reaches 5+ digits easily (the all-achievements scenario alone pays 18,930 coins).
- Fix: shrink the font to fit the box (as `_set_bar_text` does), or abbreviate (12.3K).

### 20. P2: Backdrop shader passes `TEXTURE` as a function argument (headless shader-compiler error)
- Godot: `shaders/art_fill.gdshader:21,60` (`extended(TEXTURE, a)`).
- Observed: every headless run logs `Condition "!actions.custom_samplers.has(...tex_builtin)" is true` from `_dump_node_code`, with backtrace `backdrop.gd:29`. GL Compatibility on this Mac renders correctly, so this is log noise today but fragile across renderers.
- Fix: make `extended()` sample `TEXTURE` directly (drop the `sampler2D` parameter), or add a `uniform sampler2D art_tex` set from `Backdrop`.

### 21. P2: Settings persistence and validation
- Godot: `scripts/settings_menu.gd:274-276` with `scripts/settings.gd:79-83` (every `value_changed` tick of a volume slider rewrites `settings.cfg`), and `scripts/settings.gd:86-94` (values are only type-checked).
- Observed (scenario `settings_out_of_range`): `vsync=99, msaa=-3, fps_limit=-10, ui_scale=50, window_mode=7` are all accepted into `values`. `_apply` clamps some of them, but the menu then shows invalid selections and `window_mode=7` matches no branch.
- Fix: clamp or validate per key in `load_settings()`. Debounce `save_settings()` (reuse `_save_debounced`).

## Checked and working (no finding)

| Scenario | Result |
|---|---|
| Full-tank catch | Fish goes to storage with the "doesn't have room" text, and the full-tank tip arms |
| Out of energy, refill with exactly 1 pearl | Pearls 0, energy max, state IDLE |
| Max level (98 to 99) | "You're now level 100!", label "MAX", no further level-ups at 5000 XP, max energy 129 |
| All achievements | 152 GOAL REACHED dialogs, one per dismissal; 4 online-only (Facebook) skipped; ends IDLE; no errors |
| Selling the last (in-tank) fish | Owned/tank 0, sprite removed, the sell achievement chain shows |
| Empty Tank while fish glow | Glow cleared (matches PD:602-607); `daily_pearl` kept for the next rollover |
| Buying with exactly enough coins (red rod, 25) | Works |
| Exchange with exactly 50 coins, trading the last pearl | Works |
| Timers after leaving fishing mid-wait | `gen` guard works; no stray dialog |
| 20 screen switches one frame apart | No errors |
| Tip PREVIOUS/NEXT, Esc ends the tour once | Works |
| Esc through nested overlays (dialog over exchange over shop) | Works |
| 3 days offline, and 1 h sleep while running | Correct catch-up (energy 12 after 1 h) |
| Moving a glowing copy to storage removes one glow even if a non-glowing copy moved | Faithful to PD:978 |
| NEW badges always on the menu buttons | Faithful (spec_ui 9h) |


## Resolution

All findings were fixed in `godot/` (December 2026). Verification: parse check clean
(including the shader), `--run-tests` prints `RESULT: OK (0 failures)` with a regression
check per P0/P1 fix (`_regression_tests` in `tests/smoke_test.gd`), the monkey test
(`audit_fuzz.gd`, scratch copy refreshed from `godot/`) ran seeds 11, 22 and 33 x 1500 steps
with 0 issues, and the changed screens were screenshotted at 800x928, 1280x720, 420x900
and 1000x1000. The fuzz invariants were adjusted for the new pause: an active fishing phase
under Settings is expected (paused), and time spent paused does not count towards
`STUCK_phase`.

| # | Status | Fix |
|---|---|---|
| 1 (P0) | FIXED | `Game.save_game` writes `<save>.tmp`, rotates the old save to `.bak`, renames the temp file. `load_game` falls back to `.bak`; an unreadable file is renamed to `aquapets_save.corrupt-<timestamp>.json` (never deleted). Any version is merged over `new_player()` via `_migrate` (unknown keys kept); a save of another version is first copied to `aquapets_save.v<N>.bak`. For a newer version this keeps the original file rather than disabling autosave. `FileAccess.open` is null-checked. |
| 2 (P1) | FIXED | `_normalise()` coerces every key to its `new_player()` type, merges nested dicts (`lifetime`), drops unknown rod/bait/background/food ids and resets the current ones to the defaults, clamps tank <= owned and glowing <= tank; unknown fish ids are kept but ignored by the tank. |
| 3 (P1) | FIXED | OUT OF BAIT YES only sets a flag; `on_close` opens the bait shop, otherwise runs `_after_dialog`. Screens ignore Space/Enter while an overlay is open. |
| 4 (P1) | FIXED | HAPPY FISH YES sets a flag; `on_close` navigates to the tank, otherwise `_after_dialog`. `_after_dialog` returns when the screen is queued for deletion. Pending events are shown when you return. |
| 5 (P1) | FIXED | `Game.music` remembers `_music_volume`; `ShopFrame` (and Settings) restore track and volume. |
| 6 (P1) | FIXED | Fishing, title and tank `_unhandled_key_input` return while an overlay is open. Settings calls `set_paused(true)` on the screen: the fishing `_process` (meters, animations) stops and bite timers are now a pausable list ticked in `_process` instead of `SceneTreeTimer`s. |
| 7 (P1) | FIXED | `UI.toast` gives the label a fixed width, resets the panel size and is an ordinary (scaled) child of the screen, so overlays opened later draw above it. |
| 8 (P1) | FIXED | `UI.layout_scale` multiplies the boost by `ui_scale`, then caps by the width fit and `MAX_TALL` (1.25) x height so layouts never overflow; `content_scale_factor` stays 1. Changing the setting re-runs every layout (`Main.relayout`). Range is now 60-125%: smaller always shrinks, larger only grows where there is room. |
| 9 | FIXED | Settings re-fits the panel (and its CenterContainer) on every resize, and rebuilds the "Window size" choice on `size_changed`. |
| 10 | FIXED | Fish-o-pedia batches of 60 rows, one per frame (`await process_frame`), stopped by a generation token bumped on every rebuild. |
| 11 | FIXED | `size.x > 0 and size.y > 0` guards in the fishing, shop frame, tank and backdrop layouts; `UI.layout_scale` returns 1 for a degenerate viewport. |
| 12 | FIXED | `reset_game` clears `pending_luck_dialog`, `pending_full_tank_tip`, `lucky_cast_used`, `last_fish_id`. |
| 13 | FIXED | `_clock_guard` pulls future `energy_time`, `bait_time`, `last_feed_check`, `tip_last` back to now in `tick_regen` and `_load_catch_up`. |
| 14 | FIXED | Consuming the lucky cast sets `luck = 0` immediately. |
| 15 | FIXED | `_purchase(verb=...)`: TRADE reads "Trade 1 pearl? / Trade 1 pearl for 25 coins?"; prices use `UI.plural`. `exchange_packs()` keeps positive whole numbers only; prices are never negative. |
| 16 | FIXED | Tip navigation uses a holder (`nav[0]`), so a programmatic close still runs `on_close`. |
| 17 | FIXED | `UI.popup` records the rightmost button (Enter/Space) and the leftmost button or close X (Esc); tap-to-dismiss dialogs close on Enter/Space. |
| 18 | FIXED | Esc opens Settings on every screen when no overlay is open (tank included); the Controls page lists the dialog keys. |
| 19 | FIXED | Coin/pearl labels on the fishing HUD and shop top bar shrink their font to fit. |
| 20 | FIXED | `art_fill.gdshader` samples a `uniform sampler2D art_tex` (set by `Backdrop`) instead of passing `TEXTURE` to a helper; no shader error headless. |
| 21 | FIXED | `Settings._valid` clamps every value on load and on `set_v`; `set_v` saves debounced (0.6 s), and quitting saves immediately. |

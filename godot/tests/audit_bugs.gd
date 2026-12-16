extends Node
## Targeted scenario tests backing docs/audit_bugs.md. Not wired into main.gd: run it from a
## scratch copy of godot/ whose main.gd adds `res://tests/audit_<name>.gd` for `--audit=<name>`
## and whose project name is changed (so user:// is not the real save):
##   godot --headless --path <copy> -- --audit=bugs [--only=s_tank_shop_music,...]
## Lines starting "BUG" are reproductions; "OK" means the scenario behaved.


class LogC extends Logger:
	var errors: Array = []
	var context := ""
	var _mutex := Mutex.new()


	func _log_error(function: String, file: String, line: int, code: String, rationale: String, _editor_notify: bool, error_type: int, _bt: Array) -> void:
		_mutex.lock()
		var bt := ""
		if not _bt.is_empty() and _bt[0] != null:
			bt = String(_bt[0].format()).replace("\n", " <- ").substr(0, 300)
		errors.append({"ctx": context, "msg": "%s:%d %s %s %s (type %d) BT[%s]" % [file, line, function, code, rationale, error_type, bt]})
		_mutex.unlock()


	func _log_message(_message: String, _error: bool) -> void:
		pass


	func take() -> Array:
		_mutex.lock()
		var e := errors.duplicate()
		errors.clear()
		_mutex.unlock()
		return e


var main: Control
var lg: LogC
var results: Array = []


func _ready() -> void:
	lg = LogC.new()
	OS.add_logger(lg)
	_run.call_deferred()


func _wait(sec: float) -> void:
	await get_tree().create_timer(sec).timeout


func _frames(n: int) -> void:
	for i in n:
		await get_tree().process_frame


func report(name: String, bug: bool, detail: String) -> void:
	var errs := lg.take()
	var line := "%s %s: %s" % ["BUG" if bug else "OK ", name, detail]
	if not errs.is_empty():
		line += "  | ERRORS(%d): %s" % [errs.size(), str(errs.slice(0, 3).map(func(e): return e.msg))]
	print(line)
	results.append(line)


func close_all() -> void:
	for i in 12:
		var o: Control = main.top_overlay()
		if o == null:
			return
		UI.close(o)
		await _wait(0.06)


func fresh() -> void:
	Game.reset_game()
	Game.pending_full_tank_tip = false
	Game.pending_luck_dialog = false
	Game.lucky_cast_used = false
	Settings.values.hints = false
	Settings.values.confirm_purchases = true
	Settings.values.reduce_motion = true


func go(screen: String) -> Control:
	main.go(screen)
	await _wait(0.3)
	return main.current


func click(c: Control) -> void:
	var pos: Vector2 = get_viewport().get_final_transform() * c.get_global_rect().get_center()
	for pressed in [true, false]:
		var ev := InputEventMouseButton.new()
		ev.button_index = MOUSE_BUTTON_LEFT
		ev.pressed = pressed
		ev.position = pos
		ev.global_position = pos
		Input.parse_input_event(ev)
		await get_tree().process_frame
		await get_tree().process_frame


func key(code: Key) -> void:
	for pressed in [true, false]:
		var ev := InputEventKey.new()
		ev.keycode = code
		ev.physical_keycode = code
		ev.pressed = pressed
		Input.parse_input_event(ev)
		await get_tree().process_frame
		await get_tree().process_frame


func find_button(root: Node, text: String) -> BaseButton:
	if root == null:
		return null
	for b in root.find_children("*", "BaseButton", true, false):
		if b.is_queued_for_deletion():
			continue
		if b is Button and (b as Button).text == text:
			return b
		for l in b.get_children():
			if l is Label and (l as Label).text == text:
				return b
	return null


func overlay_text(o: Node) -> String:
	if o == null:
		return "<none>"
	var parts: Array = []
	for l in o.find_children("*", "Label", true, false):
		parts.append((l as Label).text)
	return " / ".join(parts).substr(0, 400)


# ------------------------------------------------------------------ scenarios

func s_save_old_version() -> void:
	fresh()
	var old := Game.player.duplicate(true)
	old.version = 1
	old.coins = 777
	old.owned = {"anthias01": 3}
	Game.apply_save(old)
	report("save_old_version_wipes", Game.player.coins != 777, "v1 save with 777 coins loads as coins=%d owned=%s" % [Game.player.coins, Game.player.owned])
	fresh()
	var fut := Game.player.duplicate(true)
	fut.version = 3
	fut.coins = 555
	Game.apply_save(fut)
	report("save_future_version_wipes", Game.player.coins != 555, "v3 save with 555 coins loads as coins=%d" % Game.player.coins)


func s_save_corrupt_file() -> void:
	fresh()
	Game.saving_enabled = true
	Game.player.coins = 999
	Game.save_game()
	var f := FileAccess.open(Game.SAVE_PATH, FileAccess.WRITE)
	f.store_string("{\"version\": 2, \"coins\": 99")  # truncated write
	f.close()
	Game.load_game()
	var coins: int = Game.player.coins
	Game.save_game()
	var bak := FileAccess.file_exists(Game.SAVE_PATH + ".bak") or FileAccess.file_exists(Game.SAVE_PATH + ".corrupt")
	var txt := FileAccess.get_file_as_string(Game.SAVE_PATH)
	Game.saving_enabled = false
	report("save_corrupt_overwritten", not bak, "truncated save -> coins=%d, no backup kept, file now %d bytes of a fresh player (old data unrecoverable)" % [coins, txt.length()])


func s_save_wrong_types() -> void:
	var cases := [
		["bait_array", {"bait": []}],
		["owned_null", {"owned": null}],
		["coins_null", {"coins": null}],
		["lifetime_missing_key", {"lifetime": {"common": 1}}],
		["rods_string", {"rods": "rod_icon_wood"}],
		["bad_current_rod", {"current_rod": "rod_removed"}],
		["bad_current_bait", {"current_bait": "bait_removed"}],
		["bad_tank_bg", {"tank_bg": "tank_removed"}],
		["energy_time_string", {"energy_time": "yesterday"}],
		["food_fed_null", {"food_fed": null}],
	]
	for c in cases:
		fresh()
		var s := Game.player.duplicate(true)
		for k in c[1]:
			s[k] = c[1][k]
		Game.apply_save(s)
		lg.take()
		var fs: Control = await go("fishing")
		await close_all()
		fs = await go("tank")
		await close_all()
		if Game.player.has("lifetime"):
			Game.player.xp = 0
		Game.next_event("main")
		Game.save_game()
		var errs := lg.errors.size()
		report("save_types_" + c[0], errs > 0, "save with %s -> %d engine/script errors after loading + visiting screens" % [str(c[1]), errs])
	fresh()


func s_clock_backwards() -> void:
	fresh()
	var p := Game.player
	var now := Time.get_unix_time_from_system()
	p.energy = 0
	p.energy_time = now + 7200.0  # clock was moved back 2 h after the last award
	Game.tick_regen()
	var s := Game.seconds_left(p.energy_time)
	report("clock_backwards_stall", p.energy == 0, "energy_time 2h in the future: timer shows %d s left and regen is frozen until the wall clock catches up (~2h + 5 min)" % s)
	fresh()
	p = Game.player
	p.food_fed = ["food01"]
	p.last_feed_check = now + 86400.0 * 3
	var rolled := Game.check_day_rollover()
	report("clock_backwards_rollover", not rolled, "last_feed_check 3 days ahead: rollover=%s (glow blocked until that date)" % rolled)


func s_clock_forward() -> void:
	fresh()
	var p := Game.player
	var now := Time.get_unix_time_from_system()
	p.energy = 0
	p.bait[Game.DEFAULT_BAIT] = 0
	p.energy_time = now - 86400.0 * 3
	p.bait_time = now - 86400.0 * 3
	var s := Game.player.duplicate(true)
	Game.apply_save(s)
	report("clock_forward_catchup", not (Game.player.energy == Game.max_energy() and Game.bait_qty(Game.DEFAULT_BAIT) == 10),
		"3 days offline -> energy %d/%d, bait %d/10" % [Game.player.energy, Game.max_energy(), Game.bait_qty(Game.DEFAULT_BAIT)])
	# Live catch-up while running (sleep/wake): one award per frame
	fresh()
	p = Game.player
	p.energy = 0
	p.energy_time = now - 3600.0
	await _frames(30)
	report("live_catchup", p.energy != 12, "after 1h sleep while running: energy=%d (expected 12 within frames)" % p.energy)


func s_full_tank_catch() -> void:
	fresh()
	Settings.values.hints = true
	Game.player.tutorial = 0xFF & ~Game.TUT_FULL_TANK
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	await close_all()
	var p := Game.player
	for i in 20:
		Game.record_catch("anthias01")
		Game.add_to_tank("anthias01")
	var size_before := Game.tank_size()
	fs.state = fs.State.PULL_METER
	fs.hooked = Game.fish["goldfish01"]
	fs.meter_angle = 170.0
	fs._release_pull()
	await _wait(0.2)
	var t := overlay_text(main.top_overlay())
	var ok: bool = Game.in_tank("goldfish01") == 0 and Game.owned("goldfish01") == 1 and t.contains("storage") and Game.tank_size() == size_before
	print("   catch dialog: ", t)
	var t2 := ""
	for i in 6:
		var o = main.top_overlay()
		if o == null:
			break
		t2 += " || " + overlay_text(o).substr(0, 50)
		await click(o.get_meta("panel"))
		await _wait(0.3)
	print("   state after chain: ", fs.State.keys()[fs.state])
	report("full_tank_catch", not ok, "tank %d/%d full; catch goes to storage: %s; next dialog: %s" % [size_before, Game.max_tank(), ok, t2.substr(0, 60)])
	await close_all()
	await _wait(0.3)
	await close_all()
	Settings.values.hints = false


func s_out_of_bait_shop_state() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	Game.player.bait[Game.DEFAULT_BAIT] = 0
	fs.state = fs.State.IDLE
	fs._tap()
	await _wait(0.1)
	var yes := find_button(main.top_overlay(), "YES")
	await click(yes)
	await _wait(0.3)
	var top = main.top_overlay()
	var shop_open: bool = top is ShopFrame
	var st: int = fs.state
	await key(KEY_SPACE)
	await _wait(0.2)
	var st2: int = fs.state
	var top2 = main.top_overlay()
	report("out_of_bait_yes_state", shop_open and st == fs.State.IDLE,
		"after YES on OUT OF BAIT: bait shop open=%s, fishing state=%s; Space behind the shop -> state=%s, top overlay now: %s" % [shop_open, fs.State.keys()[st], fs.State.keys()[st2], overlay_text(top2).substr(0, 50)])
	await close_all()
	await _wait(0.3)
	await close_all()


func s_out_of_energy() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	var p := Game.player
	p.energy = 0
	p.pearls = Game.energy_refill_cost()
	fs.state = fs.State.IDLE
	fs._tap()
	await _wait(0.1)
	await click(find_button(main.top_overlay(), "YES"))
	await _wait(0.3)
	report("energy_refill_exact", not (p.pearls == 0 and p.energy == Game.max_energy() and fs.state == fs.State.IDLE),
		"refill with exactly %d pearl(s): pearls=%d energy=%d state=%s" % [Game.energy_refill_cost(), p.pearls, p.energy, fs.State.keys()[fs.state]])
	await close_all()


func s_max_level() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	var p := Game.player
	p.level = 98
	p.xp = Game.xp_needed()
	fs.state = fs.State.BUSY
	fs._after_dialog()
	await _wait(0.2)
	var t := overlay_text(main.top_overlay())
	await close_all()
	await _wait(0.2)
	p.xp = 5000
	fs._after_dialog()
	await _wait(0.2)
	var extra := main.top_overlay() != null
	report("max_level", p.level != 99 or extra or fs.level_label.text != "MAX",
		"level 98 -> %d, dialog '%s', label '%s', further level-up dialog=%s, energy max %d" % [p.level, t.substr(0, 60), fs.level_label.text, extra, Game.max_energy()])
	await close_all()


func s_all_achievements() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	var p := Game.player
	for id in Game.fish:
		p.unlocked[id] = 500
		p.owned[id] = 20
	for r in ["common", "uncommon", "rare", "legendary"]:
		p.lifetime[r] = 100000
	p.lifetime.total = 400000
	p.fish_sold = 100000
	p.rods = Game.rods.keys()
	p.bgs_bought = 100
	p.upgrades_bought = 100
	var coins0: int = p.coins
	var shown := 0
	fs.state = fs.State.BUSY
	fs._after_dialog()
	for i in 400:
		await _frames(2)
		var o = main.top_overlay()
		if o == null:
			break
		shown += 1
		UI.close(o)
	var online := 0
	for a in Game.achievements.values():
		if Game._achievement_progress(a, Game.type_counts()) < 0:
			online += 1
	report("all_achievements", p.achievements.size() != Game.achievements.size() - online or fs.state != fs.State.IDLE,
		"%d dialogs shown; earned %d/%d (%d online-only); coins +%d; final state %s" % [shown, p.achievements.size(), Game.achievements.size(), online, p.coins - coins0, fs.State.keys()[fs.state]])
	# Collections: only the last caught fish's category is checked
	var done := 0
	for c in Game.categories.values():
		if c.id in p.collections:
			done += 1
	report("collections_after_all_owned", false, "%d/%d collections granted (only last_fish_id's category is checked, by design)" % [done, Game.categories.size()])


func s_sell_last_fish() -> void:
	fresh()
	Settings.values.confirm_purchases = false
	Game.record_catch("goldfish01")
	Game.add_to_tank("goldfish01")
	var ts: Control = await go("tank")
	await close_all()
	var st := Shops.storage(ts, ts._on_tank_changed)
	await _wait(0.2)
	var b := find_button(st, "SELL %d" % Game.sell_value(Game.fish["goldfish01"]))
	await click(b)
	await _wait(0.3)
	report("sell_last_fish", Game.owned("goldfish01") != 0 or Game.in_tank("goldfish01") != 0 or ts.fishes.size() != 0,
		"sold the only (in-tank) fish: owned=%d tank=%d sprites=%d, top=%s" % [Game.owned("goldfish01"), Game.in_tank("goldfish01"), ts.fishes.size(), overlay_text(main.top_overlay()).substr(0, 50)])
	await close_all()
	await _wait(0.2)
	await close_all()


func s_empty_tank_glowing() -> void:
	fresh()
	var p := Game.player
	for id in ["goldfish01", "chromis01"]:
		Game.record_catch(id)
		Game.add_to_tank(id)
	p.food_fed = ["food04"]
	p.last_feed_check = Time.get_unix_time_from_system() - 86400.0 * 2
	Game.check_day_rollover()
	p.daily_pearl = true
	var ts: Control = await go("tank")
	await close_all()
	var pf_before = ts.pearl_fish
	var st := Shops.storage(ts, ts._on_tank_changed)
	await _wait(0.2)
	await click(find_button(st, "EMPTY TANK"))
	await _wait(0.2)
	await click(find_button(main.top_overlay(), "YES"))
	await _wait(0.3)
	report("empty_tank_glowing", Game.glowing_count() != 0 or ts.fishes.size() != 0 or ts.pearl_fish != null,
		"after EMPTY TANK with glowing fish: glowing=%d sprites=%d pearl_fish=%s daily_pearl still %s (pearl kept for later)" % [Game.glowing_count(), ts.fishes.size(), ts.pearl_fish, p.daily_pearl])
	await close_all()
	await _wait(0.2)
	await close_all()


func s_exact_currency() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	var p := Game.player
	p.level = 5
	p.coins = 25
	fs.state = fs.State.IDLE
	fs._menu("rod")
	await _wait(0.3)
	var shop = main.top_overlay()
	var buys: Array = []
	var red_name := String(Game.rods["rod_icon_red"].name).to_upper()
	for b in shop.find_children("*", "TextureButton", true, false):
		for l in b.get_children():
			if l is Label and l.text == "BUY":
				var row: Node = b.get_parent()
				for l2 in row.find_children("*", "Label", true, false):
					if l2.text == red_name:
						buys.append(b)
	# rods sorted coins asc; first BUY is red rod (25 coins)
	await click(buys[0])
	await _wait(0.2)
	await click(find_button(main.top_overlay(), "YES"))
	await _wait(0.3)
	report("exact_coins_rod", not ("rod_icon_red" in p.rods and p.coins == 0),
		"bought red rod with exactly 25 coins: owned=%s coins=%d current=%s" % ["rod_icon_red" in p.rods, p.coins, p.current_rod])
	await close_all()
	await _wait(0.3)
	await close_all()


func s_exchange_edges() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	var p := Game.player
	p.coins = Game.pearls_price(1)
	p.pearls = 0
	fs.state = fs.State.IDLE
	fs._open_currency()
	await _wait(0.3)
	var ex = main.top_overlay()
	await click(find_button(ex, "BUY"))
	await _wait(0.2)
	var confirm := overlay_text(main.top_overlay())
	await click(find_button(main.top_overlay(), "YES"))
	await _wait(0.2)
	var ok1: bool = p.coins == 0 and p.pearls == 1
	await click(find_button(ex, "TRADE"))
	await _wait(0.2)
	var confirm2 := overlay_text(main.top_overlay())
	await click(find_button(main.top_overlay(), "YES"))
	await _wait(0.2)
	var ok2: bool = p.pearls == 0 and p.coins == Game.pearls_value(1)
	report("exchange_exact", not (ok1 and ok2), "buy 1 pearl with exactly %d coins ok=%s; trade last pearl ok=%s" % [Game.pearls_price(1), ok1, ok2])
	report("exchange_text", confirm2.contains("1 pearls") or confirm2.begins_with("Buy"), "TRADE confirm reads: '%s'" % confirm2)
	# Exchange packs from a malformed economy.json
	Game.load_economy({"exchange": {"enabled": true, "packs": [0, -5, "x"]}})
	await close_all()
	await _wait(0.2)
	fs.state = fs.State.IDLE
	fs._open_currency()
	await _wait(0.3)
	var rows := 0
	for b in main.top_overlay().find_children("*", "TextureButton", true, false):
		rows += 1
	Game.load_economy(Game._load_json("res://data/economy.json"))
	report("exchange_bad_packs", rows > 4, "packs [0,-5,\"x\"] build %d buttons (0/negative packs are offered)" % rows)
	await close_all()
	await _wait(0.3)
	await close_all()


func s_food_note_yes_event_lost() -> void:
	fresh()
	var p := Game.player
	Game.record_catch("goldfish01")
	Game.add_to_tank("goldfish01")
	p.glowing = {"goldfish01": 1}
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	await close_all()
	p.xp = Game.xp_needed()
	var lvl: int = p.level
	fs.state = fs.State.IDLE
	await click(fs.food_note)
	await _wait(0.2)
	await click(find_button(main.top_overlay(), "YES"))
	await _wait(0.5)
	report("food_note_yes_event_lost", main.current_name == "tank" and p.level == lvl + 1 and main.top_overlay() == null,
		"HAPPY FISH -> YES with a pending level-up: screen=%s level %d->%d, dialog visible=%s (reward granted on the dying screen, dialog never seen)" % [main.current_name, lvl, p.level, main.top_overlay() != null])
	await close_all()


func s_tank_shop_music() -> void:
	fresh()
	var ts: Control = await go("tank")
	await close_all()
	var v0: float = Game._music.volume_db
	var st := Shops.storage(ts, ts._on_tank_changed)
	await _wait(0.2)
	UI.close(st)
	await _wait(0.3)
	var v1: float = Game._music.volume_db
	report("tank_music_after_shop", absf(v1 - v0) > 0.1, "tank music %.1f dB before opening storage, %.1f dB after closing it" % [v0, v1])


func s_settings_space_cast() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	fs.state = fs.State.IDLE
	await key(KEY_ESCAPE)
	await _wait(0.2)
	var settings_open: bool = main.top_overlay() != null and main.top_overlay().name == "SettingsMenu"
	await key(KEY_SPACE)
	await _wait(0.1)
	report("settings_space_casts", settings_open and fs.state != fs.State.IDLE, "Settings open=%s; Space -> fishing state %s" % [settings_open, fs.State.keys()[fs.state]])
	await close_all()
	fs._fail(1)
	await close_all()
	await _wait(0.2)
	# Gear while waiting for a bite: the bite times out behind the settings panel
	fs.state = fs.State.IDLE
	fs._tap()
	fs.meter_angle = 90.0
	fs._release_cast()
	await _wait(1.0)
	SettingsMenu.open(fs)
	await _wait(9.0)
	var t := overlay_text(main.top_overlay())
	report("settings_does_not_pause", t.contains("GOT AWAY"), "settings opened while waiting for a bite; 9 s later top overlay: %s" % t.substr(0, 40))
	await close_all()
	await _wait(0.3)
	await close_all()


func s_fishopedia_tab_switch() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	var fr := Shops.fishopedia(fs)
	await _wait(0.2)
	var tabs: Array = []
	for b in fr.find_children("*", "TextureButton", true, false):
		for l in b.get_children():
			if l is Label and l.text in ["ACHIEVEMENTS", "COLLECTION", "FISH-O-PEDIA"]:
				tabs.append(b)
	tabs[2].pressed.emit()
	tabs[0].pressed.emit()
	await _wait(0.5)
	var list: HFlowContainer = null
	for c in fr.find_children("*", "HFlowContainer", true, false):
		list = c
	var n := 0
	for c in list.get_children():
		if not c.is_queued_for_deletion():
			n += 1
	var expected := 0
	for a in Game.achievements.values():
		if Game.achievement_progress(a) >= 0:
			expected += 1
	report("fishopedia_tab_race", n != expected, "switch FISH-O-PEDIA -> ACHIEVEMENTS in one frame: list has %d rows (expected %d)" % [n, expected])
	var t0 := Time.get_ticks_msec()
	tabs[2].pressed.emit()
	var dt := Time.get_ticks_msec() - t0
	await _frames(1)
	var dt2 := Time.get_ticks_msec() - t0
	report("fishopedia_batching", false, "fishopedia tab build: %d ms sync, %d ms incl. first frame (deferred batches)" % [dt, dt2])
	await close_all()
	await _wait(0.3)


func s_reset_transient() -> void:
	fresh()
	Game.pending_luck_dialog = true
	Game.player.lucky_casts = 1
	Game.reset_game()
	var fs: Control = await go("fishing")
	await _wait(0.3)
	var t := overlay_text(main.top_overlay())
	report("reset_keeps_transient_flags", t.contains("LUCKY"), "after RESET with a pending luck dialog, fresh save shows: %s" % t.substr(0, 40))
	await close_all()
	await _wait(0.3)
	await close_all()
	Game.pending_luck_dialog = false


func s_reset_via_menu() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	Game.player.coins = 123
	var sm := SettingsMenu.open(fs)
	await _wait(0.2)
	var rb := find_button(sm, "RESET ALL PROGRESS")
	rb.pressed.emit()
	await _wait(0.2)
	var dlg = main.top_overlay()
	find_button(dlg, "RESET").pressed.emit()
	await _wait(0.4)
	report("reset_via_menu", main.current_name != "title" or Game.player.coins != 0, "after RESET: screen=%s coins=%d top=%s" % [main.current_name, Game.player.coins, overlay_text(main.top_overlay()).substr(0, 30)])


func s_timers_after_screen_change() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	fs.state = fs.State.IDLE
	fs._tap()
	fs.meter_angle = 90.0
	fs._release_cast()
	await _wait(1.0)
	var e0: int = Game.player.energy
	main.go("tank")
	await _wait(9.0)
	report("timers_after_screen_change", false, "left fishing while waiting for a bite; 9 s on tank screen, energy %d (cast was paid), no stray dialog=%s" % [e0, main.top_overlay() == null])
	await close_all()


func s_tip_navigation() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	fs.state = fs.State.IDLE
	var calls := [0]
	UI.tip(fs, 15, func(): calls[0] += 1)
	await _wait(0.1)
	await click(find_button(main.top_overlay(), "NEXT"))
	await _wait(0.1)
	var t := overlay_text(main.top_overlay())
	await click(find_button(main.top_overlay(), "PREVIOUS"))
	await _wait(0.1)
	var t2 := overlay_text(main.top_overlay())
	await key(KEY_ESCAPE)
	await _wait(0.2)
	report("tip_navigation", calls[0] != 1 or main.top_overlay() != null, "tip 15 NEXT -> '%s' PREV -> '%s'; Esc ran on_close %d time(s)" % [t.substr(0, 30), t2.substr(0, 30), calls[0]])


func s_collection_back_esc() -> void:
	fresh()
	var fs: Control = await go("fishing")
	await close_all()
	await _wait(0.2)
	fs.state = fs.State.BUSY
	var fr := Shops.fishopedia(fs)
	fr.on_closed = fs._after_dialog
	await _wait(0.2)
	for b in fr.find_children("*", "TextureButton", true, false):
		for l in b.get_children():
			if l is Label and l.text == "COLLECTION":
				b.pressed.emit()
	await _wait(0.2)
	await _wait(0.1)
	await key(KEY_ESCAPE)
	await _wait(0.3)
	report("collection_esc", false, "Esc in fishopedia (collection tab): frame closed=%s, state=%s" % [main.top_overlay() == null, fs.State.keys()[fs.state]])


func s_rapid_screen_switch() -> void:
	fresh()
	for i in 20:
		main.go(["title", "fishing", "tank"][i % 3])
		await _frames(1)
	await _wait(0.5)
	await close_all()
	report("rapid_screen_switch", false, "20 screen switches, 1 frame apart; children of Main: %d" % main.get_child_count())


func s_title_double_click() -> void:
	fresh()
	Settings.values.hints = true
	var t: Control = await go("title")
	t._start()
	t._start()
	await _wait(0.5)
	var screens := 0
	for c in main.get_children():
		if c.name.begins_with("fishing"):
			screens += 1
	var top := overlay_text(main.top_overlay())
	report("title_double_start", not top.contains("WELCOME") and not top.to_upper().contains("TIP") and main.top_overlay() == null,
		"two starts in one frame: fishing screens alive=%d, first-open tip visible=%s ('%s'), tutorial bits=%d" % [screens, main.top_overlay() != null, top.substr(0, 40), Game.player.tutorial])
	await close_all()
	await _wait(0.3)
	await close_all()
	Settings.values.hints = false


func s_settings_cfg_corrupt() -> void:
	var cf := ConfigFile.new()
	cf.set_value("settings", "vsync", 99)
	cf.set_value("settings", "msaa", -3)
	cf.set_value("settings", "fps_limit", -10)
	cf.set_value("settings", "ui_scale", 50.0)
	cf.set_value("settings", "window_mode", 7)
	cf.save(Settings.PATH)
	var keep := Settings.values.duplicate()
	Settings.load_settings()
	var vals := [Settings.values.vsync, Settings.values.msaa, Settings.values.fps_limit, Settings.values.ui_scale, Settings.values.window_mode]
	Settings.apply_all()
	await _frames(2)
	var fps := Engine.max_fps
	var fs: Control = await go("fishing")
	var sm := SettingsMenu.open(fs)
	await _wait(0.2)
	report("settings_out_of_range", true, "settings.cfg vsync=99 msaa=-3 fps=-10 ui_scale=50 window_mode=7 accepted as %s (only type-checked); Engine.max_fps=%d" % [str(vals), fps])
	UI.close(sm)
	Settings.values = keep
	Settings.apply_all()
	DirAccess.remove_absolute(ProjectSettings.globalize_path(Settings.PATH))


func _x_button(o: Node) -> BaseButton:
	for b in o.find_children("*", "TextureButton", true, false):
		if b.texture_normal == Game.ui_tex("icon_x_mark.png"):
			return b
	return null


func s_tip_close_real_input() -> void:
	for how in ["x", "esc", "help_x"]:
		fresh()
		Settings.values.hints = true
		Game.player.tip_last = Time.get_unix_time_from_system()
		var fs: Control = await go("fishing")
		await _wait(0.3)
		if how == "help_x":
			await close_all()
			await _wait(0.3)
			fs.state = fs.State.IDLE
			fs.get_node(".")  # noop
			UI.tip(fs, 3, fs._after_dialog)
			fs.state = fs.State.BUSY
			await _wait(0.2)
		var o = main.top_overlay()
		var t := overlay_text(o).substr(0, 30)
		if how == "esc":
			await key(KEY_ESCAPE)
		else:
			await click(_x_button(o))
		await _wait(0.4)
		var st: int = fs.state
		await click(fs.game_bar)
		await _wait(0.1)
		report("tip_close_" + how, st != fs.State.IDLE, "tip '%s' closed via %s -> state %s; tap afterwards -> %s" % [t, how, fs.State.keys()[st], fs.State.keys()[fs.state]])
		fs._fail(1)
		await close_all()
	Settings.values.hints = false


func _run() -> void:
	main = get_parent()
	Game.saving_enabled = false
	Settings.persist = false
	Engine.time_scale = 1.0
	await _wait(0.5)
	lg.take()
	for s in ["s_save_old_version", "s_save_corrupt_file", "s_save_wrong_types", "s_clock_backwards", "s_clock_forward",
			"s_full_tank_catch", "s_out_of_bait_shop_state", "s_out_of_energy", "s_max_level", "s_all_achievements",
			"s_sell_last_fish", "s_empty_tank_glowing", "s_exact_currency", "s_exchange_edges", "s_food_note_yes_event_lost",
			"s_tank_shop_music", "s_settings_space_cast", "s_fishopedia_tab_switch", "s_reset_transient", "s_reset_via_menu",
			"s_timers_after_screen_change", "s_tip_navigation", "s_collection_back_esc", 
			"s_rapid_screen_switch", "s_title_double_click", "s_settings_cfg_corrupt", "s_tip_close_real_input"]:
		var only := ""
		for a in OS.get_cmdline_user_args():
			if a.begins_with("--only="):
				only = a.trim_prefix("--only=")
		if only != "" and not (s in only.split(",")):
			continue
		print("=== ", s)
		lg.context = s
		await call(s)
		var stray := lg.take()
		if not stray.is_empty():
			print("ERR-AFTER %s: %s" % [s, str(stray.slice(0, 4).map(func(e): return e.msg))])
		await close_all()
		await _wait(0.2)
	print("AUDIT DONE")
	get_tree().quit(0)

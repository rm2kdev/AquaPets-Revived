extends Node
## In-game smoke test. Run:
##   godot --headless --path godot -- --run-tests
##   godot --path godot -- --run-tests --shots=/tmp/shots   (also saves screenshots)

var main: Control
var failures := 0
var shots_dir := ""


func _ready() -> void:
	for arg in OS.get_cmdline_user_args():
		if arg.begins_with("--shots="):
			shots_dir = arg.trim_prefix("--shots=")
	_run.call_deferred()


func _check(cond: bool, msg: String) -> void:
	print(("PASS " if cond else "FAIL ") + msg)
	if not cond:
		failures += 1


func _wait(sec: float) -> void:
	await get_tree().create_timer(sec).timeout


func _shot(name: String) -> void:
	if shots_dir == "":
		return
	await RenderingServer.frame_post_draw
	get_viewport().get_texture().get_image().save_png(shots_dir + "/" + name + ".png")


func _close_all() -> void:
	for i in 10:
		var o: Control = main.top_overlay()
		if o == null:
			return
		UI.close(o)
		await _wait(0.08)


func _window(sz: Vector2i) -> void:
	if DisplayServer.get_name() == "headless":
		return
	DisplayServer.window_set_size(sz)
	await _wait(0.4)


func _button(root: Node, text: String) -> BaseButton:
	for b in root.find_children("*", "BaseButton", true, false):
		if b is Button and (b as Button).text == text:
			return b
		for l in b.get_children():
			if l is Label and (l as Label).text == text:
				return b
	return null


## Economy checks: data/economy.json replaces the IAP currency shop (docs/economy.md).
func _economy_tests(fs) -> void:
	var p := Game.player
	var eco_file := Game._load_json("res://data/economy.json")
	_check(not eco_file.is_empty() and Game.exchange_enabled(), "economy.json loaded, exchange enabled")
	var rate := int(Game.eco("exchange", "coins_per_pearl"))
	var back := int(Game.eco("exchange", "coins_per_pearl_sold"))
	_check(rate > 0 and back > 0 and back < rate, "exchange rates %d/%d: no buy-sell arbitrage" % [rate, back])
	# Defaults when economy.json is missing = the original rules, and partial files merge.
	Game.load_economy({})
	_check(not Game.exchange_enabled() and Game.sell_value(Game.fish["anthias01"]) == 1 and Game.level_up_reward(10).pearls == 0,
		"missing economy.json falls back to the original economy")
	Game.load_economy({"exchange": {"coins_per_pearl": 40}})
	_check(Game.pearls_price(2) == 80 and Game.exchange_packs().size() > 0, "partial economy.json merges over defaults")
	Game.load_economy(eco_file)
	# Exchange math.
	p.coins = 3 * rate
	p.pearls = 0
	_check(Game.buy_pearls(2) and p.coins == rate and p.pearls == 2 and p.pearls_bought == 2, "bought 2 pearls for %d coins" % (2 * rate))
	_check(not Game.buy_pearls(5) and p.pearls == 2 and p.coins == rate, "can't buy pearls without the coins")
	_check(Game.sell_pearls(1) and p.pearls == 1 and p.coins == rate + back and p.pearls_sold == 1, "sold a pearl for %d coins" % back)
	_check(not Game.sell_pearls(5) and p.pearls == 1, "can't sell pearls you don't have")
	# Sell values come from economy.json.
	var sv: Dictionary = Game.eco("sell_values")
	_check(Game.sell_value(Game.fish["anthias01"]) == int(sv.get(String(Game.fish["anthias01"].rarity).to_lower(), -1)), "sell value read from economy.json")
	# Level-up reward fires through the aG chain.
	var lvl: int = p.level
	var c0: int = p.coins
	var p0: int = p.pearls
	p.xp = Game.xp_needed()
	var ev := Game.next_event("main")
	var rw := Game.level_up_reward(lvl + 2)
	_check(p.level == lvl + 1 and p.pearls == p0 + int(rw.pearls) and p.coins == c0 + int(rw.coins) and int(rw.pearls) > 0
		and String(ev.get("body", "")).contains("awarded"), "level-up awards %d pearl(s) + %d coins" % [rw.pearls, rw.coins])
	var every := int(Game.eco("level_up", "milestone_every"))
	if every > 0:
		_check(int(Game.level_up_reward(every).pearls) == int(Game.eco("level_up", "pearls")) + int(Game.eco("level_up", "milestone_pearls")), "milestone level bonus")
	# Daily pearl chance floor.
	_check(is_equal_approx(Game.daily_pearl_chance("food01"), maxf(0.25, float(Game.eco("daily_pearl", "min_chance")))), "daily pearl chance floor applied")
	# Pearl drops on catches: force the chance to 100% for a legendary landing.
	var cp: Dictionary = Game.economy.catch_pearls
	var keep_leg = cp.legendary
	cp.legendary = 1.0
	var leg := ""
	for id in Game.fish:
		if String(Game.fish[id].rarity).to_lower() == "legendary":
			leg = id
			break
	p0 = p.pearls
	fs.hooked = Game.fish[leg]
	fs.meter_angle = 170.0
	fs.state = fs.State.PULL_METER
	fs._release_pull()
	await _wait(0.2)
	var dlg: Control = main.top_overlay()
	var body_ok := false
	if dlg:
		for l in dlg.find_children("*", "Label", true, false):
			if (l as Label).text.contains("+1 pearl"):
				body_ok = true
	_check(p.pearls == p0 + 1 and body_ok, "legendary catch brought a pearl and the catch dialog says so")
	await _shot("22_catch_pearl")
	cp.legendary = keep_leg
	_check(Game.catch_pearl_drop("common") == 0, "commons never drop pearls")
	await _close_all()
	# Fishing-screen +coin icon opens the exchange; BUY works end to end.
	fs.state = fs.State.IDLE
	fs._open_currency()
	await _wait(0.3)
	var ex = main.top_overlay()
	_check(ex is ShopFrame and ex.is_exchange, "fishing screen currency icon opens the exchange")
	await _shot("23_exchange")
	p.coins = rate + 7
	p0 = p.pearls
	var buy := _button(ex, "BUY")
	if buy:
		buy.pressed.emit()
	_check(buy != null and p.pearls == p0 + 1 and p.coins == 7, "exchange BUY: 1 pearl for %d coins" % rate)
	await _wait(0.1)
	var trade := _button(ex, "TRADE")
	if trade:
		trade.pressed.emit()
	_check(trade != null and p.pearls == p0 and p.coins == 7 + back, "exchange TRADE: 1 pearl for %d coins" % back)
	p.coins = 0
	await _wait(0.1)
	buy = _button(ex, "BUY")
	buy.pressed.emit()
	await _wait(0.2)
	var pop: Control = main.top_overlay()
	_check(pop != ex and p.coins == 0, "not enough coins popup on the exchange")
	UI.close(pop)
	await _wait(0.2)
	_check(main.top_overlay() == ex, "the exchange doesn't reopen itself")
	await _close_all()
	# Shop top bar +pearl icon opens the exchange; "Get more pearls!" leads there too.
	var rs := Shops.rod_shop(fs)
	await _wait(0.2)
	rs.open_currency()
	await _wait(0.2)
	_check(main.top_overlay() is ShopFrame and main.top_overlay().is_exchange, "shop top bar opens the exchange")
	await _close_all()
	rs = Shops.rod_shop(fs)
	p.pearls = 0
	Shops._purchase(rs, "WAND", 10, "pearls", 0, "", null, func(): pass)
	await _wait(0.1)
	UI.close(main.top_overlay())
	await _wait(0.2)
	_check(main.top_overlay() is ShopFrame and main.top_overlay().is_exchange, "\"Get more pearls!\" opens the exchange")
	await _close_all()
	# Purchases with exchanged pearls still work (new local day: fresh daily allowance).
	p.exchange_today = 0
	p.coins = 10 * rate
	_check(Game.buy_pearls(10), "exchanged 10 pearls")
	rs = Shops.rod_shop(fs)
	Shops._purchase(rs, "MAGIC SCEPTRE", 10, "pearls", 1, "", null, func(): p.rods.append("rod_icon_wand"))
	_check("rod_icon_wand" in p.rods and p.pearls == 0, "bought a 10-pearl rod with exchanged pearls")
	await _close_all()
	# Out of energy with no pearls: dialog 14 dismiss opens the exchange.
	p.energy = 0
	p.pearls = 0
	fs.state = fs.State.IDLE
	fs._tap()
	await _wait(0.1)
	var yes := _button(main.top_overlay(), "YES")
	if yes:
		yes.pressed.emit()
	await _wait(0.2)
	UI.close(main.top_overlay())
	await _wait(0.2)
	_check(main.top_overlay() is ShopFrame and main.top_overlay().is_exchange, "out of energy + no pearls leads to the exchange")
	await _close_all()
	await _wait(0.2)
	await _close_all()
	await _wait(0.2)
	_check(fs.state == fs.State.IDLE, "fishing idle after the exchange closes (state %d)" % fs.state)
	# Closing a shop opened from the menu returns the fishing screen to idle (ShopFrame.on_closed).
	fs._menu("rod")
	await _wait(0.2)
	UI.close(main.top_overlay())
	await _wait(0.3)
	await _close_all()
	await _wait(0.2)
	_check(fs.state == fs.State.IDLE, "rod shop close runs on_closed (state %d)" % fs.state)
	# Old saves without the new keys load with safe defaults.
	var orig: Dictionary = Game.player
	var old := p.duplicate(true)
	old.erase("pearls_bought")
	old.erase("pearls_sold")
	old.coins = 12.0
	Game.apply_save(old)
	_check(Game.player.pearls_bought == 0 and Game.player.pearls_sold == 0 and Game.player.coins is int and Game.player.coins == 12, "old save without exchange keys loads")
	Game.player = orig
	p.coins = 0
	p.pearls = 5
	Game.currency_changed.emit()


## Regression checks for the audit fixes (docs/audit_*.md, "Resolution").
func _regression_tests(fs) -> void:
	var p := Game.player
	var orig_player: Dictionary = Game.player  # _run keeps a reference to this dictionary
	var saved_player: Dictionary = p.duplicate(true)
	# ---- saves: migration, unknown keys, atomic write + .bak, corrupt fallback (scratch file only)
	var real_path: String = Game.save_path
	Game.save_path = "user://aq_smoke_save.json"
	Game.saving_enabled = true
	_clean_scratch_saves()
	_write("user://aq_smoke_save.json", JSON.stringify({"version": 1, "coins": 777, "level": 5, "future_key": 3}))
	Game.load_game()
	_check(Game.player.coins == 777 and Game.player.level == 5 and Game.player.version == Game.SAVE_VERSION
		and int(Game.player.get("future_key", 0)) == 3, "v1 save migrates forward, keeps coins/level and unknown keys")
	_check(FileAccess.file_exists("user://aq_smoke_save.v1.bak"), "pre-migration copy kept as .v1.bak")
	Game.save_game()
	Game.player.coins = 778
	Game.save_game()
	var main_ok: bool = JSON.parse_string(FileAccess.get_file_as_string("user://aq_smoke_save.json")) is Dictionary
	var bak = JSON.parse_string(FileAccess.get_file_as_string("user://aq_smoke_save.json.bak"))
	_check(main_ok and bak is Dictionary and int(bak.coins) == 777 and not FileAccess.file_exists("user://aq_smoke_save.json.tmp"),
		"atomic save: new file written, previous save kept as .bak")
	_write("user://aq_smoke_save.json", "{\"version\": 2, \"coins\": 99")
	Game.load_game()
	_check(Game.player.coins == 777 and _corrupt_files() == 1, "corrupt save falls back to .bak and is moved aside")
	_write("user://aq_smoke_save.json", "garbage")
	_write("user://aq_smoke_save.json.bak", "also garbage")
	Game.load_game()
	_check(Game.player.coins == int(Game.eco("start", "coins")) and _corrupt_files() == 2, "both unreadable: fresh start, corrupt file kept aside")
	_clean_scratch_saves()
	Game.saving_enabled = false
	Game.save_path = real_path
	# ---- malformed fields and stale ids
	var bad := saved_player.duplicate(true)
	bad.current_rod = "rod_removed"
	bad.current_bait = "bait_removed"
	bad.bait = []
	bad.lifetime = {"common": 1}
	bad.rods = "rod_icon_wood"
	bad.food_fed = null
	bad.tank_bg = "tank_gone"
	bad.current_food = "food_gone"
	bad.owned = {"anthias01": 1, "fish_from_the_future": 2}
	bad.tank = {"anthias01": 5, "fish_from_the_future": 2}
	bad.glowing = {"anthias01": 3}
	Game.apply_save(bad)
	var q := Game.player
	_check(q.current_rod == Game.DEFAULT_ROD and q.current_bait == Game.DEFAULT_BAIT and q.tank_bg == Game.DEFAULT_TANK
		and q.current_food == "" and q.bait is Dictionary and q.lifetime.has("uncommon") and q.rods == [Game.DEFAULT_ROD]
		and q.food_fed is Array, "bad types and unknown rod/bait/tank/food ids repaired")
	_check(Game.in_tank("anthias01") == 1 and int(q.glowing.anthias01) == 1 and q.owned.has("fish_from_the_future")
		and Game.tank_size() == int(Game.fish.anthias01.size), "unknown fish kept in the save but ignored by the tank")
	fs._refresh_hud()
	_check(Game.next_player_achievement() is Dictionary, "HUD and achievements run on the repaired save")
	Game.player = saved_player
	p = Game.player
	Game.currency_changed.emit()
	# ---- clock moved back, reset flags, lucky cast, stranded daily pearl, pack validation
	var now := Time.get_unix_time_from_system()
	p.energy = 0
	p.energy_time = now + 7200.0
	Game.tick_regen()
	_check(float(p.energy_time) <= now + 1.0 and Game.seconds_left(p.energy_time) <= Game.REGEN_SEC, "clock set back: regen stamp clamped to now")
	p.energy = 20
	var keep := saved_player.duplicate(true)
	Game.pending_luck_dialog = true
	Game.lucky_cast_used = true
	Game.reset_game()
	_check(not Game.pending_luck_dialog and not Game.lucky_cast_used and not Game.pending_full_tank_tip, "reset clears transient flags")
	Game.player = keep
	p = Game.player
	p.luck = 10
	p.lucky_casts = 1
	fs.state = fs.State.THROW_METER
	fs.meter_angle = 90.0
	fs._release_cast()
	_check(p.luck == 0 and p.lucky_casts == 0, "lucky cast resets luck immediately (no free cast after a quit)")
	fs.gen += 1
	fs._after_dialog()
	await _wait(0.1)
	await _close_all()
	p.owned["goldfish01"] = Game.owned("goldfish01") + 1
	p.tank = {"goldfish01": 1}
	p.glowing = {"goldfish01": 1}
	p.daily_pearl = true
	var pr0: int = p.pearls
	Game.remove_from_tank("goldfish01")
	_check(p.pearls > pr0 and not p.daily_pearl, "daily pearl paid when its last glowing fish leaves the tank")
	var eco_file := Game._load_json("res://data/economy.json")
	Game.load_economy({"exchange": {"packs": [0, -5, 3, 3, "x"]}})
	_check(Game.exchange_packs() == [3] and Game.pearls_price(-4) == 0, "exchange packs validated (no free or negative packs)")
	Game.load_economy(eco_file)
	# ---- exchange daily allowance
	var cap := Game.exchange_daily_limit()
	_check(cap == 10, "exchange.daily_buy_limit is 10")
	p.exchange_today = 0
	p.exchange_day = ""
	p.coins = 20 * Game.pearls_price(1)
	_check(Game.buy_pearls(10) and Game.exchange_buy_left() == 0, "bought the 10 pearls a day allowance")
	_check(not Game.buy_pearls(1), "11th pearl of the day refused")
	p.exchange_day = "2000-01-01"
	_check(Game.exchange_buy_left() == cap and Game.buy_pearls(1), "allowance resets on a new local day")
	# Pellet loop bound: 2 platinum casts per pearl, everything landed and sold, all pearls bought.
	var pellet: Dictionary = Game.baits["bait_icon_pellet04"]
	var rates: Array = pellet.rates
	var tot := 0.0
	var ev_sell := 0.0
	for i in 4:
		tot += float(rates[i])
	for i in 4:
		ev_sell += float(rates[i]) / tot * float(Game.eco("sell_values", Game.RARITY_ORDER[i], 0))
	var casts := cap * int(pellet.quantity) / int(pellet.cost)
	var net := casts * ev_sell - cap * Game.pearls_price(1)
	_check(net < 700.0, "capped pellet loop stays under 700 coins/day (%.0f)" % net)
	# Exchange shows the allowance and TRADE wording.
	Settings.values.confirm_purchases = true
	p.exchange_today = 3
	p.exchange_day = Game.local_date(Time.get_unix_time_from_system())
	p.pearls = 4
	var ex: ShopFrame = Shops.currency_shop(fs)
	await _wait(0.2)
	_check(_has_text(ex, "7 pearls left to buy today"), "exchange shows the remaining allowance")
	_button(ex, "TRADE").pressed.emit()
	await _wait(0.2)
	_check(_has_text(main.top_overlay(), "Trade 1 pearl for 25 coins?"), "TRADE confirm wording")
	await _close_all()
	Settings.values.confirm_purchases = false
	# ---- Shared Tank achievements via PHOTO (once per local day)
	p.photo_day = ""
	p.photos_saved = 0
	p.achievements.erase("achievement34")
	_check(Game.record_photo() and not Game.record_photo() and p.photos_saved == 1, "photo counts once per day")
	var ach := Game.next_player_achievement()
	var ok34 := false
	while not ach.is_empty():
		if ach.id == "achievement34":
			ok34 = true
		p.achievements.append(ach.id)
		ach = Game.next_player_achievement()
	_check(ok34, "first saved photo earns Shared Tank for the First Time")
	p.photo_day = "2000-01-01"
	_check(Game.record_photo() and p.photos_saved == 2, "a photo on a later day counts again")
	# ---- photo toast is a readable size and sits under later overlays
	var toast := UI.toast(fs, "Tank photo saved to\n/Users/someone/Pictures/AquaPets-2026-12-16T10-00-00.png")
	await _wait(0.1)
	var tp: PanelContainer = toast.get_child(0)
	_check(tp.size.y < 300.0 and tp.size.x <= 621.0, "toast panel %.0fx%.0f" % [tp.size.x, tp.size.y])
	toast.queue_free()
	# ---- out of bait -> YES: shop open and the fishing screen stays BUSY under it
	await _close_all()
	fs.state = fs.State.IDLE
	p.current_bait = Game.DEFAULT_BAIT
	p.bait[Game.DEFAULT_BAIT] = 0
	fs._tap()
	await _wait(0.1)
	_button(main.top_overlay(), "YES").pressed.emit()
	await _wait(0.3)
	var shop: Control = main.top_overlay()
	_check(shop is ShopFrame and fs.state == fs.State.BUSY, "OUT OF BAIT YES: bait shop open, fishing BUSY (state %d)" % fs.state)
	await _key(KEY_SPACE)
	_check(fs.state == fs.State.BUSY and main.top_overlay() == shop, "Space behind the bait shop does nothing")
	await _close_all()
	await _wait(0.2)
	_check(fs.state == fs.State.IDLE, "bait shop closed: fishing idle")
	p.bait[Game.DEFAULT_BAIT] = 10
	# ---- Settings is modal and pauses fishing; Esc opens Settings from the tank
	SettingsMenu.open(fs)
	await _wait(0.1)
	_check(fs.paused, "Settings pauses the fishing screen")
	await _key(KEY_SPACE)
	_check(fs.state == fs.State.IDLE, "Space with Settings open does not cast")
	await _key(KEY_ESCAPE)
	await _wait(0.1)
	_check(main.top_overlay() == null and not fs.paused, "Esc closes Settings and unpauses")
	fs._tap()
	fs.meter_angle = 90.0
	fs._release_cast()
	await _wait(1.0)
	_check(fs.state == fs.State.WAITING and fs._timers.size() > 0, "waiting for a bite")
	var left0: float = fs._timers[0][0]
	SettingsMenu.open(fs)
	await _wait(0.6)
	_check(fs.state == fs.State.WAITING and is_equal_approx(fs._timers[0][0], left0), "bite timers frozen while Settings is open")
	await _close_all()
	fs.gen += 1
	fs._after_dialog()
	await _close_all()
	# Dialog keys: Enter = rightmost (YES), Esc = leftmost (NO).
	var hit := [""]
	UI.popup(fs, {"title": "T", "body": "B", "buttons": [["NO", func(): hit[0] = "no"], ["YES", func(): hit[0] = "yes"]]})
	await _wait(0.1)
	await _key(KEY_ENTER)
	_check(hit[0] == "yes" and main.top_overlay() == null, "Enter confirms a dialog (YES)")
	UI.popup(fs, {"title": "T", "body": "B", "buttons": [["NO", func(): hit[0] = "no"], ["YES", func(): hit[0] = "yes"]]})
	await _wait(0.1)
	await _key(KEY_ESCAPE)
	_check(hit[0] == "no" and main.top_overlay() == null, "Esc picks NO on a dialog")
	# Programmatic close of a tip still runs its on_close (holder, not a captured dialog).
	var tip_closed := [false]
	var tipd := UI.tip(fs, 3, func(): tip_closed[0] = true)
	await _wait(0.1)
	get_tree().create_timer(0.05).timeout.connect(func(): UI.close(tipd))
	await _wait(0.3)
	_check(tip_closed[0], "tip closed from a timer runs on_close")
	await _close_all()
	fs.state = fs.State.IDLE
	# ---- Interface scale really changes the layout
	var k1 := UI.layout_scale(Vector2(2275, 1280))
	Settings.values.ui_scale = 0.6
	var k06 := UI.layout_scale(Vector2(2275, 1280))
	Settings.values.ui_scale = 1.25
	var k16 := UI.layout_scale(Vector2(1280, 1280))
	Settings.values.ui_scale = 1.0
	var k1sq := UI.layout_scale(Vector2(1280, 1280))
	Settings.values.ui_scale = 1.25
	var kport := UI.layout_scale(Vector2(800, 1280))
	Settings.values.ui_scale = 1.0
	_check(k06 < k1 and k16 > k1sq and k16 <= UI.MAX_TALL and kport <= 1.0, "interface scale: 60%% %.2f, 100%% %.2f, square 100%%/125%% %.2f/%.2f (portrait capped %.2f)" % [k06, k1, k1sq, k16, kport])
	Settings.set_v("ui_scale", 9.0)
	_check(is_equal_approx(Settings.get_v("ui_scale"), 1.25), "out-of-range interface scale clamped")
	Settings.set_v("ui_scale", 1.0)
	# ---- Fish-o-pedia: gift fish listed but outside the Found denominator
	var gifts := 0
	for id in Game.fish:
		if Shops.is_gift(Game.fish[id]):
			gifts += 1
	var fo := Shops.fishopedia(fs)
	await _wait(0.1)
	_button(fo, "FISH-O-PEDIA").pressed.emit()
	await _wait(0.3)
	_check(gifts > 0 and _has_text(fo, "/ %d" % (Game.fish.size() - gifts)), "Fish Found excludes %d gift fish" % gifts)
	await _close_all()
	# ---- green rod loot table ids are real fish now
	var green: Array = Game.loot.get("loot_rod_20", [])
	_check(green.any(func(id): return String(id).begins_with("mermaid")) and green.all(func(id): return Game.fish.has(id)),
		"green rod mermaid ids resolve")
	# ---- HAPPY FISH -> YES: goes to the tank without consuming the pending level-up
	p.glowing = {}
	for id in p.tank:
		p.glowing[id] = 1
		break
	if p.glowing.is_empty():
		p.owned["goldfish01"] = Game.owned("goldfish01") + 1
		p.tank["goldfish01"] = 1
		p.glowing = {"goldfish01": 1}
	p.daily_pearl = false
	var lvl: int = p.level
	p.xp = Game.xp_needed()
	fs.state = fs.State.IDLE
	fs._refresh_hud()
	fs.food_note.pressed.emit()
	await _wait(0.1)
	_button(main.top_overlay(), "YES").pressed.emit()
	await _wait(0.4)
	_check(main.current_name == "tank" and p.level == lvl, "HAPPY FISH YES: tank opened, level-up still pending")
	# ---- tank music volume survives a shop round trip; Esc opens Settings in the tank
	var ts = main.current
	await _close_all()
	var db0: float = Game._music.volume_db
	Shops.storage(ts, ts._on_tank_changed)
	await _wait(0.2)
	await _close_all()
	await _wait(0.1)
	_check(Game._music_name == "aquapets_tank_v2" and is_equal_approx(Game._music.volume_db, db0), "tank music volume restored after a shop (%.1f dB)" % Game._music.volume_db)
	await _key(KEY_ESCAPE)
	await _wait(0.1)
	var so: Control = main.top_overlay()
	_check(so != null and so.name == "SettingsMenu", "Esc opens Settings from the tank")
	await _close_all()
	# Storage first visit shows the Tank Storage tip once (flag 4).
	Settings.values.hints = true
	p.tutorial = p.tutorial & ~Game.TUT_STORAGE_VISIT
	Shops.storage(ts)
	await _wait(0.2)
	_check(Game.tutorial_done(Game.TUT_STORAGE_VISIT) and main.top_overlay() != null and not (main.top_overlay() is ShopFrame), "first Storage visit shows tip 10")
	Settings.values.hints = false
	await _close_all()
	main.go("fishing")
	await _wait(0.4)
	_check(p.level == lvl + 1, "pending level-up shown after returning from the tank")
	await _close_all()
	await _wait(0.2)
	p.xp = 0
	p.glowing = {}
	var cur: Dictionary = Game.player
	if not is_same(cur, orig_player):
		orig_player.clear()
		orig_player.merge(cur)
		Game.player = orig_player


func _write(path: String, text: String) -> void:
	var f := FileAccess.open(path, FileAccess.WRITE)
	f.store_string(text)
	f.close()


func _corrupt_files() -> int:
	var n := 0
	for f in DirAccess.get_files_at("user://"):
		if f.begins_with("aq_smoke_save.corrupt-"):
			n += 1
	return n


func _clean_scratch_saves() -> void:
	for f in DirAccess.get_files_at("user://"):
		if f.begins_with("aq_smoke_save"):
			DirAccess.remove_absolute(ProjectSettings.globalize_path("user://" + f))


func _has_text(root: Node, text: String) -> bool:
	if root == null:
		return false
	for l in root.find_children("*", "Label", true, false):
		if (l as Label).text.contains(text):
			return true
	return false


## Real key press through the input pipeline (screens and Main see it like a user's key).
func _key(code: Key) -> void:
	for pressed in [true, false]:
		var ev := InputEventKey.new()
		ev.keycode = code
		ev.physical_keycode = code
		ev.pressed = pressed
		Input.parse_input_event(ev)
		await get_tree().process_frame
	await get_tree().process_frame


func _run() -> void:
	Game.saving_enabled = false
	Settings.persist = false
	Settings.values.hints = false
	Settings.values.confirm_purchases = false
	Settings.values.reduce_motion = true
	Game.reset_game()
	main = get_parent()
	var p := Game.player
	_check(p.coins == 0 and p.pearls == 5 and p.energy == 30 and Game.bait_qty() == 10 and p.tank.is_empty(), "new-player defaults match PlayerData")
	_check(Game.xp_needed(0) == 5 and Game.xp_needed(2) == 15 and Game.xp_needed(9) == 100 and Game.xp_needed(25) == 200, "XP table matches")
	_check(Game.max_energy() == 30, "maxEnergy = level + 30")

	var seen := {}
	for i in 400:
		seen[Game.pick_fish(0).rarity] = true
	_check(not seen.has("rare") and not seen.has("legendary") and seen.has("common"), "black bug rarities: %s" % str(seen.keys()))
	p.current_bait = "bait_icon_pellet04"
	p.current_rod = "rod_icon_wand"
	seen = {}
	for i in 400:
		seen[Game.pick_fish(0).rarity] = true
	_check(seen.has("legendary"), "platinum pellet + wand can roll legendary: %s" % str(seen.keys()))
	p.current_bait = Game.DEFAULT_BAIT
	p.current_rod = Game.DEFAULT_ROD

	await _window(Vector2i(540, 864))
	main.go("fishing")
	await _wait(0.4)
	await _close_all()
	var fs = main.current
	_check(fs.state == fs.State.IDLE, "fishing screen idle")
	await _shot("01_fishing")

	fs._tap()
	_check(fs.state == fs.State.THROW_METER, "throw meter shown")
	await _wait(0.45)
	await _shot("02_throw_meter")
	fs.meter_angle = 176.0
	fs._release_cast()
	_check(fs.state == fs.State.CASTING and fs.cast_bonus == 0, "PERFECT cast with wood rod gives +0 bonus")
	await _wait(1.0)
	_check(fs.state == fs.State.WAITING, "cast landed after the 880 ms throw animation")
	_check(Game.bait_qty() == 9 and p.energy == 29, "bait and energy spent on landing")
	var t := 0.0
	while fs.state == fs.State.WAITING and t < 9.0:
		await _wait(0.1)
		t += 0.1
	_check(fs.state == fs.State.BITE and t >= 0.9 and t <= 7.7, "bite after %.1fs (1.0-7.5 s)" % t)
	await _shot("03_bite")
	fs._tap()
	_check(fs.state == fs.State.PULL_METER, "hooked, pull meter")
	await _wait(0.3)
	await _shot("04_pull_meter")
	fs.meter_angle = 170.0
	fs._release_pull()
	var fid: String = fs.hooked.id
	_check(Game.owned(fid) == 1 and Game.in_tank(fid) == 1, "caught %s and it went into the tank" % fid)
	_check(p.lifetime.total == 1 and p.luck == 1, "lifetime count and luck incremented")
	await _wait(0.3)
	await _shot("05_catch_dialog")
	var coins_before: int = p.coins
	UI.close(main.top_overlay())
	await _wait(0.3)
	var o: Control = main.top_overlay()
	_check(o != null and p.coins > coins_before and p.achievements.size() == 1, "GOAL REACHED achievement awarded on dismiss (%s)" % str(p.achievements))
	await _shot("06_achievement")
	await _close_all()
	await _wait(0.2)
	_check(fs.state == fs.State.IDLE, "back to idle after the chain")

	p.luck = 4
	fs._tap()
	fs.meter_angle = 90.0
	fs._release_cast()
	await _wait(1.0)
	fs._tap()
	_check(p.luck == 0 and main.top_overlay() != null, "tapping during the wait = TOO EARLY, luck reset")
	await _close_all()

	p.xp = 5
	p.energy = 3
	fs.state = fs.State.BUSY
	UI.popup(fs, {"title": "x", "body": "y", "on_close": fs._after_dialog})
	await _wait(0.1)
	UI.close(main.top_overlay())
	await _wait(0.3)
	_check(p.level == 1 and p.xp == 0 and p.energy == 31, "level up: excess XP dropped, energy refilled to 31")
	await _shot("07_level_up")
	await _close_all()

	p.luck = 9
	p.lucky_casts = 0
	fs.hooked = Game.fish["anthias01"]
	fs.meter_angle = 170.0
	fs.state = fs.State.PULL_METER
	fs._release_pull()
	_check(p.lucky_casts == 1 and Game.pending_luck_dialog, "10th landing earns a lucky cast")
	await _close_all()

	p.energy = 0
	fs.state = fs.State.IDLE
	fs._tap()
	_check(main.top_overlay() != null and fs.state == fs.State.BUSY, "out of energy dialog")
	await _shot("08_out_of_energy")
	await _close_all()
	p.energy = 20

	await _economy_tests(fs)
	await _regression_tests(fs)
	fs = main.current

	p.coins = 500
	var rs := Shops.rod_shop(fs)
	await _wait(0.3)
	await _shot("09_rod_shop")
	Shops._purchase(rs, "RED", 25, "coins", 2, "", null, func(): p.rods.append("rod_icon_red"))
	_check("rod_icon_red" in p.rods and p.coins == 475, "bought the red rod for 25 coins at level 2")
	await _close_all()
	Shops.bait_shop(fs)
	await _wait(0.3)
	await _shot("10_bait_shop")
	await _close_all()
	Shops.fishopedia(fs)
	await _wait(0.5)
	await _shot("11_achievements")
	await _close_all()

	for id in ["goldfish01", "chromis01", "crab01", "betta01", "angelfish05"]:
		Game.record_catch(id)
		Game.add_to_tank(id)
	p.food_purchased = ["food04"]
	p.current_food = "food04"
	main.go("tank")
	await _wait(0.5)
	await _close_all()
	var ts = main.current
	var tank_count := 0
	for id in p.tank:
		tank_count += int(p.tank[id])
	_check(ts.fishes.size() == tank_count, "tank spawned %d fish" % ts.fishes.size())
	_check(DisplayServer.get_name() == "headless" or abs(ts.vw - 2048.0) < 2.0, "virtual world width = sh*sh/sw = %.0f" % ts.vw)
	await _wait(1.5)
	await _shot("12_tank")
	ts._touch_down(Vector2(400, 500))
	ts._touch_up(Vector2(400, 500))
	ts._touch_down(Vector2(400, 500))
	ts._touch_up(Vector2(400, 500))
	var active := 0
	for pl in ts.pellets:
		if pl.active:
			active += 1
	_check(active == 1 and (p.food_fed as Array).has("food04"), "double-tap dropped a pellet and recorded the feed")
	await _wait(0.6)
	await _shot("13_tank_feeding")

	p.last_feed_check = Time.get_unix_time_from_system() - 86400.0 * 1.5
	_check(Game.check_day_rollover(), "rollover fired")
	_check(Game.glowing_count() == tank_count and p.current_food == "" and p.food_purchased.is_empty(), "all tank fish glow, food cleared")
	main.go("tank")
	await _wait(0.5)
	await _close_all()
	ts = main.current
	var glowing := 0
	for f in ts.fishes:
		if f.glowing:
			glowing += 1
	_check(glowing == ts.fishes.size(), "glowing sprites in tank: %d" % glowing)
	var gf = ts.fishes[ts.fishes.size() - 1]
	gf.dur = 0.0
	var c0: int = p.coins
	var pr0: int = p.pearls
	ts._touch_up(Vector2(ts._screen_x(gf.x, gf.depth) + gf.w / 2.0, gf.y + gf.h / 2.0))
	_check(not gf.glowing and (p.coins > c0 or p.pearls > pr0), "tapping a glowing fish paid out (coins %d->%d, pearls %d->%d)" % [c0, p.coins, pr0, p.pearls])
	await _wait(0.4)
	await _shot("14_tank_reward")
	Shops.tank_store(ts, ts._on_tank_changed)
	await _wait(0.3)
	await _shot("15_tank_store")
	await _close_all()
	Shops.storage(ts, ts._on_tank_changed)
	await _wait(0.3)
	await _shot("16_storage")
	var sold_before: int = p.fish_sold
	c0 = p.coins
	Game.sell_fish("crab01")
	_check(p.fish_sold == sold_before + 1 and p.coins == c0 + Game.sell_value(Game.fish["crab01"]), "selling pays the original sell value")
	await _close_all()

	await _window(Vector2i(1280, 720))
	await _wait(0.3)
	_check(DisplayServer.get_name() == "headless" or ts.sw > 1800.0, "landscape window shows %.0f units of tank" % ts.sw)
	await _shot("17_tank_landscape")
	main.go("fishing")
	await _wait(0.5)
	await _close_all()
	await _shot("18_fishing_landscape")
	SettingsMenu.open(main.current)
	await _wait(0.3)
	await _shot("19_settings")
	await _close_all()
	await _window(Vector2i(360, 520))
	await _shot("20_fishing_small")
	Shops.fishopedia(main.current)
	await _wait(0.4)
	await _shot("21_fishopedia_small")
	await _close_all()
	# Every screen at landscape, ultrawide and tall-portrait windows.
	for sz in [Vector2i(1280, 720), Vector2i(1720, 720), Vector2i(420, 900)]:
		var tag := "%dx%d" % [sz.x, sz.y]
		await _window(sz)
		main.go("title")
		await _wait(0.4)
		await _shot("r_%s_a_title" % tag)
		main.go("fishing")
		await _wait(0.5)
		await _close_all()
		await _shot("r_%s_b_fishing" % tag)
		main.current._tap()
		await _wait(0.3)
		await _shot("r_%s_c_meter" % tag)
		main.current._fail(1)
		await _close_all()
		Shops.rod_shop(main.current)
		await _wait(0.4)
		await _shot("r_%s_d_rods" % tag)
		await _close_all()
		Shops.fishopedia(main.current)
		await _wait(0.6)
		await _shot("r_%s_e_achievements" % tag)
		await _close_all()
		main.go("tank")
		await _wait(0.5)
		await _close_all()
		Shops.storage(main.current)
		await _wait(0.4)
		await _shot("r_%s_f_storage" % tag)
		await _close_all()
		Shops.tank_store(main.current)
		await _wait(0.4)
		await _shot("r_%s_g_tankstore" % tag)
		await _close_all()
		await _shot("r_%s_h_tank" % tag)
		main.go("fishing")
		await _wait(0.3)
		await _close_all()
		SettingsMenu.open(main.current)
		await _wait(0.3)
		await _shot("r_%s_i_settings" % tag)
		await _close_all()
		var ex: ShopFrame = Shops.currency_shop(main.current)
		await _wait(0.4)
		await _shot("r_%s_j_exchange" % tag)
		for sc in ex.find_children("*", "ScrollContainer", true, false):
			(sc as ScrollContainer).scroll_vertical = 100000
		await _wait(0.3)
		await _shot("r_%s_k_exchange_bottom" % tag)
		await _close_all()
	await _window(Vector2i(540, 864))
	main.go("title")
	await _wait(0.4)
	await _shot("00_title")

	print("RESULT: %s (%d failures)" % ["OK" if failures == 0 else "FAILED", failures])
	get_tree().quit(1 if failures else 0)

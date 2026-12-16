extends Control
## Main fishing screen: port of GameMainMenuActivity (main_game_menu.xml).
## The original 800x1280 HUD is split into clusters pinned to the window edges
## (top-left, top-right, full-width game bar, centred meters, bottom-centre
## raft + menu); the lake art is extended to fill the rest. Any window shape works.
## Rules: docs/spec_progression.md §3-7, layout: docs/spec_ui.md §1.

enum State { IDLE, THROW_METER, CASTING, WAITING, BITE, PULL_METER, BUSY }

## GameMainMenuAnimationSetupTask: frames x ms, loop.
const ANIMS := [
	{"name": "idle", "count": 9, "ms": 500, "loop": true},
	{"name": "throwing", "count": 11, "ms": 80, "loop": false},
	{"name": "waiting", "count": 5, "ms": 200, "loop": true},
	{"name": "nibble", "count": 5, "ms": 100, "loop": false},
	{"name": "bite", "count": 5, "ms": 100, "loop": false, "repeat": 4},
	{"name": "pulling", "count": 8, "ms": 100, "loop": true},
]
const FISHER_ANCHOR := Vector2(160, 1029)
const METER_PIVOT := Vector2(400, 480)

var state := State.IDLE
var anim_frames: Array = []
var anim_index := 0
var anim_frame := 0
var anim_time := 0.0
var gen := 0

var meter_time := 0.0
var meter_duration := 1.0
var meter_angle := 0.0
var meter_running := false
var cast_bonus := 0
var hooked: Dictionary = {}

var backdrop: Backdrop
var tl: Control       # level, energy, happy-fish note
var tr: Control       # coins, pearls, help, luck, settings
var bar_c: Control    # game bar
var gb: Panel
var meters: Control
var bottom: Control   # raft, fisherman, bottom menu
var fisher: TextureRect
var game_bar: Label
var throw_meter: Control
var throw_cursor: TextureRect
var pull_meter: Control
var pull_cursor: TextureRect
var level_label: Label
var level_bar: ProgressBar
var coin_label: Label
var pearl_label: Label
var energy_bar: ProgressBar
var energy_label: Label
var energy_timer: Label
var luck_bar: ProgressBar
var luck_icon: TextureRect
var bait_qty_label: Label
var bait_timer_label: Label
var tank_qty_label: Label
var bait_icon: TextureRect
var rod_icon: TextureRect
var food_note: TextureButton
var max_label: Label
var _period := ""
## Settings open: the meters, animations and bite timers are frozen (Settings is modal).
var paused := false
var _timers: Array = []   # [seconds left, gen, Callable]; ticked in _process so pause holds them


func _ready() -> void:
	for a in ANIMS:
		var frames: Array = []
		for r in a.get("repeat", 1):
			for i in a.count:
				frames.append(Game.ui_tex("anim_%s%02d.png" % [a.name, i + 1]))
		anim_frames.append(frames)
	_build()
	Game.currency_changed.connect(_refresh_hud)
	Game.currency_delta.connect(_on_delta)
	resized.connect(_layout)
	_layout()
	_refresh_hud()
	_play_anim(0)
	_set_bar_text("TAP TO START")
	Game.music("aquapets1_v2", 0.2)
	_resume.call_deferred()


func _exit_tree() -> void:
	gen += 1
	if Game.currency_changed.is_connected(_refresh_hud):
		Game.currency_changed.disconnect(_refresh_hud)
	if Game.currency_delta.is_connected(_on_delta):
		Game.currency_delta.disconnect(_on_delta)


func on_back() -> void:
	SettingsMenu.open(self)


# ================================================================ layout

## Each cluster keeps original design coordinates; pin design point `from` to `to`.
func _pin(c: Control, k: float, from: Vector2, to: Vector2) -> void:
	c.scale = Vector2(k, k)
	c.position = to - from * k


func _layout() -> void:
	# While the anchors settle the screen is briefly (W, 0): use the viewport then.
	var vp := size if size.x > 0 and size.y > 0 else get_viewport_rect().size
	if vp.x <= 0 or vp.y <= 0:
		return
	var k := UI.layout_scale(vp)
	_pin(tl, k, Vector2.ZERO, Vector2.ZERO)
	_pin(tr, k, Vector2(800, 0), Vector2(vp.x, 0))
	_pin(bar_c, k, Vector2.ZERO, Vector2.ZERO)
	gb.size = Vector2(vp.x / k, 70)
	game_bar.size = gb.size
	_pin(meters, k, Vector2(400, 270), Vector2(vp.x / 2.0, 270 * k))
	_pin(bottom, k, Vector2(400, 1280), Vector2(vp.x / 2.0, vp.y))
	if game_bar.text != "":
		_set_bar_text(game_bar.text)


func _cluster() -> Control:
	var c := Control.new()
	c.size = Vector2(800, 1280)
	c.mouse_filter = Control.MOUSE_FILTER_IGNORE
	add_child(c)
	return c


func _build() -> void:
	_period = Game.time_period()
	backdrop = Backdrop.new(Game.ui_tex("background_main_%s.png" % _period), Backdrop.Mode.MIRROR)
	add_child(backdrop)
	bottom = _cluster()
	meters = _cluster()
	bar_c = _cluster()
	tl = _cluster()
	tr = _cluster()

	# --- status bar (level) and currency
	level_bar = _skin_bar(Vector2(56, 22), Vector2(336, 50), Color("feca64"), Color("eaa947"), 8)
	tl.add_child(level_bar)
	var star := UI.image_sized(Game.ui_tex("icon_level_star.png"), Vector2(28, 0), Vector2(80, 80))
	tl.add_child(star)
	level_label = UI.label("1", 28, Color.WHITE, 6)
	level_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	level_label.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	level_label.position = Vector2(28, 7)
	level_label.size = Vector2(80, 80)
	tl.add_child(level_label)
	# At level 100 the star keeps the number and a "MAX" label appears beside it (GMM:1241, 1301-1303).
	max_label = UI.label("MAX", 30, Color.WHITE, 6)
	max_label.position = Vector2(110, 22)
	max_label.size = Vector2(90, 50)
	max_label.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	max_label.visible = false
	tl.add_child(max_label)
	# The currency bar opened CurrencyShopActivity (GMM:1597-1598); here it opens the exchange.
	tr.add_child(UI.icon_button(Game.ui_tex("icon_coin_plus.png"), Vector2(402, 16), _open_currency))
	coin_label = _hud_num(Vector2(468, 16), Vector2(84, 58))
	tr.add_child(coin_label)
	tr.add_child(UI.icon_button(Game.ui_tex("icon_pearl_plus.png"), Vector2(566, 16), _open_currency))
	pearl_label = _hud_num(Vector2(632, 16), Vector2(66, 58))
	tr.add_child(pearl_label)
	var help := UI.icon_button(Game.ui_tex("icon_question_mark.png"), Vector2(702, 0), func():
		if state == State.IDLE:
			state = State.BUSY
			UI.tip(self, Game.tip_index, _after_dialog))
	tr.add_child(help)

	# --- energy / luck row
	energy_bar = _skin_bar(Vector2(24, 90), Vector2(356, 34), Color("fbea64"), Color("c19f2f"), 4)
	tl.add_child(energy_bar)
	tl.add_child(UI.image(Game.ui_tex("icon_energy.png"), Vector2(0, 80)))
	energy_label = _hud_num(Vector2(70, 88), Vector2(200, 38))
	tl.add_child(energy_label)
	energy_timer = UI.label("", 26, Color.BLACK, 0)
	energy_timer.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	energy_timer.position = Vector2(24, 126)
	energy_timer.size = Vector2(356, 34)
	tl.add_child(energy_timer)
	luck_bar = _skin_bar(Vector2(424, 90), Vector2(356, 34), Color("bcd571"), Color("6a8a3b"), 4)
	luck_bar.max_value = 10
	tr.add_child(luck_bar)
	luck_icon = UI.image(Game.ui_tex("icon_luck.png"), Vector2(400, 80))
	tr.add_child(luck_icon)

	# --- game bar (TextProgressBar, always full)
	gb = Panel.new()
	var gst := StyleBoxFlat.new()
	gst.bg_color = Color(0.369, 0.635, 0.784, 0.62)
	gst.border_color = Color(0.369, 0.635, 0.784, 0.4)
	gst.set_border_width_all(4)
	gb.add_theme_stylebox_override("panel", gst)
	gb.position = Vector2(0, 190)
	gb.size = Vector2(800, 70)
	gb.mouse_filter = Control.MOUSE_FILTER_IGNORE
	bar_c.add_child(gb)
	game_bar = UI.label("", 48, Color.WHITE, 8)
	game_bar.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	game_bar.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	game_bar.size = gb.size
	game_bar.clip_text = true
	gb.add_child(game_bar)

	# --- meters: both cursors pivot at canvas (400,480)
	throw_meter = Control.new()
	throw_meter.position = Vector2(176, 270)
	throw_meter.mouse_filter = Control.MOUSE_FILTER_IGNORE
	meters.add_child(throw_meter)
	throw_meter.add_child(UI.image(Game.ui_tex("meter_throw.png")))
	throw_cursor = UI.image(Game.ui_tex("meter_throw_cursor.png"), Vector2(0, 178))
	throw_cursor.pivot_offset = Vector2(224, 32)
	throw_meter.add_child(throw_cursor)
	throw_meter.visible = false
	pull_meter = Control.new()
	pull_meter.position = Vector2(176, 270)
	pull_meter.mouse_filter = Control.MOUSE_FILTER_IGNORE
	meters.add_child(pull_meter)
	pull_meter.add_child(UI.image(Game.ui_tex("meter_pull.png")))
	pull_cursor = UI.image(Game.ui_tex("meter_pull_cursor.png"), Vector2(224, 178))
	pull_cursor.pivot_offset = Vector2(0, 32)
	pull_meter.add_child(pull_cursor)
	pull_meter.visible = false

	# --- notification: happy (glowing) fish
	food_note = UI.icon_button(Game.ui_tex("notification_food_icon.png"), Vector2(16, 270), func():
		if state != State.IDLE:
			return
		state = State.BUSY
		# Navigate from on_close (not the button): the close handler would otherwise run the
		# dialog chain on this screen while it is being freed, losing pending dialogs.
		var go_tank := [false]
		UI.popup(self, {"title": "HAPPY FISH",
			"body": "Some of your fish are happy!\nTap them in your tank to get your reward, and don't forget to feed them again!\nGo to your tank now?",
			"icon": Game.ui_tex("notification_food_icon_big.png"),
			"buttons": [["NO", Callable(), 6], ["YES", func(): go_tank[0] = true, 5]],
			"on_close": func():
				if go_tank[0] and is_inside_tree():
					get_meta("main").go("tank")
				else:
					_after_dialog()}))
	tl.add_child(food_note)
	var pulse := food_note.create_tween().set_loops()
	pulse.tween_property(food_note, "modulate:a", 0.7, 0.7)
	pulse.tween_property(food_note, "modulate:a", 1.0, 0.7)

	# --- side icons (social / gifting / message board are online-only and omitted)
	tr.add_child(UI.icon_button(Game.ui_tex("icon_setting.png"), Vector2(686, 270), func(): SettingsMenu.open(self), ""))

	# --- raft + fisherman
	bottom.add_child(UI.image(Game.ui_tex("icon_raft.png"), Vector2(120, 944)))
	fisher = UI.image(null)
	bottom.add_child(fisher)

	# --- bottom menu
	var square := Game.ui_tex("icon_gray_square.png")
	var xs := {"rod": 126.0, "bait": 265.0, "tank": 416.0, "achv": 555.0}
	for key in ["rod", "bait", "tank", "achv"]:
		var b := UI.icon_button(square, Vector2(xs[key], 1145), func(): _menu(key), "")
		bottom.add_child(b)
		var icon := TextureRect.new()
		icon.mouse_filter = Control.MOUSE_FILTER_IGNORE
		b.add_child(icon)
		match key:
			"rod":
				rod_icon = icon
				icon.position = Vector2(16, 16)
				icon.size = Vector2(87, 87)
			"bait":
				bait_icon = icon
				icon.position = Vector2(0, 2)
				icon.size = Vector2(115, 115)
				bait_qty_label = UI.label("", 30, Color.BLACK, 0)
				bait_qty_label.position = Vector2(6, 78)
				b.add_child(bait_qty_label)
				bait_timer_label = UI.label("", 30, Color.BLACK, 0)
				bait_timer_label.position = Vector2(4, -12)
				b.add_child(bait_timer_label)
			"tank":
				icon.texture = Game.ui_tex("icon_tank.png")
				icon.size = Vector2(119, 119)
				tank_qty_label = UI.label("", 30, Color.BLACK, 0)
				tank_qty_label.position = Vector2(6, 80)
				b.add_child(tank_qty_label)
			"achv":
				icon.texture = Game.ui_tex("icon_achievement.png")
				icon.size = Vector2(119, 119)
		if key != "tank":
			var nb := UI.image_sized(Game.ui_tex("front_new_icon.png"), Vector2(119 - (40 if key == "achv" else 24), -20), Vector2(40, 40))
			b.add_child(nb)


func _skin_bar(pos: Vector2, sz: Vector2, fill: Color, stroke: Color, width: int) -> ProgressBar:
	var pb := ProgressBar.new()
	pb.position = pos
	pb.size = sz
	pb.show_percentage = false
	pb.mouse_filter = Control.MOUSE_FILTER_IGNORE
	var bg := StyleBoxFlat.new()
	bg.bg_color = Color(1, 1, 1, 0)
	bg.border_color = stroke
	bg.set_border_width_all(width)
	bg.set_corner_radius_all(10)
	var fg := bg.duplicate()
	fg.bg_color = fill
	pb.add_theme_stylebox_override("background", bg)
	pb.add_theme_stylebox_override("fill", fg)
	return pb


func _hud_num(pos: Vector2, sz: Vector2) -> Label:
	var l := UI.label("", 28, Color.BLACK, 0)
	l.position = pos
	l.size = sz
	l.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	return l


func _refresh_hud() -> void:
	var p := Game.player
	level_label.text = str(p.level + 1)
	max_label.visible = Game.max_level_reached()
	level_bar.max_value = Game.xp_needed()
	level_bar.value = p.xp
	if not coin_label.has_meta("animating"):
		_fit_num(coin_label, str(p.coins))
	if not pearl_label.has_meta("animating"):
		_fit_num(pearl_label, str(p.pearls))
	energy_bar.max_value = Game.max_energy()
	energy_bar.value = p.energy
	energy_label.text = "%d/%d" % [p.energy, Game.max_energy()]
	luck_bar.value = p.luck
	luck_icon.texture = Game.ui_tex("icon_luck_shining.png" if p.lucky_casts > 0 else "icon_luck.png")
	bait_qty_label.text = str(Game.bait_qty())
	tank_qty_label.text = "%d/%d" % [Game.tank_size(), p.max_tank]
	bait_icon.texture = Game.ui_tex(String(Game.baits.get(p.current_bait, Game.baits[Game.DEFAULT_BAIT]).icon))
	rod_icon.texture = Game.ui_tex(String(Game.rods.get(p.current_rod, Game.rods[Game.DEFAULT_ROD]).icon))
	food_note.visible = Game.glowing_count() > 0


## Big balances shrink to fit their HUD box instead of running into the next icon.
func _fit_num(l: Label, t: String) -> void:
	l.text = t
	var fs := 28
	while fs > 14 and Game.font.get_string_size(t, HORIZONTAL_ALIGNMENT_LEFT, -1, fs).x > l.size.x:
		fs -= 1
	l.add_theme_font_size_override("font_size", fs)


## Currency change animation (RodShopActivity.java:79-106): fade out, show +N, fade back.
func _on_delta(kind: String, amount: int) -> void:
	if amount == 0 or not UI.motion():
		return
	var l := coin_label if kind == "coins" else pearl_label
	l.set_meta("animating", true)
	var tw := l.create_tween()
	tw.tween_property(l, "modulate:a", 0.0, 0.35)
	tw.tween_callback(func(): _fit_num(l, ("+%d" if amount > 0 else "%d") % amount))
	tw.tween_property(l, "modulate:a", 1.0, 0.35)
	tw.tween_interval(0.5)
	tw.tween_property(l, "modulate:a", 0.0, 0.35)
	tw.tween_callback(func():
		l.remove_meta("animating")
		_refresh_hud())
	tw.tween_property(l, "modulate:a", 1.0, 0.35)


## TextProgressBar draws 48 px text; shrink only when a line would overflow the bar.
func _set_bar_text(t: String) -> void:
	game_bar.text = t
	var fs := 48
	while fs > 26 and Game.font.get_string_size(t, HORIZONTAL_ALIGNMENT_LEFT, -1, fs).x + 16 > min(gb.size.x, 1400.0) - 20:
		fs -= 2
	game_bar.add_theme_font_size_override("font_size", fs)


# ================================================================ animation + timers

func _play_anim(i: int) -> void:
	anim_index = i
	anim_frame = 0
	anim_time = 0.0
	_apply_frame()


func _apply_frame() -> void:
	var t: Texture2D = anim_frames[anim_index][anim_frame]
	fisher.texture = t
	fisher.size = t.get_size()
	fisher.position = FISHER_ANCHOR - Vector2(0, t.get_size().y)


func set_paused(on: bool) -> void:
	paused = on


func _process(delta: float) -> void:
	if paused:
		return
	for i in range(_timers.size() - 1, -1, -1):
		var t: Array = _timers[i]
		t[0] -= delta
		if t[0] <= 0.0:
			_timers.remove_at(i)
			if int(t[1]) == gen:
				(t[2] as Callable).call()
	var a: Dictionary = ANIMS[anim_index]
	anim_time += delta * 1000.0
	while anim_time >= a.ms:
		anim_time -= a.ms
		var n: int = anim_frames[anim_index].size()
		if anim_frame + 1 < n:
			anim_frame += 1
			_apply_frame()
		elif a.loop:
			anim_frame = 0
			_apply_frame()
		else:
			anim_time = -INF
			_on_anim_finished()
			break
	if meter_running:
		meter_time += delta
		var p := fmod(meter_time, meter_duration * 2.0) / meter_duration
		if p > 1.0:
			p = 2.0 - p
		# Android default AccelerateDecelerateInterpolator.
		meter_angle = 180.0 * (0.5 - 0.5 * cos(p * PI))
		if state == State.THROW_METER:
			throw_cursor.rotation_degrees = meter_angle
		elif state == State.PULL_METER:
			pull_cursor.rotation_degrees = -meter_angle
	var p := Game.player
	if p.energy < Game.max_energy():
		var s := Game.seconds_left(p.energy_time)
		energy_timer.text = "More in %02d:%02d" % [s / 60, s % 60]
	else:
		energy_timer.text = ""
	if Game.bait_timer_running():
		var s := Game.seconds_left(p.bait_time)
		bait_timer_label.text = "%d:%02d" % [s / 60, s % 60]
	else:
		bait_timer_label.text = ""
	if Game.time_period() != _period and state == State.IDLE:
		_period = Game.time_period()
		backdrop.set_texture(Game.ui_tex("background_main_%s.png" % _period))


## aD(): one-shot animation ended.
func _on_anim_finished() -> void:
	match anim_index:
		1:
			_land_cast()
		3:
			_play_anim(2)
		4:
			if state == State.BITE:
				_fail(6)


# ================================================================ input

func _gui_input(event: InputEvent) -> void:
	if event is InputEventMouseButton and event.pressed and event.button_index == MOUSE_BUTTON_LEFT:
		if not paused:
			_tap()
		accept_event()


func _unhandled_key_input(event: InputEvent) -> void:
	if paused or get_meta("main").top_overlay() != null:
		return  # overlays are modal for the keyboard too (Main handles dialog keys)
	if event.pressed and not event.echo and event.keycode in [KEY_SPACE, KEY_ENTER, KEY_KP_ENTER]:
		_tap()
		get_viewport().set_input_as_handled()


func _menu(key: String) -> void:
	if state != State.IDLE:
		return
	Game.sfx(5)
	state = State.BUSY
	match key:
		"rod":
			Shops.rod_shop(self).on_closed = _after_dialog
		"bait":
			Shops.bait_shop(self).on_closed = _after_dialog
		"tank":
			get_meta("main").go("tank")
		"achv":
			Shops.fishopedia(self).on_closed = _after_dialog


func _tap() -> void:
	match state:
		State.IDLE:
			_begin_throw_meter()
		State.THROW_METER:
			_release_cast()
		State.WAITING:
			_fail(0)
		State.BITE:
			_hook_fish()
		State.PULL_METER:
			_release_pull()


func _rod() -> Dictionary:
	return Game.rods[Game.player.current_rod]


func _begin_throw_meter() -> void:
	var p := Game.player
	if p.current_bait == Game.DEFAULT_BAIT and Game.bait_qty() <= 0:
		state = State.BUSY
		# YES only sets a flag; on_close opens the shop, so _after_dialog can't set IDLE under it.
		var go_shop := [false]
		UI.popup(self, {"title": "OUT OF BAIT!",
			"body": "You've run out of black bugs! Wait until you find more, or buy different bait at the bait shop.\nWould you like to go to the bait store now?",
			"icon": Game.ui_tex("icon_character_crying.png"),
			"buttons": [["NO", Callable(), 6], ["YES", func(): go_shop[0] = true, 5]],
			"on_close": func():
				if go_shop[0]:
					_open_bait_shop()
				else:
					_after_dialog()})
		return
	if p.energy <= 0:
		state = State.BUSY
		var no_pearls := [false]
		var cost := Game.energy_refill_cost()
		UI.popup(self, {"title": "OUT OF ENERGY!",
			"body": "You've run out of energy! You can wait until it recharges, or you can refill your energy for %s. Would you like to refill your energy now?" % ("one pearl" if cost == 1 else "%d pearls" % cost),
			"icon": Game.ui_tex("icon_character_crying.png"),
			"buttons": [["NO", Callable(), 6], ["YES", func():
				if p.pearls >= cost:
					Game.add_pearls(-cost)
					Game.refill_energy()
				else:
					no_pearls[0] = true, 5]],
			"on_close": func():
				if no_pearls[0]:
					# Dialog 14, whose dismiss opened the currency shop (GMM:2120-2122, sound GMM:2127-2130).
					Game.sfx(7)
					UI.popup(self, {"title": "You do not have enough pearls!", "body": "Get more pearls!",
						"icon": Game.ui_tex("icon_character_crying.png"), "on_close": func():
							if Game.exchange_enabled():
								Shops.currency_shop(self).on_closed = _after_dialog
							else:
								_after_dialog()})
				else:
					_after_dialog()})
		return
	state = State.THROW_METER
	throw_meter.visible = true
	var r := _rod()
	var ms := int(r.meterSpeed) >> 1
	if int(r.meterVariance) > 0:
		ms -= randi_range(0, int(r.meterVariance) - 1)
	meter_duration = ms / 1000.0
	meter_time = 0.0
	throw_cursor.rotation_degrees = 0
	meter_running = true
	_set_bar_text("HIT THE TARGET!")


func _open_currency() -> void:
	if state != State.IDLE:
		return
	state = State.BUSY
	Shops.currency_shop(self).on_closed = _after_dialog


func _open_bait_shop() -> void:
	if not is_inside_tree() or is_queued_for_deletion():
		return
	state = State.BUSY
	Shops.bait_shop(self).on_closed = _after_dialog


func _release_cast() -> void:
	meter_running = false
	var a := meter_angle
	var m := int(_rod().maxBonus)
	cast_bonus = 0
	var word := "GOOD!"
	if a >= 175.0:
		Game.sfx(24)
		cast_bonus = m
		word = "PERFECT!"
	elif a > 160.0:
		Game.sfx(23)
		cast_bonus = (m * 2) / 3
		word = "EXCELLENT!"
	elif a > 125.0:
		Game.sfx(22)
		cast_bonus = m / 3
		word = "GREAT!"
	else:
		Game.sfx(21)
	_set_bar_text(word + (" +%d RARITY!" % cast_bonus if cast_bonus > 0 else " "))
	var p := Game.player
	if p.lucky_casts > 0:
		cast_bonus += int(Game.baits[p.current_bait].luckBonus)
		p.lucky_casts -= 1
		if p.lucky_casts <= 0:
			Game.lucky_cast_used = true
			# Reset now (the original did it in j() after the dialog): quitting mid-cast must
			# not leave luck at 10 in the save and hand out a second lucky cast.
			p.luck = 0
	hooked = Game.pick_fish(cast_bonus)
	Game.sfx(28)
	state = State.CASTING
	_play_anim(1)


## aD() case 1: the cast lands.
func _land_cast() -> void:
	throw_meter.visible = false
	_play_anim(2)
	state = State.WAITING
	_set_bar_text("WAIT FOR A BITE!")
	var p := Game.player
	var now := Time.get_unix_time_from_system()
	if p.current_bait == Game.DEFAULT_BAIT and Game.bait_qty() >= Game.MAX_DEFAULT_BAIT:
		p.bait_time = now
	p.bait[p.current_bait] = max(0, Game.bait_qty() - 1)
	if p.energy >= Game.max_energy():
		p.energy_time = now
	p.energy = max(0, p.energy - 1)
	Game.currency_changed.emit()
	gen += 1
	var my_gen := gen
	var t := 0.0
	for i in randi_range(0, 2):
		t += randi_range(1000, 2499) / 1000.0
		_after(t, my_gen, func():
			if state == State.WAITING:
				_play_anim(3)
				Game.sfx(26))
	t += randi_range(1000, 2499) / 1000.0
	_after(t, my_gen, func():
		if state == State.WAITING:
			state = State.BITE
			Game.sfx(25)
			_play_anim(4)
			_set_bar_text("TAP TO HOOK THE FISH!")
			if not get_window().has_focus():
				DisplayServer.window_request_attention())


## Pausable one-shot callback, dropped when `gen` moves on (reset, fail, hook, screen exit).
func _after(sec: float, my_gen: int, cb: Callable) -> void:
	_timers.append([sec, my_gen, cb])


func _hook_fish() -> void:
	gen += 1
	_play_anim(5)
	state = State.PULL_METER
	pull_meter.visible = true
	var r := _rod()
	var ms := int(r.meterSpeed) >> 1
	if (int(r.meterVariance) >> 1) > 0:
		ms -= randi_range(0, (int(r.meterVariance) >> 1) - 1)
	match String(hooked.rarity).to_lower():
		"legendary":
			ms -= 150
			_set_bar_text("WHAT IS THAT?!")
		"rare":
			ms -= 100
			_set_bar_text("THIS ONE FEELS SPECIAL!")
		"uncommon":
			ms -= 50
			_set_bar_text("THIS ONE LOOKS DIFFERENT!")
		_:
			_set_bar_text("DON'T LET IT GET AWAY!")
	meter_duration = max(ms, 100) / 1000.0
	meter_time = 0.0
	pull_cursor.rotation_degrees = 0
	meter_running = true


func _release_pull() -> void:
	meter_running = false
	Game.sfx(27)
	pull_meter.visible = false
	if meter_angle < 165.0:
		_fail(1)
		return
	var fid: String = hooked.id
	var rarity := String(hooked.rarity).to_lower()
	Game.sfx({"common": 17, "uncommon": 18, "rare": 19}.get(rarity, 20))
	var prev := Game.times_caught(fid)
	var label: String = rarity if rarity in Game.RARITY_ORDER else "common"
	var line1 := "This is the first time catching this %s creature!" % label if prev == 0 \
		else "This %s fish has been caught %d times!" % [label, prev + 1]
	Game.record_catch(fid)
	Game.player.xp += Game.RARITY_ORDER.find(rarity) + 1 if rarity in Game.RARITY_ORDER else 1
	var found_pearl := Game.catch_pearl_drop(rarity)  # port addition (economy.json catch_pearls)
	var room := Game.fits_in_tank(fid)
	if room:
		Game.add_to_tank(fid)
	else:
		Game.pending_full_tank_tip = true
	# e(): luck builds on successful landings.
	var p := Game.player
	if p.lucky_casts <= 0 and not Game.lucky_cast_used:
		p.luck += 1
		if p.luck >= 10:
			p.lucky_casts = 1
			Game.pending_luck_dialog = true
	Game.currency_changed.emit()
	Game.save_game()
	state = State.BUSY
	_set_bar_text("TAP TO START")
	var titles := {"common": "GOOD CATCH!", "uncommon": "GREAT CATCH!", "rare": "EXCELLENT CATCH!", "legendary": "AMAZING CATCH!"}
	UI.popup(self, {
		"title": titles.get(rarity, "GOOD CATCH!"),
		"icon": Game.fish_frame(hooked), "icon_min": 200,
		"sub": hooked.name, "sub_color": Game.rarity_color(rarity),
		"body": line1 + "\n" + ("You can now see it in your tank!" if room
			else "Your tank doesn't have room for it! Don't worry, we put it in your storage!")
			+ ("\nIt brought a pearl with it! +1 pearl!" if found_pearl > 0 else ""),
		"new_badge": hooked.get("new", false),
		"on_close": _after_dialog,
	})


## Fail dialogs 0 (too early), 1 (pull missed), 6 (bite missed).
func _fail(which: int) -> void:
	gen += 1
	meter_running = false
	throw_meter.visible = false
	pull_meter.visible = false
	Game.player.luck = 0  # d()
	Game.currency_changed.emit()
	state = State.BUSY
	if which != 6:
		Game.sfx(7)
	var texts := {
		0: ["TOO EARLY!", "That was just a nibble! Wait until you really feel a tug!"],
		1: ["ALMOST!", "Don't worry! Try again!"],
		6: ["IT GOT AWAY!", "You need to tap the screen sooner after you feel a bite!"],
	}
	UI.popup(self, {"title": texts[which][0], "body": texts[which][1],
		"icon": Game.ui_tex("icon_character_crying.png"), "on_close": _after_dialog})


# ================================================================ dialog chain

## j() + aG(): back to idle, then show the next pending event (one per dismissal).
func _after_dialog() -> void:
	if not is_inside_tree() or is_queued_for_deletion():
		return
	gen += 1
	meter_running = false
	throw_meter.visible = false
	pull_meter.visible = false
	_play_anim(0)
	_set_bar_text("TAP TO START")
	if Game.lucky_cast_used:
		Game.lucky_cast_used = false
		Game.player.luck = 0
	_refresh_hud()
	var ev := Game.next_event("main")
	if ev.is_empty():
		state = State.IDLE
		Game.save_game()
		return
	state = State.BUSY
	if ev.has("tip"):
		UI.tip(self, ev.tip, _after_dialog)
		return
	var then: String = ev.get("then", "")
	UI.popup(self, {"title": ev.title, "body": ev.body, "icon": ev.get("icon"),
		"on_close": func():
			if then == "bait_shop":
				_open_bait_shop()
			else:
				_after_dialog()})


## onResume: day rollover, first-open tutorial, daily tip (every 6 h), then aG().
func _resume() -> void:
	Game.last_fish_id = "anthias01"
	Game.check_day_rollover()
	_refresh_hud()
	var p := Game.player
	state = State.BUSY
	if Settings.get_v("hints") and not Game.tutorial_done(Game.TUT_FIRST_OPEN):
		Game.set_tutorial(Game.TUT_FIRST_OPEN)
		UI.tip(self, 0, _resume_daily)
		return
	_resume_daily()


func _resume_daily() -> void:
	var p := Game.player
	var now := Time.get_unix_time_from_system()
	if Settings.get_v("hints") and not Game.daily_tips.is_empty() and now - float(p.tip_last) >= Game.DAILY_TIP_SEC:
		p.tip_last = now
		var t: Dictionary = Game.daily_tips.pick_random()
		# Dialog 9 had no close X (GMM:2457-2461): tap anywhere to dismiss.
		UI.popup(self, {"title": t.title, "body": t.description, "icon": Game.ui_tex(t.icon),
			"on_close": _after_dialog})
		return
	_after_dialog()

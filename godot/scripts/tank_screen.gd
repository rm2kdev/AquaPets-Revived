extends Control
## Fish tank: port of TankSceneController + FishSprite + FoodPelletProjectile +
## ParallaxScroller (docs/spec_tank.md). Units are original scene px (touchScale 1 on
## an 800x1280 xhdpi phone); the view height is fixed at 1280 units and the width
## follows the window, so wider windows simply show more of the tank.

const K_SPEED := 5.0          # TSC.D for screens >= 480 px
const PELLET_SLOTS := 5
const DOUBLE_TAP_MS := 500
const HUD_FONT := 24          # TSC.y for min(sw,sh) >= 480
const LABEL_OFF := 25.0       # TSC.an
const TUT_TANK_FEED := 64
const TUT_TANK_GLOW := 128


class Fish:
	var id: String
	var def: Dictionary
	var sheet: Texture2D
	var w: float
	var h: float
	var x: float
	var y: float
	var layer: int
	var depth: float
	var bottom: bool
	var speed: float
	var zone: float
	var above: bool
	var accepts: Array
	var size_mult: int
	var facing_right := false
	var frame_ms := 350.0
	var frame_t := 0.0
	var frame_seq := 0
	var busy := false
	var fleeing := false
	var glowing := false
	var startled := 0.0
	var phase := 1.0
	var target := Vector2.ZERO
	var next := Vector2.ZERO
	# tween
	var from := Vector2.ZERO
	var to := Vector2.ZERO
	var t := 0.0
	var dur := 0.0
	var on_done: Callable

	func frame() -> int:
		return [0, 1, 2, 1][frame_seq % 4]


class Pellet:
	var active := false
	var x := 0.0
	var y := 0.0
	var depth := 0.0
	var tex: Texture2D
	var w := 0.0
	var h := 0.0
	var y0 := 0.0
	var y1 := 0.0
	var d := 1.0
	var hold := 0.0
	var t := 0.0
	var rot_end := 0.0


var S := 1.0        # screen px per unit = UI.layout_scale(), same as the fishing screen
var VIEW_H := 1280.0 # scene height in units (the original used the device height sh/s)
var sw := 800.0     # view width in units
var vw := 2048.0    # virtual world width
var cam_x := 1024.0
var portrait := true

var bg_color := Color("2a6ab4")
var layers: Array = []  # far, mid, front textures
var fishes: Array[Fish] = []
var pellets: Array[Pellet] = []
var pearl_fish: Fish = null
var food_tex: Texture2D
var bubbles: Array = []

var canvas: Control
var hud: Control
var coin_label: Label
var pearl_label: Label
var coin_icon: TextureRect
var pearl_icon: TextureRect
var level_label: Label
var store_btn: TextureButton
var storage_btn: TextureButton
var share_btn: TextureButton
var captions: Dictionary = {}

var last_tap_ms := 0
var last_raw_x := 0.0
var scrolled := false
var move_count := 0
var pressing := false


func _ready() -> void:
	clip_contents = true
	canvas = Control.new()
	canvas.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	canvas.mouse_filter = Control.MOUSE_FILTER_IGNORE
	canvas.draw.connect(_draw_tank)
	add_child(canvas)
	for i in PELLET_SLOTS:
		pellets.append(Pellet.new())
	Game.check_day_rollover()
	_metrics()
	cam_x = vw / 2.0
	_load_background()
	_load_food()
	_spawn_fish()
	_build_hud()
	resized.connect(_on_resized)
	Game.currency_changed.connect(_refresh_hud)
	_refresh_hud()
	Game.music("aquapets_tank_v2", 0.8)
	_contextual_tips.call_deferred()


func _exit_tree() -> void:
	if Game.currency_changed.is_connected(_refresh_hud):
		Game.currency_changed.disconnect(_refresh_hud)


func on_back() -> void:
	Game.sfx(6)
	get_meta("main").go("fishing")


# ================================================================ world setup

func _metrics() -> void:
	var vp := size if size.x > 0 and size.y > 0 else get_viewport_rect().size
	if vp.x <= 0 or vp.y <= 0:
		return
	# One scale for every screen: fish, raft and HUD icons match the fishing screen.
	S = UI.layout_scale(vp)
	VIEW_H = vp.y / S
	sw = vp.x / S
	portrait = sw < VIEW_H
	# TSC.createEngine: portrait vw = max(sw,sh)*sh/sw, landscape vw = max(sw,sh)
	vw = VIEW_H * VIEW_H / sw if portrait else sw


func _on_resized() -> void:
	var rel: float = (cam_x - sw / 2.0) / max(vw - sw, 1.0)
	var old_h := VIEW_H
	_metrics()
	# Keep fish in their depth zones when the scene height changes.
	var ky := VIEW_H / old_h
	if not is_equal_approx(ky, 1.0):
		for f in fishes:
			f.y *= ky
			f.from.y *= ky
			f.to.y *= ky
			f.target.y *= ky
		for pl in pellets:
			pl.y *= ky
			pl.y0 *= ky
			pl.y1 *= ky
	cam_x = clamp(sw / 2.0 + rel * max(vw - sw, 0.0), sw / 2.0, max(vw - sw / 2.0, sw / 2.0))
	_layout_hud()


func _load_background() -> void:
	var def: Dictionary = Game.tanks.get(Game.player.tank_bg, Game.tanks[Game.DEFAULT_TANK])
	bg_color = Color("#" + String(def.get("color", "2a6ab4")))
	layers = []
	for key in ["top", "mid", "front"]:
		layers.append(Game.tex("gfx/backgrounds/" + String(def.get(key, ""))))
	if null in layers:
		layers = [Game.tex("gfx/backgrounds/tank01_top.png"), Game.tex("gfx/backgrounds/tank01_mid.png"), Game.tex("gfx/backgrounds/tank01_front.png")]


func _load_food() -> void:
	var cur: String = Game.player.current_food
	food_tex = null
	if cur != "" and Game.food.has(cur):
		food_tex = Game.tex("gfx/fish_food/" + String(Game.food[cur].graphic))


func _spawn_fish() -> void:
	fishes.clear()
	var by_layer: Array = [[], [], [], [], []]
	for id in Game.player.tank:
		# Ids missing from this build's catalog stay in the save but are not drawn.
		if Game.fish.has(id):
			by_layer[int(Game.fish[id].layer)].append([id, int(Game.player.tank[id])])
	var glow_left: Dictionary = (Game.player.glowing as Dictionary).duplicate()
	var candidates: Array = []
	for l in 5:
		for slot in by_layer[l]:
			for i in slot[1]:
				var f := _make_fish(slot[0], slot.size() > 2)
				if f == null:
					continue
				if int(glow_left.get(f.id, 0)) > i:
					f.glowing = true
					candidates.append(f)
				fishes.append(f)
	pearl_fish = candidates.pick_random() if Game.player.daily_pearl and not candidates.is_empty() else null
	for f in fishes:
		_wander(f)


func _make_fish(id: String, silhouette: bool) -> Fish:
	var def: Dictionary = Game.fish[id]
	var sheet := Game.tex("gfx/fish/" + ("silhouette.png" if silhouette else String(def.graphic)))
	if sheet == null:
		return null
	var f := Fish.new()
	f.id = id
	f.def = def
	f.sheet = sheet
	f.w = sheet.get_width() / 3.0
	f.h = sheet.get_height()
	f.layer = 0 if silhouette else int(def.layer)
	f.zone = float(def.zone)
	f.above = bool(def.zoneAbove)
	f.bottom = f.zone >= 0.85 and not f.above
	f.depth = 0.0 if f.bottom else 1.0 + f.layer * 0.4
	f.speed = (1.0 + (f.depth - 1.0) * 0.25) * float(def.maxspeed) * K_SPEED
	f.accepts = def.eats
	f.size_mult = int(def.size)
	f.frame_ms = 320.0 + randf() * 60.0
	# Spawn inside the initially visible screen (TSC:1345-1350).
	f.x = randf() * (sw - sheet.get_width() / 10.0) + vw / 2.0 - sw / 2.0
	f.y = _zone_y(f, sheet.get_height())
	f.target = Vector2(f.x, f.y)
	return f


func _zone_y(f: Fish, hgt: float) -> float:
	if f.above:
		return randf() * max(VIEW_H * f.zone - hgt, 0.0)
	return randf() * max(VIEW_H * (1.0 - f.zone) - hgt, 0.0) + VIEW_H * f.zone


func _offset(depth: float) -> float:
	## TiledAnimatedSprite: glTranslate((camX - vw/2) * depth) in portrait only.
	return (cam_x - vw / 2.0) * depth if portrait else 0.0


func _screen_x(world_x: float, depth: float) -> float:
	return world_x + _offset(depth) - (cam_x - sw / 2.0)


func _scene_x(screen_u: float) -> float:
	return screen_u + cam_x - sw / 2.0


# ================================================================ fish movement (FishSprite)

func _move(f: Fish, target: Vector2, mult: float, done: Callable) -> void:
	f.target = target
	var dist := Vector2(f.x, f.y).distance_to(target)
	if is_equal_approx(target.x, f.x):
		# Original stalls forever when targetX == x; nudge instead.
		target.x += 1.0
	f.facing_right = target.x > f.x
	f.from = Vector2(f.x, f.y)
	f.to = target
	f.t = 0.0
	f.dur = max(dist / max(f.speed * mult, 0.001), 0.01)
	f.on_done = done


func _wander(f: Fish) -> void:
	f.fleeing = false
	var tx := randf() * (vw - f.w)
	_move(f, Vector2(tx, _zone_y(f, f.h)), 1.0, func(): _wander(f))


func _react_to_tap(f: Fish, tap_x: float, tap_y: float) -> void:
	f.fleeing = false
	var r := randf() * 0.25 + 0.05
	var leg1 := Vector2(r * (f.target.x - f.x) + f.x, r * (f.target.y - f.y) + f.y)
	var off := _offset(f.depth)
	var nx := (tap_x - 8.0 + randf() * 16.0) - off
	if tap_x > f.x + off:
		nx -= f.w
	var ny := tap_y - 4.0 + randf() * 8.0
	if f.bottom:
		if tap_y <= VIEW_H * 0.85:
			_wander(f)
			return
		ny = leg1.y
	_move(f, leg1, 1.0, func(): _move(f, Vector2(nx, ny), 1.0, func(): _wander(f)))


## FishSprite.fleeHorizontally: three darts at 4x speed.
func _flee(f: Fish, dir: float) -> void:
	f.fleeing = true
	var R := 0.375 * sw
	var Q := 0.25 * VIEW_H
	var tx: float
	var nx: float
	if dir < 0:
		var fmax: float = min(vw - f.w, f.x + R)
		tx = f.x + randf() * (fmax - f.x)
		var fmin: float = max(0.0, tx - R)
		nx = tx - randf() * (tx - fmin)
	else:
		var fmin: float = max(0.0, f.x - R)
		tx = f.x - randf() * (f.x - fmin)
		var fmax: float = min(vw - f.w, tx + R)
		nx = tx + randf() * (fmax - tx)
	var ty := f.y
	var ny := f.y
	if not f.bottom:
		ty = _flee_y(f.y, f.h, Q)
		ny = _flee_y(ty, f.h, Q)
	f.frame_ms = 320.0 + randf() * 60.0
	_move(f, Vector2(tx, ty), 4.0, func():
		var right := f.facing_right  # direction of the first dart (AnonymousClass3)
		var px: float
		if not right:
			px = nx - randf() * (nx - max(0.0, nx - R))
		else:
			px = nx + randf() * (min(vw - f.w, nx + R) - nx)
		var py := ny if f.bottom else _flee_y(ny, f.h, Q)
		_move(f, Vector2(nx, ny), 4.0, func():
			_move(f, Vector2(px, py), 4.0, func(): _wander(f))))


func _flee_y(y: float, h: float, q: float) -> float:
	var hi: float = min(y + q, VIEW_H - h)
	var lo: float = max(y - q, 0.0)
	return max(-y, -q) + randf() * (hi - lo) + y


func _process(delta: float) -> void:
	for f in fishes:
		f.frame_t += delta * 1000.0
		while f.frame_t >= f.frame_ms:
			f.frame_t -= f.frame_ms
			f.frame_seq += 1
		if f.dur > 0.0:
			f.t += delta
			var p: float = clamp(f.t / f.dur, 0.0, 1.0)
			# X: sine-in, Y: sine-out (FishSprite.moveToTargetAtSpeed)
			f.x = lerp(f.from.x, f.to.x, 1.0 - cos(p * PI / 2.0))
			f.y = lerp(f.from.y, f.to.y, sin(p * PI / 2.0))
			if p >= 1.0:
				f.dur = 0.0
				var cb: Callable = f.on_done
				if cb.is_valid():
					cb.call()
		if f.startled > 0.0:
			f.startled -= delta
		if f.glowing or f.startled > 0.0:
			f.phase = fmod(f.phase + 1.4 * delta, 3.0)
		else:
			f.phase = 1.0
	for pl in pellets:
		if not pl.active:
			continue
		pl.t += delta
		var k: float = clamp(pl.t / pl.d, 0.0, 1.0)
		pl.y = lerp(pl.y0, pl.y1, k)
		if pl.t >= pl.d + pl.hold:
			pl.active = false
	if Settings.get_v("bubbles"):
		_tick_bubbles(delta)
	canvas.queue_redraw()


# ================================================================ touch (BaseGameCanvas -> TSC)

func _gui_input(event: InputEvent) -> void:
	if event is InputEventMouseButton:
		var mb := event as InputEventMouseButton
		if mb.button_index == MOUSE_BUTTON_LEFT:
			if mb.pressed:
				pressing = true
				_touch_down(mb.position / S)
			elif pressing:
				pressing = false
				if not scrolled:
					_touch_up(mb.position / S)
			accept_event()
		elif mb.pressed and mb.button_index in [MOUSE_BUTTON_WHEEL_UP, MOUSE_BUTTON_WHEEL_LEFT]:
			_scroll_by(-40.0)
		elif mb.pressed and mb.button_index in [MOUSE_BUTTON_WHEEL_DOWN, MOUSE_BUTTON_WHEEL_RIGHT]:
			_scroll_by(40.0)
	elif event is InputEventMouseMotion and pressing:
		_touch_move(event.position.x / S)
	elif event is InputEventPanGesture:
		_scroll_by(event.delta.x * 8.0)


func _unhandled_key_input(event: InputEvent) -> void:
	if not event.pressed or get_meta("main").top_overlay() != null:
		return  # shops, dialogs and Settings are modal for the keyboard too
	match event.keycode:
		KEY_LEFT:
			_scroll_by(-60.0)
		KEY_RIGHT:
			_scroll_by(60.0)
		KEY_HOME:
			cam_x = vw / 2.0
		KEY_S:
			shake()


## onTouchFeed: second tap within 500 ms drops food, otherwise fish come to look.
func _touch_down(u: Vector2) -> void:
	Game.sfx(6)
	var now := Time.get_ticks_msec()
	var sx := _scene_x(u.x)
	if now - last_tap_ms < DOUBLE_TAP_MS and food_tex != null:
		last_tap_ms = 0
		_drop_pellet(sx, u.y)
	else:
		last_tap_ms = now
		for f in fishes:
			if not f.busy:
				_react_to_tap(f, sx, u.y)
	last_raw_x = u.x
	scrolled = false
	move_count = 0


## onTouchScroll: moves past the edge are rejected rather than clamped.
func _touch_move(raw_x: float) -> void:
	var d := raw_x - last_raw_x
	if move_count >= 6 or abs(d) > 10.0:
		scrolled = true
	var nc := cam_x - d
	last_raw_x = raw_x
	if nc <= vw - sw / 2.0 and nc >= sw / 2.0:
		cam_x = nc
	if abs(d) >= 1.0:
		move_count += 1


func _scroll_by(du: float) -> void:
	cam_x = clamp(cam_x + du, sw / 2.0, max(vw - sw / 2.0, sw / 2.0))


## onTouchFeedFish: every non-busy fish under the finger reacts.
func _touch_up(u: Vector2) -> void:
	for f in fishes:
		if f.busy:
			continue
		var r := Rect2(_screen_x(f.x, f.depth), f.y, f.w, f.h)
		if not r.has_point(u):
			continue
		if f.glowing:
			_collect(f)
		else:
			_flee(f, randf() - 0.5)


func _collect(f: Fish) -> void:
	f.glowing = false
	var tx := _screen_x(f.x, f.depth) + f.w / 2.0
	if f == pearl_fish:
		var best := Game.most_expensive(Game.player.food_last_fed)
		var amount := Game.daily_pearl_amount(best) if best != "" else 1
		Game.add_pearls(amount)
		Game.player.daily_pearl = false
		pearl_fish = null
		_float_text(Vector2(tx, f.y - 10.0), "+1 pearl!" if amount == 1 else "+%d pearls!" % amount, false)
	else:
		var coins := Game.glow_reward(f.id)
		Game.add_coins(coins)
		_float_text(Vector2(tx, f.y - 10.0), "+1 coin!" if coins == 1 else "+%d coin!" % coins, true)
	Game.remove_glowing(f.id)
	Game.sfx(11)
	Game.save_game()


func _float_text(scene_pos: Vector2, text: String, coin: bool) -> void:
	var l := UI.label(text, HUD_FONT, Color(1.0, 0.843, 0.0) if coin else Color(0.853, 0.853, 0.853), 5)
	l.position = scene_pos  # hud is in scene units
	l.scale = Vector2(0.8, 0.8) if coin else Vector2.ONE
	hud.add_child(l)
	var tw := l.create_tween().set_parallel()
	tw.tween_property(l, "position:y", l.position.y - 8.0, 3.0)
	tw.tween_property(l, "scale", Vector2.ONE if coin else Vector2(1.2, 1.2), 3.0)
	tw.tween_property(l, "modulate:a", 0.0, 3.0)
	tw.chain().tween_callback(l.queue_free)


## TSC.b(): choose the nearest fish, launch a pellet, send the fish after it.
func _drop_pellet(tap_x: float, tap_y: float) -> void:
	var best: Fish = null
	var best_d := INF
	var t := 60.0
	for f in fishes:
		if f.busy:
			continue
		var off := _offset(f.depth)
		var d := Vector2((tap_x - off) - f.x, tap_y - f.y).length()
		if d < best_d:
			best_d = d
			t = d / (f.speed * 2.0)
			if f.above or f.zone < 0.85:
				best = f
			else:
				var y_t: float = min(VIEW_H - f.h / 2.0, (tap_y - f.h / 2.0) + 10.0 * t)
				if y_t >= f.zone * VIEW_H:
					best = f
	var slot: Pellet = null
	for pl in pellets:
		if not pl.active:
			slot = pl
			break
	if slot == null:
		return
	var depth := best.depth if best else 0.0
	slot.depth = depth
	slot.tex = food_tex
	slot.w = food_tex.get_width()
	slot.h = food_tex.get_height()
	slot.x = tap_x - _offset(depth)
	slot.y = tap_y
	slot.y0 = tap_y
	slot.t = 0.0
	slot.active = true
	# FoodPelletProjectile.drop(t)
	var tb := (VIEW_H - slot.y - slot.h) / 10.0
	slot.d = max(t, randf() * 3.0 + 0.5)
	slot.rot_end = randf() * 100.0
	if tb < t:
		slot.y1 = VIEW_H - slot.h
		slot.hold = t - tb
	else:
		slot.y1 = slot.y + 10.0 * slot.d
		slot.hold = 0.0
	if best:
		var f := best
		var tx := tap_x - _offset(f.depth)
		var ty: float = min(VIEW_H - f.h / 2.0, (tap_y - f.h / 2.0) + 10.0 * t)
		var food_id: String = Game.player.current_food
		Game.record_feed(food_id)
		f.busy = true
		var x_end := tx - 0.75 * f.w + 0.2 * slot.w if tx > f.x else tx - 0.25 * f.w + 0.8 * slot.w
		_move(f, Vector2(x_end, ty), 1.0, func():
			f.busy = false
			if food_id in f.accepts:
				f.startled = 2.2
			_wander(f))
		f.dur = max(t, 0.01)


## Magnetometer shake (TSC:1621-1648): every fish not already fleeing darts away.
func shake() -> void:
	for f in fishes:
		if not f.fleeing and not f.busy:
			_flee(f, randf() - 0.5)


# ================================================================ HUD

func _build_hud() -> void:
	hud = Control.new()
	hud.mouse_filter = Control.MOUSE_FILTER_IGNORE
	add_child(hud)
	hud.add_child(UI.icon_button(Game.tex("gfx/HUD/button_back_arrow.png"), Vector2(22, 19), on_back, ""))
	var star := UI.image(Game.tex("gfx/HUD/icon_level_star.png"), Vector2(104, 6))
	hud.add_child(star)
	level_label = UI.label("", HUD_FONT + 4, Color.WHITE, 6)
	level_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	level_label.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	star.add_child(level_label)
	level_label.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	coin_icon = UI.image(Game.tex("gfx/HUD/icon_coin.png"))
	pearl_icon = UI.image(Game.tex("gfx/HUD/icon_pearl.png"))
	hud.add_child(coin_icon)
	hud.add_child(pearl_icon)
	coin_label = UI.label("", HUD_FONT + 4, Color.WHITE, 6)
	pearl_label = UI.label("", HUD_FONT + 4, Color.WHITE, 6)
	hud.add_child(coin_label)
	hud.add_child(pearl_label)
	store_btn = UI.icon_button(Game.tex("gfx/HUD/icon_tank_shop.png"), Vector2.ZERO, func():
		Shops.tank_store(self, _on_tank_changed).on_closed = _on_store_closed, "")
	storage_btn = UI.icon_button(Game.tex("gfx/HUD/icon_storage.png"), Vector2.ZERO, func():
		Shops.storage(self, _on_tank_changed).on_closed = _on_store_closed, "")
	share_btn = UI.icon_button(Game.tex("gfx/HUD/icon_camera.png"), Vector2.ZERO, _screenshot, "event_button_tap")
	for pair in [[store_btn, "STORE"], [storage_btn, "STORAGE"], [share_btn, "PHOTO"]]:
		hud.add_child(pair[0])
		var l := UI.label(pair[1], HUD_FONT, Color.WHITE, 5)
		l.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		hud.add_child(l)
		captions[pair[0]] = l
	_layout_hud()


func _layout_hud() -> void:
	if hud == null:
		return
	var vp := (size if size.x > 0 and size.y > 0 else get_viewport_rect().size) / S
	hud.scale = Vector2(S, S)
	hud.size = vp
	var font := Game.font
	var pw := font.get_string_size(pearl_label.text if pearl_label.text != "" else "000000", HORIZONTAL_ALIGNMENT_LEFT, -1, HUD_FONT + 4).x
	var cw := font.get_string_size(coin_label.text if coin_label.text != "" else "000000", HORIZONTAL_ALIGNMENT_LEFT, -1, HUD_FONT + 4).x
	pearl_icon.position = Vector2(vp.x - 14 - 100 - pw, 19)
	pearl_label.position = Vector2(pearl_icon.position.x + pearl_icon.size.x + 5, 18)
	coin_icon.position = Vector2(pearl_icon.position.x - cw - coin_icon.size.x - 15, 19)
	coin_label.position = Vector2(coin_icon.position.x + coin_icon.size.x + 5, 18)
	store_btn.position = Vector2(14, vp.y - store_btn.size.y - 14)
	storage_btn.position = Vector2(vp.x - storage_btn.size.x - 22, vp.y - storage_btn.size.y - 14)
	share_btn.position = Vector2(14, 60 + 29)
	for b in captions:
		var l: Label = captions[b]
		l.size = Vector2(160, 30)
		l.position = Vector2(b.position.x + b.size.x / 2.0 - 80, b.position.y + b.size.y - LABEL_OFF + 6)


func _refresh_hud() -> void:
	var p := Game.player
	coin_label.text = str(p.coins)
	pearl_label.text = str(p.pearls)
	level_label.text = str(p.level + 1)  # the original star always shows the level number
	_layout_hud()


func _on_tank_changed() -> void:
	_load_background()
	_load_food()
	_spawn_fish()
	Game.currency_changed.emit()


func _on_store_closed() -> void:
	_load_food()


func _contextual_tips() -> void:
	if not Settings.get_v("hints"):
		return
	if Game.glowing_count() > 0 and not Game.tutorial_done(TUT_TANK_GLOW):
		Game.set_tutorial(TUT_TANK_GLOW)
		UI.tip(self, 19)
	elif food_tex != null and not Game.tutorial_done(TUT_TANK_FEED):
		Game.set_tutorial(TUT_TANK_FEED)
		UI.tip(self, 18)


## The original SHARE button posted to Facebook; offline it saves a PNG.
func _screenshot() -> void:
	hud.visible = false
	await RenderingServer.frame_post_draw
	var img := get_viewport().get_texture().get_image()
	hud.visible = true
	var dir := OS.get_system_dir(OS.SYSTEM_DIR_PICTURES)
	if dir == "":
		dir = OS.get_user_data_dir()
	var stamp := Time.get_datetime_string_from_system().replace(":", "-")
	var path := dir.path_join("AquaPets-%s.png" % stamp)
	if img.save_png(path) == OK:
		UI.toast(self, "Tank photo saved to\n" + path, Color("6c4fe0"), 3.0)
		# Offline stand-in for "Shared Tank" (once per local day, TankShareFacebookCallback:28-39).
		if Game.record_photo():
			Game.save_game()
			Shops.run_events(self)
	else:
		UI.toast(self, "Couldn't save the photo.")


# ================================================================ drawing

func _draw_layer(tex: Texture2D, y: float, shift: float) -> void:
	if tex == null:
		return
	var w := tex.get_width()
	var x := fposmod(shift, w)
	while x > 0.0:
		x -= w
	var vp_w := sw
	while x < vp_w:
		canvas.draw_texture_rect(tex, Rect2(x * S, y * S, w * S + 1.0, tex.get_height() * S), false)
		x += w


func _draw_tank() -> void:
	var vp := canvas.size
	canvas.draw_rect(Rect2(Vector2.ZERO, vp), bg_color)
	var shift := (vw / 2.0 - cam_x) if portrait else 0.0
	_draw_layer(layers[0], 0.0, 0.0)
	_draw_layer(layers[1], VIEW_H - layers[1].get_height(), 0.5 * shift)
	_draw_layer(layers[2], VIEW_H - layers[2].get_height(), 1.0 * shift)
	var highlight: bool = Settings.get_v("happy_glow")
	for f in fishes:
		var sx := _screen_x(f.x, f.depth)
		if sx > sw or sx + f.w < 0:
			continue
		var dst := Rect2(sx * S, f.y * S, f.w * S, f.h * S)
		var mod := Color.WHITE
		if f.glowing or f.startled > 0.0:
			var c: float = min(1.0, 0.5 + abs(f.phase - 1.5))
			mod = Color(c, c, c)
			if highlight and f.glowing:
				var g := dst.grow(dst.size.x * 0.25)
				canvas.draw_texture_rect(_glow_tex(), g, false, Color(1, 1, 0.7, 0.55 * (1.5 - c)))
		var src := Rect2(f.frame() * f.w, 0, f.w, f.h)
		if f.facing_right:
			canvas.draw_set_transform(Vector2(dst.end.x, dst.position.y), 0.0, Vector2(-1, 1))
			canvas.draw_texture_rect_region(f.sheet, Rect2(Vector2.ZERO, dst.size), src, mod)
			canvas.draw_set_transform(Vector2.ZERO)
		else:
			canvas.draw_texture_rect_region(f.sheet, dst, src, mod)
	for pl in pellets:
		if not pl.active or pl.tex == null:
			continue
		var k: float = clamp(pl.t / pl.d, 0.0, 1.0)
		var sc := 1.0 + 0.2 * k
		var rot := deg_to_rad(pl.rot_end * (1.0 - (1.0 - k) * (1.0 - k)))
		var c := Vector2(_screen_x(pl.x, pl.depth) + pl.w / 2.0, pl.y + pl.h / 2.0) * S
		canvas.draw_set_transform(c, rot, Vector2(sc, sc) * S)
		canvas.draw_texture(pl.tex, -Vector2(pl.w, pl.h) / 2.0, Color(1, 1, 1, 1.0 - 0.2 * k))
		canvas.draw_set_transform(Vector2.ZERO)
	for b in bubbles:
		canvas.draw_circle(b.p * S, b.r * S, Color(1, 1, 1, 0.18))
		canvas.draw_arc(b.p * S, b.r * S, 0, TAU, 12, Color(1, 1, 1, 0.45), 1.5)


var _glow: GradientTexture2D


func _glow_tex() -> Texture2D:
	if _glow == null:
		var g := Gradient.new()
		g.set_color(0, Color(1, 1, 0.8, 1))
		g.set_color(1, Color(1, 1, 0.5, 0))
		_glow = GradientTexture2D.new()
		_glow.gradient = g
		_glow.fill = GradientTexture2D.FILL_RADIAL
		_glow.fill_from = Vector2(0.5, 0.5)
		_glow.fill_to = Vector2(1.0, 0.5)
	return _glow


## Optional ambient bubbles (not in the original; off by default).
func _tick_bubbles(delta: float) -> void:
	if randf() < delta * 1.5:
		bubbles.append({"p": Vector2(randf() * sw, VIEW_H + 10), "r": randf_range(3, 9), "v": randf_range(40, 90), "w": randf() * TAU})
	for i in range(bubbles.size() - 1, -1, -1):
		var b: Dictionary = bubbles[i]
		b.p.y -= b.v * delta
		b.w += delta * 2.0
		b.p.x += sin(b.w) * 12.0 * delta
		if b.p.y < -20:
			bubbles.remove_at(i)

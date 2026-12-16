extends Control
## Screen manager (title -> fishing <-> tank) plus global hotkeys and FPS overlay.
## Screens are full-rect Controls that re-layout on their own `resized` signal.

const SCREENS := {
	"title": preload("res://scripts/title_screen.gd"),
	"fishing": preload("res://scripts/fishing_screen.gd"),
	"tank": preload("res://scripts/tank_screen.gd"),
}

var current: Control
var current_name := ""
var fps_label: Label


func _ready() -> void:
	theme = Game.theme
	clip_contents = true
	var layer := CanvasLayer.new()
	layer.layer = 100
	add_child(layer)
	fps_label = UI.label("", 22, Color("9effa0"), 4)
	fps_label.position = Vector2(8, 4)
	layer.add_child(fps_label)
	Settings.changed.connect(func(k):
		fps_label.visible = Settings.get_v("show_fps")
		if k == "ui_scale":
			relayout())
	fps_label.visible = Settings.get_v("show_fps")
	var start := "title"
	for arg in OS.get_cmdline_user_args():
		if arg.begins_with("--screen="):
			start = arg.trim_prefix("--screen=")
		elif arg == "--run-tests":
			add_child.call_deferred(load("res://tests/smoke_test.gd").new())
		elif arg.begins_with("--shot="):
			_shoot_later(arg.trim_prefix("--shot="))
	go(start)


func _process(_d: float) -> void:
	if fps_label.visible:
		fps_label.text = "%d FPS" % Engine.get_frames_per_second()


## Debug: `-- --shot=/path/prefix` saves screenshots at 2s and 5s, then quits.
func _shoot_later(prefix: String) -> void:
	for t in [2.0, 3.0]:
		await get_tree().create_timer(t).timeout
		await RenderingServer.frame_post_draw
		get_viewport().get_texture().get_image().save_png("%s_%d.png" % [prefix, int(t)])
	get_tree().quit()


func go(screen_name: String) -> void:
	if current:
		current.queue_free()
	Game.save_game()
	var s: Control = SCREENS[screen_name].new()
	s.name = screen_name
	s.set_meta("main", self)
	add_child(s)
	s.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	move_child(s, 0)
	current = s
	current_name = screen_name


## Re-run every layout handler (the interface scale changed but the window size did not).
func relayout() -> void:
	if current == null:
		return
	current.resized.emit()
	for c in current.find_children("*", "Control", true, false):
		(c as Control).resized.emit()


## Topmost blocking overlay (dialog, shop, settings) on the current screen, if any.
## Overlays can nest (a dialog or the exchange opened from inside a shop): the deepest wins.
func top_overlay() -> Control:
	if current == null:
		return null
	var top: Control = null
	var node: Node = current
	while true:
		var found: Control = null
		for i in range(node.get_child_count() - 1, -1, -1):
			var c := node.get_child(i)
			if c is Control and c.has_meta("modal") and not c.is_queued_for_deletion() and not c.has_meta("closed"):
				found = c
				break
		if found == null:
			return top
		top = found
		node = found
	return top


func _unhandled_input(event: InputEvent) -> void:
	if not (event is InputEventKey and event.pressed and not event.echo):
		return
	var k := event as InputEventKey
	var cmd := k.meta_pressed or k.ctrl_pressed
	if k.keycode == KEY_F11 or (k.keycode == KEY_ENTER and k.alt_pressed) or (k.keycode == KEY_F and cmd and k.meta_pressed):
		Settings.toggle_fullscreen()
	elif k.keycode == KEY_F3:
		Settings.set_v("show_fps", not Settings.get_v("show_fps"))
	elif cmd and k.keycode in [KEY_EQUAL, KEY_PLUS, KEY_KP_ADD]:
		Settings.set_v("ui_scale", clamp(snappedf(Settings.get_v("ui_scale") + 0.05, 0.05), 0.6, 1.25))
	elif cmd and k.keycode in [KEY_MINUS, KEY_KP_SUBTRACT]:
		Settings.set_v("ui_scale", clamp(snappedf(Settings.get_v("ui_scale") - 0.05, 0.05), 0.6, 1.25))
	elif cmd and k.keycode == KEY_0:
		Settings.set_v("ui_scale", 1.0)
	elif k.keycode == KEY_ESCAPE:
		var o := top_overlay()
		if o:
			_dismiss(o)
		elif current:
			SettingsMenu.open(current)  # every screen (title, fishing, tank)
	elif k.keycode in [KEY_ENTER, KEY_KP_ENTER, KEY_SPACE]:
		# Screens ignore these keys while an overlay is open; dialogs take them here.
		var o := top_overlay()
		if o == null:
			return
		var b = o.get_meta("confirm_btn") if o.has_meta("confirm_btn") else null
		if b is BaseButton and is_instance_valid(b):
			(b as BaseButton).pressed.emit()
		elif o.has_meta("tap_to_close"):
			UI.close(o)
		else:
			return
	else:
		return
	get_viewport().set_input_as_handled()


## Esc on an overlay: the dialog's leftmost button (or close X), a shop's own back step
## (collection list -> collections), otherwise a plain close.
func _dismiss(o: Control) -> void:
	var b = o.get_meta("cancel_btn") if o.has_meta("cancel_btn") else null
	if b is BaseButton and is_instance_valid(b):
		(b as BaseButton).pressed.emit()
	elif o is ShopFrame:
		(o as ShopFrame).back()
	else:
		UI.close(o)

extends Control
## Title page (BPLauncher): artwork + pulsing "tap to start".
## The portrait art is shown sharp in the centre with a blurred fill behind it
## so any window shape looks right.

var backdrop: Backdrop
var tap: TextureRect


func _ready() -> void:
	backdrop = Backdrop.new(Game.ui_tex("title_page.png"), Backdrop.Mode.EXTEND)
	add_child(backdrop)
	tap = UI.image(Game.ui_tex("tap_to_start.png"))
	add_child(tap)
	if UI.motion():
		var tw := tap.create_tween().set_loops()
		tw.tween_property(tap, "modulate:a", 0.25, 0.7)
		tw.tween_property(tap, "modulate:a", 1.0, 0.7)
	resized.connect(_layout)
	_layout()
	Game.music("aquapets1_v2")


func _layout() -> void:
	if size.x <= 0 or size.y <= 0:
		return
	var r := backdrop.art_rect()
	var s := r.size.y / 1280.0
	tap.size = tap.texture.get_size() * s
	tap.position = Vector2(r.position.x + (r.size.x - tap.size.x) / 2.0, r.position.y + 1040 * s)


func _gui_input(event: InputEvent) -> void:
	if event is InputEventMouseButton and event.pressed and event.button_index == MOUSE_BUTTON_LEFT:
		_start()


func _unhandled_key_input(event: InputEvent) -> void:
	if get_meta("main").top_overlay() != null:
		return  # Settings (or the quit dialog) is open: keys belong to it
	if event.pressed and not event.echo and event.keycode in [KEY_SPACE, KEY_ENTER]:
		_start()


func _start() -> void:
	Game.sfx("event_button_tap")
	get_meta("main").go("fishing")

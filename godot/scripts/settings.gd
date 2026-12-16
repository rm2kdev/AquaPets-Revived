extends Node
## Persistent user settings (display, graphics, audio, gameplay) + applying them.
## Stored separately from the save game in user://settings.cfg.

signal changed(key: String)

const PATH := "user://settings.cfg"
const BASE_SIZE := Vector2i(800, 1280)

const WINDOW_MODES := ["Windowed", "Borderless fullscreen", "Exclusive fullscreen"]
const WINDOW_SIZES := [
	["Phone small (450x720)", Vector2i(450, 720)],
	["Phone (540x864)", Vector2i(540, 864)],
	["Phone large (720x1152)", Vector2i(720, 1152)],
	["Tablet (960x1280)", Vector2i(960, 1280)],
	["Landscape 720p (1280x720)", Vector2i(1280, 720)],
	["Landscape 900p (1600x900)", Vector2i(1600, 900)],
	["Landscape 1080p (1920x1080)", Vector2i(1920, 1080)],
]
const LAYOUTS := ["Responsive (fill window)", "Classic phone (fixed 10:16)"]
const VSYNC := ["On", "Off", "Adaptive", "Mailbox (low latency)"]
const FPS_LIMITS := [30, 60, 90, 120, 144, 165, 240, 0]
const FILTERS := ["Smooth", "Sharp (pixelated)"]
const MSAA := ["Off", "2x", "4x", "8x"]

var values := {
	# display
	"window_mode": 0,
	"window_size": Vector2i(540, 864),
	"window_pos": Vector2i(-1, -1),
	"layout": 0,
	"ui_scale": 1.0,
	"always_on_top": false,
	# graphics
	"vsync": 0,
	"fps_limit": 60,
	"filter": 0,
	"msaa": 0,
	"show_fps": false,
	"bubbles": false,
	"happy_glow": false,
	"reduce_motion": false,
	# audio
	"vol_master": 0.8,
	"vol_music": 0.7,
	"vol_sfx": 0.9,
	"mute_unfocused": true,
	# gameplay
	"hints": true,
	"confirm_purchases": true,
}

var _focused := true
var persist := true  # tests turn this off


func _ready() -> void:
	_ensure_buses()
	load_settings()
	apply_all()
	get_tree().root.size_changed.connect(_remember_window)
	get_tree().root.focus_entered.connect(func(): _focused = true; _apply_audio())
	get_tree().root.focus_exited.connect(func(): _focused = false; _apply_audio())


func _ensure_buses() -> void:
	for bus in ["Music", "SFX"]:
		if AudioServer.get_bus_index(bus) == -1:
			AudioServer.add_bus()
			var i := AudioServer.bus_count - 1
			AudioServer.set_bus_name(i, bus)
			AudioServer.set_bus_send(i, "Master")


func get_v(key: String):
	return values[key]


func set_v(key: String, v) -> void:
	values[key] = _valid(key, v)
	_apply(key)
	_queue_save()  # sliders fire on every tick: write the file once things settle
	changed.emit(key)


func load_settings() -> void:
	var cf := ConfigFile.new()
	if cf.load(PATH) != OK:
		return
	for k in values:
		if cf.has_section_key("settings", k):
			var v = cf.get_value("settings", k)
			if typeof(v) == typeof(values[k]) or (values[k] is float and v is int):
				values[k] = _valid(k, v)


## Clamp / validate a value for its key (a hand-edited settings.cfg can't select nonsense).
func _valid(key: String, v):
	match key:
		"window_mode":
			return clampi(int(v), 0, WINDOW_MODES.size() - 1)
		"window_size":
			var sz: Vector2i = v if v is Vector2i else BASE_SIZE
			return Vector2i(max(sz.x, 320), max(sz.y, 400))
		"layout", "filter":
			return clampi(int(v), 0, 1)
		"ui_scale":
			return clampf(float(v), 0.6, 1.25)
		"vsync", "msaa":
			return clampi(int(v), 0, 3)
		"fps_limit":
			return int(v) if int(v) in FPS_LIMITS else 60
		"vol_master", "vol_music", "vol_sfx":
			return clampf(float(v), 0.0, 1.0)
	return v


func save_settings() -> void:
	if not persist:
		return
	var cf := ConfigFile.new()
	for k in values:
		cf.set_value("settings", k, values[k])
	cf.save(PATH)


func apply_all() -> void:
	for k in ["layout", "ui_scale", "vsync", "fps_limit", "filter", "msaa", "always_on_top"]:
		_apply(k)
	_apply_audio()
	_apply_window(true)


func _apply(key: String) -> void:
	var root := get_tree().root
	match key:
		"window_mode", "window_size":
			_apply_window(key == "window_size")
		"layout":
			root.content_scale_aspect = Window.CONTENT_SCALE_ASPECT_EXPAND if values.layout == 0 else Window.CONTENT_SCALE_ASPECT_KEEP
		"ui_scale":
			# UI.layout_scale() applies it per screen (content_scale_factor would be cancelled out).
			root.content_scale_factor = 1.0
		"vsync":
			var modes := [DisplayServer.VSYNC_ENABLED, DisplayServer.VSYNC_DISABLED, DisplayServer.VSYNC_ADAPTIVE, DisplayServer.VSYNC_MAILBOX]
			DisplayServer.window_set_vsync_mode(modes[clamp(values.vsync, 0, 3)])
		"fps_limit":
			Engine.max_fps = int(values.fps_limit)
		"filter":
			root.canvas_item_default_texture_filter = (Viewport.DEFAULT_CANVAS_ITEM_TEXTURE_FILTER_LINEAR if values.filter == 0
				else Viewport.DEFAULT_CANVAS_ITEM_TEXTURE_FILTER_NEAREST)
		"msaa":
			root.msaa_2d = [Viewport.MSAA_DISABLED, Viewport.MSAA_2X, Viewport.MSAA_4X, Viewport.MSAA_8X][clamp(values.msaa, 0, 3)]
		"always_on_top":
			if values.window_mode == 0:
				DisplayServer.window_set_flag(DisplayServer.WINDOW_FLAG_ALWAYS_ON_TOP, values.always_on_top)
		"vol_master", "vol_music", "vol_sfx", "mute_unfocused":
			_apply_audio()


func _apply_audio() -> void:
	var muted: bool = values.mute_unfocused and not _focused
	for pair in [["Master", "vol_master"], ["Music", "vol_music"], ["SFX", "vol_sfx"]]:
		var i := AudioServer.get_bus_index(pair[0])
		if i < 0:
			continue
		var v: float = values[pair[1]]
		AudioServer.set_bus_mute(i, v <= 0.001 or (muted and pair[0] == "Master"))
		AudioServer.set_bus_volume_db(i, linear_to_db(max(v, 0.0001)))


func _apply_window(resize: bool) -> void:
	if OS.has_feature("web") or DisplayServer.get_name() == "headless":
		return
	match int(values.window_mode):
		0:
			DisplayServer.window_set_mode(DisplayServer.WINDOW_MODE_WINDOWED)
			DisplayServer.window_set_flag(DisplayServer.WINDOW_FLAG_BORDERLESS, false)
			DisplayServer.window_set_min_size(Vector2i(320, 400))
			if resize:
				var sz: Vector2i = values.window_size
				var screen := DisplayServer.window_get_current_screen()
				var usable := DisplayServer.screen_get_usable_rect(screen)
				sz = Vector2i(min(sz.x, usable.size.x), min(sz.y, usable.size.y))
				DisplayServer.window_set_size(sz)
				var pos: Vector2i = values.window_pos
				if pos.x < 0 or not usable.has_point(pos + Vector2i(40, 40)):
					pos = usable.position + (usable.size - sz) / 2
				DisplayServer.window_set_position(pos)
			_apply("always_on_top")
		1:
			DisplayServer.window_set_mode(DisplayServer.WINDOW_MODE_FULLSCREEN)
		2:
			DisplayServer.window_set_mode(DisplayServer.WINDOW_MODE_EXCLUSIVE_FULLSCREEN)


## Keep the last windowed size/position so the game reopens where you left it.
func _remember_window() -> void:
	if values.window_mode != 0 or DisplayServer.get_name() == "headless":
		return
	if DisplayServer.window_get_mode() != DisplayServer.WINDOW_MODE_WINDOWED:
		return
	values.window_size = DisplayServer.window_get_size()
	values.window_pos = DisplayServer.window_get_position()
	_save_debounced()


var _save_pending := false
var _queued := false


func _queue_save() -> void:
	if _queued or not is_inside_tree():
		return
	_queued = true
	get_tree().create_timer(0.6).timeout.connect(func():
		_queued = false
		save_settings())


func _save_debounced() -> void:
	if _save_pending:
		return
	_save_pending = true
	get_tree().create_timer(1.0).timeout.connect(func():
		_save_pending = false
		values.window_pos = DisplayServer.window_get_position()
		save_settings())


func _notification(what: int) -> void:
	if what == NOTIFICATION_WM_CLOSE_REQUEST and values.window_mode == 0 and DisplayServer.get_name() != "headless":
		values.window_pos = DisplayServer.window_get_position()
		values.window_size = DisplayServer.window_get_size()
		save_settings()


func toggle_fullscreen() -> void:
	set_v("window_mode", 0 if values.window_mode != 0 else 1)

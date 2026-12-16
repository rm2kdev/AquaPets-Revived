class_name Backdrop
extends Control
## Full-window background built from 800x1280 portrait artwork, for any window shape.
##   EXTEND (title): art fitted, sky/sea edges continued smoothly outward.
##   MIRROR (fishing): art zoomed (capped), bottom-anchored, left-aligned, and
##                     repeated mirrored to the right so the lake keeps going.
##   COVER  (shops):   flat pattern art cropped to cover, anchored top-left.

enum Mode { EXTEND, MIRROR, COVER }

var mode := Mode.EXTEND
var tex: Texture2D
var _rect: TextureRect
var _mat: ShaderMaterial


func _init(t: Texture2D, m: Mode = Mode.EXTEND) -> void:
	tex = t
	mode = m
	mouse_filter = Control.MOUSE_FILTER_IGNORE
	set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	_rect = TextureRect.new()
	_rect.texture = t
	_rect.expand_mode = TextureRect.EXPAND_IGNORE_SIZE
	_rect.stretch_mode = TextureRect.STRETCH_SCALE
	_rect.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	_rect.mouse_filter = Control.MOUSE_FILTER_IGNORE
	_mat = ShaderMaterial.new()
	_mat.shader = preload("res://shaders/art_fill.gdshader")
	_mat.set_shader_parameter("art_tex", t)
	_rect.material = _mat
	add_child(_rect)
	resized.connect(_layout)


func set_texture(t: Texture2D) -> void:
	tex = t
	_rect.texture = t
	_mat.set_shader_parameter("art_tex", t)
	_layout()


func _ready() -> void:
	_layout()


## Rect (in this control's space) where one full, unmirrored copy of the art is drawn.
func art_rect() -> Rect2:
	var sz := _area()
	if tex == null:
		return Rect2(Vector2.ZERO, sz)
	var ts := tex.get_size()
	var fit: float = min(sz.x / ts.x, sz.y / ts.y)
	var cover: float = max(sz.x / ts.x, sz.y / ts.y)
	match mode:
		Mode.COVER:
			return Rect2(Vector2.ZERO, ts * cover)
		Mode.MIRROR:
			var s: float = min(cover, max(sz.y / ts.y, fit) * 1.6)
			var d := ts * s
			var x := 0.0 if d.x < sz.x else (sz.x - d.x) / 2.0
			return Rect2(Vector2(x, sz.y - d.y), d)
	var s2: float = cover if cover / fit <= 1.15 else fit
	var d2 := ts * s2
	return Rect2((sz - d2) / 2.0, d2)


## Own size, or the viewport while the anchors are still settling (size briefly (W, 0)).
func _area() -> Vector2:
	var sz := size if size.x > 0 and size.y > 0 else get_viewport_rect().size
	return Vector2(maxf(sz.x, 1.0), maxf(sz.y, 1.0))


func _layout() -> void:
	var sz := _area()
	var r := art_rect()
	_mat.set_shader_parameter("ctrl_size", sz)
	_mat.set_shader_parameter("art_rect", Vector4(r.position.x, r.position.y, r.size.x, r.size.y))
	_mat.set_shader_parameter("mode", 1 if mode == Mode.MIRROR else 0)

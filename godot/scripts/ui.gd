class_name UI
extends RefCounted
## Helpers for building the Android-style UI in code. Everything is laid out
## relative to the current viewport so it works at any window size/aspect.

const INK := Color(0.05, 0.12, 0.25, 0.9)
const GOLD := Color("ffe27a")
const PANEL_BLUE := Color(0.08, 0.27, 0.5, 0.95)


static func motion() -> bool:
	return not Settings.get_v("reduce_motion")


static func label(text: String, size: int = 30, color: Color = Color.WHITE, outline: int = 6) -> Label:
	var l := Label.new()
	l.text = text
	l.add_theme_font_size_override("font_size", size)
	l.add_theme_color_override("font_color", color)
	if outline > 0:
		l.add_theme_constant_override("outline_size", outline)
		l.add_theme_color_override("font_outline_color", INK)
	l.mouse_filter = Control.MOUSE_FILTER_IGNORE
	return l


static func image(t: Texture2D, pos: Vector2 = Vector2.ZERO) -> TextureRect:
	var r := TextureRect.new()
	r.texture = t
	r.position = pos
	r.mouse_filter = Control.MOUSE_FILTER_IGNORE
	if t:
		r.size = t.get_size()
	return r


## Scale for 800x1280-designed layouts in a viewport of any shape. The viewport is
## height-normalised (expand aspect), so wide windows get a modest boost from the
## spare width; narrow ones shrink so the 800-unit design still fits.
## The "Interface scale" setting multiplies the boost; the result is still capped by the
## width (800 units must fit) and by MAX_TALL x height, so a larger setting only grows the
## UI where there is room and a smaller one always shrinks it.
const MAX_TALL := 1.25


static func layout_scale(vp: Vector2) -> float:
	if vp.x <= 0.0 or vp.y <= 0.0:
		return 1.0
	var tall: float = vp.y / 1280.0
	var boost: float = clamp(remap(vp.x / vp.y, 0.75, 1.5, 1.0, 1.2), 1.0, 1.2)
	var user: float = clamp(float(Settings.get_v("ui_scale")), 0.5, 2.0)
	return maxf(0.05, minf(vp.x / 800.0, tall * minf(boost * user, MAX_TALL)))


## "1 pearl" / "2 pearls".
static func plural(n: int, word: String) -> String:
	return "%d %s%s" % [n, word, "" if n == 1 else "s"]


## Image forced to a given size (layout `android:layout_width/height` overrides).
static func image_sized(t: Texture2D, pos: Vector2, sz: Vector2) -> TextureRect:
	var r := TextureRect.new()
	r.expand_mode = TextureRect.EXPAND_IGNORE_SIZE
	r.stretch_mode = TextureRect.STRETCH_KEEP_ASPECT_CENTERED
	r.mouse_filter = Control.MOUSE_FILTER_IGNORE
	r.texture = t
	r.position = pos
	r.size = sz
	return r


## Image button with a press bounce and the original tap sound.
static func icon_button(t: Texture2D, pos: Vector2, cb: Callable, sound: String = "event_button_tap") -> TextureButton:
	var b := TextureButton.new()
	b.texture_normal = t
	b.position = pos
	b.focus_mode = Control.FOCUS_NONE
	if t:
		b.size = t.get_size()
		b.pivot_offset = t.get_size() / 2.0
	b.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
	b.pressed.connect(func():
		if sound != "":
			Game.sfx(sound)
		bounce(b)
		cb.call())
	return b


static func bounce(c: Control) -> void:
	if not motion():
		return
	c.pivot_offset = c.size / 2.0
	var tw := c.create_tween()
	tw.tween_property(c, "scale", Vector2(0.9, 0.9), 0.05)
	tw.tween_property(c, "scale", Vector2.ONE, 0.08)


static func panel_style(bg: Color = PANEL_BLUE, border: Color = Color(1, 1, 1, 0.85), radius: int = 26) -> StyleBoxFlat:
	var s := StyleBoxFlat.new()
	s.bg_color = bg
	s.border_color = border
	s.set_border_width_all(4)
	s.set_corner_radius_all(radius)
	s.content_margin_left = 24
	s.content_margin_right = 24
	s.content_margin_top = 18
	s.content_margin_bottom = 18
	s.shadow_color = Color(0, 0, 0, 0.35)
	s.shadow_size = 8
	s.shadow_offset = Vector2(0, 4)
	return s


static func button(text: String, cb: Callable, size: int = 32, color: Color = Color("f5a623")) -> Button:
	var b := Button.new()
	b.text = text
	b.focus_mode = Control.FOCUS_NONE
	b.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
	b.add_theme_font_size_override("font_size", size)
	for k in ["font_color", "font_hover_color", "font_pressed_color", "font_focus_color"]:
		b.add_theme_color_override(k, Color.WHITE)
	b.add_theme_color_override("font_disabled_color", Color(1, 1, 1, 0.6))
	b.add_theme_constant_override("outline_size", 5)
	b.add_theme_color_override("font_outline_color", Color(0.3, 0.15, 0, 0.8))
	var n := panel_style(color, Color(1, 1, 1, 0.9), 20)
	n.content_margin_top = 8
	n.content_margin_bottom = 8
	n.shadow_size = 3
	var h := n.duplicate()
	h.bg_color = color.lightened(0.15)
	var p := n.duplicate()
	p.bg_color = color.darkened(0.2)
	var d := n.duplicate()
	d.bg_color = Color(0.45, 0.47, 0.5)
	b.add_theme_stylebox_override("normal", n)
	b.add_theme_stylebox_override("hover", h)
	b.add_theme_stylebox_override("pressed", p)
	b.add_theme_stylebox_override("disabled", d)
	b.add_theme_stylebox_override("focus", StyleBoxEmpty.new())
	b.pressed.connect(func():
		Game.sfx("event_button_tap2")
		cb.call())
	return b


## Rounded progress bar in the style of the original *_progress_bar_skin.xml.
static func bar(w: float, h: float, fill: Color, back: Color = Color(1, 1, 1, 0.0), border: Color = Color("c19f2f")) -> ProgressBar:
	var pb := ProgressBar.new()
	pb.size = Vector2(w, h)
	pb.custom_minimum_size = Vector2(0, h)
	pb.show_percentage = false
	pb.mouse_filter = Control.MOUSE_FILTER_IGNORE
	var bg := StyleBoxFlat.new()
	bg.bg_color = back
	bg.set_corner_radius_all(int(h / 2))
	bg.border_color = border
	bg.set_border_width_all(3)
	var fg := StyleBoxFlat.new()
	fg.bg_color = fill
	fg.set_corner_radius_all(int(h / 2))
	fg.border_color = border
	fg.set_border_width_all(3)
	pb.add_theme_stylebox_override("background", bg)
	pb.add_theme_stylebox_override("fill", fg)
	return pb


## Full-rect dimmer that blocks input.
static func modal(parent: Control, alpha: float = 0.6) -> Control:
	var dim := ColorRect.new()
	dim.color = Color(0, 0, 0, alpha)
	dim.mouse_filter = Control.MOUSE_FILTER_STOP
	dim.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	dim.set_meta("modal", true)
	parent.add_child(dim)
	return dim


## Full-window CenterContainer drawn at the shared layout scale, so dialogs match
## the HUD size on every screen. Returns [center, design-unit viewport size].
static func scaled_center(dim: Control) -> Array:
	var holder := Control.new()
	holder.mouse_filter = Control.MOUSE_FILTER_IGNORE
	dim.add_child(holder)
	var center := CenterContainer.new()
	center.mouse_filter = Control.MOUSE_FILTER_IGNORE
	holder.add_child(center)
	var fit := func():
		var vp: Vector2 = dim.size if dim.size.x > 0 and dim.size.y > 0 else dim.get_viewport_rect().size
		var k := layout_scale(vp)
		holder.scale = Vector2(k, k)
		holder.size = vp / k
		center.size = vp / k
	fit.call()
	dim.resized.connect(fit)
	var vp0: Vector2 = dim.get_viewport_rect().size
	return [center, vp0 / layout_scale(vp0)]


## Dismiss an overlay, running its on_close hook (the original onDismiss -> aG chain).
static func close(o: Control) -> void:
	if o == null or not is_instance_valid(o) or o.has_meta("closed"):
		return
	o.set_meta("closed", true)
	var cb: Callable = o.get_meta("on_close", Callable())
	o.queue_free()
	if cb.is_valid():
		cb.call_deferred()


static func dialog_button_style(pressed: bool) -> StyleBoxTexture:
	var st := StyleBoxTexture.new()
	st.texture = Game.ui_tex("button_dialog_press.png" if pressed else "button_dialog.png")
	st.set_texture_margin_all(22)
	st.content_margin_left = 16
	st.content_margin_right = 16
	st.content_margin_top = 6
	st.content_margin_bottom = 10
	return st


static func dialog_button(text: String, cb: Callable) -> Button:
	var b := Button.new()
	b.text = text
	b.focus_mode = Control.FOCUS_NONE
	b.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
	b.add_theme_font_size_override("font_size", 36)
	for k in ["font_color", "font_hover_color", "font_pressed_color", "font_focus_color"]:
		b.add_theme_color_override(k, Color.WHITE)
	b.add_theme_constant_override("outline_size", 4)
	b.add_theme_color_override("font_outline_color", Color(0.2, 0.25, 0.1, 0.7))
	b.add_theme_stylebox_override("normal", dialog_button_style(false))
	b.add_theme_stylebox_override("hover", dialog_button_style(false))
	b.add_theme_stylebox_override("pressed", dialog_button_style(true))
	b.add_theme_stylebox_override("focus", StyleBoxEmpty.new())
	b.custom_minimum_size = Vector2(200, 80)
	b.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	b.pressed.connect(cb)
	return b


## Original AquaPetsDialog (aquapets_dialog.xml + dialog_background.xml).
## opts: title, title_color, sub, sub_color, body, icon, icon_min (px of longer side),
##       buttons [[text, Callable, sound_id]], close_x, new_badge, on_close.
## With no buttons, tapping anywhere dismisses (setCanceledOnTouchOutside).
static func popup(parent: Control, opts: Dictionary) -> Control:
	var dim := modal(parent)
	if opts.has("on_close"):
		dim.set_meta("on_close", opts.on_close)
	var sc := scaled_center(dim)
	var center: CenterContainer = sc[0]
	var vp: Vector2 = sc[1]
	var panel := PanelContainer.new()
	var st := StyleBoxFlat.new()
	st.bg_color = Color("5fa3c9")
	st.border_color = Color("3e70b7")
	st.set_border_width_all(24)
	st.set_content_margin_all(24)
	st.shadow_color = Color(0, 0, 0, 0.35)
	st.shadow_size = 10
	panel.add_theme_stylebox_override("panel", st)
	panel.custom_minimum_size = Vector2(min(680.0, vp.x - 30.0), 0)
	center.add_child(panel)
	var box := VBoxContainer.new()
	box.add_theme_constant_override("separation", 14)
	panel.add_child(box)
	var buttons: Array = opts.get("buttons", [])
	var title := label(opts.get("title", ""), 62, opts.get("title_color", Color.WHITE), 8)
	title.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	title.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
	title.custom_minimum_size = Vector2(0, 0)
	var top_pad := Control.new()
	top_pad.custom_minimum_size = Vector2(0, 16)
	box.add_child(top_pad)
	box.add_child(title)
	var icon: Texture2D = opts.get("icon")
	if icon:
		var ir := TextureRect.new()
		ir.texture = icon
		ir.expand_mode = TextureRect.EXPAND_IGNORE_SIZE
		ir.stretch_mode = TextureRect.STRETCH_KEEP_ASPECT_CENTERED
		var isz := icon.get_size()
		var min_long: float = opts.get("icon_min", 0.0)
		var k := 1.0
		if min_long > 0 and max(isz.x, isz.y) < min_long:
			k = min_long / max(isz.x, isz.y)
		isz *= k
		var max_w: float = panel.custom_minimum_size.x - 60
		if isz.x > max_w:
			isz *= max_w / isz.x
		ir.custom_minimum_size = Vector2(0, min(isz.y, 300.0))
		box.add_child(ir)
	if opts.get("sub", "") != "":
		var sub := label(opts.sub, 40, opts.get("sub_color", Color.WHITE), 6)
		sub.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		sub.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
		box.add_child(sub)
	if opts.get("body", "") != "":
		var b := label(opts.body, 34, Color.WHITE, 5)
		b.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		b.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
		box.add_child(b)
	if not buttons.is_empty():
		var row := HBoxContainer.new()
		row.add_theme_constant_override("separation", 24)
		var pad := MarginContainer.new()
		pad.add_theme_constant_override("margin_left", 30)
		pad.add_theme_constant_override("margin_right", 30)
		pad.add_child(row)
		box.add_child(pad)
		var made: Array = []
		for spec in buttons:
			var cb: Callable = spec[1] if spec.size() > 1 and spec[1] is Callable else Callable()
			var snd = spec[2] if spec.size() > 2 else 5
			var btn := dialog_button(spec[0], func():
				Game.sfx(snd)
				if cb.is_valid():
					cb.call()
				close(dim))
			row.add_child(btn)
			made.append(btn)
		# Keyboard (Main._unhandled_input): Enter/Space = rightmost (affirmative) button,
		# Esc = leftmost button (or the close X when there is one).
		dim.set_meta("confirm_btn", made[made.size() - 1])
		dim.set_meta("cancel_btn", made[0])
	else:
		dim.set_meta("tap_to_close", true)
		var hint := label("tap to continue", 22, Color(1, 1, 1, 0.55), 3)
		hint.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		box.add_child(hint)
		dim.gui_input.connect(func(e):
			if e is InputEventMouseButton and e.pressed and e.button_index == MOUSE_BUTTON_LEFT:
				close(dim))
		panel.gui_input.connect(func(e):
			if e is InputEventMouseButton and e.pressed and e.button_index == MOUSE_BUTTON_LEFT:
				close(dim))
	# Overlays that must not shift the layout: NEW badge + close X.
	if opts.get("new_badge", false) or opts.get("close_x", false):
		var deco := Control.new()
		deco.mouse_filter = Control.MOUSE_FILTER_IGNORE
		deco.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
		panel.add_child(deco)
		if opts.get("new_badge", false):
			var nb := image(Game.ui_tex("new_icon.png"), Vector2(-6, -6))
			deco.add_child(nb)
		if opts.get("close_x", false):
			var x := icon_button(Game.ui_tex("icon_x_mark.png"), Vector2.ZERO, func(): close(dim), "event_button_tap2")
			deco.add_child(x)
			dim.set_meta("cancel_btn", x)
			deco.resized.connect(func(): x.position = Vector2(deco.size.x - 77 + 6, -6))
	if motion():
		panel.scale = Vector2(0.85, 0.85)
		panel.modulate.a = 0.0
		panel.resized.connect(func(): panel.pivot_offset = panel.size / 2.0)
		var tw := panel.create_tween().set_parallel()
		tw.tween_property(panel, "scale", Vector2.ONE, 0.16).set_trans(Tween.TRANS_BACK).set_ease(Tween.EASE_OUT)
		tw.tween_property(panel, "modulate:a", 1.0, 0.1)
	dim.set_meta("panel", panel)
	return dim


## Convenience wrapper: buttons = [[text, Callable]] in NO..YES order.
static func dialog(parent: Control, title: String, body: String, buttons: Array = [], icon: Texture2D = null, title_color: Color = Color.WHITE, on_close: Callable = Callable()) -> Control:
	var o := {"title": title, "body": body, "buttons": buttons, "icon": icon, "title_color": title_color}
	if on_close.is_valid():
		o.on_close = on_close
	return popup(parent, o)


## Tips the tour skips: 16 Live Wallpaper (desktop, like the Kindle build, ORIG ay.f()/g())
## and 20 Link Your Account (online only).
const SKIP_TIPS := [16, 20]


static func _tip_step(index: int, dir: int) -> int:
	var n: int = Game.tutorial.size()
	var i := posmod(index + dir, n)
	for _k in n:
		if not (i in SKIP_TIPS):
			return i
		i = posmod(i + dir, n)
	return posmod(index, n)


## Tutorial tip dialog (dialog 99): close X, PREVIOUS / NEXT.
static func tip(parent: Control, index: int, on_close: Callable = Callable()) -> Control:
	var n: int = Game.tutorial.size()
	index = posmod(index, n)
	if index in SKIP_TIPS:
		index = UI._tip_step(index, 1)
	Game.tip_index = index
	var t: Dictionary = Game.tutorial[index]
	# A holder, not a meta on the dialog: on_close runs deferred, after the dialog is freed.
	var nav := [false]
	var o := {
		"title": t.title, "body": t.text, "icon": Game.ui_tex(t.icon), "close_x": true,
		"buttons": [
			["PREVIOUS", func():
				nav[0] = true
				UI.tip.call_deferred(parent, UI._tip_step(index, -1), on_close), 6],
			["NEXT", func():
				nav[0] = true
				UI.tip.call_deferred(parent, UI._tip_step(index, 1), on_close), 5],
		],
		# Only the close X / Esc ends the tour.
		"on_close": func():
			if not nav[0] and on_close.is_valid():
				on_close.call(),
	}
	return popup(parent, o)


static func confirm(parent: Control, title: String, body: String, on_yes: Callable, icon: Texture2D = null, on_close: Callable = Callable()) -> void:
	if not Settings.get_v("confirm_purchases"):
		on_yes.call()
		if on_close.is_valid():
			on_close.call()
		return
	var o := {"title": title, "body": body, "icon": icon, "buttons": [["NO", Callable(), 6], ["YES", on_yes, 5]]}
	if on_close.is_valid():
		o.on_close = on_close
	popup(parent, o)


## Short message near the bottom of the screen. It is an ordinary child of `parent`, so any
## overlay opened afterwards (shops, dialogs) draws above it instead of under it.
static func toast(parent: Control, text: String, color: Color = Color("6c4fe0"), secs: float = 2.4) -> Control:
	var holder := Control.new()
	holder.mouse_filter = Control.MOUSE_FILTER_IGNORE
	holder.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	parent.add_child(holder)
	var p := PanelContainer.new()
	p.add_theme_stylebox_override("panel", panel_style(color, Color(1, 1, 1, 0.6), 16))
	p.mouse_filter = Control.MOUSE_FILTER_IGNORE
	holder.add_child(p)
	var l := label(text, 30, Color.WHITE, 6)
	l.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	l.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
	p.add_child(l)
	var place := func():
		var vp: Vector2 = holder.size if holder.size.x > 0 and holder.size.y > 0 else parent.get_viewport_rect().size
		var k := layout_scale(vp)
		var w: float = minf(620.0, vp.x / k - 40.0)
		# A fixed label width: an autowrap label measured at zero width is one word per line.
		l.custom_minimum_size = Vector2(w - 48.0, 0)
		p.custom_minimum_size = Vector2(w, 0)
		p.scale = Vector2(k, k)
		p.reset_size()
		p.position = Vector2((vp.x - p.size.x * k) / 2.0, minf(vp.y * 0.78, vp.y - p.size.y * k - 12.0))
	holder.resized.connect(place)
	place.call()
	place.call_deferred()
	var tw := holder.create_tween()
	tw.tween_interval(secs)
	tw.tween_property(holder, "modulate:a", 0.0, 0.4)
	tw.tween_callback(holder.queue_free)
	return holder

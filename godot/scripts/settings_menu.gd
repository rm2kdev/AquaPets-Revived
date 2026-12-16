class_name SettingsMenu
extends RefCounted
## Modern settings overlay. Open with Esc or the gear icon on any screen.


static func open(parent: Control) -> Control:
	var dim := UI.modal(parent, 0.6)
	dim.name = "SettingsMenu"
	var sc := UI.scaled_center(dim)
	var center: CenterContainer = sc[0]
	var panel := PanelContainer.new()
	panel.add_theme_stylebox_override("panel", UI.panel_style())
	center.add_child(panel)
	# Re-fit to the window on every resize (and interface-scale change), so the panel and
	# its close button never end up off-screen.
	var refit := func():
		var px: Vector2 = dim.size if dim.size.x > 0 and dim.size.y > 0 else dim.get_viewport_rect().size
		var vp: Vector2 = px / UI.layout_scale(px)
		panel.custom_minimum_size = Vector2(min(1000.0 if vp.x > vp.y else 720.0, vp.x - 24.0), min(1100.0, vp.y - 40.0))
		panel.reset_size()
		# The centre container was clamped to the old (bigger) panel: size it to the holder again.
		center.size = (center.get_parent() as Control).size
	refit.call()
	dim.resized.connect(refit)
	# Settings is modal: the screen below is paused (fishing meters and bite timers) and the
	# original SettingsActivity played the shopping music (SettingsActivity.java:193).
	if parent.has_method("set_paused"):
		parent.set_paused(true)
	var prev_music: String = Game._music_name
	var prev_volume: float = Game._music_volume
	Game.music("aquapets_shopping_v1", 0.2)
	dim.tree_exiting.connect(func():
		if dim.has_meta("closed"):
			Game.music(prev_music, prev_volume)
		if is_instance_valid(parent) and parent.has_method("set_paused"):
			parent.set_paused(false))
	var col := VBoxContainer.new()
	col.add_theme_constant_override("separation", 12)
	panel.add_child(col)

	var head := HBoxContainer.new()
	col.add_child(head)
	var title := UI.label("SETTINGS", 48, UI.GOLD, 9)
	title.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	head.add_child(title)
	var close := UI.button("X", func(): UI.close(dim), 32, Color("d9534f"))
	close.custom_minimum_size = Vector2(70, 60)
	head.add_child(close)

	var tabs := TabContainer.new()
	tabs.size_flags_vertical = Control.SIZE_EXPAND_FILL
	tabs.add_theme_font_size_override("font_size", 26)
	_style_tabs(tabs)
	col.add_child(tabs)

	# ---- Display
	var d := _page(tabs, "Display")
	_option(d, "Window mode", Settings.WINDOW_MODES, "window_mode")
	var size_ob := _menu_button([], 0, func(i):
		if i >= Settings.WINDOW_SIZES.size():
			return
		if Settings.get_v("window_mode") != 0:
			Settings.set_v("window_mode", 0)
		Settings.set_v("window_size", Settings.WINDOW_SIZES[i][1]))
	_fill_sizes(size_ob)
	_row(d, "Window size", "Drag the window edges to any size; the layout adapts.").add_child(size_ob)
	# Keep the "Window size" choice in step with the real window while the panel is open.
	var on_win := func():
		if is_instance_valid(size_ob):
			_fill_sizes(size_ob)
	parent.get_tree().root.size_changed.connect(on_win)
	dim.tree_exiting.connect(func():
		if dim.get_tree().root.size_changed.is_connected(on_win):
			dim.get_tree().root.size_changed.disconnect(on_win))
	_option(d, "Layout", Settings.LAYOUTS, "layout", "Responsive fills any window shape. Classic keeps the original phone frame.")
	_slider(d, "Interface scale", "ui_scale", 0.6, 1.25, 0.05, func(v): return "%d%%" % roundi(v * 100),
		"Smaller always works; larger needs spare room (a squarer or wider window).")
	_toggle(d, "Always on top", "always_on_top")

	# ---- Graphics
	var g := _page(tabs, "Graphics")
	_option(g, "V-Sync", Settings.VSYNC, "vsync")
	var fps_names: Array = []
	var fps_idx := 0
	for i in Settings.FPS_LIMITS.size():
		var f: int = Settings.FPS_LIMITS[i]
		fps_names.append("Unlimited" if f == 0 else "%d FPS" % f)
		if f == int(Settings.get_v("fps_limit")):
			fps_idx = i
	_option_cb(g, "Frame rate limit", fps_names, fps_idx, func(i): Settings.set_v("fps_limit", Settings.FPS_LIMITS[i]))
	_option(g, "Texture filtering", Settings.FILTERS, "filter")
	_option(g, "Anti-aliasing (MSAA)", Settings.MSAA, "msaa")
	_toggle(g, "Highlight happy fish", "happy_glow", "Adds a soft halo to fish you can collect from. The original only dims them in a slow pulse.")
	_toggle(g, "Ambient tank bubbles", "bubbles", "Decorative; not in the original game.")
	_toggle(g, "Reduce motion", "reduce_motion", "Turns off button bounces and pop-in animations.")
	_toggle(g, "Show FPS counter (F3)", "show_fps")

	# ---- Audio
	var a := _page(tabs, "Audio")
	var pct := func(v): return "%d%%" % roundi(v * 100)
	_slider(a, "Master volume", "vol_master", 0.0, 1.0, 0.05, pct)
	_slider(a, "Music volume", "vol_music", 0.0, 1.0, 0.05, pct)
	_slider(a, "Effects volume", "vol_sfx", 0.0, 1.0, 0.05, pct)
	_toggle(a, "Mute when window is in background", "mute_unfocused")

	# ---- Gameplay
	var p := _page(tabs, "Gameplay")
	_toggle(p, "Show hints", "hints")
	_toggle(p, "Confirm purchases", "confirm_purchases")
	var reset := UI.button("RESET ALL PROGRESS", func():
		UI.dialog(parent, "RESET SAVE?", "This permanently wipes your fish, coins and progress.", [
			["RESET", func():
				Game.reset_game()
				UI.close(dim)
				var main = parent.get_tree().root.get_node_or_null("Main")
				if main:
					main.go("title")],
			["CANCEL", Callable()]]), 28, Color("d9534f"))
	p.add_child(reset)
	var info := UI.label("Save file: " + ProjectSettings.globalize_path(Game.SAVE_PATH), 20, Color(1, 1, 1, 0.7), 3)
	info.autowrap_mode = TextServer.AUTOWRAP_ARBITRARY
	p.add_child(info)

	# ---- Controls
	var c := _page(tabs, "Controls")
	for row in [
		["Click / Tap", "Cast, hook, reel, feed"],
		["Space / Enter", "Same as tap (fishing); YES / OK in dialogs"],
		["Double-click water", "Feed your fish (needs food from the Tank Store)"],
		["Drag / Scroll / Arrows", "Look around the tank"],
		["S (in tank)", "Shake the tank"],
		["Esc", "Settings / close panel (NO in dialogs)"],
		["F11  or  Cmd+F / Alt+Enter", "Toggle fullscreen"],
		["F3", "FPS counter"],
		["Cmd/Ctrl + / -", "Interface scale"],
	]:
		var h := HBoxContainer.new()
		var k := UI.label(row[0], 26, UI.GOLD, 4)
		k.custom_minimum_size = Vector2(300, 0)
		k.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
		h.add_child(k)
		var v := UI.label(row[1], 26, Color.WHITE, 4)
		v.size_flags_horizontal = Control.SIZE_EXPAND_FILL
		v.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
		h.add_child(v)
		c.add_child(h)

	var ver := UI.label("Aqua Pets Revived  -  Godot %s" % Engine.get_version_info().string, 20, Color(1, 1, 1, 0.6), 3)
	ver.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	col.add_child(ver)
	return dim


## Window size list: presets plus "Custom (W x H)" when the window matches none.
static func _fill_sizes(ob: OptionButton) -> void:
	var cur_size: Vector2i = DisplayServer.window_get_size()
	var idx := -1
	ob.clear()
	for i in Settings.WINDOW_SIZES.size():
		ob.add_item(Settings.WINDOW_SIZES[i][0])
		if Settings.WINDOW_SIZES[i][1] == cur_size:
			idx = i
	if idx < 0:
		ob.add_item("Custom (%d x %d)" % [cur_size.x, cur_size.y])
		idx = ob.item_count - 1
	ob.selected = idx


static func _style_tabs(tabs: TabContainer) -> void:
	var sel := UI.panel_style(Color("f5a623"), Color(1, 1, 1, 0.9), 14)
	sel.content_margin_top = 6
	sel.content_margin_bottom = 6
	sel.content_margin_left = 12
	sel.content_margin_right = 12
	sel.shadow_size = 0
	var un := sel.duplicate()
	un.bg_color = Color(0.15, 0.35, 0.6)
	un.border_color = Color(1, 1, 1, 0.4)
	tabs.add_theme_stylebox_override("tab_selected", sel)
	tabs.add_theme_stylebox_override("tab_unselected", un)
	tabs.add_theme_stylebox_override("tab_hovered", un)
	var panel := StyleBoxFlat.new()
	panel.bg_color = Color(0, 0.1, 0.25, 0.5)
	panel.set_corner_radius_all(14)
	panel.content_margin_left = 16
	panel.content_margin_right = 16
	panel.content_margin_top = 16
	panel.content_margin_bottom = 16
	tabs.add_theme_stylebox_override("panel", panel)
	tabs.add_theme_color_override("font_selected_color", Color.WHITE)
	tabs.add_theme_color_override("font_unselected_color", Color(1, 1, 1, 0.75))


static func _page(tabs: TabContainer, name: String) -> VBoxContainer:
	var scroll := ScrollContainer.new()
	scroll.name = name
	scroll.horizontal_scroll_mode = ScrollContainer.SCROLL_MODE_DISABLED
	tabs.add_child(scroll)
	var v := VBoxContainer.new()
	v.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	v.add_theme_constant_override("separation", 18)
	scroll.add_child(v)
	return v


static func _row(page: VBoxContainer, text: String, hint: String = "") -> HBoxContainer:
	var wrap := VBoxContainer.new()
	wrap.add_theme_constant_override("separation", 2)
	page.add_child(wrap)
	var h := HBoxContainer.new()
	h.add_theme_constant_override("separation", 12)
	wrap.add_child(h)
	var l := UI.label(text, 28, Color.WHITE, 4)
	l.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	l.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
	h.add_child(l)
	if hint != "":
		var hl := UI.label(hint, 20, Color(1, 1, 1, 0.65), 3)
		hl.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
		wrap.add_child(hl)
	return h


static func _menu_button(items: Array, selected: int, on_pick: Callable) -> OptionButton:
	var ob := OptionButton.new()
	ob.focus_mode = Control.FOCUS_NONE
	ob.add_theme_font_size_override("font_size", 24)
	ob.get_popup().add_theme_font_size_override("font_size", 26)
	for it in items:
		ob.add_item(str(it))
	ob.selected = selected
	ob.custom_minimum_size = Vector2(300, 56)
	var st := UI.panel_style(Color(0.15, 0.4, 0.7), Color(1, 1, 1, 0.7), 12)
	st.content_margin_top = 6
	st.content_margin_bottom = 6
	st.shadow_size = 0
	for k in ["normal", "hover", "pressed", "focus"]:
		ob.add_theme_stylebox_override(k, st)
	ob.item_selected.connect(func(i):
		Game.sfx("event_button_tap")
		on_pick.call(i))
	return ob


static func _option(page: VBoxContainer, text: String, items: Array, key: String, hint: String = "") -> void:
	_row(page, text, hint).add_child(_menu_button(items, int(Settings.get_v(key)), func(i): Settings.set_v(key, i)))


static func _option_cb(page: VBoxContainer, text: String, items: Array, selected: int, cb: Callable, hint: String = "") -> void:
	_row(page, text, hint).add_child(_menu_button(items, selected, cb))


static func _toggle(page: VBoxContainer, text: String, key: String, hint: String = "") -> void:
	# ON/OFF buttons like the original SettingsActivity toggles.
	var b := Button.new()
	b.focus_mode = Control.FOCUS_NONE
	b.custom_minimum_size = Vector2(130, 56)
	b.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
	b.add_theme_font_size_override("font_size", 26)
	for k in ["font_color", "font_hover_color", "font_pressed_color"]:
		b.add_theme_color_override(k, Color.WHITE)
	var paint := func():
		var on := bool(Settings.get_v(key))
		b.text = "ON" if on else "OFF"
		var st := UI.panel_style(Color("4caf50") if on else Color(0.35, 0.4, 0.48), Color(1, 1, 1, 0.8), 14)
		st.content_margin_top = 6
		st.content_margin_bottom = 6
		st.shadow_size = 0
		for k in ["normal", "hover", "pressed", "focus"]:
			b.add_theme_stylebox_override(k, st)
	paint.call()
	b.pressed.connect(func():
		var on := not bool(Settings.get_v(key))
		Game.sfx(5 if on else 6)
		Settings.set_v(key, on)
		paint.call())
	_row(page, text, hint).add_child(b)


static func _slider(page: VBoxContainer, text: String, key: String, lo: float, hi: float, step: float, fmt: Callable, hint: String = "") -> void:
	var h := _row(page, text, hint)
	var val := UI.label(fmt.call(float(Settings.get_v(key))), 26, UI.GOLD, 4)
	val.custom_minimum_size = Vector2(80, 0)
	var s := HSlider.new()
	s.min_value = lo
	s.max_value = hi
	s.step = step
	s.value = float(Settings.get_v(key))
	s.custom_minimum_size = Vector2(240, 40)
	s.focus_mode = Control.FOCUS_NONE
	var grab := StyleBoxFlat.new()
	grab.bg_color = Color("f5a623")
	grab.set_corner_radius_all(8)
	grab.content_margin_top = 6
	grab.content_margin_bottom = 6
	var track := StyleBoxFlat.new()
	track.bg_color = Color(1, 1, 1, 0.25)
	track.set_corner_radius_all(8)
	track.content_margin_top = 6
	track.content_margin_bottom = 6
	s.add_theme_stylebox_override("slider", track)
	s.add_theme_stylebox_override("grabber_area", grab)
	s.add_theme_stylebox_override("grabber_area_highlight", grab)
	# Interface scale applies on release so the slider doesn't jump under the cursor.
	if key == "ui_scale":
		s.value_changed.connect(func(v): val.text = fmt.call(v))
		s.drag_ended.connect(func(_c): Settings.set_v(key, s.value))
	else:
		s.value_changed.connect(func(v):
			val.text = fmt.call(v)
			Settings.set_v(key, v))
	h.add_child(s)
	h.add_child(val)

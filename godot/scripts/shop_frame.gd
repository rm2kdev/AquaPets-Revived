class_name ShopFrame
extends Control
## Full-screen sub-screen in the style of rodshop.xml / baitshop.xml / fish_achievements.xml:
## background_shops art, top bar (back, level star, coins, pearls, help) and a body.
## The design is 800 units wide on a phone; wider windows get a full-width top bar
## and lists that flow into as many columns as fit (rows are ~720 units wide).

const W := 800.0        # original design width
const COL_W := 720.0    # minimum width of one list column
const SEP := 14

var column: Control
var body: Control
var title_label: Label
var coin_label: Label
var pearl_label: Label
var level_label: Label
var on_closed: Callable
var help_tip := 0
var is_exchange := false  # the currency exchange itself (its +coin/+pearl icons do nothing)
var cw := W             # current content width in design units
var _mid: Control
var _right: Control
var _lists: Array = []          # [scroll, flow, top]
var _full: Array = []           # [control, margin]
var _right_pinned: Array = []   # [control, offset from right edge]
var _prev_music := ""
var _prev_volume := 0.2
## Optional back step (back arrow and Esc). Return true when handled, e.g. the
## fish-o-pedia going from a collection's fish list back to the collections.
var on_back: Callable


static func open(parent: Control, title: String, help: int = 0) -> ShopFrame:
	var f := ShopFrame.new()
	f.help_tip = help
	parent.add_child(f)
	f._build(title)
	return f


func _build(title: String) -> void:
	set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	mouse_filter = Control.MOUSE_FILTER_STOP
	set_meta("modal", true)
	# Not an "on_close" meta: UI.close defers that call until after queue_free, and a lambda
	# bound to this freed frame never runs. tree_exiting fires while the frame is still valid;
	# the "closed" meta (set by UI.close) tells a real close from the whole screen going away.
	tree_exiting.connect(func():
		if not has_meta("closed"):
			return
		Game.music(_prev_music, _prev_volume)  # e.g. the tank plays at 0.8, not the shop 0.2
		if on_closed.is_valid():
			on_closed.call_deferred())
	var bd := Backdrop.new(Game.ui_tex("background_shops.png"), Backdrop.Mode.COVER)
	add_child(bd)
	column = Control.new()
	column.mouse_filter = Control.MOUSE_FILTER_IGNORE
	add_child(column)
	_mid = Control.new()
	_mid.mouse_filter = Control.MOUSE_FILTER_IGNORE
	column.add_child(_mid)
	_right = Control.new()
	_right.mouse_filter = Control.MOUSE_FILTER_IGNORE
	column.add_child(_right)

	# Top bar (§0.4): back + level on the left, currencies centred, help on the right.
	column.add_child(UI.icon_button(Game.ui_tex("button_back_arrow.png"), Vector2(10, 30), back, "event_button_tap2"))
	var star := UI.image_sized(Game.ui_tex("icon_level_star.png"), Vector2(132, 24), Vector2(80, 80))
	column.add_child(star)
	level_label = _num(Vector2(132, 24), Vector2(80, 80), Color.WHITE)
	level_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	level_label.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	column.add_child(level_label)
	# The currency bar opened CurrencyShopActivity (RodShopActivity.java:250-252); now the exchange.
	_mid.add_child(UI.icon_button(Game.ui_tex("icon_coin_plus.png"), Vector2(330, 38), open_currency))
	coin_label = _num(Vector2(396, 38), Vector2(110, 58), Color.BLACK)
	_mid.add_child(coin_label)
	_mid.add_child(UI.icon_button(Game.ui_tex("icon_pearl_plus.png"), Vector2(520, 38), open_currency))
	pearl_label = _num(Vector2(586, 38), Vector2(100, 58), Color.BLACK)
	_mid.add_child(pearl_label)
	var help_btn := UI.icon_button(Game.ui_tex("icon_question_mark.png"), Vector2(702, 26), func(): UI.tip(self, help_tip), "event_button_tap")
	_right.add_child(help_btn)

	title_label = UI.label(title, 50, Color.WHITE, 8)
	title_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	title_label.position = Vector2(0, 116)
	title_label.size = Vector2(W, 70)
	column.add_child(title_label)

	body = Control.new()
	body.mouse_filter = Control.MOUSE_FILTER_IGNORE
	body.position = Vector2(0, 190)
	column.add_child(body)

	Game.currency_changed.connect(_refresh)
	tree_exiting.connect(func(): Game.currency_changed.disconnect(_refresh))
	resized.connect(_layout)
	_layout()
	_refresh()
	_prev_music = Game._music_name
	_prev_volume = Game._music_volume
	Game.music("aquapets_shopping_v1", 0.2)


## Back arrow / Esc: the frame's own back step first, otherwise close.
func back() -> void:
	if on_back.is_valid() and bool(on_back.call()):
		return
	UI.close(self)


func open_currency() -> void:
	if is_exchange or not Game.exchange_enabled():
		return
	Shops.currency_shop(self)


func _num(pos: Vector2, sz: Vector2, col: Color) -> Label:
	var l := UI.label("", 30, col, 0 if col == Color.BLACK else 6)
	l.position = pos
	l.size = sz
	l.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	return l


func _refresh() -> void:
	_fit(coin_label, str(Game.player.coins))
	_fit(pearl_label, str(Game.player.pearls))
	level_label.text = str(Game.player.level + 1)


## Long balances shrink to fit their box instead of overlapping the next icon.
func _fit(l: Label, t: String) -> void:
	l.text = t
	var fs := 30
	while fs > 14 and Game.font.get_string_size(t, HORIZONTAL_ALIGNMENT_LEFT, -1, fs).x > l.size.x:
		fs -= 1
	l.add_theme_font_size_override("font_size", fs)


func _layout() -> void:
	var vp := size if size.x > 0 and size.y > 0 else get_viewport_rect().size
	if vp.x <= 0 or vp.y <= 0:
		return
	var k := UI.layout_scale(vp)
	cw = vp.x / k
	column.scale = Vector2(k, k)
	column.size = Vector2(cw, vp.y / k)
	column.position = Vector2.ZERO
	_mid.position.x = (cw - W) / 2.0
	_right.position.x = cw - W
	title_label.size.x = cw
	body.size = Vector2(cw, column.size.y - body.position.y)
	for e in _full:
		if is_instance_valid(e[0]):
			e[0].position.x = e[1]
			e[0].size.x = cw - 2.0 * e[1]
	for e in _right_pinned:
		if is_instance_valid(e[0]):
			e[0].position.x = cw - e[1]
	for l in _lists:
		_layout_list(l)


## Keep a body control stretched to the full content width (minus margin each side).
func pin_full_width(c: Control, margin: float = 10.0) -> void:
	_full.append([c, margin])
	c.position.x = margin
	c.size.x = cw - 2.0 * margin


## Keep a control designed for the 800 layout at the same distance from the right edge.
func pin_right(c: Control) -> void:
	var off := W - c.position.x
	_right_pinned.append([c, off])
	c.position.x = cw - off


## Hide the title row and give its space to the body (fishopedia has tabs instead).
func no_title() -> void:
	title_label.visible = false
	body.position.y = 120
	_layout()


func columns() -> int:
	return max(1, int((cw - 20.0 + SEP) / (COL_W + SEP)))


## Scrollable list filling the body. Rows (HBoxContainer) flow into columns;
## anything else (notes, back buttons, messages) spans the full width.
func make_list(top: float = 0.0) -> HFlowContainer:
	var scroll := ScrollContainer.new()
	scroll.horizontal_scroll_mode = ScrollContainer.SCROLL_MODE_DISABLED
	scroll.position = Vector2(10, top)
	body.add_child(scroll)
	var list := HFlowContainer.new()
	list.add_theme_constant_override("h_separation", SEP)
	list.add_theme_constant_override("v_separation", 6)
	scroll.add_child(list)
	var entry := [scroll, list, top]
	_lists.append(entry)
	list.child_entered_tree.connect(func(c): _size_item(list, c))
	body.resized.connect(func(): _layout_list(entry))
	_layout_list(entry)
	return list


func _item_width() -> float:
	var n := columns()
	return floorf((cw - 40.0 - (n - 1) * SEP) / n)


func _size_item(list: HFlowContainer, c: Node) -> void:
	if c is Control:
		c.custom_minimum_size.x = _item_width() if c is HBoxContainer else cw - 40.0


func _layout_list(e: Array) -> void:
	var scroll: ScrollContainer = e[0]
	var list: HFlowContainer = e[1]
	if not is_instance_valid(scroll):
		return
	scroll.size = Vector2(cw - 20, body.size.y - e[2] - 10)
	list.custom_minimum_size.x = cw - 40
	for c in list.get_children():
		_size_item(list, c)


## Standard row: blue shop square (140x133) with centred icon, then a text column.
static func row(icon: Texture2D, on_square: Callable = Callable()) -> Dictionary:
	var h := HBoxContainer.new()
	h.add_theme_constant_override("separation", 14)
	h.custom_minimum_size = Vector2(0, 140)
	var sq := TextureButton.new()
	sq.texture_normal = Game.ui_tex("icon_blue_shop_square.png")
	sq.custom_minimum_size = Vector2(140, 133)
	sq.size_flags_vertical = Control.SIZE_SHRINK_CENTER
	sq.focus_mode = Control.FOCUS_NONE
	if on_square.is_valid():
		sq.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
		sq.pressed.connect(on_square)
	else:
		sq.mouse_filter = Control.MOUSE_FILTER_IGNORE
	h.add_child(sq)
	var ic := TextureRect.new()
	ic.texture = icon
	ic.expand_mode = TextureRect.EXPAND_IGNORE_SIZE
	ic.stretch_mode = TextureRect.STRETCH_KEEP_ASPECT_CENTERED
	ic.mouse_filter = Control.MOUSE_FILTER_IGNORE
	ic.position = Vector2(10, 9)
	ic.size = Vector2(120, 115)
	sq.add_child(ic)
	var v := VBoxContainer.new()
	v.size_flags_horizontal = Control.SIZE_EXPAND_FILL
	v.alignment = BoxContainer.ALIGNMENT_CENTER
	v.add_theme_constant_override("separation", 4)
	h.add_child(v)
	return {"root": h, "square": sq, "icon": ic, "text": v}


## Coin or pearl icon + amount (row price line).
static func price(amount_text: String, currency: String, level_req: int = 0) -> HBoxContainer:
	var h := HBoxContainer.new()
	h.add_theme_constant_override("separation", 8)
	if level_req > 1:
		var star := TextureRect.new()
		star.texture = Game.ui_tex("icon_level_star.png")
		star.expand_mode = TextureRect.EXPAND_IGNORE_SIZE
		star.custom_minimum_size = Vector2(52, 52)
		var n := UI.label(str(level_req), 22, Color.WHITE, 4)
		n.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		n.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
		n.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
		star.add_child(n)
		h.add_child(star)
	if currency != "":
		var ci := TextureRect.new()
		ci.texture = Game.ui_tex("icon_pearl_small.png" if currency == "pearls" else "icon_coin.png")
		ci.expand_mode = TextureRect.EXPAND_IGNORE_SIZE
		ci.stretch_mode = TextureRect.STRETCH_KEEP_ASPECT_CENTERED
		ci.custom_minimum_size = Vector2(44, 48)
		h.add_child(ci)
	var l := UI.label(amount_text, 26, Color.BLACK, 0)
	l.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	h.add_child(l)
	return h


## BUY button (button_buy_or_sell.png 125x80).
static func buy_button(text: String, cb: Callable) -> TextureButton:
	var b := TextureButton.new()
	b.texture_normal = Game.ui_tex("button_buy_or_sell.png")
	b.custom_minimum_size = Vector2(125, 80)
	b.size_flags_vertical = Control.SIZE_SHRINK_CENTER
	b.focus_mode = Control.FOCUS_NONE
	b.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
	var l := UI.label(text, 26, Color.WHITE, 5)
	l.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	l.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
	l.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	b.add_child(l)
	b.pressed.connect(func():
		UI.bounce(b)
		cb.call())
	return b


static func badge(sq: Control, tex_name: String, pos: Vector2) -> TextureRect:
	var t := UI.image(Game.ui_tex(tex_name), pos)
	sq.add_child(t)
	return t

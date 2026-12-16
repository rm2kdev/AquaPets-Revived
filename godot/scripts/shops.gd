class_name Shops
extends RefCounted
## Rod shop, bait shop, tank store, storage (ManageTank), the currency exchange and the
## achievements / collection / fish-o-pedia screen. Rules: docs/spec_ui.md §2-3,
## docs/spec_tank.md §6-7.

const CRYING := "icon_character_crying.png"


static func _cur_name(c: String) -> String:
	return "pearls" if c == "pearls" else "coins"


## Comparator used by Rod/Bait/TankBackground/FishFood definitions: coins first, then cost.
static func _by_currency_cost(a: Dictionary, b: Dictionary) -> bool:
	var pa := 1 if String(a.get("currency", "")) == "pearls" else 0
	var pb := 1 if String(b.get("currency", "")) == "pearls" else 0
	if pa != pb:
		return pa < pb
	return int(a.get("cost", 0)) < int(b.get("cost", 0))


static func _rebuilder(frame: ShopFrame, list: HFlowContainer, fill: Callable) -> Callable:
	var rebuild := func():
		var scroll := list.get_parent() as ScrollContainer
		var pos := scroll.scroll_vertical if scroll else 0
		for c in list.get_children():
			c.queue_free()
		fill.call(list)
		if scroll:
			scroll.set_deferred("scroll_vertical", pos)
	return rebuild


## Shared purchase flow (RodShopActivity / BaitShopActivity / TankShopActivity).
## verb "Buy" or "Trade" (exchange sales); guard, when given, is re-checked right before paying.
static func _purchase(frame: Control, item_name: String, cost: int, currency: String, level_req: int,
		level_text: String, icon: Texture2D, on_bought: Callable, yes_sound: int = 5,
		verb: String = "Buy", guard: Callable = Callable()) -> void:
	if level_req > Game.player.level + 1:
		UI.popup(frame, {"title": "LEVEL TOO LOW!", "body": level_text % level_req, "icon": Game.ui_tex(CRYING)})
		return
	var cur := _cur_name(currency)
	if Game.balance(currency) < cost:
		Game.sfx(6)
		Game.sfx(7)
		# Dismissing "Get more %s!" opened CurrencyShopActivity (RodShopActivity.java:255-262).
		var more := func():
			if frame is ShopFrame and not (frame as ShopFrame).is_exchange and Game.exchange_enabled():
				Shops.currency_shop(frame)
		UI.popup(frame, {"title": "You do not have enough %s!" % cur, "body": "Get more %s!" % cur,
			"icon": Game.ui_tex(CRYING), "on_close": more})
		return
	Game.sfx(5)
	var buy := func():
		if guard.is_valid() and not bool(guard.call()):
			return
		if not Game.spend(cost, currency):
			return
		Game.sfx(yes_sound)
		Game.sfx(10)
		on_bought.call()
		Game.save_game()
	if not Settings.get_v("confirm_purchases"):
		buy.call()
		return
	var price_text := UI.plural(cost, "pearl" if currency == "pearls" else "coin")
	var title := "%s %s?" % [verb, item_name]
	var body := "%s %s for %s?" % [verb, item_name, price_text]
	if verb == "Trade":  # selling pearls: you give the price and get the item
		title = "Trade %s?" % price_text
		body = "Trade %s for %s?" % [price_text, item_name]
	UI.popup(frame, {"title": title, "body": body, "icon": icon,
		"buttons": [["NO", Callable(), 6], ["YES", buy, 5]]})


## After a purchase/sale: chain achievement dialogs (aG with no fishing items).
static func run_events(parent: Control, then: Callable = Callable()) -> void:
	var ev := Game.next_event("shop")
	if ev.is_empty():
		if then.is_valid():
			then.call()
		return
	UI.popup(parent, {"title": ev.title, "body": ev.body, "icon": ev.get("icon"),
		"on_close": func(): run_events(parent, then)})


static func _info(frame: Control, title: String, desc: String, icon: Texture2D) -> void:
	Game.sfx(6)
	UI.popup(frame, {"title": title, "body": desc, "icon": icon})


# ================================================================ currency exchange

## Replaces CurrencyShopActivity (IAP packs, Tapjoy/nGage offers) with an in-game exchange.
## Rates and pack sizes come from data/economy.json (docs/economy.md).
static func currency_shop(parent: Control) -> ShopFrame:
	var frame := ShopFrame.open(parent, "EXCHANGE", 14)
	frame.is_exchange = true
	var list := frame.make_list()
	var rebuild := [Callable()]
	var section := func(l: HFlowContainer, text: String):
		var h := UI.label(text, 34, Color.WHITE, 6)
		h.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		l.add_child(h)
	var note := func(l: HFlowContainer, text: String):
		var n := UI.label(text, 24, Color.WHITE, 5)
		n.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
		n.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		l.add_child(n)
	var fill := func(l: HFlowContainer):
		note.call(l, "No real money here: trade the coins and pearls you earn by fishing.")
		section.call(l, "BUY PEARLS")
		var cap := Game.exchange_daily_limit()
		var left := Game.exchange_buy_left()
		if cap > 0:
			note.call(l, "%s left to buy today (%d a day)." % [UI.plural(left, "pearl"), cap] if left > 0
				else "SOLD OUT for today: the exchange sells %d pearls a day. Come back tomorrow!" % cap)
		for count in Game.exchange_packs():
			if cap > 0 and count > cap:
				continue  # can never be bought within the daily allowance
			var price := Game.pearls_price(count)
			var nm := "%d PEARL%s" % [count, "" if count == 1 else "S"]
			var row := ShopFrame.row(Game.ui_tex("icon_pearl_big.png"))
			var over: bool = count > left
			if over:
				row.root.modulate = Color(1, 1, 1, 0.5)
			row.text.add_child(UI.label(nm, 32, Color.WHITE, 6))
			row.text.add_child(ShopFrame.price(str(price), "coins"))
			row.root.add_child(ShopFrame.buy_button("BUY", func():
				if count > Game.exchange_buy_left():
					Game.sfx(7)
					UI.popup(frame, {"title": "SOLD OUT FOR TODAY!",
						"body": "The exchange can sell you %s more today. Come back tomorrow!" % UI.plural(Game.exchange_buy_left(), "pearl"),
						"icon": Game.ui_tex(CRYING)})
					return
				_purchase(frame, nm, price, "coins", 0, "", Game.ui_tex("icon_pearl_big.png"), func():
					Game.credit_bought_pearls(count)
					rebuild[0].call(), 5, "Buy", func(): return count <= Game.exchange_buy_left())))
			l.add_child(row.root)
		section.call(l, "SELL PEARLS")
		for count in Game.exchange_packs():
			var coins := Game.pearls_value(count)
			if coins <= 0:
				continue
			var nm := "%d COINS" % coins
			var row := ShopFrame.row(Game.ui_tex("icon_coin_big.png"))
			row.text.add_child(UI.label(nm, 32, Color.WHITE, 6))
			row.text.add_child(ShopFrame.price(str(count), "pearls"))
			row.root.add_child(ShopFrame.buy_button("TRADE", func():
				_purchase(frame, UI.plural(coins, "coin"), count, "pearls", 0, "", Game.ui_tex("icon_coin_big.png"), func():
					Game.credit_sold_pearls(count)
					rebuild[0].call(), 5, "Trade")))
			l.add_child(row.root)
		section.call(l, "EARN MORE")
		for e in earn_tips():
			var row := ShopFrame.row(Game.ui_tex(e[0]))
			var t := UI.label(e[1], 30, Color.WHITE, 6)
			row.text.add_child(t)
			var d := UI.label(e[2], 22, Color.BLACK, 0)
			d.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
			row.text.add_child(d)
			l.add_child(row.root)
	rebuild[0] = _rebuilder(frame, list, fill)
	rebuild[0].call()
	return frame


## [icon, title, text] rows describing the free pearl/coin sources, built from economy.json.
static func earn_tips() -> Array:
	var out: Array = []
	var daily := float(Game.eco("daily_pearl", "min_chance", 0.0))
	out.append(["notification_food_icon_big.png", "DAILY PEARL",
		"Feed your fish, then tap them in your tank the next day. One of them %s carries a pearl!" % ("always" if daily >= 1.0 else "sometimes")])
	var lv := Game.level_up_reward(2)
	var every := int(Game.eco("level_up", "milestone_every"))
	var lv_text := ""
	if int(lv.pearls) > 0:
		lv_text = "+%d pearl%s" % [lv.pearls, "" if int(lv.pearls) == 1 else "s"]
	if int(Game.eco("level_up", "coins_per_level")) > 0:
		lv_text += ("%s%d coins x your new level" % [" and " if lv_text != "" else "+", Game.eco("level_up", "coins_per_level")])
	if lv_text != "":
		if every > 0 and int(Game.eco("level_up", "milestone_pearls")) > 0:
			lv_text += ", plus %d bonus pearls every %d levels" % [Game.eco("level_up", "milestone_pearls"), every]
		out.append(["icon_level_star.png", "LEVEL UP", lv_text + "."])
	var rare := float(Game.eco("catch_pearls", "rare", 0.0))
	var leg := float(Game.eco("catch_pearls", "legendary", 0.0))
	if rare > 0.0 or leg > 0.0:
		out.append(["icon_luck_shining.png", "LUCKY CATCHES",
			"Rare fish bring a pearl %d%% of the time, legendary fish %d%%." % [roundi(rare * 100.0), roundi(leg * 100.0)]])
	out.append(["icon_achievement.png", "GOALS & COLLECTIONS", "Reach goals and complete collections for coins and pearls."])
	out.append(["icon_share.png", "TANK PHOTOS",
		"Save a PHOTO of your tank once a day to work towards the Shared Tank goals (up to 32 pearls)."])
	var cap := Game.exchange_daily_limit()
	if cap > 0:
		out.append(["icon_pearl_big.png", "DAILY ALLOWANCE",
			"The exchange sells up to %d pearls a day, so pearls stay special. Glowing pellets for legendary fish are the best use of spare pearls." % cap])
	return out


# ================================================================ rods

static func rod_shop(parent: Control) -> ShopFrame:
	var frame := ShopFrame.open(parent, "RODS", 4)
	var list := frame.make_list()
	var rebuild := [Callable()]
	var fill := func(l: HFlowContainer):
		var p := Game.player
		var news: Array = []
		var rest: Array = []
		for r in Game.rods.values():
			(news if r.get("new", false) else rest).append(r)
		news.sort_custom(Shops._by_currency_cost)
		rest.sort_custom(Shops._by_currency_cost)
		for r in news + rest:
			var id: String = r.id
			var owned: bool = id in p.rods
			var row := ShopFrame.row(Game.ui_tex(r.icon), func():
				if owned:
					Game.sfx(5)
					p.current_rod = id
					Game.currency_changed.emit()
					rebuild[0].call()
				else:
					_info(frame, String(r.name).to_upper(), r.description, Game.ui_tex(r.icon)))
			if r.get("new", false):
				ShopFrame.badge(row.square, "new_icon.png", Vector2(0, 0))
			if p.current_rod == id:
				ShopFrame.badge(row.square, "icon_checkmark.png", Vector2(140 - 84 + 8, 133 - 78 + 8))
			row.text.add_child(UI.label(String(r.name).to_upper(), 32, Color.WHITE, 6))
			if owned:
				row.text.add_child(UI.label("OWNED", 26, Color.BLACK, 0))
			else:
				row.text.add_child(ShopFrame.price(str(r.cost), r.currency, int(r.level)))
				row.root.add_child(ShopFrame.buy_button("BUY", func():
					_purchase(frame, String(r.name).to_upper(), int(r.cost), r.currency, int(r.level),
						"You need to be level %d to use this rod!", Game.ui_tex(r.icon), func():
							p.rods.append(id)
							p.current_rod = id
							Game.currency_changed.emit()
							rebuild[0].call()
							run_events(frame))))
			l.add_child(row.root)
	rebuild[0] = _rebuilder(frame, list, fill)
	rebuild[0].call()
	return frame


# ================================================================ bait

static func bait_shop(parent: Control) -> ShopFrame:
	var frame := ShopFrame.open(parent, "BAIT", 5)
	var list := frame.make_list()
	var rebuild := [Callable()]
	var fill := func(l: HFlowContainer):
		var p := Game.player
		var all: Array = Game.baits.values()
		all.sort_custom(Shops._by_currency_cost)
		for b in all:
			var id: String = b.id
			var qty := Game.bait_qty(id)
			var is_default: bool = id == Game.DEFAULT_BAIT
			# Bought once = selectable, even at 0 left (isBaitPurchased, PD:796-804); the
			# fishing screen then shows OUT OF BAIT and switches back to black bugs.
			var usable: bool = is_default or p.bait.has(id)
			var row := ShopFrame.row(Game.ui_tex(b.icon), func():
				if usable:
					Game.sfx(5)
					p.current_bait = id
					Game.currency_changed.emit()
					rebuild[0].call()
				else:
					_info(frame, String(b.name).to_upper(), b.description, Game.ui_tex(b.icon)))
			if b.get("new", false):
				ShopFrame.badge(row.square, "new_icon.png", Vector2(0, 0))
			if p.current_bait == id:
				ShopFrame.badge(row.square, "icon_checkmark.png", Vector2(140 - 84 + 8, 133 - 78 + 8))
			var q := UI.label(str(qty), 26, Color.BLACK, 0)
			q.position = Vector2(12, 92)
			row.square.add_child(q)
			row.text.add_child(UI.label(String(b.name).to_upper(), 32, Color.WHITE, 6))
			if is_default:
				row.text.add_child(UI.label("FREE (awarded every 5 minutes)", 24, Color.BLACK, 0))
			else:
				var pack: int = int(b.quantity)
				row.text.add_child(ShopFrame.price("%d (%d pack)" % [b.cost, pack], b.currency, int(b.level)))
				row.root.add_child(ShopFrame.buy_button("BUY", func():
					_purchase(frame, String(b.name).to_upper(), int(b.cost), b.currency, int(b.level),
						"You need to be level %d to use this bait!!", Game.ui_tex(b.icon), func():
							p.bait[id] = Game.bait_qty(id) + pack
							p.current_bait = id
							Game.currency_changed.emit()
							rebuild[0].call(), 6)))
			l.add_child(row.root)
	rebuild[0] = _rebuilder(frame, list, fill)
	rebuild[0].call()
	return frame


# ================================================================ tank store

static func _tabs(frame: ShopFrame, names: Array, on_pick: Callable, y: float = 0.0) -> Array:
	var buttons: Array = []
	var row := HBoxContainer.new()
	row.alignment = BoxContainer.ALIGNMENT_CENTER
	row.add_theme_constant_override("separation", 8)
	row.position.y = y
	row.size.y = 84
	frame.body.add_child(row)
	frame.pin_full_width(row)
	# Tabs share the width but never stretch past ~1.3x the original button art.
	var fit := func():
		var w: float = min((frame.cw - 20.0) / names.size() - 8.0, 430.0)
		for b in buttons:
			b.custom_minimum_size = Vector2(w, 84)
	for i in names.size():
		var b := TextureButton.new()
		b.ignore_texture_size = true
		b.stretch_mode = TextureButton.STRETCH_SCALE
		b.focus_mode = Control.FOCUS_NONE
		b.mouse_default_cursor_shape = Control.CURSOR_POINTING_HAND
		var l := UI.label(names[i], 30 if String(names[i]).length() < 12 else 26, Color.BLACK, 0)
		l.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
		l.vertical_alignment = VERTICAL_ALIGNMENT_CENTER
		l.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
		b.add_child(l)
		var idx := i
		b.pressed.connect(func():
			Game.sfx(5)
			on_pick.call(idx))
		row.add_child(b)
		buttons.append(b)
	fit.call()
	frame.resized.connect(fit)
	return buttons


static func _select_tab(buttons: Array, idx: int) -> void:
	for i in buttons.size():
		buttons[i].texture_normal = Game.ui_tex("button_submenu_yellow.png" if i == idx else "button_submenu_blue.png")


static func tank_store(parent: Control, on_change: Callable = Callable(), start_tab: int = 0) -> ShopFrame:
	var frame := ShopFrame.open(parent, "TANK STORE", 11)
	frame.no_title()
	var list := frame.make_list(100)
	var tab := [start_tab]
	var rebuild := [Callable()]
	var buttons := _tabs(frame, ["TANK", "FOOD"], func(i):
		tab[0] = i
		rebuild[0].call()
		if i == 1 and Settings.get_v("hints") and not Game.tutorial_done(Game.TUT_FOOD_TAB):
			Game.set_tutorial(Game.TUT_FOOD_TAB)
			UI.tip(frame, 17))
	var fill := func(l: HFlowContainer):
		_select_tab(buttons, tab[0])
		var p := Game.player
		if tab[0] == 0:
			# Only the next upgrade is listed (TSA:168-189).
			var ups: Array = []
			var bgs: Array = []
			for t in Game.tanks.values():
				if t.type == "tank_upgrade":
					ups.append(t)
				elif t.type == "background":
					bgs.append(t)
			var target: int = min(int(p.max_tank) + 5, Game.MAX_TANK_CAP)
			for u in ups:
				if not ("(%d)" % target in String(u.name)):
					continue
				var maxed: bool = p.max_tank >= Game.MAX_TANK_CAP
				var row := ShopFrame.row(Game.ui_tex("icon_tank.png"))
				row.text.add_child(UI.label(String(u.name).to_upper(), 32, Color.WHITE, 6))
				if maxed:
					row.text.add_child(UI.label("OWNED", 26, Color.BLACK, 0))
				else:
					row.text.add_child(ShopFrame.price(str(u.cost), u.currency))
					row.root.add_child(ShopFrame.buy_button("BUY", func():
						_purchase(frame, u.name, int(u.cost), u.currency, int(u.level), "You need to be level %d to buy this!!",
							Game.ui_tex("icon_tank.png"), func():
								p.unlocked_items.append(u.id)
								p.max_tank += 5
								p.upgrades_bought += 1
								Game.currency_changed.emit()
								rebuild[0].call()
								run_events(frame))))
				l.add_child(row.root)
			bgs.sort_custom(Shops._by_currency_cost)
			for t in bgs:
				var id: String = t.id
				var owned: bool = id in p.unlocked_items
				var row := ShopFrame.row(Game.ui_tex(t.icon), func():
					if owned:
						Game.sfx(5)
						p.tank_bg = id
						if on_change.is_valid():
							on_change.call()
						rebuild[0].call()
					else:
						Game.sfx(6))  # TSA:266-286: an unowned background only plays the tap sound
				if p.tank_bg == id:
					ShopFrame.badge(row.square, "icon_checkmark.png", Vector2(140 - 84 + 8, 133 - 78 + 8))
				row.text.add_child(UI.label(String(t.name).to_upper(), 32, Color.WHITE, 6))
				if owned:
					row.text.add_child(UI.label("OWNED", 26, Color.BLACK, 0))
				else:
					row.text.add_child(ShopFrame.price(str(t.cost), t.currency, int(t.level)))
					row.root.add_child(ShopFrame.buy_button("BUY", func():
						_purchase(frame, t.name, int(t.cost), t.currency, int(t.level), "You need to be level %d to buy this!!",
							Game.ui_tex(t.icon), func():
								p.unlocked_items.append(id)
								p.tank_bg = id
								p.bgs_bought += 1
								Game.currency_changed.emit()
								if on_change.is_valid():
									on_change.call()
								rebuild[0].call()
								run_events(frame))))
				l.add_child(row.root)
		else:
			var foods: Array = Game.food.values()
			foods.sort_custom(Shops._by_currency_cost)
			var note := UI.label("Food lasts until tomorrow. Double-tap the water to feed!", 24, Color.WHITE, 5)
			note.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
			note.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
			l.add_child(note)
			for f in foods:
				var id: String = f.id
				var bought: bool = id in p.food_purchased
				var row := ShopFrame.row(Game.ui_tex(f.icon), func():
					if bought:
						Game.sfx(5)
						p.current_food = id
						if on_change.is_valid():
							on_change.call()
						rebuild[0].call()
					else:
						_info(frame, f.name, f.description, Game.ui_tex(f.icon)))
				if p.current_food == id:
					ShopFrame.badge(row.square, "icon_checkmark.png", Vector2(140 - 84 + 8, 133 - 78 + 8))
				row.text.add_child(UI.label(String(f.name).to_upper(), 32, Color.WHITE, 6))
				if bought:
					row.text.add_child(UI.label("BOUGHT TODAY", 26, Color.BLACK, 0))
				else:
					row.text.add_child(ShopFrame.price(str(f.cost), f.currency))
					row.root.add_child(ShopFrame.buy_button("BUY", func():
						_purchase(frame, f.name, int(f.cost), f.currency, 0, "", Game.ui_tex(f.icon), func():
							p.food_purchased.append(id)
							p.current_food = id
							Game.currency_changed.emit()
							if on_change.is_valid():
								on_change.call()
							rebuild[0].call())))
				l.add_child(row.root)
	rebuild[0] = _rebuilder(frame, list, fill)
	rebuild[0].call()
	if start_tab == 1 and Settings.get_v("hints") and not Game.tutorial_done(Game.TUT_FOOD_TAB):
		Game.set_tutorial(Game.TUT_FOOD_TAB)
		UI.tip(frame, 17)
	return frame


# ================================================================ storage / ManageTank

const SORTS := ["ABC", "RARITY", "SIZE", "CATEGORY"]


static func storage(parent: Control, on_change: Callable = Callable()) -> ShopFrame:
	var frame := ShopFrame.open(parent, "STORAGE", 10)
	frame.no_title()
	var sort := [0]
	var fill_label := UI.label("", 30, Color.WHITE, 6)
	fill_label.position = Vector2(20, 0)
	frame.body.add_child(fill_label)
	var bar := UI.bar(400, 30, Color("feca64"), Color(1, 1, 1, 0), Color("eaa947"))
	bar.position = Vector2(20, 48)
	frame.body.add_child(bar)
	var rebuild := [Callable()]
	var sort_btn := UI.button("SORT: ABC", func():
		sort[0] = (sort[0] + 1) % SORTS.size()
		rebuild[0].call(), 24)
	sort_btn.position = Vector2(440, 6)
	sort_btn.size = Vector2(170, 66)
	frame.body.add_child(sort_btn)
	frame.pin_right(sort_btn)
	var empty_btn := UI.button("EMPTY TANK", func():
		UI.popup(frame, {"title": "EMPTY TANK?", "body": "Move everything from the tank to storage?",
			"icon": Game.ui_tex("icon_tank.png"),  # MTA:378
			"buttons": [["NO", Callable(), 6], ["YES", func():
				Game.clear_tank()
				if on_change.is_valid():
					on_change.call()
				rebuild[0].call(), 5]]}), 22, Color("d9534f"))
	empty_btn.position = Vector2(620, 6)
	empty_btn.size = Vector2(170, 66)
	frame.body.add_child(empty_btn)
	frame.pin_right(empty_btn)
	var list := frame.make_list(96)
	var changed := func():
		Game.currency_changed.emit()
		if on_change.is_valid():
			on_change.call()
		rebuild[0].call()
	var fill := func(l: HFlowContainer):
		var p := Game.player
		fill_label.text = "Your tank is %d/%d full." % [Game.tank_size(), Game.max_tank()]
		bar.max_value = Game.max_tank()
		bar.value = Game.tank_size()
		sort_btn.text = "SORT: " + SORTS[sort[0]]
		var ids: Array = []
		for id in p.owned:
			if Game.fish.has(id) and Game.owned(id) > 0:
				ids.append(id)
		var ro := func(id): return Game.RARITY_ORDER.find(String(Game.fish[id].rarity).to_lower())
		match sort[0]:
			0:
				ids.sort_custom(func(a, b): return String(Game.fish[a].name).nocasecmp_to(Game.fish[b].name) < 0)
			1:
				ids.sort_custom(func(a, b): return ro.call(a) > ro.call(b) if ro.call(a) != ro.call(b) else String(Game.fish[a].name) < String(Game.fish[b].name))
			2:
				ids.sort_custom(func(a, b): return int(Game.fish[a].size) > int(Game.fish[b].size) if Game.fish[a].size != Game.fish[b].size else String(Game.fish[a].name) < String(Game.fish[b].name))
			3:
				ids.sort_custom(func(a, b): return String(Game.fish[a].category) < String(Game.fish[b].category) if Game.fish[a].category != Game.fish[b].category else String(Game.fish[a].name) < String(Game.fish[b].name))
		if ids.is_empty():
			var e := UI.label("You haven't caught anything yet. Go fishing!", 30, Color.WHITE, 6)
			e.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
			l.add_child(e)
		for id in ids:
			var f: Dictionary = Game.fish[id]
			var row := ShopFrame.row(Game.fish_icon(f))
			row.text.add_child(UI.label(f.name, 28, Game.rarity_color(f.rarity), 6))
			row.text.add_child(UI.label("Size %d   In tank: %d   Storage: %d" % [f.size, Game.in_tank(id), Game.in_storage(id)], 22, Color.BLACK, 0))
			var btns := HBoxContainer.new()
			btns.add_theme_constant_override("separation", 8)
			row.text.add_child(btns)
			if Game.in_storage(id) > 0:
				btns.add_child(_small_btn("TO TANK", Color("3a8fd6"), func():
					if Game.add_to_tank(id):
						Game.sfx(25)
						changed.call()
					else:
						Game.sfx(6)
						UI.popup(frame, {"title": "NOT ENOUGH ROOM!", "body":
							"This won't fit in your tank! Some things are larger than others." if Game.max_tank() >= Game.MAX_TANK_CAP
							else "This won't fit in your tank! Some things are larger than others.\n\nYou can buy tank upgrades from the tank store!"})))
			if Game.in_tank(id) > 0:
				btns.add_child(_small_btn("TO STORAGE", Color("8a6bd6"), func():
					Game.remove_from_tank(id)
					Game.sfx(26)
					changed.call()))
			var value := Game.sell_value(f)
			btns.add_child(_small_btn("SELL %d" % value, Color("e0902a"), func():
				var do_sell := func():
					Game.sell_fish(id)
					Game.sfx(11)
					changed.call()
					run_events(frame)
				var r := String(f.rarity).to_lower()
				if r == "rare" or r == "legendary":
					UI.popup(frame, {"title": "ARE YOU SURE?",
						"body": "You're about to sell something %s!\n\nAre you sure you want to sell it?" % r,
						"icon": Game.fish_icon(f), "buttons": [["NO", Callable(), 6], ["YES", do_sell, 5]]})
				else:
					do_sell.call()))
			l.add_child(row.root)
	rebuild[0] = _rebuilder(frame, list, fill)
	rebuild[0].call()
	# First visit: "Tank Storage" tip (MTA:156-161, flag TUTORIAL_FIRST_STORAGE_VISIT).
	if Settings.get_v("hints") and not Game.tutorial_done(Game.TUT_STORAGE_VISIT):
		Game.set_tutorial(Game.TUT_STORAGE_VISIT)
		UI.tip(frame, 10)
	return frame


static func _small_btn(text: String, col: Color, cb: Callable) -> Button:
	var b := UI.button(text, cb, 22, col)
	b.custom_minimum_size = Vector2(0, 52)
	return b


# ================================================================ achievements / collection / fish-o-pedia

static func fish_detail(parent: Control, f: Dictionary) -> void:
	UI.popup(parent, {"title": f.name, "title_color": Game.rarity_color(f.rarity),
		"icon": Game.fish_icon(f), "icon_min": 200,
		"body": "Rarity: %s\n\n%s" % [f.rarity, f.description]})


## Fish that can be caught offline (gift fish only ever came from friends, gifts.xml).
static func is_gift(f: Dictionary) -> bool:
	return String(f.get("rarity", "")).to_lower() == "gift"


static func fishopedia(parent: Control) -> ShopFrame:
	# Help: tip 7 on Achievements / Fish-o-pedia, tip 22 on Collection (FAA:163, 242-249, 264, 283).
	var frame := ShopFrame.open(parent, "", 7)
	frame.no_title()
	var tab := [0]
	var sub_cat := [""]
	var gen := [0]   # bumped on every rebuild so stale fish-o-pedia batches stop
	var counters := UI.label("", 26, Color.BLACK, 0)
	counters.horizontal_alignment = HORIZONTAL_ALIGNMENT_RIGHT
	counters.position = Vector2(20, 90)
	counters.size = Vector2(ShopFrame.W - 40, 40)
	frame.body.add_child(counters)
	frame.pin_full_width(counters, 20)
	var list := frame.make_list(136)
	var rebuild := [Callable()]
	# Back arrow / Esc inside a collection's fish list returns to the collections (FAA:222-240).
	frame.on_back = func() -> bool:
		if tab[0] == 1 and sub_cat[0] != "":
			sub_cat[0] = ""
			rebuild[0].call()
			return true
		return false
	var buttons := _tabs(frame, ["ACHIEVEMENTS", "COLLECTION", "FISH-O-PEDIA"], func(i):
		tab[0] = i
		sub_cat[0] = ""
		frame.help_tip = 22 if i == 1 else 7
		rebuild[0].call()
		if i == 1 and Settings.get_v("hints") and not Game.tutorial_done(Game.TUT_COLLECTION):
			Game.set_tutorial(Game.TUT_COLLECTION)
			UI.tip(frame, 22))
	var fill := func(l: HFlowContainer):
		gen[0] += 1
		_select_tab(buttons, tab[0])
		var p := Game.player
		counters.visible = tab[0] == 2
		# Gift fish are listed but cannot be caught offline, so they are not in "Found x / y".
		var found := 0
		var total := 0
		for id in Game.fish:
			if is_gift(Game.fish[id]):
				continue
			total += 1
			if Game.times_caught(id) > 0:
				found += 1
		counters.text = "Fish Caught: %d     Fish Found: %d / %d" % [p.lifetime.total, found, total]
		match tab[0]:
			0:
				var counts := Game.type_counts()
				for a in Game.sorted_achievements():
					var prog := Game._achievement_progress(a, counts)
					if prog < 0:
						continue  # unknown action
					var earned: bool = a.id in p.achievements
					var row := ShopFrame.row(Game.ui_tex(a.icon))
					if not earned:
						row.square.modulate = Game.GREY
					var cnt := UI.label(str(a.quantity) if earned else "%d more" % max(0, int(a.quantity) - prog), 22, Color.BLACK if earned else Color.WHITE, 0 if earned else 4)
					cnt.position = Vector2(12, 100)
					row.square.add_child(cnt)
					var nm := UI.label(a.name, 30, Color.WHITE if earned else Color("c9d3de"), 6)
					nm.autowrap_mode = TextServer.AUTOWRAP_WORD_SMART
					row.text.add_child(nm)
					row.text.add_child(ShopFrame.price(str(a.reward), a.rewardType))
					l.add_child(row.root)
			1:
				if sub_cat[0] != "":
					var c: Dictionary = Game.categories[sub_cat[0]]
					var back := UI.button("< BACK TO COLLECTIONS", func():
						sub_cat[0] = ""
						rebuild[0].call(), 24, Color("3a8fd6"))
					l.add_child(back)
					# Awarded collections stay ticked even after selling fish (CategoryFishRowWidget:64-65).
					var done: bool = c.id in p.collections
					for req in c.fish:
						var f: Dictionary = Game.fish.get(String(req.id), {})
						if f.is_empty():
							continue
						var row := ShopFrame.row(Game.fish_icon(f), func():
							Game.sfx(5)
							fish_detail(frame, f))
						row.text.add_child(UI.label(f.name, 28, Color.WHITE, 5))
						if not done:
							row.text.add_child(UI.label("%d/%d" % [min(Game.owned(f.id), int(req.count)), req.count], 26, Color.BLACK, 0))
						l.add_child(row.root)
				else:
					for c in Game.categories.values():
						var cid: String = c.id
						var row := ShopFrame.row(Game.ui_tex(c.icon), func():
							Game.sfx(5)
							sub_cat[0] = cid
							rebuild[0].call())
						row.root.mouse_filter = Control.MOUSE_FILTER_PASS
						row.text.add_child(UI.label(c.name, 28, Color.WHITE, 5))
						row.text.add_child(ShopFrame.price(str(c.reward), c.rewardType))
						if cid in p.collections:  # isCategoryUnlocked (CategoryRowWidget:146-157)
							var tick := TextureRect.new()
							tick.texture = Game.ui_tex("tick_icon.png")
							tick.custom_minimum_size = Vector2(100, 100)
							tick.size_flags_vertical = Control.SIZE_SHRINK_CENTER
							row.root.add_child(tick)
						else:
							var pct := Game.collection_percent(c)
							var right := VBoxContainer.new()
							right.size_flags_vertical = Control.SIZE_SHRINK_CENTER
							right.add_child(UI.label("%d%%" % pct, 26, Color.BLACK, 0))
							var back := TextureRect.new()
							back.texture = Game.ui_tex("bar_back.png")
							back.custom_minimum_size = Vector2(199, 22)
							var fl := UI.image(Game.ui_tex("bar_filler.png"))
							fl.scale = Vector2(pct / 100.0, 1)
							back.add_child(fl)
							right.add_child(back)
							row.root.add_child(right)
						l.add_child(row.root)
			2:
				var ids: Array = Game.fish.keys()
				ids.sort_custom(func(a, b):
					var na: bool = Game.fish[a].get("new", false)
					var nb: bool = Game.fish[b].get("new", false)
					if na != nb:
						return na
					return String(Game.fish[a].name).nocasecmp_to(Game.fish[b].name) < 0)
				Shops._fill_fishopedia(frame, l, ids, gen)
	rebuild[0] = _rebuilder(frame, list, fill)
	rebuild[0].call()
	return frame


## Built in batches of 60 rows, one batch per frame, so the 532-row list doesn't stall.
## Stops when the list goes away or the screen is rebuilt (another tab, gen moves on).
static func _fill_fishopedia(frame: Control, l: HFlowContainer, ids: Array, gen: Array) -> void:
	var my_gen: int = gen[0]
	var from := 0
	while from < ids.size():
		if not is_instance_valid(l) or l.is_queued_for_deletion() or gen[0] != my_gen:
			return
		var to: int = min(from + 60, ids.size())
		for i in range(from, to):
			var id: String = ids[i]
			var f: Dictionary = Game.fish[id]
			var caught := Game.times_caught(id)
			var row := ShopFrame.row(Game.fish_icon(f), func():
				if caught > 0:
					Game.sfx(5)
					fish_detail(frame, f))
			if caught <= 0:
				row.square.modulate = Game.GREY
				row.icon.modulate = Color(0, 0, 0, 0.87)
			if f.get("new", false):
				ShopFrame.badge(row.square, "new_icon.png", Vector2(0, 0))
			var name_row := HBoxContainer.new()
			name_row.add_theme_constant_override("separation", 10)
			name_row.add_child(UI.label(f.name, 30, Game.rarity_color(f.rarity) if caught > 0 else Color("c9d3de"), 6))
			if is_gift(f):
				name_row.add_child(UI.label("GIFT", 24, Game.rarity_color("gift"), 5))
			row.text.add_child(name_row)
			row.text.add_child(UI.label("Total caught: %d" % caught if not is_gift(f) or caught > 0
				else "Gift from a friend (not catchable offline)", 26 if not is_gift(f) or caught > 0 else 22, Color.BLACK, 0))
			l.add_child(row.root)
		from = to
		if from < ids.size():
			await (Engine.get_main_loop() as SceneTree).process_frame

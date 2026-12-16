extends Node
## Global game state: catalogs, player save, rules, audio.
## Faithful port of PlayerData / BPApplication / GameMainMenuActivity.aG().
## Specs with source citations: godot/docs/spec_progression.md, spec_tank.md.

signal currency_changed
signal currency_delta(kind: String, amount: int)

const SAVE_PATH := "user://aquapets_save.json"
const SAVE_VERSION := 2
const DEFAULT_BAIT := "bait_icon_bug01"
const DEFAULT_ROD := "rod_icon_wood"
const DEFAULT_TANK := "tank_background01"
const MAX_DEFAULT_BAIT := 10          # PD:93
const REGEN_SEC := 300                # energy + default bait, PD:31,51
const MAX_TANK_START := 20            # PD:96
const MAX_TANK_CAP := 50              # PD:95
const DAILY_TIP_SEC := 6 * 3600       # GMM:1233
const RARITY_ORDER := ["common", "uncommon", "rare", "legendary"]
## Rarity colours from FishopediaRowWidget.java:79-89
const RARITY_COLORS := {
	"common": Color("ffffff"),
	"uncommon": Color("b4d8a3"),
	"rare": Color("6f68af"),
	"legendary": Color("eac344"),
	"gift": Color("f4c6e5"),
}
const GREY := Color("888888")

# Tutorial flag bits (PD:128-132)
const TUT_FIRST_OPEN := 1
const TUT_FULL_TANK := 2
const TUT_FIRST_CATCH := 8
const TUT_FOOD_TAB := 16
const TUT_COLLECTION := 32
const TUT_STORAGE_VISIT := 4         # TUTORIAL_FIRST_STORAGE_VISIT (PD:131, MTA:156-161)

var fish: Dictionary = {}
var food: Dictionary = {}
var rods: Dictionary = {}
var baits: Dictionary = {}
var loot: Dictionary = {}
var tanks: Dictionary = {}
var achievements: Dictionary = {}
var categories: Dictionary = {}
var daily_tips: Array = []
var tutorial: Array = []
## Free-to-play economy knobs (data/economy.json, docs/economy.md). Missing keys fall back
## to ORIGINAL_ECONOMY, i.e. the 1.3.22 rules with the IAP currency shop removed.
var economy: Dictionary = {}

const ORIGINAL_ECONOMY := {
	"start": {"coins": 0, "pearls": 5},                                  # PD:436-437
	"sell_values": {"common": 1, "uncommon": 5, "rare": 25, "legendary": 75, "gift": 0},  # FishDefinition.a()
	"glow_multiplier": 1.0,
	"daily_pearl": {"min_chance": 0.0, "amount_bonus": 0},
	"level_up": {"pearls": 0, "milestone_every": 0, "milestone_pearls": 0, "coins_per_level": 0},
	"catch_pearls": {"common": 0.0, "uncommon": 0.0, "rare": 0.0, "legendary": 0.0},
	"exchange": {"enabled": false, "coins_per_pearl": 50, "coins_per_pearl_sold": 25, "packs": [1, 5, 10, 25], "daily_buy_limit": 0},
	"energy_refill_pearls": 1,                                           # GMM:2484-2515
}

var player: Dictionary = {}
var font: FontFile
var theme: Theme
var saving_enabled := true  # tests turn this off
## Where the save lives. Tests point this at a scratch file so the real save is never touched.
var save_path := SAVE_PATH

## Last caught fish id (BPApplication.f338a); category check uses it. Reset to anthias01 on resume.
var last_fish_id := "anthias01"
## Transient flags consumed by the aG() chain.
var pending_full_tank_tip := false
var pending_luck_dialog := false
var lucky_cast_used := false  # aI
var tip_index := 0            # TutorialTipState.d

var _tex_cache: Dictionary = {}
var _sfx_cache: Dictionary = {}
var _sfx_players: Array[AudioStreamPlayer] = []
var _music: AudioStreamPlayer
var _music_name := ""
var _music_volume := 0.2   # linear volume passed to music(), so overlays can restore it
var _save_timer := 0.0
var _quit_dialog: Control = null


func _ready() -> void:
	fish = _load_json("res://data/fish.json")
	food = _load_json("res://data/food.json")
	rods = _load_json("res://data/rods.json")
	baits = _load_json("res://data/baits.json")
	loot = _load_json("res://data/loot.json")
	tanks = _load_json("res://data/tanks.json")
	achievements = _load_json("res://data/achievements.json")
	categories = _load_json("res://data/categories.json")
	daily_tips = _load_json_array("res://data/dailytips.json")
	tutorial = _load_json_array("res://data/tutorial.json")
	load_economy(_load_json("res://data/economy.json"))
	if "--run-tests" in OS.get_cmdline_user_args():
		# The smoke test must never read, rotate or overwrite the real save.
		saving_enabled = false
		save_path = "user://aquapets_test_save.json"
	font = load("res://assets/fonts/wonkers.ttf")
	theme = Theme.new()
	theme.default_font = font
	theme.default_font_size = 30
	_music = AudioStreamPlayer.new()
	_music.bus = "Music"
	add_child(_music)
	for i in 8:
		var p := AudioStreamPlayer.new()
		p.bus = "SFX"
		add_child(p)
		_sfx_players.append(p)
	load_game()
	get_tree().set_auto_accept_quit(false)


func _process(delta: float) -> void:
	tick_regen()
	_save_timer += delta
	if _save_timer > 10.0:
		_save_timer = 0.0
		save_game()


func _notification(what: int) -> void:
	if what == NOTIFICATION_WM_CLOSE_REQUEST:
		request_quit()


## Window close / Cmd+Q: the original asked first (GMM dialog 36 on the back key, GMM:2887-2897).
## A second close request while the dialog is up quits straight away.
func request_quit() -> void:
	var main := get_tree().root.get_node_or_null("Main")
	var cur: Control = main.current if main else null
	if cur == null or DisplayServer.get_name() == "headless" or (_quit_dialog != null and is_instance_valid(_quit_dialog)):
		quit_now()
		return
	_quit_dialog = UI.popup(cur, {"title": "Quit", "body": "Are you sure you want to quit?",
		"icon": ui_tex("icon_character_crying.png"),
		"buttons": [["NO", Callable(), 6], ["YES", quit_now, 5]]})


func quit_now() -> void:
	save_game()
	Settings.save_settings()
	get_tree().quit()


# ================================================================ data

func _load_json(path: String) -> Dictionary:
	var parsed = _parse(path)
	return parsed if parsed is Dictionary else {}


func _load_json_array(path: String) -> Array:
	var parsed = _parse(path)
	return parsed if parsed is Array else []


func _parse(path: String):
	var f := FileAccess.open(path, FileAccess.READ)
	if f == null:
		push_error("Missing data file " + path)
		return null
	return _ints(JSON.parse_string(f.get_as_text()))


## JSON numbers load as floats; whole numbers become ints so they print as "25", not "25.0".
func _ints(v):
	if v is Dictionary:
		for k in v.keys():
			v[k] = _ints(v[k])
	elif v is Array:
		for i in v.size():
			v[i] = _ints(v[i])
	elif v is float and v == floorf(v) and abs(v) < 1e9:
		return int(v)
	return v


func tex(path: String) -> Texture2D:
	if _tex_cache.has(path):
		return _tex_cache[path]
	var full := "res://assets/" + path
	var t: Texture2D = load(full) if ResourceLoader.exists(full) else null
	_tex_cache[path] = t
	return t


func ui_tex(name: String) -> Texture2D:
	return tex("ui/" + name)


func fish_icon(f: Dictionary) -> Texture2D:
	var t := ui_tex(String(f.get("icon", "")))
	return t if t else ui_tex("fish_icon_silhouette.png")


## First frame of the 3-frame swim strip (catch dialog / storage rows).
func fish_frame(f: Dictionary) -> Texture2D:
	var sheet := tex("gfx/fish/" + String(f.get("graphic", "")))
	if sheet == null:
		return fish_icon(f)
	var at := AtlasTexture.new()
	at.atlas = sheet
	at.region = Rect2(0, 0, sheet.get_width() / 3.0, sheet.get_height())
	return at


func rarity_color(r: String) -> Color:
	return RARITY_COLORS.get(r.to_lower(), Color.WHITE)


## Merge economy.json over the original defaults (one level deep, so partial sections work).
func load_economy(data: Dictionary) -> void:
	economy = ORIGINAL_ECONOMY.duplicate(true)
	for k in data:
		if String(k).begins_with("_"):
			continue
		if economy.get(k) is Dictionary and data[k] is Dictionary:
			(economy[k] as Dictionary).merge(data[k], true)
		else:
			economy[k] = data[k]


func eco(section: String, key: String = "", fallback = 0):
	var v = economy.get(section, ORIGINAL_ECONOMY.get(section))
	if key == "":
		return v if v != null else fallback
	if v is Dictionary:
		return v.get(key, ORIGINAL_ECONOMY.get(section, {}).get(key, fallback))
	return fallback


## FishDefinition.a(): sell value by rarity (values from economy.json, default 1/5/25/75).
func sell_value(f: Dictionary) -> int:
	var r := String(f.get("rarity", "")).to_lower()
	if not (r in RARITY_ORDER) and r != "gift":
		r = "legendary"
	return int(eco("sell_values", r, 0))


# ================================================================ save

func new_player() -> Dictionary:
	var now := Time.get_unix_time_from_system()
	return {
		"version": SAVE_VERSION,
		"coins": int(eco("start", "coins")), "pearls": int(eco("start", "pearls")),  # PD:436-437
		"level": 0, "xp": 0,
		"energy": 30, "energy_time": now,          # PD:463-464
		"bait_time": now,
		"luck": 0, "lucky_casts": 0,
		"bait": {DEFAULT_BAIT: MAX_DEFAULT_BAIT},  # PD:448
		"current_bait": DEFAULT_BAIT,
		"rods": [DEFAULT_ROD], "current_rod": DEFAULT_ROD,
		"owned": {},        # fishOwned: total per species (tank is a subset)
		"tank": {},         # tank contents per species
		"unlocked": {},     # fishUnlocked: times caught per species
		"max_tank": MAX_TANK_START,
		"tank_bg": DEFAULT_TANK,
		"unlocked_items": [DEFAULT_TANK],  # backgrounds + upgrades owned
		"food_purchased": [], "current_food": "",
		"food_fed": [], "food_last_fed": [],
		"glowing": {}, "daily_pearl": false,
		"last_feed_check": 0.0,
		"lifetime": {"common": 0, "uncommon": 0, "rare": 0, "legendary": 0, "total": 0},
		"fish_sold": 0, "bgs_bought": 0, "upgrades_bought": 0,
		"achievements": [], "collections": [],
		"tutorial": 0, "tip_last": 0.0,
		"pearls_bought": 0, "pearls_sold": 0,     # currency exchange stats (port addition)
		"exchange_day": "", "exchange_today": 0,  # exchange.daily_buy_limit allowance (local day)
		"photos_saved": 0, "photo_day": "",       # offline "Shared Tank" count, once per local day
	}


## Load order: the save, then the .bak of the previous good save. A file that cannot be
## parsed is renamed aside (never deleted). Other versions are migrated forward, and the
## pre-migration file is kept as <name>.v<N>.bak.
func load_game() -> void:
	var main_file := _read_save(save_path)
	var parsed = main_file[0]
	if parsed == null:
		var bak := _read_save(save_path + ".bak")
		if bool(main_file[1]):
			_move_aside(save_path)  # unreadable: keep it for inspection, never overwrite it
		parsed = bak[0]
		if parsed != null:
			push_warning("Save file unreadable, restored the backup %s.bak" % save_path)
	if parsed is Dictionary:
		var v := _version_of(parsed)
		if v != SAVE_VERSION and saving_enabled:
			_copy_file(save_path, "%s.v%d.bak" % [save_path.get_basename(), v])
	apply_save(parsed if parsed is Dictionary else {})


func _version_of(d: Dictionary) -> int:
	var v = d.get("version", 0)
	return int(v) if (v is int or v is float) else 0


## [parsed Dictionary or null, file existed].
func _read_save(path: String) -> Array:
	if not FileAccess.file_exists(path):
		return [null, false]
	var f := FileAccess.open(path, FileAccess.READ)
	if f == null:
		return [null, true]
	var json := JSON.new()  # instance parse: a damaged save is reported by us, not as an engine error
	var ok := json.parse(f.get_as_text()) == OK
	f.close()
	var parsed = json.data if ok else null
	return [parsed if parsed is Dictionary else null, true]


func _move_aside(path: String) -> void:
	if not FileAccess.file_exists(path):
		return
	var stamp := Time.get_datetime_string_from_system().replace(":", "-")
	var dest := "%s.corrupt-%s.json" % [path.get_basename(), stamp]
	var n := 2
	while FileAccess.file_exists(dest):
		dest = "%s.corrupt-%s-%d.json" % [path.get_basename(), stamp, n]
		n += 1
	DirAccess.rename_absolute(ProjectSettings.globalize_path(path), ProjectSettings.globalize_path(dest))
	push_warning("Unreadable save moved to " + dest)


func _copy_file(from: String, to: String) -> void:
	if FileAccess.file_exists(from) and not FileAccess.file_exists(to):
		DirAccess.copy_absolute(ProjectSettings.globalize_path(from), ProjectSettings.globalize_path(to))


## Saved keys override new_player() defaults, so keys added later default safely in older
## saves. Unknown keys are kept, so data from a newer build survives a round trip.
func apply_save(parsed: Dictionary) -> void:
	player = new_player()
	var data := _migrate(parsed.duplicate(true))
	for k in data:
		player[k] = data[k]
	player.version = SAVE_VERSION
	_normalise()
	_load_catch_up()


## Per-version upgrades of the raw save. v1 (earlier port builds) used the same keys as v2,
## so merging over new_player() is the whole migration; add steps here when keys change.
func _migrate(d: Dictionary) -> Dictionary:
	var v := _version_of(d)
	if v < 2:
		pass  # no renamed or restructured keys between v1 and v2
	return d


## Coerce every known key to the type in new_player() (a bad type falls back to the default),
## repair catalog ids and keep the inventory invariants (tank <= owned, glowing <= tank).
func _normalise() -> void:
	var defaults := new_player()
	for k in defaults:
		var dv = defaults[k]
		var v = player.get(k)
		match typeof(dv):
			TYPE_INT:
				player[k] = int(v) if (v is int or v is float) else dv
			TYPE_FLOAT:
				player[k] = float(v) if (v is int or v is float) else dv
			TYPE_BOOL:
				player[k] = bool(v) if (v is bool or v is int or v is float) else dv
			TYPE_STRING:
				player[k] = String(v) if v is String else dv
			TYPE_DICTIONARY:
				var out: Dictionary = (dv as Dictionary).duplicate()
				if v is Dictionary:
					for id in v:
						var n = v[id]
						if n is int or n is float:
							out[String(id)] = max(0, int(n))
				player[k] = out
			TYPE_ARRAY:
				var arr: Array = []
				if v is Array:
					for e in v:
						if e is String and not (e in arr):
							arr.append(e)
				else:
					arr = (dv as Array).duplicate()
				player[k] = arr
	var p := player
	p.level = clampi(p.level, 0, 99)
	p.max_tank = clampi(p.max_tank, MAX_TANK_START, MAX_TANK_CAP)
	for k in ["coins", "pearls", "xp", "energy", "luck", "lucky_casts", "exchange_today", "photos_saved",
			"fish_sold", "bgs_bought", "upgrades_bought", "tutorial", "pearls_bought", "pearls_sold"]:
		p[k] = max(0, int(p[k]))
	# Catalog ids: unknown rods / baits / backgrounds / foods fall back to the defaults
	# (resolveCurrentRod / resolveCurrentBait, BPApplication.java:334-386).
	p.rods = (p.rods as Array).filter(func(id): return rods.has(id))
	if not (DEFAULT_ROD in p.rods):
		p.rods.push_front(DEFAULT_ROD)
	if not (p.current_rod in p.rods):
		p.current_rod = DEFAULT_ROD
	for id in (p.bait as Dictionary).keys():
		if not baits.has(id):
			p.bait.erase(id)
	if not p.bait.has(DEFAULT_BAIT):
		p.bait[DEFAULT_BAIT] = 0
	p.bait[DEFAULT_BAIT] = min(int(p.bait[DEFAULT_BAIT]), MAX_DEFAULT_BAIT)
	if not baits.has(p.current_bait):
		p.current_bait = DEFAULT_BAIT
	p.unlocked_items = (p.unlocked_items as Array).filter(func(id): return tanks.has(id))
	if not (DEFAULT_TANK in p.unlocked_items):
		p.unlocked_items.push_front(DEFAULT_TANK)
	if not tanks.has(p.tank_bg) or not (p.tank_bg in p.unlocked_items):
		p.tank_bg = DEFAULT_TANK
	for k in ["food_purchased", "food_fed", "food_last_fed"]:
		p[k] = (p[k] as Array).filter(func(id): return food.has(id))
	if not (p.current_food in p.food_purchased):
		p.current_food = ""
	# Unknown fish ids stay in owned/unlocked (a newer catalog may know them) but the tank
	# ignores them (not drawn, no size). Inventory invariants:
	for k in ["owned", "tank", "glowing", "unlocked"]:
		for id in (p[k] as Dictionary).keys():
			if int(p[k][id]) <= 0:
				p[k].erase(id)
	for id in (p.tank as Dictionary).keys():
		p.tank[id] = min(int(p.tank[id]), owned(id))
		if p.tank[id] <= 0:
			p.tank.erase(id)
	for id in (p.glowing as Dictionary).keys():
		p.glowing[id] = min(int(p.glowing[id]), in_tank(id))
		if p.glowing[id] <= 0:
			p.glowing.erase(id)
	p.energy = min(p.energy, max_energy())


## Wall clock moved backwards: pull future stamps back to now so regen never freezes.
## Moving the clock forward is accepted (it only fast-forwards the player's own offline game).
func _clock_guard(now: float) -> void:
	for k in ["energy_time", "bait_time", "last_feed_check", "tip_last"]:
		if float(player.get(k, 0.0)) > now:
			player[k] = now


## PlayerData.postProcessSave (PD:290-303): whole periods are added, remainder dropped.
func _load_catch_up() -> void:
	var now := Time.get_unix_time_from_system()
	_clock_guard(now)
	var n := int((now - float(player.energy_time)) / REGEN_SEC)
	if n > 0:
		player.energy = min(max_energy(), player.energy + n)
		player.energy_time = now
	n = int((now - float(player.bait_time)) / REGEN_SEC)
	if n > 0:
		player.bait[DEFAULT_BAIT] = min(MAX_DEFAULT_BAIT, bait_qty(DEFAULT_BAIT) + n)
		player.bait_time = now


## Atomic write: temp file first, the previous save becomes .bak, then the temp file is
## renamed over the save. A crash mid-write leaves the old save (or its .bak) intact.
func save_game() -> void:
	if not saving_enabled or player.is_empty():
		return
	var tmp := save_path + ".tmp"
	var f := FileAccess.open(tmp, FileAccess.WRITE)
	if f == null:
		push_warning("Could not write " + tmp)
		return
	f.store_string(JSON.stringify(player, " "))
	f.close()
	var abs_save := ProjectSettings.globalize_path(save_path)
	var abs_bak := ProjectSettings.globalize_path(save_path + ".bak")
	if FileAccess.file_exists(save_path):
		if FileAccess.file_exists(save_path + ".bak"):
			DirAccess.remove_absolute(abs_bak)
		DirAccess.rename_absolute(abs_save, abs_bak)
	if DirAccess.rename_absolute(ProjectSettings.globalize_path(tmp), abs_save) != OK:
		push_warning("Could not replace " + save_path)


func reset_game() -> void:
	player = new_player()
	tip_index = 0
	pending_luck_dialog = false
	pending_full_tank_tip = false
	lucky_cast_used = false
	last_fish_id = "anthias01"
	save_game()
	currency_changed.emit()


# ================================================================ currency / level

## XP_TO_NEXT_LEVEL (PD:240-271)
func xp_needed(level: int = -1) -> int:
	if level < 0:
		level = player.level
	var table := [5, 5, 15, 25, 25, 25, 30, 30, 40, 100]
	if level < table.size():
		return table[level]
	return max(100, (level / 10) * 100)


func max_level_reached() -> bool:
	return player.level >= 99


func max_energy() -> int:
	return player.level + 30  # PD:317


func add_coins(n: int) -> void:
	player.coins = max(0, player.coins + n)
	currency_delta.emit("coins", n)
	currency_changed.emit()


func add_pearls(n: int) -> void:
	player.pearls = max(0, player.pearls + n)
	currency_delta.emit("pearls", n)
	currency_changed.emit()


func balance(currency: String) -> int:
	return player.pearls if currency == "pearls" else player.coins


func spend(cost: int, currency: String) -> bool:
	if balance(currency) < cost:
		return false
	if currency == "pearls":
		add_pearls(-cost)
	else:
		add_coins(-cost)
	return true


func energy_refill_cost() -> int:
	return int(eco("energy_refill_pearls"))


# ================================================================ currency exchange (replaces the IAP shop)

func exchange_enabled() -> bool:
	return bool(eco("exchange", "enabled", false))


## Pack sizes from economy.json, validated: positive whole numbers only, no duplicates
## (a 0 or negative pack would be free or a coin faucet).
func exchange_packs() -> Array:
	var raw = eco("exchange", "packs", [1, 5, 10, 25])
	var packs: Array = []
	if raw is Array:
		for n in raw:
			if (n is int or n is float) and int(n) > 0 and not (int(n) in packs):
				packs.append(int(n))
	return packs


## Pearls the exchange will still sell today (exchange.daily_buy_limit per local day, 0 = no cap).
func exchange_daily_limit() -> int:
	return max(0, int(eco("exchange", "daily_buy_limit", 0)))


func exchange_buy_left() -> int:
	var cap := exchange_daily_limit()
	if cap <= 0:
		return 1 << 30
	if String(player.get("exchange_day", "")) != local_date(Time.get_unix_time_from_system()):
		return cap
	return max(0, cap - int(player.get("exchange_today", 0)))


## Coins needed to buy n pearls.
func pearls_price(n: int) -> int:
	return max(0, n) * max(0, int(eco("exchange", "coins_per_pearl")))


## Coins received for trading in n pearls.
func pearls_value(n: int) -> int:
	return max(0, n) * max(0, int(eco("exchange", "coins_per_pearl_sold")))


func buy_pearls(n: int) -> bool:
	if n <= 0 or not exchange_enabled() or n > exchange_buy_left() or not spend(pearls_price(n), "coins"):
		return false
	credit_bought_pearls(n)
	return true


func sell_pearls(n: int) -> bool:
	if n <= 0 or not exchange_enabled() or not spend(n, "pearls"):
		return false
	credit_sold_pearls(n)
	return true


## Second half of an exchange once the price has been paid (Shops._purchase spends first).
func credit_bought_pearls(n: int) -> void:
	var today := local_date(Time.get_unix_time_from_system())
	if String(player.get("exchange_day", "")) != today:
		player.exchange_day = today
		player.exchange_today = 0
	player.exchange_today = int(player.exchange_today) + n
	player.pearls_bought = int(player.get("pearls_bought", 0)) + n
	add_pearls(n)


func credit_sold_pearls(n: int) -> void:
	player.pearls_sold = int(player.get("pearls_sold", 0)) + n
	add_coins(pearls_value(n))


## Pearl/coin reward for reaching `shown_level` (port addition, economy.json level_up).
func level_up_reward(shown_level: int) -> Dictionary:
	var pearls := int(eco("level_up", "pearls"))
	var every := int(eco("level_up", "milestone_every"))
	if every > 0 and shown_level % every == 0:
		pearls += int(eco("level_up", "milestone_pearls"))
	return {"pearls": pearls, "coins": int(eco("level_up", "coins_per_level")) * shown_level}


## Chance that a landed fish brings a pearl with it (port addition). Returns pearls granted.
func catch_pearl_drop(rarity: String) -> int:
	var chance := float(eco("catch_pearls", rarity.to_lower(), 0.0))
	if chance > 0.0 and randf() < chance:
		add_pearls(1)
		return 1
	return 0


func daily_pearl_chance(food_id: String) -> float:
	return maxf(float(food.get(food_id, {}).get("pearlChance", 0.25)), float(eco("daily_pearl", "min_chance", 0.0)))


func daily_pearl_amount(food_id: String) -> int:
	return int(food.get(food_id, {}).get("pearlAmount", 1)) + int(eco("daily_pearl", "amount_bonus"))


func refill_energy() -> void:
	player.energy = max_energy()
	player.energy_time = Time.get_unix_time_from_system()
	currency_changed.emit()


# ================================================================ bait / energy regen

func bait_qty(id: String = "") -> int:
	if id == "":
		id = player.current_bait
	return int(player.bait.get(id, 0))


func bait_timer_running() -> bool:
	return player.current_bait == DEFAULT_BAIT and bait_qty(DEFAULT_BAIT) < MAX_DEFAULT_BAIT


## Runnables bm/bn (GMM:244-282): +1 per 300 s while below the cap.
func tick_regen() -> void:
	if player.is_empty():
		return
	var now := Time.get_unix_time_from_system()
	_clock_guard(now)
	if player.energy < max_energy():
		if now - float(player.energy_time) >= REGEN_SEC:
			player.energy += 1
			player.energy_time = float(player.energy_time) + REGEN_SEC
			currency_changed.emit()
	if bait_timer_running():
		if now - float(player.bait_time) >= REGEN_SEC:
			player.bait[DEFAULT_BAIT] = bait_qty(DEFAULT_BAIT) + 1
			player.bait_time = float(player.bait_time) + REGEN_SEC
			currency_changed.emit()


func seconds_left(stamp: float) -> int:
	return clampi(REGEN_SEC - int(Time.get_unix_time_from_system() - stamp), 0, REGEN_SEC - 1)


# ================================================================ fish inventory

func tank_size() -> int:
	var total := 0
	for id in player.tank:
		if fish.has(id):  # unknown ids (newer catalog) are ignored by the tank
			total += int(fish[id].get("size", 1)) * int(player.tank[id])
	return total


func max_tank() -> int:
	return min(player.max_tank, MAX_TANK_CAP)


func in_tank(id: String) -> int:
	return int(player.tank.get(id, 0))


func owned(id: String) -> int:
	return int(player.owned.get(id, 0))


func in_storage(id: String) -> int:
	return owned(id) - in_tank(id)


func times_caught(id: String) -> int:
	return int(player.unlocked.get(id, 0))


func fits_in_tank(id: String) -> bool:
	return tank_size() + int(fish.get(id, {}).get("size", 1)) <= max_tank()


func add_to_tank(id: String) -> bool:
	if not fits_in_tank(id) or in_tank(id) >= owned(id):
		return false
	player.tank[id] = in_tank(id) + 1
	return true


func remove_from_tank(id: String) -> void:
	if in_tank(id) <= 0:
		return
	player.tank[id] = in_tank(id) - 1
	if player.tank[id] <= 0:
		player.tank.erase(id)
	remove_glowing(id)


func clear_tank() -> void:
	player.tank.clear()
	player.glowing.clear()
	_grant_stranded_pearl()


## Sell one (storage copy first). PD:940-951
func sell_fish(id: String) -> int:
	if owned(id) <= 0:
		return 0
	if in_storage(id) <= 0:
		remove_from_tank(id)
	player.owned[id] = owned(id) - 1
	if player.owned[id] <= 0:
		player.owned.erase(id)
	var v := sell_value(fish.get(id, {}))
	player.fish_sold += 1
	add_coins(v)
	return v


## PlayerData.addFishToInventory + incrementFishRarity (PD:895-908, 663-674).
func record_catch(id: String) -> void:
	player.owned[id] = owned(id) + 1
	player.unlocked[id] = times_caught(id) + 1
	var r := String(fish[id].rarity).to_lower()
	if player.lifetime.has(r):
		player.lifetime[r] += 1
	player.lifetime.total += 1
	last_fish_id = id


func type_counts() -> Array:
	## Rebuilt from fishUnlocked like PD:1126-1152: [total per tag, distinct per tag]
	var total := {}
	var distinct := {}
	for id in player.unlocked:
		if not fish.has(id):
			continue
		for tag in fish[id].tags:
			total[tag] = int(total.get(tag, 0)) + int(player.unlocked[id])
			distinct[tag] = int(distinct.get(tag, 0)) + 1
	return [total, distinct]


# ================================================================ fishing rules

func time_period() -> String:
	var h: int = Time.get_datetime_dict_from_system().hour
	if h >= 6 and h < 10:
		return "morning"
	if h >= 10 and h < 17:
		return "day"
	if h >= 17 and h < 21:
		return "evening"
	return "night"


## ORIG always loads currentRod.lootTablesMorning[0] (spec_progression §6).
func current_loot_table() -> Array:
	var rod: Dictionary = rods.get(player.current_rod, rods[DEFAULT_ROD])
	var tables: Array = rod.loot.get("morning", [])
	if tables.is_empty():
		return loot.get("loot_rod_01", [])
	return loot.get(String(tables[0].id), [])


## GameMainMenuActivity.c() rarity roll + uniform pick from the loot table.
func pick_fish(bonus: int) -> Dictionary:
	var bait: Dictionary = baits.get(player.current_bait, baits[DEFAULT_BAIT])
	var r: Array = []
	for v in bait.rates:
		r.append(int(v))
	var c1: int = r[0]
	var c2: int = c1 + r[1]
	var c3: int = c2 + r[2]
	var total: int = c3 + r[3]
	var roll := randi_range(0, max(total - 1, 0)) + bonus
	var rarity := "legendary"
	if roll < c1:
		rarity = "common"
	elif roll < c2 or r[2] == 0:
		rarity = "uncommon"
	elif roll < c3 or r[3] == 0:
		rarity = "rare"
	if rarity == "legendary" and r[3] <= 0:
		rarity = "rare"
	if rarity == "rare" and r[2] <= 0:
		rarity = "uncommon"
	if rarity == "uncommon" and r[1] <= 0:
		rarity = "common"
	var table := current_loot_table()
	var idx := RARITY_ORDER.find(rarity)
	while idx >= 0:
		var pool: Array = []
		for id in table:
			if fish.has(id) and String(fish[id].rarity).to_lower() == RARITY_ORDER[idx]:
				pool.append(id)
		if not pool.is_empty():
			return fish[pool.pick_random()]
		idx -= 1
	return fish["anthias01"]


# ================================================================ feeding / glow (spec_tank §1-2)

func local_date(unix: float) -> String:
	var bias: int = Time.get_time_zone_from_system().bias * 60
	var d := Time.get_date_dict_from_unix_time(int(unix) + bias)
	return "%04d-%02d-%02d" % [d.year, d.month, d.day]


func food_def(id: String) -> Dictionary:
	return food.get(id, {})


## Most expensive food in a list (strict >, first wins ties).
func most_expensive(ids: Array, filter: Array = []) -> String:
	var best := ""
	var best_cost := -1
	for id in ids:
		if not food.has(id):
			continue
		if not filter.is_empty() and not (id in filter):
			continue
		if int(food[id].cost) > best_cost:
			best_cost = int(food[id].cost)
			best = id
	return best


## Called whenever a pellet is assigned to a fish (OwnTankSceneListener.b).
func record_feed(food_id: String) -> void:
	if (player.food_fed as Array).is_empty():
		player.last_feed_check = Time.get_unix_time_from_system()
	if not (food_id in player.food_fed):
		player.food_fed.append(food_id)


## GameCanvasActivity.a(serverMs) day rollover, run offline on tank/main open.
func check_day_rollover() -> bool:
	if (player.food_fed as Array).is_empty():
		return false
	var now := Time.get_unix_time_from_system()
	if local_date(now) <= local_date(float(player.last_feed_check)):
		return false
	player.last_feed_check = now
	player.food_last_fed = (player.food_fed as Array).duplicate()
	player.food_fed = []
	player.food_purchased = []
	player.current_food = ""
	player.glowing = (player.tank as Dictionary).duplicate()
	var best := most_expensive(player.food_last_fed)
	player.daily_pearl = best != "" and randf() < daily_pearl_chance(best)
	save_game()
	return true


func glowing_count() -> int:
	var n := 0
	for id in player.glowing:
		n += int(player.glowing[id])
	return n


func remove_glowing(id: String) -> void:
	if player.glowing.has(id):
		player.glowing[id] = int(player.glowing[id]) - 1
		if player.glowing[id] <= 0:
			player.glowing.erase(id)
		_grant_stranded_pearl()


## The daily pearl rides on a glowing fish (TSC:966). If the last glowing fish leaves the tank
## before it was tapped, pay the pearl now instead of losing it at the next rollover.
func _grant_stranded_pearl() -> int:
	if not bool(player.get("daily_pearl", false)) or glowing_count() > 0:
		return 0
	player.daily_pearl = false
	var best := most_expensive(player.food_last_fed)
	var amount := daily_pearl_amount(best) if best != "" else 1
	add_pearls(amount)
	return amount


## Offline "Shared Tank" (TankShareFacebookCallback.java:28-39): a saved PHOTO counts as one
## share, at most once per local calendar day. Returns true when it counted.
func record_photo() -> bool:
	var today := local_date(Time.get_unix_time_from_system())
	if String(player.get("photo_day", "")) == today:
		return false
	player.photo_day = today
	player.photos_saved = int(player.get("photos_saved", 0)) + 1
	return true


## Reward for tapping a glowing fish (TSC.onTouchFeedFish 974-1003).
func glow_reward(id: String) -> int:
	var f: Dictionary = fish[id]
	var last: Array = player.food_last_fed
	var special := most_expensive(last, f.eats)
	var base := 0
	if special != "":
		base = randi_range(int(food[special].minSpecial), int(food[special].maxSpecial))
	else:
		var m := most_expensive(last)
		if m == "":
			m = "food01"
		base = randi_range(int(food[m].minNormal), int(food[m].maxNormal))
	return int(round(base * int(f.size) * float(eco("glow_multiplier", "", 1.0))))


# ================================================================ achievements

func _achievement_progress(a: Dictionary, counts: Array) -> int:
	var lt: Dictionary = player.lifetime  # _normalise guarantees every rarity key
	match String(a.action):
		"catch_common_fish":
			return lt.common
		"catch_uncommon_fish":
			return lt.uncommon
		"catch_rare_fish":
			return lt.rare
		"catch_legendary_fish":
			return lt.legendary
		"catch_different_fish":
			return player.unlocked.size()
		"catch_fish_type_total":
			return int(counts[0].get(a.type, 0))
		"catch_fish_type_distinct":
			return int(counts[1].get(a.type, 0))
		"sell_any_fish":
			return player.fish_sold
		"buy_rod":
			return (player.rods as Array).size()
		"buy_tank_background":
			return player.bgs_bought
		"buy_tank_upgrade":
			return player.upgrades_bought
		"share_tank_facebook":
			return int(player.get("photos_saved", 0))  # offline: tank PHOTO saves, once per day
	return -1


func achievement_progress(a: Dictionary) -> int:
	return _achievement_progress(a, type_counts())


func sorted_achievements() -> Array:
	var list: Array = achievements.values()
	list.sort_custom(func(x, y): return int(x.order) < int(y.order))
	return list


## checkForPlayerAchievements: first satisfied, not-yet-earned (by order).
func next_player_achievement() -> Dictionary:
	var counts := type_counts()
	for a in sorted_achievements():
		if a.id in player.achievements:
			continue
		var p := _achievement_progress(a, counts)
		if p >= 0 and p >= int(a.quantity):
			return a
	return {}


func collection_owned(c: Dictionary) -> int:
	var n := 0
	for req in c.fish:
		n += min(owned(String(req.id)), int(req.count))
	return n


func collection_percent(c: Dictionary) -> int:
	var entries: int = (c.fish as Array).size()
	return 0 if entries == 0 else (collection_owned(c) * 100) / entries


func collection_complete(c: Dictionary) -> bool:
	for req in c.fish:
		if owned(String(req.id)) < int(req.count):
			return false
	return true


## checkForCategoryAchievements: only the last caught fish's category.
func next_collection() -> Dictionary:
	var f: Dictionary = fish.get(last_fish_id, {})
	var cat: String = f.get("category", "")
	if categories.has(cat) and not (cat in player.collections) and collection_complete(categories[cat]):
		return categories[cat]
	return {}


func grant(amount: int, kind: String) -> void:
	if kind == "pearls":
		add_pearls(amount)
	else:
		add_coins(amount)


## One step of GameMainMenuActivity.aG(): returns the next dialog to show
## (as a Dictionary spec) or {} when nothing is pending. `context` = "main" or "shop".
func next_event(context: String = "main") -> Dictionary:
	var c := next_collection()
	if not c.is_empty():
		player.collections.append(c.id)
		grant(int(c.reward), c.rewardType)
		sfx(4)
		return {"title": "COLLECTION COMPLETED",
			"body": "You have completed a collection %s and have been awarded %d %s!" % [c.name, c.reward, c.rewardType],
			"icon": ui_tex(c.icon)}
	if context == "main" and not max_level_reached() and player.xp >= xp_needed():
		# aF(): excess XP discarded, energy refilled. The pearl/coin reward is a port addition
		# (economy.json level_up) that replaces the IAP currency shop.
		player.xp = 0
		player.level += 1
		refill_energy()
		sfx(12)
		var body := "You're now level %d!" % (player.level + 1)
		var reward := level_up_reward(player.level + 1)
		var parts: Array = []
		if int(reward.pearls) > 0:
			add_pearls(int(reward.pearls))
			parts.append("%d pearl%s" % [reward.pearls, "" if int(reward.pearls) == 1 else "s"])
		if int(reward.coins) > 0:
			add_coins(int(reward.coins))
			parts.append("%d coins" % reward.coins)
		if not parts.is_empty():
			body += "\nYou've been awarded %s!" % " and ".join(parts)
		return {"title": "CONGRATULATIONS!", "body": body, "icon": ui_tex("icon_level_star.png")}
	var a := next_player_achievement()
	if not a.is_empty():
		player.achievements.append(a.id)
		grant(int(a.reward), a.rewardType)
		sfx(4)
		return {"title": "GOAL REACHED",
			"body": "You %s and have been awarded %d %s!" % [a.name, a.reward, a.rewardType],  # GMM:2399, name as-is
			"icon": ui_tex(a.icon)}
	if context != "main":
		return {}
	if player.current_bait != DEFAULT_BAIT and bait_qty() <= 0:
		var old: Dictionary = baits[player.current_bait]
		player.current_bait = DEFAULT_BAIT
		currency_changed.emit()
		sfx(7)  # GMM:2104-2107
		return {"title": "OUT OF BAIT!",
			"body": "You've run out of %ss! Buy or select a new bait, or just use %ss." % [old.name, baits[DEFAULT_BAIT].name],
			"icon": ui_tex(old.icon), "then": "bait_shop"}
	if Settings.get_v("hints"):
		if player.unlocked.size() == 1 and not tutorial_done(TUT_FIRST_CATCH):
			set_tutorial(TUT_FIRST_CATCH)
			return {"tip": 8}
		if pending_full_tank_tip and not tutorial_done(TUT_FULL_TANK):
			pending_full_tank_tip = false
			set_tutorial(TUT_FULL_TANK)
			return {"tip": 9}
	if pending_luck_dialog:
		pending_luck_dialog = false
		sfx(4)  # GMM:2123-2126
		return {"title": "YOU ARE LUCKY!",
			"body": "You have successfully caught something 10 times in a row! We'll add a secret rarity bonus to your next cast!",
			"icon": ui_tex("icon_luck.png")}  # GMM:2516-2518
	return {}


func tutorial_done(bit: int) -> bool:
	return player.tutorial & bit != 0


func set_tutorial(bit: int) -> void:
	player.tutorial = player.tutorial | bit


# ================================================================ audio

## Sound ids from SoundLoaderTask.java:19-43 (20 reuses the rare sound).
const SFX := {
	4: "event_achievement_reached", 5: "event_button_tap", 6: "event_button_tap2", 7: "event_fail",
	8: "event_gift_claimed", 9: "event_hooked", 10: "event_item_purchased", 11: "event_item_sold",
	12: "event_level_up", 13: "event_pull_minigame_end_good", 14: "event_pull_minigame_end_excellent",
	15: "event_pull_minigame_end_amazing", 16: "event_pull_minigame_end_perfect",
	17: "event_success_common", 18: "event_success_uncommon", 19: "event_success_rare", 20: "event_success_rare",
	21: "event_throw_minigame_end_good", 22: "event_throw_minigame_end_excellent",
	23: "event_throw_minigame_end_amazing", 24: "event_throw_minigame_end_perfect",
	25: "event_wait_bite", 26: "event_wait_nibble", 27: "reel_reeling_in", 28: "reel_spinning_out",
}


func sfx(id) -> void:
	var name: String = SFX.get(id, "") if id is int else String(id)
	if name == "":
		return
	if not _sfx_cache.has(name):
		_sfx_cache[name] = load("res://assets/audio/%s.mp3" % name)
	var stream: AudioStream = _sfx_cache[name]
	if stream == null:
		return
	for p in _sfx_players:
		if not p.playing:
			p.stream = stream
			p.play()
			return
	_sfx_players[0].stream = stream
	_sfx_players[0].play()


## Per-screen music with the original MediaPlayer volume (main/shops 0.2, tank 0.8).
func music(name: String, volume: float = 0.2) -> void:
	_music_volume = volume
	_music.volume_db = linear_to_db(volume / 0.8)  # keep the original 0.2 : 0.8 ratio, tank = full
	if name == _music_name and _music.playing:
		return
	_music_name = name
	_music.stop()
	if name == "":
		return
	var s: AudioStreamMP3 = load("res://assets/audio/%s.mp3" % name)
	if s:
		s.loop = true
		_music.stream = s
		_music.play()

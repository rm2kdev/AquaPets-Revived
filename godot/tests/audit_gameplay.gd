extends Node
## Audit A probes (read-only audit, docs/audit_gameplay.md). Each probe prints
## "PROBE <id> <observed>" so findings can be reproduced. Not part of the smoke test.
## Run from a scratch copy of godot/ whose main.gd loads this file for --run-audit.

var main: Control


func _ready() -> void:
	_run.call_deferred()


func _wait(sec: float) -> void:
	await get_tree().create_timer(sec).timeout


func _p(id: String, v) -> void:
	print("PROBE %s %s" % [id, str(v)])


func _labels(root: Node) -> Array:
	var out: Array = []
	for l in root.find_children("*", "Label", true, false):
		out.append((l as Label).text)
	return out


func _run() -> void:
	main = get_parent()
	Game.saving_enabled = false
	Settings.persist = false
	await _wait(0.5)

	# 1. Save with another version is silently replaced by a new player.
	Game.apply_save({"version": 1, "coins": 999, "level": 5})
	_p("save_v1_coins_after_load", Game.player.coins)
	_p("save_v1_level_after_load", Game.player.level)
	Game.reset_game()

	# 2. pick_fish: never a gift fish, never a mermaid on the green rod (".png" ids in loot_rod_20).
	Game.player.current_rod = "rod_icon_green"
	Game.player.current_bait = "bait_icon_pellet04"
	var seen := {}
	for i in 4000:
		var f: Dictionary = Game.pick_fish(randi_range(0, 400))
		seen[f.id] = true
	var mermaids := seen.keys().filter(func(k): return String(k).begins_with("mermaid"))
	var gifts := seen.keys().filter(func(k): return String(Game.fish[k].rarity) == "gift")
	_p("green_rod_mermaids_caught", mermaids.size())
	_p("gift_fish_caught_any_rod_sample", gifts.size())
	var catchable := {}
	for t in Game.loot.values():
		for id in t:
			if Game.fish.has(id) and String(Game.fish[id].rarity) != "gift":
				catchable[id] = true
	_p("fish_total_vs_catchable", "%d/%d" % [Game.fish.size(), catchable.size()])
	Game.reset_game()

	# 3. Share achievements are never earnable.
	_p("share_ach_progress", Game.achievement_progress(Game.achievements["achievement34"]))

	# 4. Collection tick follows current ownership, not the awarded flag.
	var c: Dictionary = Game.categories["Tang Fish"]
	for req in c.fish:
		Game.player.owned[String(req.id)] = 1
		Game.player.unlocked[String(req.id)] = 1
	Game.player.collections.append(c.id)
	Game.sell_fish(String(c.fish[0].id))
	_p("collection_awarded_but_tick_shown", Game.collection_complete(c))
	_p("collection_percent_after_sell", Game.collection_percent(c))
	Game.reset_game()

	# 5. Luck dialog: icon used by the port.
	Game.pending_luck_dialog = true
	var ev := Game.next_event("main")
	_p("luck_dialog_title", ev.get("title", ""))
	_p("luck_dialog_icon", (ev.get("icon") as Texture2D).resource_path if ev.get("icon") else "none")
	Game.pending_luck_dialog = false

	# 6. Storage first visit: does a tutorial tip open?
	main.go("fishing")
	await _wait(0.6)
	for i in 6:
		var o: Control = main.top_overlay()
		if o == null:
			break
		UI.close(o)
		await _wait(0.1)
	Game.player.owned["anthias01"] = 1
	Game.player.unlocked["anthias01"] = 1
	var tut_before: int = Game.player.tutorial
	var st := Shops.storage(main.current)
	await _wait(0.3)
	var tip_open := "Tank Storage" in _labels(st) or "Tank Storage" in _labels(main.current)
	_p("storage_first_visit_tip", tip_open)
	_p("storage_tutorial_bit4_set", (Game.player.tutorial & 4) != 0)
	UI.close(st)
	await _wait(0.2)

	# 7. Bait bought earlier but now at 0: selectable in the original (isBaitPurchased).
	Game.player.bait["bait_icon_bug02"] = 0
	var bs := Shops.bait_shop(main.current)
	await _wait(0.3)
	var pressed := false
	for sq in bs.find_children("*", "TextureButton", true, false):
		for ic in sq.get_children():
			if ic is TextureRect and ic.texture and ic.texture.resource_path.ends_with("bait_icon_bug02.png"):
				(sq as TextureButton).pressed.emit()
				pressed = true
				break
		if pressed:
			break
	await _wait(0.2)
	_p("zero_qty_bought_bait_selected", Game.player.current_bait == "bait_icon_bug02")
	for i in 4:
		var o: Control = main.top_overlay()
		if o == null:
			break
		UI.close(o)
		await _wait(0.1)

	# 8. Daily tip with hints off.
	Settings.values["hints"] = false
	Game.player.tip_last = 0.0
	main.go("fishing")
	await _wait(0.6)
	var o2: Control = main.top_overlay()
	_p("daily_tip_shown_with_hints_off", o2 != null)
	Settings.values["hints"] = true

	# 9. Unknown current bait in a save (old/corrupt): does the HUD survive?
	print("PROBE unknown_bait_begin")
	Game.apply_save({"version": 2, "current_bait": "bait_icon_removed"})
	main.go("fishing")
	await _wait(0.6)
	print("PROBE unknown_bait_end (look for SCRIPT ERROR above)")
	get_tree().quit(0)

extends Node
## Economy audit probes (docs/audit_economy.md). Runs only in a scratch copy of godot/ whose
## main.gd loads this file for `-- --audit-economy`; it never touches the real save
## (Game.saving_enabled = false). Prints "AUDIT ..." lines, then quits.

var pellet := "bait_icon_pellet04"


func _ready() -> void:
	_run.call_deferred()


func _fresh() -> void:
	Game.saving_enabled = false
	Game.player = Game.new_player()


func _worth() -> int:
	return int(Game.player.coins) + int(Game.player.pearls) * Game.pearls_price(1)


func _run() -> void:
	seed(12345)
	_fresh()
	# 1. Exchange round trip
	Game.player.coins = 1000
	Game.buy_pearls(10)
	Game.sell_pearls(10)
	print("AUDIT exchange round trip 10 pearls: coins 1000 -> %d" % Game.player.coins)

	# 2. Platinum pellet loop funded only by the exchange (no achievements/levels collected)
	for land in [0.8, 0.9, 1.0]:
		_fresh()
		Game.player.coins = 1000
		Game.player.pearls = 0
		var start := _worth()
		var casts := 2000
		var refills := 0
		var bought := 0
		for i in casts:
			if Game.bait_qty(pellet) <= 0:
				var cost := int(Game.baits[pellet].cost)
				if Game.player.pearls < cost:
					var n: int = cost - int(Game.player.pearls)
					if Game.buy_pearls(n):
						bought += n
				if not Game.spend(cost, "pearls"):
					print("AUDIT   exchange allowance used up after %d casts (%d pearls bought today)" % [i, int(Game.player.get("exchange_today", 0))])
					break
				Game.player.bait[pellet] = Game.bait_qty(pellet) + int(Game.baits[pellet].quantity)
				Game.player.current_bait = pellet
			if Game.player.energy <= 0:
				if Game.player.pearls < Game.energy_refill_cost():
					if not Game.buy_pearls(Game.energy_refill_cost()):
						break
					bought += Game.energy_refill_cost()
				Game.add_pearls(-Game.energy_refill_cost())
				Game.refill_energy()
				refills += 1
			Game.player.bait[pellet] = Game.bait_qty(pellet) - 1
			Game.player.energy -= 1
			var f: Dictionary = Game.pick_fish(10)
			if randf() >= land:
				continue
			Game.record_catch(f.id)
			Game.catch_pearl_drop(String(f.rarity))
			Game.sell_fish(f.id)
		var net := _worth() - start
		print("AUDIT pellet loop land=%.1f: %d casts, net worth %+d coins (%+.1f per cast), pearls bought %d, refills %d, legendaries %d, xp-worthy catches %d" % [
			land, casts, net, float(net) / casts, bought, refills, Game.player.lifetime.legendary, Game.player.lifetime.total])

	# 3. Same loop with black bugs for comparison (free bait, no exchange)
	_fresh()
	var c0 := int(Game.player.coins)
	Game.player.current_bait = Game.DEFAULT_BAIT
	for i in 2000:
		var f: Dictionary = Game.pick_fish(10)
		if randf() < 0.9:
			Game.record_catch(f.id)
			Game.sell_fish(f.id)
	print("AUDIT black bug 2000 casts land=0.9: %+d coins (%+.2f per cast)" % [int(Game.player.coins) - c0, float(int(Game.player.coins) - c0) / 2000.0])

	# 4. Clock set backwards: regen stamps in the future freeze regen
	_fresh()
	var now := Time.get_unix_time_from_system()
	Game.player.energy = 0
	Game.player.energy_time = now + 86400.0
	Game.player.bait[Game.DEFAULT_BAIT] = 0
	Game.player.bait_time = now + 86400.0
	for i in 100:
		Game.tick_regen()
	Game.apply_save(Game.player.duplicate(true))
	print("AUDIT clock moved back 1 day: energy %d, black bugs %d, energy stamp %+ds and bait stamp %+ds from now (positive = regen frozen that long)" % [
		Game.player.energy, Game.bait_qty(Game.DEFAULT_BAIT), int(float(Game.player.energy_time) - now), int(float(Game.player.bait_time) - now)])

	# 5. Clock forward: one rollover per date change, each pays glow + guaranteed pearl
	_fresh()
	Game.player.owned = {"anthias01": 3}
	Game.player.tank = {"anthias01": 3}
	var pearls_from_clock := 0
	for day in 5:
		Game.player.food_purchased = ["food01"]
		Game.player.current_food = "food01"
		Game.add_coins(-20)
		Game.record_feed("food01")
		Game.player.last_feed_check = float(Game.player.last_feed_check) - 86400.0  # = player moved the clock forward a day
		if Game.check_day_rollover() and Game.player.daily_pearl:
			pearls_from_clock += 1
	print("AUDIT 5 forward clock jumps: %d rollovers with a guaranteed daily pearl" % pearls_from_clock)

	# 6. Glow farming by moving fish between storage and tank
	_fresh()
	Game.player.owned = {"anthias01": 4}
	Game.player.tank = {"anthias01": 2}
	Game.player.food_fed = ["food01"]
	Game.player.last_feed_check = now - 86400.0 * 2
	Game.check_day_rollover()
	var g0 := Game.glowing_count()
	Game.remove_from_tank("anthias01")
	Game.add_to_tank("anthias01")
	Game.add_to_tank("anthias01")
	Game.add_to_tank("anthias01")
	var g1 := Game.glowing_count()
	var t1 := Game.in_tank("anthias01")
	Game.sell_fish("anthias01")  # storage is empty now, so this sells a tank copy
	print("AUDIT glow farming: glowing %d at rollover, %d after out/in shuffle (tank %d of which %d glow), %d after selling a tank copy" % [g0, g1, t1, g1, Game.glowing_count()])
	# Daily pearl stranded when every glowing fish leaves the tank
	Game.clear_tank()
	print("AUDIT daily_pearl flag %s with %d glowing fish left: pearl unclaimable until the next rollover" % [Game.player.daily_pearl, Game.glowing_count()])

	# 7. Achievement / collection double award
	_fresh()
	Game.player.lifetime.common = 1000
	Game.player.fish_sold = 1000
	var coins0 := int(Game.player.coins)
	var awarded := 0
	for i in 200:
		var ev := Game.next_event("shop")
		if ev.is_empty():
			break
		awarded += 1
	var again := Game.next_event("shop")
	var ids: Array = Game.player.achievements
	var uniq := {}
	for id in ids:
		uniq[id] = true
	print("AUDIT achievements: %d awarded, %d unique ids, second pass empty=%s, coins %+d" % [awarded, uniq.size(), again.is_empty(), int(Game.player.coins) - coins0])
	get_tree().quit()

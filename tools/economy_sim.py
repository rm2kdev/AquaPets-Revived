#!/usr/bin/env python3
"""Aqua Pets Revived economy simulator (stdlib only).

Models a casual free player (no IAP) against the real port data in godot/data/*.json
and reports when each permanent shop item gets bought, under:

  * original  - the 1.3.22 rules as ported (no currency shop, IAP removed)
  * proposed  - the same rules plus the knobs in godot/data/economy.json

Usage:
  python3 tools/economy_sim.py                 # both, 3 sessions/day, 20 seeds
  python3 tools/economy_sim.py --sessions 2 --casts 15 --seeds 40 --days 365
  python3 tools/economy_sim.py --economy path/to/economy.json --only proposed
  python3 tools/economy_sim.py --markdown      # tables for godot/docs/economy.md

Assumptions (see godot/docs/economy.md for the reasoning):
  * Sessions at 08:00, 13:00 and 20:00 (3/day) or 08:00/20:00 (2/day). Each session
    makes at most --casts casts (about 5 minutes of play), limited by energy and bait.
  * Energy and the free black bug regenerate 1 per 5 minutes between sessions, capped
    at max energy (level + 30) and 10 bugs, exactly like PlayerData.
  * 80% of hooked fish are landed (pull meter); throw grades PERFECT/EXCELLENT/GREAT/GOOD
    with 25/30/25/20%. The rarity roll and loot pick are GameMainMenuActivity.c().
  * The player feeds the tank once a day with the food that maximises next-day income,
    taps every glowing fish the next morning, sells duplicate fish not in the tank,
    keeps one of each species, never spends pearls on energy refills.
  * Shopping (default --strategy coinfirst): tank upgrades first, then coin items in price
    order, then pearl items (bought with pearls, or coins through the exchange within
    exchange.daily_buy_limit pearls a day); level gates respected, saves up rather than
    skipping ahead. --strategy price sorts everything by coin-equivalent price instead.
    Coin bait is bought only when the free bugs run out and coins are spare.
  * Saves one tank PHOTO a day (the offline "Shared Tank" achievements).
"""
from __future__ import annotations

import argparse
import copy
import json
import random
import statistics
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
DATA = ROOT / "godot" / "data"
RARITIES = ["common", "uncommon", "rare", "legendary"]
XP_TABLE = [5, 5, 15, 25, 25, 25, 30, 30, 40, 100]
REGEN_MIN = 5
DEFAULT_BAIT = "bait_icon_bug01"
DEFAULT_ROD = "rod_icon_wood"

# The original 1.3.22 economy expressed in economy.json terms (no currency shop).
ORIGINAL = {
	"start": {"coins": 0, "pearls": 5},
	"sell_values": {"common": 1, "uncommon": 5, "rare": 25, "legendary": 75, "gift": 0},
	"glow_multiplier": 1.0,
	"daily_pearl": {"min_chance": 0.0, "amount_bonus": 0},
	"level_up": {"pearls": 0, "milestone_every": 0, "milestone_pearls": 0, "coins_per_level": 0},
	"catch_pearls": {"common": 0.0, "uncommon": 0.0, "rare": 0.0, "legendary": 0.0},
	"exchange": {"enabled": False, "coins_per_pearl": 0, "coins_per_pearl_sold": 0, "daily_buy_limit": 0},
	"energy_refill_pearls": 1,
	"_photo_shares": False,  # the port's offline Shared Tank (PHOTO once a day); the original posted online
}


def load(name: str):
	return json.loads((DATA / f"{name}.json").read_text())


def merge_economy(base: dict, data: dict) -> dict:
	"""Same as Game.load_economy: one level deep, so a partial section keeps the other keys."""
	eco = copy.deepcopy(base)
	for k, v in data.items():
		if k.startswith("_"):
			continue
		if isinstance(eco.get(k), dict) and isinstance(v, dict):
			eco[k].update(copy.deepcopy(v))
		else:
			eco[k] = copy.deepcopy(v)
	return eco


def xp_needed(level: int) -> int:
	return XP_TABLE[level] if level < len(XP_TABLE) else max(100, (level // 10) * 100)


class Data:
	def __init__(self) -> None:
		self.fish = load("fish")
		self.food = load("food")
		self.rods = load("rods")
		self.baits = load("baits")
		self.loot = load("loot")
		self.tanks = load("tanks")
		self.ach = sorted(load("achievements").values(), key=lambda a: a["order"])
		self.cats = list(load("categories").values())
		self.pools = {}
		for rid, r in self.rods.items():
			table = self.loot[r["loot"]["morning"][0]["id"].strip()]
			pool = {k: [] for k in RARITIES}
			for fid in table:
				f = self.fish.get(fid)
				if f and f["rarity"].lower() in pool:
					pool[f["rarity"].lower()].append(fid)
			self.pools[rid] = pool
		# Permanent shop items: (id, kind, cost, currency, level)
		self.items = []
		for r in self.rods.values():
			if r["cost"] > 0:
				self.items.append((r["id"], "rod", r["cost"], r["currency"], r["level"]))
		for t in self.tanks.values():
			if t["type"] == "background" and t["cost"] > 0:
				self.items.append((t["id"], "background", t["cost"], t["currency"], t["level"]))
			elif t["type"] == "tank_upgrade":
				self.items.append((t["id"], "upgrade", t["cost"], t["currency"], t["level"]))


class Player:
	def __init__(self, eco: dict) -> None:
		self.coins = eco["start"]["coins"]
		self.pearls = eco["start"]["pearls"]
		self.level = 0
		self.xp = 0
		self.energy = 30
		self.bait = {DEFAULT_BAIT: 10}
		self.rods = [DEFAULT_ROD]
		self.rod = DEFAULT_ROD
		self.owned = {}
		self.tank = {}
		self.unlocked = {}
		self.max_tank = 20
		self.items = set()
		self.lifetime = {k: 0 for k in RARITIES}
		self.sold = 0
		self.bgs = 0
		self.ups = 0
		self.achievements = set()
		self.collections = set()
		self.fed_yesterday = None
		self.photos = 0
		self.earned = {"coins": 0, "pearls": 0}
		self.src = {}

	def max_energy(self) -> int:
		return self.level + 30

	def tank_size(self, d: Data) -> int:
		return sum(d.fish[i]["size"] * n for i, n in self.tank.items())


class Sim:
	def __init__(self, d: Data, eco: dict, rng: random.Random, sessions: int, casts: int, strategy: str = "coinfirst") -> None:
		self.d, self.eco, self.rng = d, eco, rng
		self.strategy = strategy
		self.ex_day = -1
		self.ex_today = 0
		self.p = Player(eco)
		self.casts = casts
		self.hours = [8, 20] if sessions == 2 else [8, 13, 20] if sessions == 3 else [8, 11, 14, 17, 20][:sessions]
		self.bought = {}
		self.level_day = {}

	# ------------------------------------------------------------- currency
	def gain(self, kind: str, n: int, src: str) -> None:
		if n <= 0:
			return
		p = self.p
		if kind == "pearls":
			p.pearls += n
		else:
			p.coins += n
		p.earned[kind] += n
		key = f"{kind}:{src}"
		p.src[key] = p.src.get(key, 0) + n

	def spend(self, n: int, src: str) -> None:
		"""Coin sinks (food, bait) recorded as negative sources so the report shows them."""
		self.p.coins -= n
		key = f"coins:-{src}"
		self.p.src[key] = self.p.src.get(key, 0) + n

	# ------------------------------------------------------------- achievements
	def _progress(self, a: dict, tot: dict, dis: dict) -> int:
		p = self.p
		act = a["action"]
		if act.startswith("catch_") and act.endswith("_fish") and act[6:-5] in RARITIES:
			return p.lifetime[act[6:-5]]
		return {
			"catch_different_fish": len(p.unlocked),
			"catch_fish_type_total": tot.get(a["type"], 0),
			"catch_fish_type_distinct": dis.get(a["type"], 0),
			"sell_any_fish": p.sold,
			"buy_rod": len(p.rods),
			"buy_tank_background": p.bgs,
			"buy_tank_upgrade": p.ups,
			"share_tank_facebook": p.photos,  # offline: one tank PHOTO a day
		}.get(act, -1)

	def check_events(self) -> None:
		p, d = self.p, self.d
		for c in d.cats:
			if c["id"] not in p.collections and all(p.owned.get(r["id"], 0) >= r["count"] for r in c["fish"]):
				p.collections.add(c["id"])
				self.gain(c["rewardType"], c["reward"], "collections")
		tot, dis = {}, {}
		for fid, n in p.unlocked.items():
			for t in d.fish[fid]["tags"]:
				tot[t] = tot.get(t, 0) + n
				dis[t] = dis.get(t, 0) + 1
		for a in d.ach:
			if a["id"] in p.achievements:
				continue
			pr = self._progress(a, tot, dis)
			if pr >= 0 and pr >= a["quantity"]:
				p.achievements.add(a["id"])
				self.gain(a["rewardType"], a["reward"], "achievements")

	def level_up(self, day: int) -> None:
		p, lu = self.p, self.eco["level_up"]
		while p.level < 99 and p.xp >= xp_needed(p.level):
			p.xp = 0  # excess XP discarded (aF)
			p.level += 1
			p.energy = p.max_energy()
			self.level_day.setdefault(p.level + 1, day)
			self.gain("pearls", lu.get("pearls", 0), "level_up")
			every = lu.get("milestone_every", 0)
			if every and (p.level + 1) % every == 0:
				self.gain("pearls", lu.get("milestone_pearls", 0), "level_up")
			self.gain("coins", lu.get("coins_per_level", 0) * (p.level + 1), "level_up")

	# ------------------------------------------------------------- fishing
	def pick_bait(self) -> str | None:
		p, d = self.p, self.d
		owned = [b for b, n in p.bait.items() if n > 0 and b != DEFAULT_BAIT]
		if owned:
			return max(owned, key=lambda b: d.baits[b]["rates"][2] * 10 + d.baits[b]["rates"][1])
		if p.bait.get(DEFAULT_BAIT, 0) > 0:
			return DEFAULT_BAIT
		# Out of free bugs: buy the best coin bait for the level if coins are spare.
		coin_baits = [b for b in d.baits.values() if b["currency"] == "coins" and b["quantity"] > 0
			and b["level"] <= p.level + 1]
		if not coin_baits:
			return None
		b = max(coin_baits, key=lambda x: x["level"])
		if p.coins >= b["cost"] + self.bait_reserve():
			self.spend(b["cost"], "bait")
			p.bait[b["id"]] = p.bait.get(b["id"], 0) + b["quantity"]
			return b["id"]
		return None

	def reserve(self) -> int:
		return 100

	def bait_reserve(self) -> int:
		"""Coin bait is a luxury: only once the next wanted coin item is already covered."""
		coin_items = [c[2] for c in self.candidates() if c[3] == "coins"]
		return self.reserve() + (min(coin_items) if coin_items else 0)

	def roll(self, bait: str, bonus: int) -> str:
		r = self.d.baits[bait]["rates"]
		c1, c2, c3 = r[0], r[0] + r[1], r[0] + r[1] + r[2]
		roll = self.rng.randrange(max(sum(r), 1)) + bonus
		if roll < c1:
			rar = "common"
		elif roll < c2 or r[2] == 0:
			rar = "uncommon"
		elif roll < c3 or r[3] == 0:
			rar = "rare"
		else:
			rar = "legendary"
		if rar == "legendary" and r[3] <= 0:
			rar = "rare"
		if rar == "rare" and r[2] <= 0:
			rar = "uncommon"
		if rar == "uncommon" and r[1] <= 0:
			rar = "common"
		return rar

	def cast(self, day: int) -> bool:
		p, d, rng = self.p, self.d, self.rng
		if p.energy <= 0:
			return False
		bait = self.pick_bait()
		if bait is None:
			return False
		p.bait[bait] -= 1
		p.energy -= 1
		m = d.rods[p.rod]["maxBonus"]
		g = rng.random()
		bonus = m if g < 0.25 else (m * 2) // 3 if g < 0.55 else m // 3 if g < 0.8 else 0
		rar = self.roll(bait, bonus)
		if rng.random() >= 0.8:
			return True  # got away: bait and energy already spent
		pool = d.pools[p.rod]
		idx = RARITIES.index(rar)
		while idx >= 0 and not pool[RARITIES[idx]]:
			idx -= 1
		fid = rng.choice(pool[RARITIES[idx]]) if idx >= 0 else "anthias01"
		rar = d.fish[fid]["rarity"].lower()
		p.owned[fid] = p.owned.get(fid, 0) + 1
		p.unlocked[fid] = p.unlocked.get(fid, 0) + 1
		p.lifetime[rar] += 1
		p.xp += RARITIES.index(rar) + 1
		if p.tank_size(d) + d.fish[fid]["size"] <= p.max_tank:
			p.tank[fid] = p.tank.get(fid, 0) + 1
		chance = self.eco["catch_pearls"].get(rar, 0.0)
		if chance > 0 and rng.random() < chance:
			self.gain("pearls", 1, "catch_drop")
		self.level_up(day)
		self.check_events()
		return True

	# ------------------------------------------------------------- tank
	def expected_glow(self, food_id: str) -> float:
		d, f = self.d, self.d.food[food_id]
		total = 0.0
		for fid, n in self.p.tank.items():
			fish = d.fish[fid]
			if food_id in fish["eats"]:
				base = (f["minSpecial"] + f["maxSpecial"]) / 2
			else:
				base = (f["minNormal"] + f["maxNormal"]) / 2
			total += base * fish["size"] * n
		return total * self.eco["glow_multiplier"]

	def pearl_value(self) -> float:
		"""Coins a player would pay for a pearl (half the exchange price; 25 without an exchange)."""
		rate = self.eco["exchange"].get("coins_per_pearl", 0) or 50
		return rate / 2.0

	def feed(self) -> None:
		p, d = self.p, self.d
		if not p.tank:
			return
		dp = self.eco["daily_pearl"]
		best, best_net = None, 0.0
		for fid, f in d.food.items():
			if f["cost"] > p.coins:
				continue
			chance = max(f.get("pearlChance", 0.25), dp.get("min_chance", 0.0))
			pearl = chance * (f.get("pearlAmount", 1) + dp.get("amount_bonus", 0)) * self.pearl_value()
			net = self.expected_glow(fid) + pearl - f["cost"]
			if net > best_net:
				best, best_net = fid, net
		if best:
			self.spend(d.food[best]["cost"], "food")
			p.fed_yesterday = best

	def collect_glow(self) -> None:
		p, d, rng = self.p, self.d, self.rng
		food_id = p.fed_yesterday
		p.fed_yesterday = None
		if not food_id or not p.tank:
			return
		f = d.food[food_id]
		k = self.eco["glow_multiplier"]
		dp = self.eco["daily_pearl"]
		chance = max(f.get("pearlChance", 0.25), dp.get("min_chance", 0.0))
		pearl = rng.random() < chance
		fishes = [fid for fid, n in p.tank.items() for _ in range(n)]
		if pearl and fishes:
			# The pearl fish pays its pearl instead of coins (tank_screen._collect, TSC:966-996).
			fishes.pop(rng.randrange(len(fishes)))
			self.gain("pearls", f.get("pearlAmount", 1) + dp.get("amount_bonus", 0), "daily_pearl")
		coins = 0
		for fid in fishes:
			fish = d.fish[fid]
			if food_id in fish["eats"]:
				base = rng.randint(f["minSpecial"], f["maxSpecial"])
			else:
				base = rng.randint(f["minNormal"], f["maxNormal"])
			coins += int(round(base * fish["size"] * k))
		self.gain("coins", coins, "tank_glow")

	def sell_duplicates(self) -> None:
		p, d = self.p, self.d
		sv = self.eco["sell_values"]
		for fid in list(p.owned):
			keep = max(1, p.tank.get(fid, 0))
			extra = p.owned[fid] - keep
			if extra > 0:
				p.owned[fid] -= extra
				p.sold += extra
				self.gain("coins", sv.get(d.fish[fid]["rarity"].lower(), 0) * extra, "selling")
		self.check_events()

	# ------------------------------------------------------------- shopping
	def coin_value(self, item) -> int:
		_, _, cost, cur, _ = item
		rate = self.eco["exchange"].get("coins_per_pearl", 0) or 50
		return cost * rate if cur == "pearls" else cost

	def candidates(self):
		p, d = self.p, self.d
		out = []
		next_up = f"tank_upgrade{(p.max_tank - 20) // 5 + 1:02d}"
		for it in d.items:
			iid, kind, cost, cur, lvl = it
			if iid in self.bought or lvl > p.level + 1:
				continue
			if kind == "upgrade" and iid != next_up:
				continue
			out.append(it)
		if self.strategy == "price":
			return sorted(out, key=lambda it: (it[1] != "upgrade", self.coin_value(it), it[3] == "pearls"))
		# coinfirst: coin items before pearl items (the price order queued the 500-coin
		# equivalent pearl items in front of 1000-coin backgrounds).
		return sorted(out, key=lambda it: (it[1] != "upgrade", it[3] == "pearls", it[2] if it[3] == "coins" else self.coin_value(it)))

	def exchange_left(self, day: int) -> int:
		cap = self.eco["exchange"].get("daily_buy_limit", 0)
		if not cap:
			return 1 << 30
		if self.ex_day != day:
			return cap
		return max(0, cap - self.ex_today)

	def buy(self, it, day: int) -> None:
		p = self.p
		iid, kind, cost, cur, _ = it
		if cur == "pearls":
			p.pearls -= cost
		else:
			p.coins -= cost
		self.bought[iid] = day
		if kind == "rod":
			p.rods.append(iid)
			p.rod = iid
		elif kind == "background":
			p.bgs += 1
		else:
			p.max_tank += 5
			p.ups += 1
		self.check_events()

	def shop(self, day: int) -> None:
		p = self.p
		ex = self.eco["exchange"]
		self.day = day
		while True:
			cands = self.candidates()
			if not cands:
				return
			# Pearl items whenever the pearls are there (separate wallet).
			pearl_items = [c for c in cands if c[3] == "pearls" and c[2] <= p.pearls]
			if pearl_items:
				self.buy(pearl_items[0], day)
				continue
			it = cands[0]
			iid, kind, cost, cur, _ = it
			if cur == "coins":
				if p.coins >= cost + self.reserve():
					self.buy(it, day)
					continue
				return
			# Cheapest wanted item costs pearls: exchange coins if the shop allows it.
			need = cost - p.pearls
			rate = ex.get("coins_per_pearl", 0)
			if (ex.get("enabled") and rate > 0 and p.coins >= need * rate + self.reserve()
					and need <= self.exchange_left(day)):
				if self.ex_day != day:
					self.ex_day, self.ex_today = day, 0
				self.ex_today += need
				p.coins -= need * rate
				p.pearls += need
				p.src["pearls:exchange"] = p.src.get("pearls:exchange", 0) + need
				self.buy(it, day)
				continue
			# Otherwise keep buying coin items that are affordable while saving pearls.
			coin_items = [c for c in cands if c[3] == "coins" and c[2] + self.reserve() <= p.coins]
			if coin_items:
				self.buy(coin_items[0], day)
				continue
			return

	# ------------------------------------------------------------- day loop
	def run(self, days: int) -> None:
		p = self.p
		last_h = self.hours[-1]  # previous evening session (day 0)
		for day in range(1, days + 1):
			for si, hour in enumerate(self.hours):
				h = day * 24 + hour
				gap_min = (h - last_h) * 60
				last_h = h
				ticks = gap_min // REGEN_MIN
				p.energy = min(p.max_energy(), p.energy + ticks)
				p.bait[DEFAULT_BAIT] = min(10, p.bait.get(DEFAULT_BAIT, 0) + ticks)
				if si == 0:
					self.collect_glow()
					if self.eco.get("_photo_shares"):
						p.photos += 1  # one tank PHOTO a day
						self.check_events()
				self.shop(day)
				if si == 0:
					self.feed()
				for _ in range(self.casts):
					if not self.cast(day):
						break
				self.sell_duplicates()
				self.shop(day)
			self.days_run = day
			if len(self.bought) == len(self.d.items):
				self.done_day = day
				return
		self.done_day = None


TIERS = [
	("Starter coin (25-500c: red/blue/purple rod, Tank 25, Tranquil Pond)", lambda it: it[3] == "coins" and it[2] <= 500 and it[1] != "upgrade" and it[4] < 15 or it[0] == "tank_upgrade01"),
	("Mid coin (500-2500c: bamboo..bone rods, L10-25 backgrounds)", lambda it: it[3] == "coins" and 500 <= it[2] <= 2500 and it[4] >= 10),
	("Top coin (4000-5000c: vine rod L35, Aquatic Flowerbed L30)", lambda it: it[3] == "coins" and it[2] >= 4000),
	("Cheap pearl (2-5p: green, skeleton, snipper rods)", lambda it: it[3] == "pearls" and it[2] <= 5),
	("10-pearl rods (9)", lambda it: it[3] == "pearls" and it[2] == 10 and it[1] == "rod"),
	("10-pearl backgrounds (9)", lambda it: it[3] == "pearls" and it[2] == 10 and it[1] == "background"),
	("Tank upgrades 30-40 (10p each)", lambda it: it[1] == "upgrade" and it[3] == "pearls" and it[2] == 10),
	("Tank upgrades 45-50 (15p, 20p)", lambda it: it[1] == "upgrade" and it[3] == "pearls" and it[2] >= 15),
]


def run_many(d: Data, eco: dict, seeds: int, days: int, sessions: int, casts: int, strategy: str = "coinfirst") -> dict:
	results = []
	for s in range(seeds):
		sim = Sim(d, eco, random.Random(1000 + s), sessions, casts, strategy)
		sim.run(days)
		results.append(sim)
	return {"sims": results, "days": days}


def med(xs):
	return statistics.median(xs) if xs else None


def fmt(v, days):
	if v is None or v > days:
		return f">{days}"
	return f"{v:g}"


def summarize(name: str, d: Data, res: dict, markdown: bool) -> dict:
	sims, days = res["sims"], res["days"]
	never = days + 1
	rows = []
	for label, pred in TIERS:
		its = [it for it in d.items if pred(it)]
		firsts = [min(s.bought.get(it[0], never) for it in its) for s in sims]
		lasts = [max(s.bought.get(it[0], never) for it in its) for s in sims]
		rows.append((label, len(its), med(firsts), med(lasts)))
	done = med([s.done_day or never for s in sims])
	src = {}
	for s in sims:
		for k, v in s.p.src.items():
			src[k] = src.get(k, 0) + v / len(sims)
	lvl30 = med([s.level_day.get(30, never) for s in sims])
	lvl35 = med([s.level_day.get(35, never) for s in sims])
	if markdown:
		print(f"\n#### {name}\n")
		print("| Tier | Items | First bought (day) | All bought (day) |")
		print("|---|---|---|---|")
		for label, n, a, b in rows:
			print(f"| {label} | {n} | {fmt(a, days)} | {fmt(b, days)} |")
		print(f"| **Every permanent item** | {len(d.items)} | | **{fmt(done, days)}** |")
		print(f"\nLevel 30 reached: day {fmt(lvl30, days)}; level 35: day {fmt(lvl35, days)}.")
		print("\nAverage income by source over the run: " + ", ".join(f"{k} {v:.0f}" for k, v in sorted(src.items())))
	else:
		print(f"\n=== {name} (median of {len(sims)} seeds, horizon {days} days) ===")
		for label, n, a, b in rows:
			print(f"  {label:70s} first {fmt(a, days):>5}  all {fmt(b, days):>5}")
		print(f"  {'EVERY permanent item (' + str(len(d.items)) + ')':70s}            {fmt(done, days):>5}")
		print(f"  level 30 on day {fmt(lvl30, days)}, level 35 on day {fmt(lvl35, days)}")
		print("  income by source (avg per run): " + ", ".join(f"{k}={v:.0f}" for k, v in sorted(src.items())))
		cpd = statistics.mean(sum(s.p.lifetime.values()) / max(1, s.days_run) for s in sims)
		print(f"  landed catches per day: {cpd:.1f}")
	return {"rows": rows, "done": done}


def per_item(d: Data, res_a: dict, res_b: dict) -> None:
	days = res_a["days"]
	never = days + 1
	print("\n| Item | Price | Level | Original (day) | Proposed (day) |")
	print("|---|---|---|---|---|")
	for it in sorted(d.items, key=lambda i: (i[3] == "pearls", i[2], i[0])):
		a = med([s.bought.get(it[0], never) for s in res_a["sims"]])
		b = med([s.bought.get(it[0], never) for s in res_b["sims"]])
		print(f"| {it[0]} | {it[2]} {it[3]} | {it[4]} | {fmt(a, days)} | {fmt(b, days)} |")


def main() -> None:
	ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
	ap.add_argument("--economy", default=str(DATA / "economy.json"))
	ap.add_argument("--seeds", type=int, default=20)
	ap.add_argument("--days", type=int, default=365)
	ap.add_argument("--sessions", type=int, default=3)
	ap.add_argument("--casts", type=int, default=20, help="max casts per session")
	ap.add_argument("--only", choices=["original", "proposed"])
	ap.add_argument("--markdown", action="store_true")
	ap.add_argument("--items", action="store_true", help="per-item table (markdown)")
	ap.add_argument("--strategy", choices=["coinfirst", "price"], default="coinfirst",
		help="shopping order: coin items first (default) or everything by coin-equivalent price")
	args = ap.parse_args()
	d = Data()
	results = {}
	if args.only != "proposed":
		results["original"] = run_many(d, ORIGINAL, args.seeds, args.days, args.sessions, args.casts, args.strategy)
		summarize("Original economy (IAP removed, nothing added)", d, results["original"], args.markdown)
	if args.only != "original":
		# Like the game: the shipped economy.json over the original rules; a custom --economy
		# file is merged over the shipped one, so partial files only change what they list.
		eco = merge_economy(ORIGINAL, json.loads((DATA / "economy.json").read_text()))
		if Path(args.economy).resolve() != (DATA / "economy.json").resolve():
			eco = merge_economy(eco, json.loads(Path(args.economy).read_text()))
		eco["_photo_shares"] = True
		results["proposed"] = run_many(d, eco, args.seeds, args.days, args.sessions, args.casts, args.strategy)
		summarize("Proposed economy (godot/data/economy.json)", d, results["proposed"], args.markdown)
	if args.items and len(results) == 2:
		per_item(d, results["original"], results["proposed"])


if __name__ == "__main__":
	main()

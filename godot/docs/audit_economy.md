# Audit C: no-IAP economy sanity

Scope: `godot/data/economy.json`, its use in `godot/scripts/*.gd`, `tools/economy_sim.py`,
`godot/docs/economy.md`. Read-only audit; every finding below was reproduced in a scratch
copy of the project or by citing code. Java paths are relative to
`app/src/main/java/com/bionicpanda/aquapets/`.

## How the evidence was produced

| Tool | What it does | Where |
|---|---|---|
| `godot/tests/audit_economy.gd` | Probes run against the real `Game` autoload: exchange round trip, platinum-pellet loop funded by the exchange (2000 casts), black-bug baseline, clock moved back, clock moved forward, glow shuffle, achievement double award. Prints `AUDIT ...` lines. | Added to the repo. To run it without touching `main.gd`, copy `godot/` to a scratch folder, rename `config/name` in its `project.godot` (so `user://` and the real save are not shared), add an `--audit-economy` branch in the copy's `main.gd` that loads the script, then `perl -e 'alarm 240; exec @ARGV' godot --headless --path <copy> -- --audit-economy` |
| `audit_sim.py` | Subclasses `tools/economy_sim.py`: `faithful` (game-accurate pearl fish, feeds for the guaranteed pearl, tracks food spend), `coinfirst` (buys coin items before exchanging for pearl items), `grinder` (platinum pellets bought through the exchange, energy refilled with pearls, same 60 casts/day as everyone else). Honours a proposed `exchange.daily_buy_limit`. 10 seeds, 365 days, median. | `~/.hermes/cache/scratch/aq_audit_economy/` (scratch, pruned after 24 h idle) |
| `analytics.py` | Closed-form EV per cast for every bait, food ROI by tank size, loop break-even rates | same folder |
| `first_hour.py` | Fresh save, one cast per 15 s for 60 min, regen every 5 min | same folder |

Baseline: unmodified copy, `--run-tests` prints `RESULT: OK (0 failures)`.

## Verdict

* Every knob in `economy.json` is read by the game exactly as documented (section A).
* One P1 degenerate loop: **coins -> exchange pearls -> glowing pellets -> legendary fish ->
  coins** is strongly profitable and makes every other faucet irrelevant (finding 1). The
  docs claim there is no loop (finding 2).
* The rest of the curve is sound: a fast, generous first hour, level gates (not money) pace
  the coin catalogue, food is always worth buying, glow cannot be farmed, achievements and
  collections cannot be double awarded.
* The "Sunken Ruin day 15 -> 46" regression is a simulator shopping-order artifact, not an
  economy problem (finding 6).
* Recommended change: add `exchange.daily_buy_limit: 10` (code + json), clamp future time
  stamps, fix the docs and the simulator. All other values stay as they are.

## A. Implementation vs economy.json vs simulator (faucet / sink checklist)

| Faucet or sink | economy.json | Game code | Sim code | Match |
|---|---|---|---|---|
| Start 0 coins / 5 pearls | `start` | `game.gd:226` | `economy_sim.py:100-101` | yes |
| Sell values 1/5/25/75, gift 0 | `sell_values` | `game.gd:213-217` (unknown rarity -> legendary, as `FishDefinition.java:33-39`) | `:333-343` | yes |
| Glow reward = rand(min..max) x size x mult; special when the fish eats the priciest fed food it accepts | `glow_multiplier` | `game.gd:692-704`, original `TSC:974-1003` | `:310-327` | yes for one food per day (sim never feeds two foods) |
| Daily pearl: max(food chance, min_chance), amount + bonus | `daily_pearl` | `game.gd:424-429`, `:671-672`, `tank_screen.gd:468-474` | `:328-331` | value yes; but the pearl fish pays **no coins** in the game (`tank_screen.gd:468-478`, `TSC:966-996`) while the sim pays both (finding 8) |
| Level-up: +1 pearl, +5 every 10th shown level, +10 x shown level coins | `level_up` | `game.gd:407-412`, `:805-823` | `:187-198` | yes |
| Catch pearl drop 5% rare / 20% legendary, only on a landed fish | `catch_pearls` | `game.gd:416-421`, `fishing_screen.gd:648` | `:275-277` | yes |
| Exchange buy 50 / sell 25, packs 1/5/10/25 | `exchange` | `game.gd:362-403`, `shops.gd:87-138` | `:401-409` (buys exactly the shortfall) | yes |
| Energy refill 1 pearl | `energy_refill_pearls` | `game.gd:356-357`, `fishing_screen.gd:481-505` | never used | sim has no refill strategy (finding 1) |
| Food bought daily (purchases reset at rollover), feeding needed for glow | n/a (`food.json`) | `game.gd:659-674` (`food_purchased = []`), `shops.gd:386-413` | `:295-308` subtracts the cost | yes, food cost **is** modelled (about 5,800 coins over the run, just not printed: finding 9) |
| Energy and black-bug regen 1 / 300 s, caps L+30 and 10 | n/a | `game.gd:283-292`, `:451-464` | `:426-428` | yes (bait timer pauses while another bait is selected, but the stamp is not advanced, so the time is credited on switching back: net effect identical) |
| 1 bait + 1 energy per cast, spent before the bite | n/a | `fishing_screen.gd:572-577` | `:255-262` | yes |
| Rod / background / upgrade / bait prices and level gates | `rods.json`, `tanks.json`, `baits.json` | `shops.gd:36-64` (`level_req > level + 1`) | `:351-362` | yes |
| Achievements (110 pearls, 18,930 coins offline) and 9 collections | n/a | `game.gd:747-801` | `:168-185` | yes (sim checks all categories every event; the game checks the last caught fish's category, equivalent because ownership only grows on a catch) |

## Findings

### 1. P1: exchange + glowing pellets is an unbounded coin and XP printer

* Godot: `game.gd:381-385` (`buy_pearls`, no limit), `shops.gd:103-112`, `fishing_screen.gd:481-491`
  (refill), `game.gd:213-217` (legendary sells for 75), `data/baits.json` (pellets 2-5 pearls per 10).
* Original: pellets could only be paid with IAP pearls (`CurrencyShopActivity.java:71`); there
  was no coin -> pearl path, so no loop.
* Observed (closed form, `analytics.py`, rod bonus 10, refill cost included):

| Bait | Cost per cast (coins at 50/pearl) | Net coins per cast at 80% / 90% / 100% landed | XP per landed cast |
|---|---|---|---|
| black bug (free) | 0 | +1.2 / +1.3 / +1.4 | 1.11 |
| spotted worm | 4.5 | -1.1 / -0.6 / -0.2 | 1.55 |
| blue glowing pellet | 11.2 | +2.5 / +4.2 / +5.9 | 2.13 |
| platinum glowing pellet | 26.2 | **+12.0 / +16.7 / +21.5** | 3.23 |

  Reproduced in Godot (`audit_economy.gd`, real `Game.pick_fish`, `sell_fish`, `buy_pearls`,
  `catch_pearl_drop`): 2000 platinum casts starting from 1000 coins and 0 pearls, every pearl
  bought at the exchange: **+23,186 / +32,390 / +41,536 coins of net worth** at 80/90/100%
  landed (+11.6 / +16.2 / +20.8 per cast) versus +2,579 for 2000 black-bug casts. Landing a
  legendary is easy: the pull window is the top 15 degrees of an eased ping-pong meter,
  about 0.37 x 750 ms around the slow turnaround (`fishing_screen.gd:384-390, 611-626, 636`).
  Break-even exchange price for the loop is 77 / 89 / 101 coins per pearl.
* Observed (simulation, same 3 sessions x 20 casts per day for everyone):

| Strategy | All 41 permanent items | Level 35 | Coins from selling | Glow coins |
|---|---|---|---|---|
| faithful (normal player) | day 132 | day 127.5 | 6,264 | 19,765 |
| grinder (pellets via exchange) | **day 29** | day 29 | 49,328 | 4,443 |

  First hour (`first_hour.py`, 20 seeds): a normal player reaches level 5 with red/blue/green/
  skeleton/sniper rods and Tank 25; the grinder reaches level 10 and already owns every tank
  upgrade and several 10-pearl rods.
* Expected: the exchange should be a sink that converts surplus coins into pearl items at the
  IAP peg, not an investment that pays back more than it costs.
* Proposed fix (keeps every original price, the 50-coin peg and the 75-coin legendary):
  1. `economy.json`: `"exchange": {..., "daily_buy_limit": 10}` (pearls per local day, 0 = no cap).
  2. `game.gd` (prototype verified in the scratch copy):
     ```gdscript
     # new_player(): add
     "exchange_day": "", "exchange_today": 0,
     # _normalise(): add "exchange_today" to the int list

     ## Pearls the exchange will still sell today (exchange.daily_buy_limit, 0 = no cap).
     func exchange_buy_left() -> int:
     	var cap := int(eco("exchange", "daily_buy_limit", 0))
     	if cap <= 0:
     		return 1 << 30
     	if String(player.get("exchange_day", "")) != local_date(Time.get_unix_time_from_system()):
     		return cap
     	return max(0, cap - int(player.get("exchange_today", 0)))

     func buy_pearls(n: int) -> bool:
     	if n <= 0 or not exchange_enabled() or n > exchange_buy_left() or not spend(pearls_price(n), "coins"):
     		return false
     	...
     func credit_bought_pearls(n: int) -> void:
     	var today := local_date(Time.get_unix_time_from_system())
     	if String(player.get("exchange_day", "")) != today:
     		player.exchange_day = today
     		player.exchange_today = 0
     	player.exchange_today = int(player.exchange_today) + n
     	...
     ```
  3. `shops.gd:110-112`: before `_purchase`, if `count > Game.exchange_buy_left()` show
     "SOLD OUT FOR TODAY! The exchange can sell you N more pearls today. Come back tomorrow!"
     (CRYING icon); also show "N left today" under the BUY PEARLS header and grey out packs
     above the allowance. Add an "EARN MORE" line explaining the allowance.
  4. `tests/smoke_test.gd:79` and `:169` buy 2 then 10 pearls on the same day; with a cap of
     10 the second call fails (reproduced: 2 FAILs, everything else passes). Reset
     `exchange_today = 0` before line 169 and add checks: buying past the cap fails,
     the cap resets on a new `exchange_day`.
* Evidence for the fix: the Godot probe with the cap stops after 20 platinum casts per day
  (net +456 coins at 90% landed, then "allowance used up"). Simulation with
  `daily_buy_limit 10`: faithful all items day 111.5 (Sunken Ruin day 15.5), coinfirst
  day 128 (unchanged), light player (2 x 15, coinfirst) day 170.5 (unchanged), grinder no
  longer completes early on coins (but see residual).
* Residual (by design, document it): pellet fishing remains the fastest way to level
  (3.2 XP per cast vs 1.1) and stays mildly coin-positive, so the capped grinder still hits
  level 35 on day 43.5 instead of 127. That matches the original, where pellets were the
  premium accelerator; it now costs 500 coins and about 20 extra casts per day, which also
  gives rich players a meaningful daily coin sink. A cap of 5 slows it to day 60.5. If the
  team wants pellets to be strictly break-even instead, the minimal data change is
  `sell_values.legendary` 75 -> 50 (platinum net drops to +3.8 / +7.5 / +11.3), but that
  changes a remembered original number and still is not break-even, so it is not recommended.

### 2. P1: economy.md claims there is no loop

* Godot: `godot/docs/economy.md:172` ("Selling at half price avoids any loop") and `:175`
  ("a platinum pellet cast returns about 0.15 pearls against a 0.5-pearl cost, so there is no
  farming loop"). The second sentence counts only pearl drops and ignores the 42.5-coin sell
  value of the catch (0.85 pearl at the buy rate).
* Expected: docs describe the pellet EV and the daily cap.
* Fix: replace both sentences with the table from finding 1 and the cap rationale; add
  `daily_buy_limit` to the key list in section 5.

### 3. P2: clock set backwards freezes energy and free-bait regen (and the daily tip)

* Godot: `game.gd:451-464` (`tick_regen` needs `now - stamp >= 300`), `:283-292`
  (`_load_catch_up` only acts when `n > 0`), `fishing_screen.gd:572-577` (stamps reset only at
  the cap), `game.gd:467-468` (timer shows 04:59 forever).
* Original: same arithmetic (`PlayerData.java:290-303`), so this is faithful, but the original
  feed clock was server time (`GameCanvasActivity.java:151-156, 284-290`), the port is purely
  local.
* Observed (probe): stamps 1 day in the future -> energy 0, bugs 0, "+86400 s frozen"; a
  player who undoes a clock change (or fixes a wrong device clock) gets no energy or free bait
  for that long unless a level-up refill resets the energy stamp.
* Fix (verified in the copy: "+0 s" after the fix, smoke test otherwise green):
  ```gdscript
  ## Wall clock moved backwards: pull future stamps back to now so regen never freezes.
  func _clock_guard(now: float) -> void:
  	for k in ["energy_time", "bait_time", "last_feed_check", "tip_last"]:
  		if float(player.get(k, 0.0)) > now:
  			player[k] = now
  ```
  Call it at the top of `_load_catch_up()` and `tick_regen()`.

### 4. P2: daily pearl, glow and exchange allowance can be farmed by moving the clock forward

* Godot: `game.gd:659-674` (rollover = local date of now > local date of
  `last_feed_check`), `game.gd:651-653` (`record_feed` stamps now).
* Original: `last_feed_check` came from the server (`GameCanvasActivity.java:151-156, 284-290`),
  so this was not possible.
* Observed (probe): 5 simulated forward jumps -> 5 rollovers, each with a guaranteed pearl;
  each costs one food (20 coins) and pays the whole tank's glow. The proposed
  `exchange_day` cap resets the same way.
* Expected: offline games cannot stop forward-only clock cheating; that is equivalent to
  waiting, and only hurts the cheater's own save. The back-and-forth variant (jump forward,
  collect, set back, feed, jump again) is not blocked by finding 3's guard either.
* Fix (optional, low priority): store `last_rollover_time` (never clamped) and require
  `now - last_rollover_time >= 12 * 3600` in addition to a new date in `check_day_rollover`;
  apply the same to `exchange_day`. Trade-off: an honest player who corrects a future clock
  waits until real time passes the stored value. Accept as single-player behaviour otherwise.

### 5. P2: the daily pearl is lost if every glowing fish leaves the tank

* Godot: `tank_screen.gd:199-211` (the pearl fish is picked among glowing fish only),
  `game.gd:511-522` (removing or clearing fish removes glow), `game.gd:672` (next rollover
  overwrites `daily_pearl`).
* Observed (probe): after `clear_tank()`, `daily_pearl` = true with 0 glowing fish: the pearl
  cannot be claimed until the next rollover replaces it. With `min_chance` 1.0 this pearl is
  now the main pearl faucet, so losing it matters more than in the original (25%).
* Original: same rule (`PlayerData.java:588-600`, `TSC:966`).
* Fix: when the last glowing fish is removed and `daily_pearl` is set, grant the pearl
  immediately (or move the flag to the next fish put in the tank). Simple version in
  `remove_glowing()`: `if player.daily_pearl and glowing_count() == 0: add_pearls(daily_pearl_amount(most_expensive(player.food_last_fed))); player.daily_pearl = false`.

### 6. P2 (simulator artifact, not an economy bug): "Sunken Ruin day 15 -> 46"

* Sim: `economy_sim.py:351-362` sorts every candidate by coin-equivalent price, so the 18
  ten-pearl items (500 coins each at the exchange) all queue in front of the 1000-coin
  Sunken Ruin; `economy.md:162` reports this as a regression.
* Observed: with the same economy and a player who buys coin items first (`coinfirst`),
  Sunken Ruin lands on **day 12** (original 15), Tranquil Pond day 4 (original 5), Sporty
  Seas day 27.5 (original 29.5), and completion is unchanged (128.5 vs 132). With
  `daily_buy_limit 10` even the default strategy buys Sunken Ruin on day 15.5.
* Fix: no economy change needed. Update `economy.md:162-164` and make the sim's default
  shopper coin-first (keep the current order as `--strategy price`).

### 7. P2: simulator merges a custom `--economy` file shallowly

* Sim: `economy_sim.py:542-543` does `eco = dict(ORIGINAL); eco.update(file)`; the game
  merges one level deep (`game.gd:192-200`).
* Observed: `--economy partial.json` with `{"sell_values": {"legendary": 50}}` drops every
  other sell value to 0 and every other proposed knob (output has no `coins:selling` line at
  all, completion > 365). `economy.md:194` tells people to use exactly this workflow.
* Fix: merge like `Game.load_economy` (deep-merge one level over the *shipped*
  `economy.json`, not over `ORIGINAL`, when `--economy` is given), and use `copy.deepcopy`.

### 8. P2: simulator pays the pearl fish twice

* Sim: `economy_sim.py:319-331` pays glow coins for every fish and the daily pearl.
* Game: the pearl fish pays the pearl instead of its coins (`tank_screen.gd:468-478`,
  `TSC:966-996`).
* Observed: small, 19,909 -> 19,765 glow coins over the run.
* Fix: drop one random fish's glow when the pearl is paid (as in `audit_sim.py Faithful.collect_glow`).

### 9. P2: simulator feeding rule ignores the guaranteed pearl and hides food spend

* Sim: `economy_sim.py:295-308` feeds only when expected glow minus cost is > 0, so on early
  days with a small tank it skips feeding and forfeits the guaranteed pearl; food spend is
  subtracted from coins but never printed.
* Observed: daily pearls 124 (base) vs 131 (faithful, values the pearl at half the exchange
  rate); food spend about 5,800 coins over the run, about 23% of glow income.
* Fix: add `chance x coins_per_pearl` (or half of it) to the feeding net; record
  `coins:-food` and `coins:-bait` in `p.src` so the report shows sinks.

### 10. P2: the existing safety check only covers direct buy/sell arbitrage

* Godot: `tests/smoke_test.gd:66-68` checks `coins_per_pearl_sold < coins_per_pearl` only.
* Fix: add a pellet-loop check, e.g. for the platinum pellet with landing 1.0,
  `2 x daily_buy_limit x (EV_sell + EV_pearls x rate) - daily_buy_limit x rate` must stay
  below a stated daily budget (about 700 coins), or simply assert `daily_buy_limit > 0`.
  `godot/tests/audit_economy.gd` can be wired in as an optional `--audit-economy` flag.

### 11. P2 (observation): late-game pearls pile up and the "sell pearls" row is never the best use

* Observed: the faithful player finishes the pearl catalogue around day 40 and ends the run
  with 126-137 unspent pearls (5 seeds) while coins are the bottleneck for the level-gated
  coin items. Selling pearls returns 25 coins, but a platinum pellet returns about 80 coins
  per pearl (finding 1), so the SELL rows are only for players who do not fish legendaries.
* Expected and fine: the remaining pearl sink is pellets for legendaries, the 532-species
  fishopedia (only about 170 caught by day 130) and the legendary/collection achievements,
  which is what the original late game was. No change; mention it in the "EARN MORE" tips.

### 12. P2 (observation): energy refills are pointless without bought bait

* Godot: `fishing_screen.gd:481-505`; black bugs cap at 10 and regenerate at the same rate as
  energy (`game.gd:14-15`), while energy caps at level + 30.
* Observed: a free-bait player always runs out of bugs before energy, so the 1-pearl refill
  only matters with coin bait (break-even or negative per cast, table in finding 1) or
  pellets. Same as the original. No change needed.

## B. Exploit hunt: verified clean

| Suspected loop | Result | Evidence |
|---|---|---|
| Exchange buy/sell arbitrage | Loses 25 coins per pearl (1000 -> 750 for 10 pearls) | probe |
| Sell and recatch fish | No buy-back; `fish_sold`, `lifetime`, `unlocked` only grow; collections are flagged once | `game.gd:526-548`, `:796-801` |
| Glow farming by moving fish storage <-> tank | Not possible: glow is snapshotted per species at rollover and decremented on removal; re-added fish never glow (probe: 2 glowing -> 1 after an out/in shuffle with 4 in the tank) | `game.gd:511-517, 670`, `tank_screen.gd:199-210` |
| Tapping the same glowing fish twice / re-entering the tank | `_collect` clears `glowing`, `remove_glowing` persists it, save after each tap | `tank_screen.gd:465-481` |
| Achievement / collection double award | 10 awarded, 10 unique ids, a second pass returns nothing | probe, `game.gd:796-830` |
| Daily pearl twice per day | `daily_pearl` cleared on claim; one rollover per date (clock aside, finding 4) | `tank_screen.gd:468-473`, `game.gd:659-674` |
| Level-up reward repeat | XP reset to 0 before the reward | `game.gd:805-823` |
| Coin bait arbitrage | Break-even or negative (finding 1 table) | `analytics.py` |

## C. Curve judgement

* **First hour** (60 min, cast every 15 s): level 5, about 315 coins in hand after buying
  red/blue rods, Tank 25 and the three cheap pearl rods; about 1,100 coins come from early
  achievements. Generous and readable, same shape as the original.
* **First day**: red, blue, green, skeleton, sniper rods and Tank 25 on day 1; Tranquil Pond
  day 4 (coin-first player).
* **Mid game** (days 10-60): coin items arrive within days of their level gate; the exchange
  turns the 18 ten-pearl items from "never" (original) into one every couple of days.
* **Late game** (day 110-130): the level-35 vine rod gates completion, as in the original
  (day 125). Afterwards coins have only food, bait and (with the cap) 500 coins/day of
  exchange as sinks, which is a reasonable "rich player" outlet feeding the legendary hunt.
* **Food ROI** (net coins per day, tank filled to S size units):

| Food | Cost | S=20 | S=25 | S=35 | S=50 | S=50, all fish eat it |
|---|---|---|---|---|---|---|
| Basic Food Pellet | 20 | +20 | +30 | +50 | +80 | +80 |
| Fancy Treats | 30 | +20 | +32 | +58 | +95 | +95 |
| Organic Morsels | 40 | +20 | +35 | +65 | +110 | +110 |
| 14 special foods (Marimo...) | 45 | +15 | +30 | +60 | +105 | +205 |

  No food is a net loss once the tank holds about 10 size units, and the guaranteed pearl
  (worth 25-50 coins) makes feeding right from day 1 worthwhile. The cheapest food is best
  only at Tank 20; bigger tanks reward pricier food, and special foods win when the tank is
  stocked with fish that eat them. The food ladder is a real choice; keep it.
* **Nothing unreachable**: every rod's loot table contains legendaries; legendary
  achievements and the Music/Plant/Bionic Panda collections need pellets or pearl rods,
  which the exchange and daily pearl make reachable.

## D. Recommended economy.json

Only one new key; every existing value stays (verified by the runs above).

```json
"exchange": {"enabled": true, "coins_per_pearl": 50, "coins_per_pearl_sold": 25,
             "packs": [1, 5, 10, 25], "daily_buy_limit": 10}
```

| Run (10 seeds, 365 days) | Current | With `daily_buy_limit 10` |
|---|---|---|
| faithful 3 x 20: all items / Sunken Ruin / Tank 50 | 132 / 47 / 14 | 111.5 / 15.5 / 110.5 |
| coinfirst 3 x 20: all items / Sunken Ruin / Tank 50 | 128.5 / 12 / 74.5 | 128 / 12 / 74 |
| coinfirst 2 x 15 (light player): all items / Sunken Ruin | 170.5 / 17.5 | 170.5 / 17.5 |
| grinder 3 x 20: all items / level 35 | 29 / 29 | coin-bound loop removed; level 35 day 43.5 (residual, finding 1) |

Code changes to go with it: finding 1 (cap + UI + tests), finding 3 (`_clock_guard`),
finding 5 (stranded daily pearl), and the simulator fixes in findings 6-9.


## Resolution

Applied in `godot/` and `tools/economy_sim.py` (December 2026). `docs/economy.md` was
rewritten from section 3 on with the re-run simulation (faithful 3 x 20: every item day 118,
lighter 2 x 15: day 157, `--strategy price`: day 124).

| # | Status | Fix |
|---|---|---|
| 1 (P1) | FIXED | `exchange.daily_buy_limit: 10` (economy.json; `ORIGINAL_ECONOMY` default 0 = no cap). `Game.exchange_buy_left()`, `buy_pearls` refuses past the cap, `credit_bought_pearls` tracks `exchange_day` / `exchange_today`. The exchange shows "N pearls left to buy today (10 a day)", hides packs above the cap, greys out packs above what is left and answers "SOLD OUT FOR TODAY!"; the purchase re-checks the allowance before paying. EARN MORE explains the allowance. Smoke test: buy 10 ok, 11th refused, new day resets, and the pre-existing 10-pearl purchase resets `exchange_today` first. |
| 2 (P1) | FIXED | economy.md: the "no loop" sentences are replaced by the pellet EV table and the cap rationale; `daily_buy_limit` added to the key list. |
| 3 | FIXED | `Game._clock_guard` in `tick_regen` and `_load_catch_up`. |
| 4 | WONTFIX | Forward clock changes are accepted in an offline game (they only fast-forward the player's own save); documented in README and economy.md. |
| 5 | FIXED | `_grant_stranded_pearl()`: when the last glowing fish leaves the tank (move, sell, EMPTY TANK) with `daily_pearl` set, the pearl is paid at once. |
| 6 | FIXED | Simulator default shopper is coin-first; the old order is `--strategy price`. economy.md no longer reports the Sunken Ruin regression. |
| 7 | FIXED | `merge_economy` (deep copy, one level, like `Game.load_economy`); `--economy` merges over the shipped economy.json. |
| 8 | FIXED | The pearl fish pays its pearl instead of its glow coins in the simulator. |
| 9 | FIXED | Feeding values the daily pearl at half the exchange price; `coins:-food` and `coins:-bait` are reported. |
| 10 | FIXED | Smoke test asserts `daily_buy_limit == 10` and that the capped platinum-pellet loop stays under 700 coins a day. |
| 11 | FIXED | EARN MORE now notes that glowing pellets for legendaries are the best use of spare pearls (observation, no economy change). |
| 12 | n/a | Observation; no change needed. |

The simulator also models the new PHOTO "Shared Tank" goals (one photo a day, proposed
economy only), which add 32 achievement pearls over the first 20 days.

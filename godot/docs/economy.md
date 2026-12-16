# Aqua Pets Revived: free-to-play economy

The port has no microtransactions. This document lists what the original 1.3.22 economy
paid out and charged, what the real-money currency shop sold, what a free player could
afford without it, and the small set of in-game changes that replace it.

All tunable numbers live in `godot/data/economy.json` (loaded by `Game.load_economy`).
Missing keys fall back to `Game.ORIGINAL_ECONOMY`, which is the original rules with the
currency shop removed. The simulation is `tools/economy_sim.py`.

Java paths are relative to `app/src/main/java/com/bionicpanda/aquapets/`. Abbreviations:
CSA = `activity/CurrencyShopActivity.java`, GMM = `activity/GameMainMenuActivity.java`,
PD = `game/PlayerData.java`, TSC = `game/TankSceneController.java`,
GCA = `activity/GameCanvasActivity.java`, RSA = `activity/RodShopActivity.java`.

## 1. The original currency shop (removed)

`CSA:71` holds three parallel arrays: USD price, amount, Google Play SKU. `CSA:72` maps each
row to its label (`strings.xml:54-60`). Rows 0-3 are pearls, 4-6 are coins (`CSA:189-194`).
Purchases are granted in `CSA:105-140` (Google IAB consume callback) and `CSA:546-579`
(Amazon). Kindle SKUs: `strings.xml:506`.

| Row | Pack | USD | Label | Google SKU | Kindle SKU | Per dollar |
|---|---|---|---|---|---|---|
| 0 | 175 pearls | 24.99 | BEST DEAL | pearls_001 | bpg_ap_pearls_175 | 7.0 pearls |
| 1 | 120 pearls | 19.99 | GREAT DEAL | pearls_0020 | bpg_ap_pearls_120 | 6.0 pearls |
| 2 | 24 pearls | 4.99 | GOOD DEAL | pearls_003 | bpg_ap_pearls_24 | 4.8 pearls |
| 3 | 4 pearls | 0.99 | | pearls_005 | bpg_ap_pearls_4 | 4.0 pearls |
| 4 | 6000 coins | 19.99 | BEST DEAL | coins_001 | bpg_ap_coins_6000 | 300 coins |
| 5 | 1200 coins | 4.99 | GOOD DEAL | coins_002 | bpg_ap_coins_1200 | 240 coins |
| 6 | 200 coins | 0.99 | | coins_004 | bpg_ap_coins_200 | 202 coins |

The packs peg **1 pearl = 50 coins**: 4 pearls and 200 coins both cost 0.99, and 120 pearls
and 6000 coins both cost 19.99.

Free-currency offers on the same screen (all online, all removed):

| Offer | What it did | Cite |
|---|---|---|
| "GET FREE PEARLS" (Tapjoy offerwall) | Opened `TapjoyConnect.showOffers()`; pearls were credited later by the server as `TapjoyPearlEvent`s and announced in dialog 11 "YOU'VE GOT PEARLS" | CSA:185, 205-209, 325-334; GMM:838-842, 2480; strings.xml:63, 279-280 |
| Tapjoy action at level 2 | `actionComplete(...)` on the first level-up (advertiser payout, no reward in game) | GMM:2041-2044 |
| "GET VIP FREE PEARLS" (nGage) | `nGage.showAchievements()`; `nGageReward(n)` added n pearls | CSA:186, 337, 681-686; strings.xml:62, 66-67 |

Entry points that opened the shop: the main-screen currency bar (GMM:1597-1598), dialog 14
"You do not have enough pearls! / Get more pearls!" on dismiss (GMM:2120-2122, 2522), and
every shop's currency bar and "not enough" dialog (e.g. RSA:250-262; BaitShopActivity:256,
279; TankShopActivity:379, 399; ManageTankActivity:295).

## 2. Faucets and sinks in the original (offline)

### Faucets

| Source | Coins | Pearls | Cite |
|---|---|---|---|
| New player | 0 | 5 | PD:436-437 |
| Selling a fish | common 1, uncommon 5, rare 25, legendary 75 | | game/FishDefinition.java:34-38, PD:940-951 |
| Tapping a glowing (fed yesterday) fish | food Normal/Special range x fish size (1-5) | | TSC:974-1003 |
| Daily pearl fish | | 1, with chance 25% (basic foods) or 27% (others) per fed day | TSC:966-972, GCA:265-273, res/xml/food.xml:30-32 |
| Player achievements (152 offline) | 18,930 total | 110 total | GMM:2091-2103, res/xml/achievements.xml |
| Collections (9) | 300 total | 54 total | GMM:2079-2085, res/xml/fishcategorylist.xml |
| Fishing, level-ups | none (level-up only refills energy) | none | GMM:1814-1828, 2028-2071 |

Many achievement and collection pearls are far away or locked: legendary fish can only be
rolled with pearl baits (baits.xml rates), and Music/Plant/Bionic Panda collections need
pearl rods (their fish are only in those loot tables).

### Sinks

| Sink | Price | Cite |
|---|---|---|
| Coin rods (8): red 25, blue 100, purple 250, bamboo 500, spoon 750, snowflake 1000, bone 1500, vine 4000 | 8,125 coins | res/xml/rods.xml |
| Coin backgrounds (6): 500, 1000, 1500, 2000, 2500, 5000 | 12,500 coins | res/xml/tankstore.xml |
| Tank upgrade to 25 | 500 coins | tankstore.xml |
| Pearl rods (12): 9 x 10, skeleton 5, sniper 5, green 2 | 102 pearls | rods.xml |
| Pearl backgrounds (9 x 10) | 90 pearls | tankstore.xml |
| Tank upgrades 30/35/40/45/50 | 10+10+10+15+20 = 65 pearls | tankstore.xml, TankShopActivity:510 |
| Food (daily, consumable) | 20-45 coins | res/xml/food.xml |
| Coin bait packs (consumable) | 20-45 coins per 10 | res/xml/baits.xml |
| Glowing pellet packs (consumable, the only source of legendary fish) | 2-5 pearls per 10 | baits.xml |
| Energy refill | 1 pearl | GMM:2484-2515 |

Permanent items: **21,125 coins and 257 pearls** (102 + 90 + 65). A free player's steady pearl income is the daily
pearl, about 0.26 per day, so the pearl catalogue was effectively paywalled.

## 3. Simulation

`python3 tools/economy_sim.py` (stdlib only) reads `godot/data/*.json` and plays a casual
free player for a year, 20 random seeds, median reported. Model:

- 3 sessions a day (08:00, 13:00, 20:00), at most 20 casts each (about 5 minutes).
- Energy and the free black bug regenerate 1 per 5 minutes with the original caps
  (max energy = level + 30, 10 bugs). 80% of hooked fish are landed; throw grades
  PERFECT/EXCELLENT/GREAT/GOOD 25/30/25/20%. Rarity roll and loot pick are the
  original `GameMainMenuActivity.c()`; XP and level table from PD.
- Feeds the tank once a day with the food that maximises next-day value (glow coins plus
  the daily pearl valued at half the exchange price), taps every glowing fish the next
  morning (the pearl fish pays its pearl instead of coins, as in the game), sells
  duplicates that are not in the tank, keeps one of each species. Achievements and
  collections are evaluated after every catch, sale and purchase. No pearls are spent on
  energy or pellets. Food and coin bait spend are reported as `coins:-food` / `coins:-bait`.
- Proposed economy only: saves one tank PHOTO a day (the offline "Shared Tank"
  achievements, 32 pearls over 20 days).
- Shopping (`--strategy coinfirst`, the default): tank upgrades first, then coin items in
  price order, then pearl items; level gates respected, saves up instead of skipping ahead;
  buys coin bait only when the next wanted coin item is already covered. Pearl items are
  bought with pearls, or with coins through the exchange within
  `exchange.daily_buy_limit` pearls a day. `--strategy price` orders everything by
  coin-equivalent price (the old default).
- `--economy file.json` is merged one level deep over the shipped `economy.json`, exactly
  like `Game.load_economy`, so a partial file only changes the keys it lists.

`--sessions 2 --casts 15` gives the lighter-player sensitivity run, `--items` the
per-item table, `--markdown` the tables below.

### Results, 3 sessions a day (median day the tier is first / fully bought)

| Tier | Items | Original first | Original all | Proposed first | Proposed all |
|---|---|---|---|---|---|
| Starter coin (red/blue/purple rod, Tank 25, Tranquil Pond) | 5 | 2 | 6 | 1 | 9 |
| Mid coin (bamboo..bone rods, L10-25 backgrounds) | 8 | 15 | 89 | 14 | 74.5 |
| Top coin (vine rod L35, Aquatic Flowerbed L30) | 2 | 123 | 156 | 94.5 | 118 |
| Cheap pearl (green, skeleton, snipper rods) | 3 | 1 | 5 | 1 | 2 |
| 10-pearl rods | 9 | 38 | 298.5 | 8 | 27 |
| 10-pearl backgrounds | 9 | 327 | >365 | 29 | 48 |
| Tank upgrades 30-40 (10 pearls each) | 3 | 13.5 | 33 | 1 | 4 |
| Tank upgrades 45-50 (15, 20 pearls) | 2 | 78.5 | >365 | 6 | 20 |
| **Every permanent item** | 41 | | **>365** | | **118** |

Level 30 / 35 is reached on day 85.5 / 130 (original) and 74.5 / 108 (proposed). Coin items
arrive within days of their level gate, so the level gates, not money, pace the coin
catalogue as before. Completion (118) is gated by the level-35 vine rod.

Income over the run, proposed (averages per run, the run stops at completion): coins from
tank glow 17,069, selling 6,981, level-ups 6,452, achievements 6,040; coins spent on coin
bait 6,186 and food 5,119; pearls from the daily pearl 114, achievements 77 (including the
PHOTO goals), the exchange 77, level-ups 49, collections 11, catch drops 3.

2 sessions a day, 15 casts (lighter player): every item by day 157 (original: never within a
year); 10-pearl rods all by day 32, 10-pearl backgrounds by 89.5, tank 50 by 98.

`--strategy price` (everything by coin-equivalent price): every item by day 124; the
10-pearl items come a little earlier and the low-level coin backgrounds a little later.

Per-item medians (3 sessions):

| Item | Price | Level | Original | Proposed |
|---|---|---|---|---|
| rod_icon_red | 25 coins | 2 | 2 | 1 |
| rod_icon_blue | 100 coins | 5 | 2 | 2 |
| rod_icon_purple | 250 coins | 10 | 6 | 7 |
| rod_icon_bamboo | 500 coins | 15 | 19 | 18 |
| tank_background05 (Sunken Ruin) | 500 coins | 5 | 5 | 9 |
| tank_upgrade01 | 500 coins | 1 | 2 | 1 |
| rod_icon_spoon | 750 coins | 20 | 37.5 | 31 |
| rod_icon_snowflake | 1000 coins | 25 | 59 | 51 |
| tank_background02 | 1000 coins | 10 | 15 | 14 |
| rod_icon_bone | 1500 coins | 30 | 89 | 74.5 |
| tank_background10 | 1500 coins | 15 | 30 | 21 |
| tank_background09 | 2000 coins | 20 | 53 | 40 |
| tank_background11 | 2500 coins | 25 | 77 | 64.5 |
| rod_icon_vine | 4000 coins | 35 | 156 | 118 |
| tank_background13 | 5000 coins | 30 | 123 | 94.5 |
| rod_icon_green | 2 pearls | 1 | 1 | 1 |
| rod_icon_skeleton / sniper | 5 pearls | 1 | 5 | 1 / 2 |
| first 10-pearl rod (furry) | 10 pearls | 1 | 38 | 8 |
| last 10-pearl rod (candy cane) | 10 pearls | 1 | 298.5 | 27 |
| first 10-pearl background (tank_background07) | 10 pearls | 1 | 327 | 29 |
| other 10-pearl backgrounds | 10 pearls | 1 | 361.5 to >365 | 33.5-48 |
| tank_upgrade02 / 03 / 04 | 10 pearls | 1 | 13.5 / 30 / 33 | 1 / 4 / 4 |
| tank_upgrade05 | 15 pearls | 1 | 78.5 | 6 |
| tank_upgrade06 | 20 pearls | 1 | >365 | 20 |

The earlier "Sunken Ruin day 15 to 46" regression was a simulator artifact: the old
shopper sorted the 10-pearl items (500 coins each at the exchange) in front of the
1000-coin backgrounds. With the coin-first shopper and the daily exchange allowance,
coin items land at or before their original days.

## 4. Chosen changes and why

Values are in `godot/data/economy.json`.

| Change | Value | Why |
|---|---|---|
| **Currency exchange** in the old currency-shop slot (fishing-screen and shop top-bar coin/pearl icons, "Get more pearls!" dialogs) | buy 1 pearl for 50 coins; sell 1 pearl for 25 coins; packs 1/5/10/25 (validated: positive whole numbers only) | Uses the original IAP peg (1 pearl = 50 coins), so price ordering between coin and pearl items is what the designers intended. Coins become the universal earnable currency. Selling at half price stops direct buy/sell arbitrage and lets a player rescue a coin purchase. |
| **Daily exchange allowance** | `exchange.daily_buy_limit` 10 pearls per local day (0 = no cap); the exchange shows "N pearls left to buy today", hides packs larger than the cap and greys out packs above what is left | Without a cap, coins -> exchange pearls -> glowing pellets -> legendary fish -> coins is a profitable loop (table below), which would make every other faucet irrelevant. The cap keeps the exchange a sink for surplus coins (up to 500 coins a day) instead of an investment. |
| **Daily pearl is guaranteed** when you fed the tank | `daily_pearl.min_chance` 1.0 (was 0.25/0.27) | The pearl fish already exists (TSC:966-972); making it reliable turns "feed your fish every day" into the steady pearl faucet, about 1 pearl per day of play. If the last glowing fish leaves the tank before it is tapped, the pearl is paid at once instead of being lost. |
| **Level-up rewards** | +1 pearl and +10 coins x new level each level, +5 bonus pearls at levels 10, 20, 30... | The original level-up dialog only refilled energy. These rewards replace the coin packs: about 6,300 coins over the first 35 levels, front-loaded early when money is tight, and they keep coin items affordable within a day of their level gate. |
| **Pearl drops on rare/legendary catches** | 5% rare, 20% legendary | Small and flavourful; on its own it is far from paying for pellets (a platinum cast returns about 0.15 pearls against a 0.5-pearl cost). |
| **Shared Tank via PHOTO** | not a knob: a saved tank photo counts once per local day | The four "Shared Tank" achievements (2/5/10/15 pearls) were Facebook-only; the offline photo keeps them earnable with the original once-per-day rule. |
| Kept as original | start 0 coins / 5 pearls, sell values 1/5/25/75, glow rewards x1.0, energy refill 1 pearl, all shop prices and level gates, XP table, rarity roll, meters and timings | Progression feel and price ordering stay faithful. Tested alternatives (glow x1.5 or x2, higher sell values, exchange at 30 coins) also hit the targets but changed core numbers that players remember. |

### Pellet loop and the cap (audit_economy.md finding 1)

Closed-form value per cast with every pearl bought at the exchange (rod bonus 10, energy
refill included), counting the coins the catch sells for, not only its pearl drops:

| Bait | Cost per cast (coins at 50/pearl) | Net coins per cast at 80% / 90% / 100% landed | XP per landed cast |
|---|---|---|---|
| black bug (free) | 0 | +1.2 / +1.3 / +1.4 | 1.11 |
| spotted worm | 4.5 | -1.1 / -0.6 / -0.2 | 1.55 |
| blue glowing pellet | 11.2 | +2.5 / +4.2 / +5.9 | 2.13 |
| platinum glowing pellet | 26.2 | +12.0 / +16.7 / +21.5 | 3.23 |

So pellets bought through the exchange are coin-positive: uncapped, a "grinder" who buys
every pearl for pellets owned every item by day 29. With the 10-pearl daily allowance the
loop is bounded to 20 platinum casts a day (about +450 coins at 90% landed, checked in
the smoke test as "under 700 coins/day"), and the faithful player's completion day is set
by level gates, not by the exchange. Residual, by design: pellet fishing is still the
fastest way to level (3.2 XP per cast vs 1.1), as pellets were the premium accelerator in
the original; it now costs 500 coins and about 20 extra casts a day.

Other in-game wiring:

- The "OUT OF ENERGY" dialog reads its cost from `energy_refill_pearls`; with no pearls it
  leads to dialog 14 and then the exchange, like the original led to the currency shop.
- Shops' "You do not have enough ...! Get more ...!" dialog opens the exchange on dismiss
  (RSA:255-262 behaviour). TRADE (selling pearls) asks "Trade 1 pearl for 25 coins?".
- Save keys `pearls_bought` / `pearls_sold` (exchange stats), `exchange_day` /
  `exchange_today` (the daily allowance) and `photos_saved` / `photo_day` (Shared Tank)
  default safely in older saves (`Game.apply_save` merges saved keys over `new_player()`).
- Clock: stamps in the future (clock set back) are pulled back to now, so energy and bait
  regen never freeze. Moving the clock forward is not blocked: in an offline game it only
  fast-forwards the player's own save (daily pearl, glow, exchange allowance).

## 5. Tuning

Edit `godot/data/economy.json`, then:

```
python3 tools/economy_sim.py --items            # original vs proposed, per item
python3 tools/economy_sim.py --sessions 2 --casts 15
python3 tools/economy_sim.py --economy /tmp/try.json --only proposed   # partial file, merged
python3 tools/economy_sim.py --strategy price   # alternative shopping order
```

Keys: `start`, `sell_values`, `glow_multiplier`, `daily_pearl.min_chance`,
`daily_pearl.amount_bonus`, `level_up.pearls`, `level_up.milestone_every`,
`level_up.milestone_pearls`, `level_up.coins_per_level`, `catch_pearls.<rarity>`,
`exchange.enabled`, `exchange.coins_per_pearl`, `exchange.coins_per_pearl_sold`,
`exchange.packs`, `exchange.daily_buy_limit`, `energy_refill_pearls`. Keep
`coins_per_pearl_sold` below `coins_per_pearl` and `daily_buy_limit` above 0; the smoke
test checks both and bounds the capped pellet loop.

Screenshots of the exchange: `godot/docs/img/economy/` (1280x720 and 420x900, top and
scrolled to the "EARN MORE" section) and the catch dialog with a pearl drop.

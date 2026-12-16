# Aqua Pets Revived - Godot port

A Godot 4 re-implementation of the decompiled Android game, built from the
original art, audio and XML data in `app/src/main`. No Android SDK or
emulator needed.

## Run

```bash
python3 tools/godot_sync_assets.py   # copy art/audio + convert XML -> data/*.json (idempotent)
godot --path godot                   # play (brew install --cask godot)
```

Export a standalone macOS app (needs Godot 4.8 export templates installed):

```bash
godot --headless --path godot --export-release macOS "export/Aqua Pets Revived.app"
godot --headless --path godot --export-release Windows "export/windows/Aqua Pets Revived.exe"
```

## Test

```bash
godot --headless --path godot -- --run-tests          # scripted rules + fishing/feeding run
godot --path godot -- --run-tests --shots=/tmp/shots  # same, saving screenshots at several window sizes
```

Debug flags (after `--`): `--screen=title|fishing|tank`, `--shot=/path/prefix`.

The smoke test never touches the real save: with `--run-tests` the save path is redirected to
`user://aquapets_test_save.json` and saving is off (the save-file checks use a scratch
`user://aq_smoke_save.json` and delete it afterwards). Audit probes (`tests/audit_*.gd`) are
meant for a scratch copy of the project, see `docs/audit_*.md`.

## Rules source

Gameplay is ported from the decompiled Java; cited specs live in `docs/`:
`spec_progression.md` (XP table, energy/bait regen, rarity roll, meters, luck,
achievements, level-up), `spec_tank.md` (fish movement, parallax, feeding,
day rollover, glow rewards, daily pearl), `spec_ui.md` (layouts, shops, dialogs,
sort orders, strings), `economy.md` (currency faucets/sinks, IAP packs, the
no-IAP economy and its simulation).

| Android source | Godot script |
|---|---|
| `BPLauncher` title | `scripts/title_screen.gd` |
| `GameMainMenuActivity` (fishing loop, HUD, `aG()` dialog chain, tips) | `scripts/fishing_screen.gd` |
| `TankSceneController`, `FishSprite`, `ParallaxScroller`, `FoodPelletProjectile` | `scripts/tank_screen.gd` |
| `RodShopActivity`, `BaitShopActivity`, `TankShopActivity`, `ManageTankActivity`, `FishAchievementActivity` | `scripts/shops.gd`, `scripts/shop_frame.gd` |
| `BPApplication` catalogs + `PlayerData` | `scripts/game.gd` (autoload `Game`, save `user://aquapets_save.json`, see "Saves" below) |
| `AquaPetsDialog`, `TutorialTipState` | `scripts/ui.gd` |
| `CurrencyShopActivity` (IAP, removed) | `Shops.currency_shop` exchange + `data/economy.json` |

## Modern additions

- Freely resizable/movable window (size and position remembered); every screen
  fills any aspect. The fishing HUD is split into edge-pinned clusters and the
  lake art continues sideways (`shaders/art_fill.gdshader` repeats only the
  landmark-free right band); the title extends its sky/sea; shop lists flow into
  as many columns as fit; the tank shows more water when wider.
- Settings (Esc on any screen, or the gear): window mode/size, layout (responsive or
  classic phone frame), interface scale (60-125%; it shrinks the UI anywhere and enlarges
  it where the window has spare room), vsync, FPS cap, MSAA, texture filter, volume
  sliders, hints, purchase confirmations, reduced motion, FPS counter. Settings is modal:
  the fishing meters and bite timers pause while it is open.
- Dialogs work from the keyboard: Enter/Space = the right (YES/OK) button, Esc = the left
  (NO) button or the close X. Closing the window asks "Quit / Are you sure you want to
  quit?" like the original back-key dialog 36.
- Optional (off by default, not in the original): happy-fish halo, ambient bubbles.
- Desktop controls: click/Space to fish, double-click water to feed, drag/scroll/
  arrows to pan the tank, S to shake the tank.

## Saves

`user://aquapets_save.json` is written atomically (temp file, then rename); the previous
save is kept as `aquapets_save.json.bak`. On load: an unreadable save falls back to the
`.bak`; an unreadable file is never deleted but renamed to
`aquapets_save.corrupt-<timestamp>.json`. Saves from older (or newer) versions are merged
over the new-player defaults (unknown keys are kept) and the original file is copied to
`aquapets_save.v<N>.bak` first. Bad types are repaired; unknown rod/bait/background/food ids
fall back to the defaults; unknown fish ids stay in the save but are ignored by the tank.

Clock: if the system clock is set back, energy/bait regen stamps are pulled back to now, so
regen never freezes. Moving the clock forward is not prevented (offline game: it only
fast-forwards your own save, including the daily pearl and the exchange allowance).

## Economy (no microtransactions)

The original sold pearls and coins for real money (7 packs, 0.99 to 24.99 USD) plus
Tapjoy/nGage free-pearl offerwalls. The port replaces them with in-game earning, tuned
with a simulation (`tools/economy_sim.py`) and kept data-driven in `data/economy.json`:

- **Exchange** in the old currency-shop slot (tap the coin/pearl icons, or dismiss a
  "Get more pearls!" dialog): 1 pearl for 50 coins (the original IAP peg), up to 10 pearls
  a day (`exchange.daily_buy_limit`, so coins -> pellets -> legendary fish can't become a
  money printer); 1 pearl back for 25 coins.
- **Daily pearl** from your fed tank every day (was a 25% chance).
- **Level-ups** give +1 pearl, +10 coins x the new level, and +5 pearls every 10 levels.
- **Rare / legendary catches** bring a pearl 5% / 20% of the time.

- **Shared Tank goals** (Facebook in the original): saving a tank PHOTO counts as one
  share, at most once per local day.

Prices, sell values, glow rewards and level gates are unchanged. A casual player
(3 short sessions a day) owns every 10-pearl rod in about 4 weeks, the biggest tank in
3 weeks and every item by about day 118 (gated by the level-35 rod), versus never in the
original without paying. Details, citations and tables: `docs/economy.md`.

## Offline differences

- Social, gifting, message board, Facebook/Twitter sharing and IAP are omitted
  (the server is gone; IAP is replaced by the in-game economy above). The tank SHARE
  button (PHOTO) saves a PNG to Pictures instead, and counts towards the Shared Tank goals.
- The food day rollover uses the local clock instead of the server time.
- Gift fish (22 species that only came from friends) are listed in the Fish-o-pedia with a
  GIFT tag and are not counted in "Fish Found x / y".
- Tips: daily/tutorial tips about Facebook, ratings, account linking, the live wallpaper and
  buying currency are rewritten for this build (they point at the PHOTO button, the S key
  and the Exchange) or skipped (`tools/godot_sync_assets.py` `DAILY_TIP_OVERRIDES`,
  `data/tutorial.json`, `UI.SKIP_TIPS`). Daily tip08 says the tank maxes at 50 (the real cap).
- Deliberate data fix: the green rod's loot table (`loot_rod_20.xml`) named its mermaids
  `mermaid01.png`...; the original matched ids exactly, so they were never caught. The
  converter strips the `.png`, so the green rod can catch them. Five fish are in no loot
  table at all (`mermaid13`, `butterflyfish12`, `goldfish07`, `ray08`, `ribbonfish04`) and
  stay uncatchable, as in the original.
- The daily tip is shown only with "Show hints" on (the original always showed it); like
  the original it has no close X (tap to dismiss).
- Storage sort modes are ABC / RARITY / SIZE / CATEGORY with consistent comparators (the
  original's four labels and comparators were mismatched, MTA:245-262).
- Fishing-screen buttons (rod, bait, tank, help, currency) do nothing mid-cast; in the
  original a click there counted as a fishing tap. Use the screen or Space instead.
- No OS "happy fish" notification; the in-game food icon shows whenever fish glow.
- Achievement dialogs keep the achievement name as written ("You Caught Your First
  Common Pet ..."), like the original.

### Windows build

The `Windows` preset makes a single 64-bit `.exe` with the game data embedded
(needs the Windows export template, `windows_release_x86_64.exe`, in Godot's
`export_templates/4.8.stable/`). It is unsigned, so Windows SmartScreen shows
"Windows protected your PC" on first launch: click **More info**, then **Run anyway**.
Saves go to `%APPDATA%\Godot\app_userdata\Aqua Pets Revived\`.

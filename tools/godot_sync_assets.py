#!/usr/bin/env python3
"""Copy Android assets into the Godot port and convert game XML data to JSON.

Idempotent. Run from anywhere:
    python3 tools/godot_sync_assets.py
"""
import json
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
MAIN = ROOT / "app" / "src" / "main"
GODOT = ROOT / "godot"
ASSETS = GODOT / "assets"
DATA = GODOT / "data"

UI_PREFIXES = (
    "anim_", "background_main_", "background_shops", "meter_", "icon_", "fish_icon_",
    "food_icon_", "bait_icon_", "rod_icon_", "title_page", "tap_to_start", "intro_logo",
    "bar_", "button_", "front_new_icon", "new_icon", "icon.png", "tick_icon", "sale_icon", "notification_food",
)


def copy_tree(src: Path, dst: Path, pred=lambda p: True) -> int:
    n = 0
    dst.mkdir(parents=True, exist_ok=True)
    for f in sorted(src.iterdir()):
        if f.is_file() and pred(f):
            out = dst / f.name
            if not out.exists() or out.stat().st_size != f.stat().st_size:
                shutil.copy2(f, out)
            n += 1
    return n


def text(rec, tag, default=""):
    for child in rec:
        if child.tag.lower() == tag.lower():
            return (child.text or "").strip()
    return default


def records(path: Path):
    return ET.parse(path).getroot().findall("record")


def to_int(s, d=0):
    try:
        return int(float(s))
    except (TypeError, ValueError):
        return d


def to_float(s, d=0.0):
    try:
        return float(s)
    except (TypeError, ValueError):
        return d


def split_list(s):
    return [x.strip() for x in s.split(",") if x.strip()] if s else []


def convert_fish():
    fish = {}
    for r in records(MAIN / "res/xml/fishopedia.xml"):
        fid = text(r, "ID")
        fish[fid] = {
            "id": fid,
            "name": text(r, "name"),
            "category": text(r, "category"),
            "graphic": text(r, "graphic"),
            "icon": text(r, "icon"),
            "rarity": text(r, "rarity").lower(),
            "size": to_int(text(r, "size"), 1),
            "maxspeed": to_float(text(r, "maxspeed"), 4),
            # FishCatalog: parallaxLayer = 5 - parallaxHome (0..4, 4 drawn in front)
            "layer": max(0, min(4, 5 - to_int(text(r, "parallaxHome"), 5))),
            "zone": to_float(text(r, "tankZonePreferred"), 0.5),
            "zoneAbove": text(r, "tankZoneAbove").upper() == "TRUE",
            "eats": split_list(text(r, "eatsFood")),
            "tags": split_list(text(r, "data")),
            "new": text(r, "new").upper() == "TRUE",
            "description": text(r, "description"),
        }
    return fish


def convert_food():
    out = {}
    for r in records(MAIN / "res/xml/food.xml"):
        fid = text(r, "ID")
        out[fid] = {
            "id": fid,
            "name": text(r, "Name"),
            "cost": to_int(text(r, "Cost")),
            "currency": text(r, "CostCurrency"),
            "minNormal": to_int(text(r, "MinNormalReturn")),
            "maxNormal": to_int(text(r, "MaxNormalReturn")),
            "minSpecial": to_int(text(r, "MinSpecialReturn")),
            "maxSpecial": to_int(text(r, "MaxSpecialReturn")),
            "graphic": text(r, "Graphic"),
            "icon": text(r, "Icon"),
            "pearlChance": to_float(text(r, "DailyPearlChance"), 0.25),
            "pearlAmount": to_int(text(r, "DailyPearlAmount"), 1),
            "description": text(r, "Description"),
        }
    return out


def convert_rods():
    out = {}
    for r in records(MAIN / "res/xml/rods.xml"):
        rid = text(r, "id")
        tables = {}
        for period in ("Morning", "Day", "Evening", "Night"):
            node = next((c for c in r if c.tag == "lootTables" + period), None)
            tables[period.lower()] = [
                {"id": text(t, "id"), "weight": to_int(text(t, "weight"), 1)}
                for t in (node.findall("lootTable") if node is not None else [])
            ]
        out[rid] = {
            "id": rid,
            "name": text(r, "name"),
            "icon": text(r, "icon"),
            "meterSpeed": to_int(text(r, "meterSpeed"), 2000),
            "meterVariance": to_int(text(r, "meterVariance"), 0),
            "level": to_int(text(r, "requiredLevel"), 1),
            "cost": to_int(text(r, "purchaseCost")),
            "currency": text(r, "purchaseCurrency"),
            "maxBonus": to_int(text(r, "maxBonus")),
            "description": text(r, "description"),
            "new": text(r, "new").upper() == "TRUE",
            "loot": tables,
        }
    return out


def convert_baits():
    out = {}
    for r in records(MAIN / "res/xml/baits.xml"):
        bid = text(r, "id")
        out[bid] = {
            "id": bid,
            "name": text(r, "name"),
            "icon": text(r, "icon"),
            "level": to_int(text(r, "requiredLevel"), 1),
            "cost": to_int(text(r, "purchaseCost")),
            "quantity": to_int(text(r, "purchaseQuantity")),
            "currency": text(r, "purchaseCurrency"),
            "rates": [to_int(text(r, k)) for k in ("rateCommon", "rateUncommon", "rateRare", "rateLegendary")],
            "luckBonus": to_int(text(r, "luckBonus")),
            "new": text(r, "new").upper() == "TRUE",
            "description": text(r, "description"),
        }
    return out


def loot_id(raw: str) -> str:
    """Deliberate data fix: loot_rod_20.xml (green rod) lists mermaids as "mermaid01.png"...;
    the original matched ids exactly, so the green rod never yielded them. Strip the suffix."""
    return raw[:-4] if raw.endswith(".png") else raw


def convert_loot():
    out = {}
    for p in sorted((MAIN / "res/xml").glob("loot_rod_*.xml")):
        out[p.stem] = [loot_id(text(r, "id")) for r in records(p) if text(r, "id")]
    return out


def convert_tanks():
    out = {}
    for r in records(MAIN / "res/xml/tankstore.xml"):
        tid = text(r, "id")
        out[tid] = {
            "id": tid,
            "type": text(r, "type"),
            "name": text(r, "name"),
            "icon": text(r, "icon"),
            "level": to_int(text(r, "levelRequired"), 1),
            "cost": to_int(text(r, "cost")),
            "currency": text(r, "currency"),
            "top": text(r, "bgTop"),
            "mid": text(r, "bgMid"),
            "front": text(r, "bgFront"),
            "color": text(r, "bgColor") or "2a6ab4",
        }
    return out


def convert_achievements():
    out = {}
    for r in records(MAIN / "res/xml/achievements.xml"):
        aid = text(r, "id")
        out[aid] = {
            "id": aid,
            "order": to_int(text(r, "order")),
            "icon": text(r, "icon"),
            "name": text(r, "Name"),
            "reward": to_int(text(r, "RewardQuantity")),
            "rewardType": text(r, "RewardType"),
            "action": text(r, "Action"),
            "quantity": to_int(text(r, "ActionQuantity")),
            "type": text(r, "Type"),
        }
    return out


def convert_categories():
    out = {}
    for r in records(MAIN / "res/xml/fishcategorylist.xml"):
        cid = text(r, "ID")
        fishes = r.find("fishes")
        out[cid] = {
            "id": cid,
            "name": text(r, "name"),
            "icon": text(r, "icon"),
            "reward": to_int(text(r, "reward")),
            "rewardType": text(r, "rewardType"),
            "fish": [{"id": text(f, "fishID"), "count": to_int(text(f, "count"), 1)}
                     for f in (fishes.findall("fish") if fishes is not None else [])],
        }
    return out


# Daily tips that describe online / phone-only features are rewritten for the offline desktop
# build or dropped (None). Keyed by tip id; values replace the listed fields.
DAILY_TIP_OVERRIDES = {
    "tip03": {"title": "Tank Photos",
              "description": "Show off your awesome tank! Tap the PHOTO button in the tank screen to save a picture of it."},
    "tip08": {"description": "You start off with a capacity of 20 but can upgrade your tank to a maximum capacity of 50.  Tanks look cool with a lot of fish!"},
    "tip13": {"description": "Press S in the tank to spook your fish!  Don't worry, they'll be fine."},
    "tip15": None,  # "Rate Us!" (store rating)
    "tip17": None,  # "Link Your Account" (online save)
}


def convert_tips():
    out = []
    for r in records(MAIN / "res/xml/dailytips.xml"):
        tip = {"id": text(r, "id"), "icon": text(r, "icon"), "title": text(r, "title"),
               "description": text(r, "description")}
        if tip["id"] in DAILY_TIP_OVERRIDES:
            o = DAILY_TIP_OVERRIDES[tip["id"]]
            if o is None:
                continue
            tip.update(o)
        out.append(tip)
    return out


def main():
    counts = {}
    for sub in ("fish", "fish_food", "backgrounds", "HUD"):
        counts[sub] = copy_tree(MAIN / "assets/gfx" / sub, ASSETS / "gfx" / sub)
    counts["fonts"] = copy_tree(MAIN / "assets/fonts", ASSETS / "fonts")
    counts["ui"] = copy_tree(
        MAIN / "res/drawable-xhdpi-v4", ASSETS / "ui",
        lambda p: p.suffix == ".png" and p.name.startswith(UI_PREFIXES) and not p.name.endswith(".9.png"),
    )
    counts["audio"] = copy_tree(MAIN / "res/raw", ASSETS / "audio", lambda p: p.suffix == ".mp3")

    DATA.mkdir(parents=True, exist_ok=True)
    data = {
        "fish": convert_fish(),
        "food": convert_food(),
        "rods": convert_rods(),
        "baits": convert_baits(),
        "loot": convert_loot(),
        "tanks": convert_tanks(),
        "achievements": convert_achievements(),
        "categories": convert_categories(),
        "dailytips": convert_tips(),
    }
    for k, v in data.items():
        (DATA / f"{k}.json").write_text(json.dumps(v, indent=1, ensure_ascii=False), encoding="utf-8")
        counts[f"data/{k}"] = len(v)
    for k, v in counts.items():
        print(f"{k:16} {v}")


if __name__ == "__main__":
    main()

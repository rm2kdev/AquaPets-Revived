#!/usr/bin/env python3
"""Sections 2, 4, 5: package-safe class renames."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"


def fqn(old):
    return f"com.bionicpanda.aquapets.game.{old}"


def new_fqn(new):
    return f"com.bionicpanda.aquapets.game.{new}"


def rename_class_file(old, new):
    old_path = GAME / f"{old}.java"
    new_path = GAME / f"{new}.java"
    if not old_path.exists():
        return
    text = old_path.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {old}\b", f"class {new}", text)
    text = re.sub(rf"\binterface {old}\b", f"interface {new}", text)
    text = re.sub(rf"\bimplements Comparable<{old}>", f"implements Comparable<{new}>", text)
    text = re.sub(rf"\bcompareTo\({old} ", f"compareTo({new} ", text)
    new_path.write_text(text, encoding="utf-8", newline="\n")
    old_path.unlink()
    print(f"{old}.java -> {new}.java")


def patch_fqn_all(pairs):
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in pairs:
            text = text.replace(fqn(old), new_fqn(new))
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_game_pkg(old, new):
    for path in GAME.glob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        subs = [
            (rf"\bnew {old}\(", f"new {new}("),
            (rf"\b{old}\[\]", f"{new}[]"),
            (rf"\bArrayList<{old}>", f"ArrayList<{new}>"),
            (rf"\bHashMap<String, {old}>", f"HashMap<String, {new}>"),
            (rf"\b{old} {old}Var\b", f"{new} {new[0].lower()}{new[1:]}Var"),
            (rf"\({old} ", f"({new} "),
            (rf", {old} ", f", {new} "),
        ]
        for pat, rep in subs:
            text = re.sub(pat, rep, text)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_obfuscated_fields(class_name, mapping):
    p = GAME / f"{class_name}.java"
    if not p.exists():
        return
    text = p.read_text(encoding="utf-8")
    for old, new in mapping.items():
        text = re.sub(rf"\bthis\.{re.escape(old)}\b", f"this.{new}", text)
        text = re.sub(
            rf"\b(?:public|private|protected) [^;]+ {re.escape(old)};",
            lambda m: m.group(0).replace(old, new),
            text,
        )
        text = text.replace(f".{old}", f".{new}")
    p.write_text(text, encoding="utf-8", newline="\n")


def patch_fish_catalog():
    p = GAME / "FishCatalog.java"
    if not p.exists():
        return
    t = p.read_text(encoding="utf-8")
    t = t.replace("private HashMap<String, FishDefinition> f327a", "private HashMap<String, FishDefinition> fishById")
    t = t.replace("this.f327a", "this.fishById")
    t = t.replace("public HashMap<String, FishDefinition> a()", "public HashMap<String, FishDefinition> getAllFish()")
    t = t.replace("public void a(Resources resources)", "public void loadFromResources(Resources resources)")
    t = t.replace("public FishDefinition a(String str)", "public FishDefinition getFish(String str)")
    t = t.replace("public FishCatalog() {\n    }", "public FishCatalog() {\n    }")
    t = re.sub(r"public FishCatalog\(\) \{\s*\}", "public FishCatalog() {\n    }", t)
    t = t.replace("public FishCatalog(Resources resources)", "public FishCatalog(Resources resources)")
    p.write_text(t, encoding="utf-8", newline="\n")


def patch_fish_food():
    patch_obfuscated_fields("FishFoodItem", {"f258a": "id"})
    p = GAME / "FishFoodItem.java"
    t = p.read_text(encoding="utf-8")
    t = t.replace("compareTo(FishFoodItem abVar)", "compareTo(FishFoodItem other)")
    t = t.replace("abVar.", "other.")
    p.write_text(t, encoding="utf-8", newline="\n")
    p = GAME / "FishFoodCatalog.java"
    if p.exists():
        t = p.read_text(encoding="utf-8")
        t = t.replace("HashMap<String, FishFoodItem> f259a", "HashMap<String, FishFoodItem> foodById")
        t = t.replace("this.f259a", "this.foodById")
        t = t.replace("abVar.f258a", "foodItem.id")
        t = t.replace("abVar = new FishFoodItem()", "foodItem = new FishFoodItem()")
        t = t.replace("ab abVar", "FishFoodItem foodItem")
        t = t.replace("abVar.", "foodItem.")
        t = t.replace("public FishFoodItem a(String str)", "public FishFoodItem getFood(String str)")
        t = t.replace("public HashMap<String, FishFoodItem> a()", "public HashMap<String, FishFoodItem> getAllFood()")
        t = t.replace("public void a(Resources resources)", "public void loadFromResources(Resources resources)")
        p.write_text(t, encoding="utf-8", newline="\n")


def patch_playerdata():
    p = GAME / "PlayerData.java"
    t = p.read_text(encoding="utf-8")
    t = re.sub(r"\bw wVar\b", "FishCatalog fishCatalog", t)
    t = t.replace("initializeFishMetaData(FishCatalog fishCatalog)", "initializeFishMetaData(FishCatalog fishCatalog)")
    t = t.replace("(FishCatalog fishCatalog)", "(FishCatalog fishCatalog)")
    t = t.replace(", FishCatalog fishCatalog,", ", FishCatalog fishCatalog,")
    t = t.replace("fishCatalog", "fishCatalog")  # noop after rename
    # fix any remaining w wVar
    t = re.sub(r"\bw wVar\b", "FishCatalog fishCatalog", t)
    t = re.sub(r"initializeFishMetaData\(w ", "initializeFishMetaData(FishCatalog ", t)
    t = re.sub(r", w wVar,", ", FishCatalog fishCatalog,", t)
    t = re.sub(r"\(w wVar\)", "(FishCatalog fishCatalog)", t)
    p.write_text(t, encoding="utf-8", newline="\n")


def patch_bp_getters():
    p = AQUAPETS / "utilities/BPApplication.java"
    t = p.read_text(encoding="utf-8")
    replacements = [
        ("public com.bionicpanda.aquapets.game.FishCatalog m()", "public com.bionicpanda.aquapets.game.FishCatalog getFishCatalog()"),
        ("public com.bionicpanda.aquapets.game.b n()", "public com.bionicpanda.aquapets.game.b getAchievementCatalog()"),
        ("public com.bionicpanda.aquapets.game.t o()", "public com.bionicpanda.aquapets.game.t getCategoryCatalog()"),
        ("public com.bionicpanda.aquapets.game.RodCatalog p()", "public com.bionicpanda.aquapets.game.RodCatalog getRodCatalog()"),
        ("public com.bionicpanda.aquapets.game.BaitCatalog q()", "public com.bionicpanda.aquapets.game.BaitCatalog getBaitCatalog()"),
        ("public com.bionicpanda.aquapets.game.aj r()", "public com.bionicpanda.aquapets.game.aj getRodLootTableRegistry()"),
        ("public com.bionicpanda.aquapets.game.TankBackgroundCatalog s()", "public com.bionicpanda.aquapets.game.TankBackgroundCatalog getTankBackgroundCatalog()"),
        ("public aw t()", "public aw getTipCatalog()"),
        ("public com.bionicpanda.aquapets.game.FishFoodCatalog u()", "public com.bionicpanda.aquapets.game.FishFoodCatalog getFoodCatalog()"),
        ("public com.bionicpanda.aquapets.game.ah v()", "public com.bionicpanda.aquapets.game.ah getGiftCatalog()"),
        ("void a(com.bionicpanda.aquapets.game.FishCatalog wVar)", "void setFishCatalog(com.bionicpanda.aquapets.game.FishCatalog fishCatalog)"),
        ("this.x = wVar", "this.x = fishCatalog"),
        ("void a(com.bionicpanda.aquapets.game.FishFoodCatalog acVar)", "void setFoodCatalog(com.bionicpanda.aquapets.game.FishFoodCatalog foodCatalog)"),
        ("this.D = acVar", "this.D = foodCatalog"),
        ("void a(com.bionicpanda.aquapets.game.BaitCatalog kVar)", "void setBaitCatalog(com.bionicpanda.aquapets.game.BaitCatalog baitCatalog)"),
        ("this.z = kVar", "this.z = baitCatalog"),
        ("void a(com.bionicpanda.aquapets.game.RodCatalog aqVar)", "void setRodCatalog(com.bionicpanda.aquapets.game.RodCatalog rodCatalog)"),
        ("this.y = aqVar", "this.y = rodCatalog"),
        ("void a(com.bionicpanda.aquapets.game.TankBackgroundCatalog asVar)", "void setTankBackgroundCatalog(com.bionicpanda.aquapets.game.TankBackgroundCatalog tankBackgroundCatalog)"),
        ("this.B = asVar", "this.B = tankBackgroundCatalog"),
    ]
    for old, new in replacements:
        t = t.replace(old, new)
    p.write_text(t, encoding="utf-8", newline="\n")

    getter_calls = {
        ".m()": ".getFishCatalog()",
        ".n()": ".getAchievementCatalog()",
        ".o()": ".getCategoryCatalog()",
        ".p()": ".getRodCatalog()",
        ".q()": ".getBaitCatalog()",
        ".r()": ".getRodLootTableRegistry()",
        ".s()": ".getTankBackgroundCatalog()",
        ".t()": ".getTipCatalog()",
        ".u()": ".getFoodCatalog()",
    }
    for path in AQUAPETS.rglob("*.java"):
        if path.name == "BPApplication.java":
            continue
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in getter_calls.items():
            text = text.replace(old, new)
        text = re.sub(
            r"getApplication\(\)\)\.v\(\)",
            "getApplication())).getGiftCatalog()",
            text,
        )
        text = re.sub(
            r"\(\(BPApplication\) [^)]+\)\.v\(\)",
            lambda m: m.group(0).replace(".v()", ".getGiftCatalog()"),
            text,
        )
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def run_pairs(label, pairs):
    print(f"=== {label} ===")
    for old, new in pairs:
        rename_class_file(old, new)
    patch_fqn_all(pairs)
    for old, new in pairs:
        patch_game_pkg(old, new)
    print(f"{label} done")


SECTION2 = [
    ("ab", "FishFoodItem"), ("ac", "FishFoodCatalog"), ("w", "FishCatalog"),
    ("j", "BaitDefinition"), ("k", "BaitCatalog"),
    ("ak", "RodLootEntry"), ("ap", "RodDefinition"), ("aq", "RodCatalog"),
    ("ar", "TankBackgroundDefinition"), ("as", "TankBackgroundCatalog"),
    ("ad", "FriendProfile"), ("ae", "FriendList"),
]
SECTION4 = [
    ("at", "ParallaxScroller"), ("au", "ParallaxLayer"), ("ai", "EntityLayer"),
    ("d", "TextureLoader"), ("e", "TextureAtlas"), ("f", "ScreenshotHelper"), ("g", "RenderHelper"),
]
SECTION5 = [
    ("c", "FishingMinigame"), ("af", "FishingCatchState"), ("ag", "FishingRodState"),
    ("ah", "FishingIconResolver"), ("y", "FishRarityComparator"), ("z", "FishNameComparator"),
    ("r", "FishIdComparator"), ("aa", "FishCategoryComparator"),
]

if __name__ == "__main__":
    run_pairs("Section 2", SECTION2)
    patch_fish_catalog()
    patch_fish_food()
    patch_playerdata()
    patch_bp_getters()
    run_pairs("Section 4", SECTION4)
    run_pairs("Section 5", SECTION5)

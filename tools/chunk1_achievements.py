#!/usr/bin/env python3
"""Chunk 1: achievement types a/b/s/t/u + BPApplication fixes."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"

RENAMES = [
    ("a", "PlayerAchievementDefinition"),
    ("b", "PlayerAchievementCatalog"),
    ("s", "CategoryAchievementDefinition"),
    ("t", "CategoryAchievementCatalog"),
    ("u", "CategoryFishRequirement"),
]

FQN = "com.bionicpanda.aquapets.game."


def rename_file(old, new):
    old_p = GAME / f"{old}.java"
    new_p = GAME / f"{new}.java"
    if not old_p.exists():
        return
    text = old_p.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {old}\b", f"class {new}", text)
    text = re.sub(rf"\binterface {old}\b", f"interface {new}", text)
    text = re.sub(rf"Comparable<{old}>", f"Comparable<{new}>", text)
    text = re.sub(rf"compareTo\({old} ", f"compareTo({new} ", text)
    text = re.sub(rf"\b{old} clone\(\)", f"{new} clone()", text)
    new_p.write_text(text, encoding="utf-8", newline="\n")
    old_p.unlink()
    print(f"{old}.java -> {new}.java")


def replace_fqn_safe(text, old, new):
    """Replace exact single-letter game types without touching game.aa, game.aq, etc."""
    pattern = rf"com\.bionicpanda\.aquapets\.game\.{re.escape(old)}(?![a-z])"
    return re.sub(pattern, FQN + new, text)


def replace_fqn_all():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in RENAMES:
            text = replace_fqn_safe(text, old, new)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_class_fields():
    pad = GAME / "PlayerAchievementDefinition.java"
    if pad.exists():
        t = pad.read_text(encoding="utf-8")
        t = t.replace("public String f257a;", "public String id;")
        t = t.replace("this.f257a", "this.id")
        t = t.replace("clone.f257a", "clone.id")
        t = t.replace("other.f257a", "other.id")
        t = t.replace("PlayerAchievementDefinition aVar = new PlayerAchievementDefinition()", "PlayerAchievementDefinition clone = new PlayerAchievementDefinition()")
        t = t.replace("compareTo(PlayerAchievementDefinition aVar)", "compareTo(PlayerAchievementDefinition other)")
        t = t.replace("if (this.j < aVar.j)", "if (this.j < other.j)")
        t = t.replace("if (this.j > aVar.j)", "if (this.j > other.j)")
        t = re.sub(r"\baVar\.", "clone.", t)
        t = t.replace("return aVar", "return clone")
        pad.write_text(t, encoding="utf-8", newline="\n")

    pac = GAME / "PlayerAchievementCatalog.java"
    if pac.exists():
        t = pac.read_text(encoding="utf-8")
        t = t.replace("HashMap<String, a>", "HashMap<String, PlayerAchievementDefinition>")
        t = t.replace("new a()", "new PlayerAchievementDefinition()")
        t = t.replace("HashMap<String, PlayerAchievementDefinition> f284a", "HashMap<String, PlayerAchievementDefinition> achievementsById")
        t = t.replace("this.f284a", "this.achievementsById")
        t = t.replace("PlayerAchievementDefinition aVar = null", "PlayerAchievementDefinition achievement = null")
        t = t.replace("if (aVar != null)", "if (achievement != null)")
        t = t.replace("aVar = new PlayerAchievementDefinition()", "achievement = new PlayerAchievementDefinition()")
        t = t.replace("aVar.f257a", "achievement.id")
        t = re.sub(r"\baVar\.", "achievement.", t)
        t = t.replace("public a a(String str)", "public PlayerAchievementDefinition getAchievement(String str)")
        t = t.replace("public HashMap<String, a> a()", "public HashMap<String, PlayerAchievementDefinition> getAllAchievements()")
        t = t.replace("public void a(Resources resources)", "public void loadFromResources(Resources resources)")
        pac.write_text(t, encoding="utf-8", newline="\n")

    cad = GAME / "CategoryAchievementDefinition.java"
    if cad.exists():
        t = cad.read_text(encoding="utf-8")
        t = t.replace("public String f323a;", "public String id;")
        t = t.replace("public int l;", "public int sortOrder;")
        t = t.replace("HashMap<String, CategoryFishRequirement> n = new HashMap<>();", "HashMap<String, CategoryFishRequirement> fishRequirements = new HashMap<>();")
        t = t.replace("this.f323a", "this.id")
        t = t.replace("clone.f323a", "clone.id")
        t = t.replace("this.l < sVar.l", "this.sortOrder < other.sortOrder")
        t = t.replace("this.l > sVar.l", "this.sortOrder > other.sortOrder")
        t = t.replace("sVar.l", "other.sortOrder")
        t = t.replace("CategoryAchievementDefinition sVar = new CategoryAchievementDefinition()", "CategoryAchievementDefinition clone = new CategoryAchievementDefinition()")
        t = t.replace("compareTo(CategoryAchievementDefinition sVar)", "compareTo(CategoryAchievementDefinition other)")
        t = t.replace("sVar.n = this.n", "clone.fishRequirements = this.fishRequirements")
        t = re.sub(r"\bsVar\.", "clone.", t)
        t = t.replace("return sVar", "return clone")
        cad.write_text(t, encoding="utf-8", newline="\n")

    cac = GAME / "CategoryAchievementCatalog.java"
    if cac.exists():
        t = cac.read_text(encoding="utf-8")
        t = t.replace("HashMap<String, s>", "HashMap<String, CategoryAchievementDefinition>")
        t = t.replace("new s()", "new CategoryAchievementDefinition()")
        t = t.replace("CategoryFishRequirement f324a = null", "CategoryFishRequirement currentFishScratch = null")
        t = t.replace("HashMap<String, CategoryAchievementDefinition> b;", "HashMap<String, CategoryAchievementDefinition> categoriesById;")
        t = t.replace("this.b = new HashMap<>();", "this.categoriesById = new HashMap<>();")
        t = t.replace("this.b.put", "this.categoriesById.put")
        t = t.replace("CategoryAchievementDefinition sVar2 = null", "CategoryAchievementDefinition currentCategory = null")
        t = t.replace("if (sVar2 != null)", "if (currentCategory != null)")
        t = t.replace("sVar2 = new CategoryAchievementDefinition()", "currentCategory = new CategoryAchievementDefinition()")
        t = t.replace("sVar2.f323a", "currentCategory.id")
        t = re.sub(r"\bsVar2\.", "currentCategory.", t)
        t = t.replace("new u(nextText)", "new CategoryFishRequirement(nextText)")
        t = t.replace("sVar2.n.put", "currentCategory.fishRequirements.put")
        t = t.replace("sVar2.n.get", "currentCategory.fishRequirements.get")
        t = t.replace("CategoryAchievementDefinition sVar = new CategoryAchievementDefinition()", "CategoryAchievementDefinition category = new CategoryAchievementDefinition()")
        t = t.replace("CategoryAchievementDefinition sVar = sVar2", "CategoryAchievementDefinition category = currentCategory")
        t = t.replace("sVar = sVar2", "category = currentCategory")
        t = re.sub(r"\bsVar\.", "category.", t)
        t = t.replace("public HashMap<String, s> a()", "public HashMap<String, CategoryAchievementDefinition> getAllCategories()")
        t = t.replace("public void a(Resources resources)", "public void loadFromResources(Resources resources)")
        cac.write_text(t, encoding="utf-8", newline="\n")

    cfr = GAME / "CategoryFishRequirement.java"
    if cfr.exists():
        t = cfr.read_text(encoding="utf-8")
        t = t.replace("public String f325a;", "public String fishId;")
        t = t.replace("this.f325a", "this.fishId")
        t = t.replace("compareTo(CategoryFishRequirement uVar)", "compareTo(CategoryFishRequirement other)")
        cfr.write_text(t, encoding="utf-8", newline="\n")


def patch_bp_application():
    p = AQUAPETS / "utilities/BPApplication.java"
    t = p.read_text(encoding="utf-8")
    t = t.replace(
        "public static com.bionicpanda.aquapets.game.FlurryAnalytics d;",
        "public static com.bionicpanda.aquapets.game.PlayerAchievementDefinition pendingPlayerAchievement;",
    )
    t = t.replace(
        "public static com.bionicpanda.aquapets.game.s e;",
        "public static com.bionicpanda.aquapets.game.CategoryAchievementDefinition pendingCategoryAchievement;",
    )
    t = t.replace(
        "private com.bionicpanda.aquapets.game.SoundLoaderTask v;",
        "private com.bionicpanda.aquapets.game.PlayerAchievementCatalog achievementCatalog;",
    )
    t = t.replace(
        "public com.bionicpanda.aquapets.game.SoundLoaderTask n()",
        "public com.bionicpanda.aquapets.game.PlayerAchievementCatalog getAchievementCatalog()",
    )
    t = t.replace(
        "public void a(com.bionicpanda.aquapets.game.SoundLoaderTask bVar)",
        "public void setAchievementCatalog(com.bionicpanda.aquapets.game.PlayerAchievementCatalog catalog)",
    )
    t = t.replace("this.v = bVar;", "this.achievementCatalog = catalog;")
    t = t.replace("return this.v;", "return this.achievementCatalog;")
    t = t.replace(
        "private com.bionicpanda.aquapets.game.t w;",
        "private com.bionicpanda.aquapets.game.CategoryAchievementCatalog categoryCatalog;",
    )
    t = t.replace(
        "public com.bionicpanda.aquapets.game.t o()",
        "public com.bionicpanda.aquapets.game.CategoryAchievementCatalog getCategoryCatalog()",
    )
    t = t.replace(
        "public void a(com.bionicpanda.aquapets.game.t tVar)",
        "public void setCategoryCatalog(com.bionicpanda.aquapets.game.CategoryAchievementCatalog catalog)",
    )
    t = t.replace("this.w = tVar;", "this.categoryCatalog = catalog;")
    t = t.replace("return this.w;", "return this.categoryCatalog;")
    p.write_text(t, encoding="utf-8", newline="\n")


def patch_call_sites():
    for path in AQUAPETS.rglob("*.java"):
        if path.name == "BPApplication.java":
            continue
        text = path.read_text(encoding="utf-8")
        orig = text
        text = text.replace(".n().", ".getAchievementCatalog().")
        text = text.replace(".n())", ".getAchievementCatalog())")
        text = text.replace(".o().", ".getCategoryCatalog().")
        text = text.replace(".o())", ".getCategoryCatalog())")
        text = text.replace("BPApplication.d", "BPApplication.pendingPlayerAchievement")
        text = text.replace("BPApplication.e", "BPApplication.pendingCategoryAchievement")
        text = text.replace("game.AchievementRowWidget", "game.PlayerAchievementDefinition")
        text = text.replace("import com.bionicpanda.aquapets.game.s;", "import com.bionicpanda.aquapets.game.CategoryAchievementDefinition;")
        text = text.replace("import com.bionicpanda.aquapets.game.u;", "import com.bionicpanda.aquapets.game.CategoryFishRequirement;")
        text = re.sub(r"\bpublic s f382a\b", "public CategoryAchievementDefinition categoryAchievement", text)
        text = re.sub(r"\bpublic s f365a\b", "public PlayerAchievementDefinition achievement", text)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_player_data():
    p = GAME / "PlayerData.java"
    t = p.read_text(encoding="utf-8")
    t = t.replace(
        "public s checkForCategoryAchievements(t tVar, FishCatalog fishCatalogVar, String str)",
        "public CategoryAchievementDefinition checkForCategoryAchievements(CategoryAchievementCatalog categoryCatalog, FishCatalog fishCatalog, String str)",
    )
    t = t.replace("HashMap<String, s> a2 = tVar.a();", "HashMap<String, CategoryAchievementDefinition> categories = categoryCatalog.getAllCategories();")
    t = t.replace("String str2 = wVar.a(str).c;", "String str2 = fishCatalog.getFish(str).c;")
    t = t.replace("if (a2.containsKey(str2))", "if (categories.containsKey(str2))")
    t = t.replace("s sVar = a2.get(str2);", "CategoryAchievementDefinition category = categories.get(str2);")
    t = t.replace("Iterator<Map.Entry<String, u>> it = sVar.n.entrySet().iterator();", "Iterator<Map.Entry<String, CategoryFishRequirement>> it = category.fishRequirements.entrySet().iterator();")
    t = t.replace("u value = it.next().getValue();", "CategoryFishRequirement requirement = it.next().getValue();")
    t = t.replace("getFishFromInventory(value.f325a) + getFishFromTank(value.f325a) < value.b", "getFishFromInventory(requirement.fishId) + getFishFromTank(requirement.fishId) < requirement.b")
    t = t.replace("} else if (i2 >= sVar.n.size()) {", "} else if (i2 >= category.fishRequirements.size()) {")
    t = t.replace("return sVar;", "return category;")
    t = t.replace(
        "public a checkForPlayerAchievements(b bVar, FishCatalog fishCatalogVar)",
        "public PlayerAchievementDefinition checkForPlayerAchievements(PlayerAchievementCatalog achievementCatalog, FishCatalog fishCatalog)",
    )
    t = t.replace(
        "public a checkForPlayerAchievements(b bVar, FishCatalog fishCatalogVar, String str)",
        "public PlayerAchievementDefinition checkForPlayerAchievements(PlayerAchievementCatalog achievementCatalog, FishCatalog fishCatalog, String str)",
    )
    t = t.replace("return checkForPlayerAchievements(bVar, wVar, null);", "return checkForPlayerAchievements(achievementCatalog, fishCatalog, null);")
    t = t.replace("Iterator<Map.Entry<String, a>> it = bVar.a().entrySet().iterator();", "Iterator<Map.Entry<String, PlayerAchievementDefinition>> it = achievementCatalog.getAllAchievements().entrySet().iterator();")
    t = t.replace("a value = it.next().getValue();", "PlayerAchievementDefinition achievement = it.next().getValue();")
    t = t.replace("!isAchievementUnlocked(value.f257a)", "!isAchievementUnlocked(achievement.id)")
    t = t.replace("unlockAchievement(value.f257a)", "unlockAchievement(achievement.id)")
    t = re.sub(r"\bvalue\.", "achievement.", t)
    p.write_text(t, encoding="utf-8", newline="\n")


def patch_achievement_widgets():
    for name in ("AchievementRowWidget.java", "CategoryRowWidget.java", "CategoryFishRowWidget.java"):
        path = AQUAPETS / "widgets" / name
        if not path.exists():
            continue
        t = path.read_text(encoding="utf-8")
        t = t.replace(".f257a", ".id")
        t = t.replace(".f323a", ".id")
        t = t.replace(".f325a", ".fishId")
        path.write_text(t, encoding="utf-8", newline="\n")


def verify_no_corruption():
    bad = list(AQUAPETS.rglob("*.java"))
    hits = []
    for path in bad:
        text = path.read_text(encoding="utf-8")
        if "PlayerAchievementDefinition" in text and re.search(r"PlayerAchievementDefinition[a-z]", text):
            hits.append(str(path.relative_to(ROOT)))
    if hits:
        raise SystemExit("Corruption detected in: " + ", ".join(hits))


def main():
    for old, new in RENAMES:
        rename_file(old, new)
    replace_fqn_all()
    patch_class_fields()
    patch_bp_application()
    patch_call_sites()
    patch_player_data()
    patch_achievement_widgets()
    verify_no_corruption()
    print("chunk1 done")


if __name__ == "__main__":
    main()

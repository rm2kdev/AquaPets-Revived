#!/usr/bin/env python3
"""Cleanup duplicate obfuscated files and fix stale references after roadmap renames."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"

# old_filename -> new_filename (delete old if new exists)
GAME_DELETE_IF_RENAMED = {
    "w.java": "FishCatalog.java",
    "ab.java": "FishFoodItem.java",
    "ac.java": "FishFoodCatalog.java",
    "am.java": "TiledAnimatedSprite.java",
    "an.java": "AnimationFinishedListener.java",
    "m.java": "TankFishSlot.java",
    "x.java": "FoodPelletProjectile.java",
    "j.java": "BaitDefinition.java",
    "k.java": "BaitCatalog.java",
    "ak.java": "RodLootEntry.java",
    "ap.java": "RodDefinition.java",
    "aq.java": "RodCatalog.java",
    "ar.java": "TankBackgroundDefinition.java",
    "as.java": "TankBackgroundCatalog.java",
    "ad.java": "FriendProfile.java",
    "ae.java": "FriendList.java",
    "at.java": "ParallaxScroller.java",
    "au.java": "ParallaxLayer.java",
    "ai.java": "EntityLayer.java",
    "d.java": "TextureLoader.java",
    "e.java": "TextureAtlas.java",
    "f.java": "ScreenshotHelper.java",
    "g.java": "RenderHelper.java",
    "c.java": "FishingMinigame.java",
    "af.java": "FishingCatchState.java",
    "ag.java": "FishingRodState.java",
    "ah.java": "FishingIconResolver.java",
    "y.java": "FishRarityComparator.java",
    "z.java": "FishNameComparator.java",
    "r.java": "FishIdComparator.java",
    "aa.java": "FishCategoryComparator.java",
}

WIDGET_DELETE = {
    "a.java": "AchievementRowWidget.java",
    "b.java": "AquaPetsDialog.java",
    "c.java": "AquaPetsDialogBuilder.java",
    "d.java": "BaitShopRowWidget.java",
    "e.java": "CurrencyRowWidget.java",
    "f.java": "CategoryFishRowWidget.java",
    "g.java": "CategoryRowWidget.java",
    "h.java": "FishopediaRowWidget.java",
    "i.java": "FishFoodShopRowWidget.java",
    "j.java": "FriendRowWidget.java",
    "k.java": "InventoryFishRowWidget.java",
    "l.java": "InviteContactRowWidget.java",
    "m.java": "TankManageFishRowWidget.java",
    "n.java": "RodShopRowWidget.java",
    "o.java": "TankBackgroundShopRowWidget.java",
    "p.java": "MessageRowWidget.java",
}

ACTIVITY_DELETE = {
    "a.java": "BPLauncherInitTask.java",
    "b.java": "SalesDataLoadTask.java",
}

SERVER_DELETE = {
    "m.java": "ApiClient.java",
    "g.java": "SessionState.java",
    "a.java": "ServerEvent.java",
    "b.java": "ServerEventListener.java",
    "c.java": "FriendRequestEvent.java",
    "d.java": "MessageEvent.java",
    "e.java": "NewsEvent.java",
    "f.java": "ServerErrorEvent.java",
    "h.java": "GiftEvent.java",
    "i.java": "ApiRequestTask.java",
    "j.java": "HttpMethod.java",
    "k.java": "TapjoyPearlEvent.java",
    "l.java": "TransactionLogWriter.java",
}

UTIL_DELETE = {
    "m.java": "FinishListener.java",
    "n.java": "TankEventListener.java",
}


def delete_old(folder, mapping):
    for old, new in mapping.items():
        old_p = folder / old
        new_p = folder / new
        if new_p.exists() and old_p.exists():
            old_p.unlink()
            print(f"Deleted duplicate {old_p.relative_to(ROOT)}")


def fix_fish_food_catalog():
    p = GAME / "FishFoodCatalog.java"
    if not p.exists():
        return
    t = p.read_text(encoding="utf-8")
    t = t.replace("public ab a(String str)", "public FishFoodItem getFood(String str)")
    t = t.replace("foodItem = new FishFoodItem()", "foodItem = new FishFoodItem()")
    t = t.replace("FishFoodItem fishFoodItemVar", "FishFoodItem foodItem")
    t = t.replace("foodFoodItemVar", "foodItem")
    t = re.sub(r"\bab\b", "FishFoodItem", t)
    t = t.replace("FishFoodItemVar", "foodItem")
    t = t.replace("loadFromResources", "loadFromResources")
    if "public void loadFromResources" not in t:
        t = t.replace("public void a(Resources resources)", "public void loadFromResources(Resources resources)")
    if "public FishFoodCatalog()" not in t:
        t = t.replace("public FishFoodCatalog() {", "public FishFoodCatalog() {")
        t = t.replace("public ac()", "public FishFoodCatalog()")
        t = t.replace("public ac(Resources", "public FishFoodCatalog(Resources")
    p.write_text(t, encoding="utf-8", newline="\n")


def global_replacements():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        text = text.replace(".f258a", ".id")
        text = re.sub(r"\babVar\b", "foodItem", text)
        text = re.sub(r"\bHashMap<String, ab>", "HashMap<String, FishFoodItem>", text)
        text = re.sub(r"\bArrayList<ab>", "ArrayList<FishFoodItem>", text)
        text = re.sub(r"\bcom\.bionicpanda\.aquapets\.game\.ab\b", "com.bionicpanda.aquapets.game.FishFoodItem", text)
        text = re.sub(r"\bcom\.bionicpanda\.aquapets\.game\.ac\b", "com.bionicpanda.aquapets.game.FishFoodCatalog", text)
        # TextureLoader static calls
        text = text.replace("com.bionicpanda.aquapets.game.d.a(", "com.bionicpanda.aquapets.game.TextureLoader.load(")
        text = re.sub(r"(?<![.\w])d\.a\(", "TextureLoader.load(", text)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def fix_fish_food_item_fields():
    p = GAME / "FishFoodItem.java"
    if not p.exists():
        return
    t = p.read_text(encoding="utf-8")
    fields = [
        ("b", "name"), ("c", "coinCost"), ("d", "originalCoinCost"), ("e", "currencyType"),
        ("f", "minNormalReturn"), ("g", "maxNormalReturn"), ("h", "normalReturnCurrency"),
        ("i", "minSpecialReturn"), ("j", "maxSpecialReturn"), ("k", "specialReturnCurrency"),
        ("l", "iconName"), ("m", "graphicPath"), ("n", "dailyPearlChance"),
        ("o", "dailyPearlAmount"), ("p", "description"), ("q", "onSale"),
    ]
    for old, new in fields:
        t = re.sub(rf"public String {old};", f"public String {new};", t)
        t = re.sub(rf"public int {old};", f"public int {new};", t)
        t = re.sub(rf"public float {old};", f"public float {new};", t)
        t = re.sub(rf"public boolean {old};", f"public boolean {new};", t)
        t = t.replace(f"this.{old}", f"this.{new}")
        t = t.replace(f"other.{old}", f"other.{new}")
    p.write_text(t, encoding="utf-8", newline="\n")


if __name__ == "__main__":
    delete_old(GAME, GAME_DELETE_IF_RENAMED)
    delete_old(AQUAPETS / "widgets", WIDGET_DELETE)
    delete_old(AQUAPETS / "activity", ACTIVITY_DELETE)
    delete_old(AQUAPETS / "servercommunication", SERVER_DELETE)
    delete_old(AQUAPETS / "utilities", UTIL_DELETE)
    fix_fish_food_catalog()
    fix_fish_food_item_fields()
    global_replacements()
    print("Cleanup done")

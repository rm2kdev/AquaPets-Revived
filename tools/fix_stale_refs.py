#!/usr/bin/env python3
"""Fix stale obfuscated type references after class renames."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"

# Order matters: longer / more specific first
REPLACEMENTS = [
    ("com.bionicpanda.aquapets.game.w", "com.bionicpanda.aquapets.game.FishCatalog"),
    ("com.bionicpanda.aquapets.game.ab", "com.bionicpanda.aquapets.game.FishFoodItem"),
    ("com.bionicpanda.aquapets.game.ac", "com.bionicpanda.aquapets.game.FishFoodCatalog"),
    ("com.bionicpanda.aquapets.game.am", "com.bionicpanda.aquapets.game.TiledAnimatedSprite"),
    ("com.bionicpanda.aquapets.game.an", "com.bionicpanda.aquapets.game.AnimationFinishedListener"),
    ("com.bionicpanda.aquapets.game.m", "com.bionicpanda.aquapets.game.TankFishSlot"),
    ("com.bionicpanda.aquapets.game.x", "com.bionicpanda.aquapets.game.FoodPelletProjectile"),
    ("com.bionicpanda.aquapets.game.at", "com.bionicpanda.aquapets.game.ParallaxScroller"),
    ("com.bionicpanda.aquapets.game.au", "com.bionicpanda.aquapets.game.ParallaxLayer"),
    ("com.bionicpanda.aquapets.game.ai", "com.bionicpanda.aquapets.game.EntityLayer"),
    ("com.bionicpanda.aquapets.game.d", "com.bionicpanda.aquapets.game.TextureLoader"),
    ("com.bionicpanda.aquapets.game.e", "com.bionicpanda.aquapets.game.TextureAtlas"),
    ("com.bionicpanda.aquapets.game.f", "com.bionicpanda.aquapets.game.ScreenshotHelper"),
    ("com.bionicpanda.aquapets.game.g", "com.bionicpanda.aquapets.game.RenderHelper"),
    ("com.bionicpanda.aquapets.servercommunication.m", "com.bionicpanda.aquapets.servercommunication.ApiClient"),
    ("com.bionicpanda.aquapets.servercommunication.g", "com.bionicpanda.aquapets.servercommunication.SessionState"),
]

GAME_PKG_TYPES = [
    ("FishCatalog", "w"),
    ("FishFoodItem", "ab"),
    ("FishFoodCatalog", "ac"),
    ("TankFishSlot", "m"),
    ("FoodPelletProjectile", "x"),
    ("ParallaxScroller", "at"),
    ("ParallaxLayer", "au"),
    ("EntityLayer", "ai"),
    ("TextureAtlas", "e"),
    ("TextureLoader", "d"),
    ("ScreenshotHelper", "f"),
    ("RenderHelper", "g"),
    ("TankBackgroundDefinition", "ar"),
    ("BaitCatalog", "k"),
    ("RodCatalog", "aq"),
]

TSC_FIELD_RENAMES = [
    (r"\bprivate float J\b", "private float lastTouchX"),
    (r"\bprivate float K\b", "private float lastTouchY"),
    (r"\bprivate long aO\b", "private long lastTapTime"),
    (r"\bprivate int\[\] av\b", "private int[] pelletFishIndex"),
    (r"\bprivate int\[\] aw\b", "private int[] pelletState"),
    (r"\bprivate float\[\] ax\b", "private float[] pelletX"),
    (r"\bprivate float\[\] ay\b", "private float[] pelletY"),
    (r"\bprivate float\[\] az\b", "private float[] pelletTargetX"),
    (r"\bprivate float\[\] aA\b", "private float[] pelletTargetY"),
    (r"\bprivate float\[\] aB\b", "private float[] pelletDuration"),
    (r"\bprivate ai N\b", "private EntityLayer fishEntityLayer"),
    (r"\bprivate g O\b", "private RenderHelper renderHelper"),
    (r"\bprivate org\.anddev\.andengine\.c\.a\.a\.a P\b", "private org.anddev.andengine.c.a.a.a hudSceneLayer"),
    (r"\bprivate ai aD\b", "private EntityLayer pelletEntityLayer"),
    (r"\bw fishCatalog\b", "FishCatalog fishCatalog"),
    (r"\bx\[\] foodPelletProjectiles\b", "FoodPelletProjectile[] foodPelletProjectiles"),
    (r"\bab currentFoodItem\b", "FishFoodItem currentFoodItem"),
    (r"\bArrayList<m>\[\] fishSlotsByLayer\b", "ArrayList<TankFishSlot>[] fishSlotsByLayer"),
    (r"\bat parallaxScroller\b", "ParallaxScroller parallaxScroller"),
    (r"\be hudTexture\b", "TextureAtlas hudTexture"),
    (r"\be fontTexture\b", "TextureAtlas fontTexture"),
    (r"\be backgroundTexture\b", "TextureAtlas backgroundTexture"),
    (r"\be fishSheetTexture\b", "TextureAtlas fishSheetTexture"),
]

TSC_USAGE = [
    ("this.J", "this.lastTouchX"),
    ("this.K", "this.lastTouchY"),
    ("this.aO", "this.lastTapTime"),
    ("this.av", "this.pelletFishIndex"),
    ("this.aw", "this.pelletState"),
    ("this.ax", "this.pelletX"),
    ("this.ay", "this.pelletY"),
    ("this.az", "this.pelletTargetX"),
    ("this.aA", "this.pelletTargetY"),
    ("this.aB", "this.pelletDuration"),
    ("this.N", "this.fishEntityLayer"),
    ("this.O", "this.renderHelper"),
    ("this.P", "this.hudSceneLayer"),
    ("this.aD", "this.pelletEntityLayer"),
    ("TankSceneController.this.J", "TankSceneController.this.lastTouchX"),
    ("TankSceneController.this.K", "TankSceneController.this.lastTouchY"),
    ("TankSceneController.this.av", "TankSceneController.this.pelletFishIndex"),
    ("TankSceneController.this.aw", "TankSceneController.this.pelletState"),
    ("TankSceneController.this.ax", "TankSceneController.this.pelletX"),
    ("TankSceneController.this.ay", "TankSceneController.this.pelletY"),
    ("TankSceneController.this.az", "TankSceneController.this.pelletTargetX"),
    ("TankSceneController.this.aA", "TankSceneController.this.pelletTargetY"),
    ("TankSceneController.this.aB", "TankSceneController.this.pelletDuration"),
    ("TankSceneController.this.aD", "TankSceneController.this.pelletEntityLayer"),
    ("TankSceneController.this.N", "TankSceneController.this.fishEntityLayer"),
    ("TankSceneController.this.O", "TankSceneController.this.renderHelper"),
    ("new m(this,", "new TankFishSlot(this,"),
    ("new x(", "new FoodPelletProjectile("),
    ("new x[5]", "new FoodPelletProjectile[5]"),
    ("new w(", "new FishCatalog("),
    ("new at(", "new ParallaxScroller("),
    ("new ai(", "new EntityLayer("),
    ("new g(", "new RenderHelper("),
    ("foodPelletProjectiles[i5].a()", "foodPelletProjectiles[i5].isActive()"),
    ("foodPelletProjectiles[i5].w =", "foodPelletProjectiles[i5].parallaxDepth ="),
    ("foodPelletProjectiles[i6].b(", "foodPelletProjectiles[i6].drop("),
    (".get(this.bb).a(1)", ".get(this.bb).addCount(1)"),
    ("m mVar", "TankFishSlot slot"),
    ("mVar.", "slot."),
    ("currentFoodItem.f258a", "currentFoodItem.id"),
]

BASE_CANVAS = [
    ("protected static f f255a", "protected static ScreenshotHelper musicPlayer"),
    ("protected static com.bionicpanda.aquapets.utilities.ar b", "protected static com.bionicpanda.aquapets.utilities.ar salesTracker"),
    ("protected BPApplication d", "protected BPApplication application"),
    ("protected boolean e = false", "protected boolean wasPaused = false"),
    ("this.d =", "this.application ="),
    ("this.d.", "this.application."),
    ("this.e", "this.wasPaused"),
    ("b = this.d.j", "salesTracker = this.application.j"),
    ("b != null", "salesTracker != null"),
    ("b.a(i)", "salesTracker.a(i)"),
    ("f255a", "musicPlayer"),
    ("new ac(getResources())", "new FishFoodCatalog(getResources())"),
    ("this.d.k", "this.application.k"),
    ("((BPApplication) getApplication()).u()", "((BPApplication) getApplication()).getFoodCatalog()"),
]


def patch_game_file(path, old_short, new_name):
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    orig = t
    subs = [
        (rf"\bnew {old_short}\(", f"new {new_name}("),
        (rf"\b{old_short}\[\]", f"{new_name}[]"),
        (rf"\bArrayList<{old_short}>", f"ArrayList<{new_name}>"),
        (rf"\bHashMap<String, {old_short}>", f"HashMap<String, {new_name}>"),
        (rf"\bprivate {old_short} ", f"private {new_name} "),
        (rf"\bpublic {old_short} ", f"public {new_name} "),
        (rf"\b{old_short} {old_short}Var\b", f"{new_name} {new_name[0].lower()}{new_name[1:]}Var"),
    ]
    for pat, rep in subs:
        t = re.sub(pat, rep, t)
    if t != orig:
        path.write_text(t, encoding="utf-8", newline="\n")


def main():
    for path in AQUAPETS.rglob("*.java"):
        t = path.read_text(encoding="utf-8")
        orig = t
        for old, new in REPLACEMENTS:
            t = t.replace(old, new)
        if t != orig:
            path.write_text(t, encoding="utf-8", newline="\n")

    tsc = AQUAPETS / "game/TankSceneController.java"
    if tsc.exists():
        t = tsc.read_text(encoding="utf-8")
        for pat, rep in TSC_FIELD_RENAMES:
            t = re.sub(pat, rep, t)
        for old, new in TSC_USAGE:
            t = t.replace(old, new)
        t = re.sub(r"(qVar2|qVar|this\.fishSprites\.get\([^)]+\))\.w\b", r"\1.parallaxDepth", t)
        tsc.write_text(t, encoding="utf-8", newline="\n")

    bg = AQUAPETS / "game/BaseGameCanvas.java"
    if bg.exists():
        t = bg.read_text(encoding="utf-8")
        for old, new in BASE_CANVAS:
            t = t.replace(old, new)
        bg.write_text(t, encoding="utf-8", newline="\n")

    game_dir = AQUAPETS / "game"
    for new_name, old_short in GAME_PKG_TYPES:
        patch_game_file(game_dir / f"{new_name}.java", old_short, new_name)
        # patch other game files
        for path in game_dir.glob("*.java"):
            if path.name == f"{new_name}.java":
                continue
            patch_game_file(path, old_short, new_name)

    # widgets cleanup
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
    SERVER_DELETE = {
        "m.java": "ApiClient.java", "g.java": "SessionState.java",
        "a.java": "ServerEvent.java", "b.java": "ServerEventListener.java",
        "c.java": "FriendRequestEvent.java", "d.java": "MessageEvent.java",
        "e.java": "NewsEvent.java", "f.java": "ServerErrorEvent.java",
        "h.java": "GiftEvent.java", "i.java": "ApiRequestTask.java",
        "j.java": "HttpMethod.java", "k.java": "TapjoyPearlEvent.java",
        "l.java": "TransactionLogWriter.java",
    }
    UTIL_DELETE = {"m.java": "FinishListener.java", "n.java": "TankEventListener.java"}

    def delete_old(folder, mapping):
        for old, new in mapping.items():
            old_p = folder / old
            new_p = folder / new
            if new_p.exists() and old_p.exists():
                old_p.unlink()
                print(f"Deleted {old_p}")

    delete_old(AQUAPETS / "widgets", WIDGET_DELETE)
    delete_old(AQUAPETS / "servercommunication", SERVER_DELETE)
    delete_old(AQUAPETS / "utilities", UTIL_DELETE)

    print("fix_stale_refs done")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
"""Repair chunk-8 FQN corruption in core game files (P0)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GAME = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game"
ACTIVITY = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity"
REF = ROOT / "tools/tsc_6b55558.java"


def patch_fish_sprite():
    p = GAME / "FishSprite.java"
    t = p.read_text(encoding="utf-8")
    t = t.replace("org.anddev.andengine.f.c.d.FishingMinigame fishingMinigameVar", "org.anddev.andengine.f.c.d.c cVar")
    t = t.replace("org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar", "org.anddev.andengine.d.b bVar")
    t = t.replace("org.anddev.andengine.d.a.TextureAtlas textureAtlasVar = new org.anddev.andengine.d.a.e()",
                    "org.anddev.andengine.d.a.e eVar = new org.anddev.andengine.d.a.e()")
    t = t.replace("org.anddev.andengine.c.a.PlayerAchievementDefinition playerAchievementDefinitionVar",
                    "org.anddev.andengine.c.a.a aVar")
    t = t.replace("ScreenshotHelper", "f")
    t = re.sub(r"\bthis\.w\b", "this.parallaxDepth", t)
    t = re.sub(r"\bthis\.x\b", "this.parallaxOffsetX", t)
    p.write_text(t, encoding="utf-8", newline="\n")
    print("patched FishSprite.java")


def patch_base_game_canvas():
    p = GAME / "BaseGameCanvas.java"
    t = p.read_text(encoding="utf-8")
    t = t.replace(
        "public boolean a(org.anddev.andengine.d.c.PlayerAchievementCatalog playerAchievementCatalogVar, org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar)",
        "public boolean a(org.anddev.andengine.d.c.b bVar, org.anddev.andengine.e.a.a aVar)",
    )
    t = t.replace("if (ScreenshotCaptureCallback != 4)", "if (i != 4)")
    p.write_text(t, encoding="utf-8", newline="\n")
    print("patched BaseGameCanvas.java")


def patch_tank_scene_controller():
    p = GAME / "TankSceneController.java"
    t = p.read_text(encoding="utf-8")

    # Restore field block corrupted by class-name replaces
    old_block = """    private WeakReference<com.bionicpanda.aquapets.utilities.FinishListener> aU;
    private WeakReference<com.bionicpanda.aquapets.utilities.TankEventListener> aV;
    private WeakReference<com.bionicpanda.aquapets.utilities.CoinListener> aW;
    private FishFoodSprite fishFoodSprite;
    private boolean aY;
    private boolean aZ;
    private org.anddev.andengine.f.c.d.b FishCategoryComparator;
    private org.anddev.andengine.f.c.d.b FishFoodItem;
    private org.anddev.andengine.d.f.a FishFoodCatalog;
    private org.anddev.andengine.d.f.a FriendProfile;
    private org.anddev.andengine.d.f.a FriendList;
    private org.anddev.andengine.d.f.a FishingCatchState;
    private org.anddev.andengine.d.f.a FishingRodState;
    private TextureAtlas hudTexture;
    private TextureAtlas fontTexture;
    private int RodLootTableRegistry;
    private int RodLootEntry;
    private int TwitterOAuthRequestTask;
    private int TiledAnimatedSprite;
    private float AnimationFinishedListener;
    private org.anddev.andengine.f.b.a PlayerDataXmlHandler;
    private ParallaxScroller parallaxScroller;
    private FoodPelletProjectile[] foodPelletProjectiles;
    private org.anddev.andengine.f.c.d.c TankBackgroundDefinition;
    private FishFoodItem currentFoodItem;
    private int dailyPearlFishIndex;
    private ArrayList<Integer> ParallaxLayer;"""

    new_block = """    private WeakReference<com.bionicpanda.aquapets.utilities.FinishListener> finishListenerRef;
    private WeakReference<com.bionicpanda.aquapets.utilities.TankEventListener> tankEventListenerRef;
    private WeakReference<com.bionicpanda.aquapets.utilities.CoinListener> coinListenerRef;
    private FishFoodSprite fishFoodSprite;
    private boolean aY;
    private boolean aZ;
    private org.anddev.andengine.f.c.d.b aa;
    private org.anddev.andengine.f.c.d.b ab;
    private org.anddev.andengine.d.f.a ac;
    private org.anddev.andengine.d.f.a ad;
    private org.anddev.andengine.d.f.a ae;
    private org.anddev.andengine.d.f.a af;
    private org.anddev.andengine.d.f.a ag;
    private TextureAtlas hudTexture;
    private TextureAtlas fontTexture;
    private int aj;
    private int ak;
    private int al;
    private int am;
    private float an;
    private org.anddev.andengine.f.b.a gameFont;
    private ParallaxScroller parallaxScroller;
    private FoodPelletProjectile[] foodPelletProjectiles;
    private org.anddev.andengine.f.c.d.c ar;
    private FishFoodItem currentFoodItem;
    private int dailyPearlFishIndex;
    private ArrayList<Integer> au;"""

    if old_block in t:
        t = t.replace(old_block, new_block)
    else:
        print("WARN: TankSceneController field block not found; skipping block replace")

    t = t.replace("public org.anddev.andengine.c.a.a f291a;", "public org.anddev.andengine.c.a.a camera;")

    # Renamed-at-use identifiers -> obfuscated field names (declarations restored above)
    for wrong, right in [
        ("RodLootTableRegistry", "aj"),
        ("RodLootEntry", "ak"),
        ("TwitterOAuthRequestTask", "al"),
        ("TiledAnimatedSprite", "am"),
        ("AnimationFinishedListener", "an"),
    ]:
        t = t.replace(wrong, right)
    t = t.replace("this.TankBackgroundDefinition", "this.ar")

    t = t.replace("backgroundNearastShakeTimeMs", "lastShakeTimeMs")
    t = t.replace("ScreenshotHelper", "f")
    t = t.replace("if (GlScreenshotCapture >", "if (h >")
    t = t.replace("arVar.", "tankBackgroundDefinitionVar.")
    t = t.replace("backgroundNearast", "backgroundNear")
    t = t.replace("while (ScreenshotCaptureCallback <", "while (i <")
    t = t.replace("(ScreenshotCaptureCallback / 2)", "(i / 2)")
    t = t.replace("if (ScreenshotCaptureCallback != 0)", "if (i != 0)")

    # Restore showFloatingRewardText from reference (chunk-8 corrupted local names)
    if REF.exists():
        ref = REF.read_text(encoding="utf-8")
        m_ref = re.search(
            r"    private void showFloatingRewardText\(float f, float f2, int i, boolean z\) \{.*?\n    \}\n\n    public org\.anddev\.andengine\.d\.c\.b createScene\(int i\)",
            ref,
            re.DOTALL,
        )
        m_cur = re.search(
            r"    private void showFloatingRewardText\(float f, float f2, int i, boolean z\) \{.*?\n    \}\n\n    public org\.anddev\.andengine\.d\.c\.b createScene\(int i\)",
            t,
            re.DOTALL,
        )
        if m_ref and m_cur:
            t = t[: m_cur.start()] + m_ref.group(0) + t[m_cur.end() :]
            print("restored showFloatingRewardText from tsc_6b55558.java")

    # createEngine options variable
    t = t.replace(
        "org.anddev.andengine.c.c.PlayerAchievementDefinition playerAchievementDefinitionVar;",
        "org.anddev.andengine.c.c.a engineOptions;",
    )
    t = re.sub(r"\baVar = new org\.anddev\.andengine\.c\.c\.a\(", "engineOptions = new org.anddev.andengine.c.c.a(", t)
    t = t.replace("aVar.b().b();", "engineOptions.b().b();")
    t = t.replace("return new org.anddev.andengine.c.a(aVar);", "return new org.anddev.andengine.c.a(engineOptions);")

    # Touch-handler / scene local types corrupted by achievement renames
    t = t.replace("org.anddev.andengine.d.c.PlayerAchievementCatalog playerAchievementCatalogVar = new org.anddev.andengine.d.c.b();",
                  "final org.anddev.andengine.d.c.b scene = new org.anddev.andengine.d.c.b();")
    t = re.sub(r"\bfinal final org\.anddev\.andengine\.d\.c\.b scene\b", "final org.anddev.andengine.d.c.b scene", t)
    # createSceneWithParams: scene variable was declared but body still used bVar
    start = t.find("public org.anddev.andengine.d.c.b createSceneWithParams")
    if start != -1:
        end = t.find("\n    public ", start + 1)
        if end == -1:
            end = len(t)
        chunk = t[start:end]
        chunk = chunk.replace("bVar.", "scene.").replace("return bVar;", "return scene;")
        t = t[:start] + chunk + t[end:]
    t = t.replace("org.anddev.andengine.d.f.PlayerAchievementDefinition playerAchievementDefinitionVar",
                  "org.anddev.andengine.d.f.a textEntity")
    t = t.replace("org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar",
                  "org.anddev.andengine.e.a.a touchArea")

    p.write_text(t, encoding="utf-8", newline="\n")
    print("patched TankSceneController.java")


def patch_activity_fqns():
    for name in ("GameMainMenuActivity.java", "BaitShopActivity.java"):
        p = ACTIVITY / name
        if not p.exists():
            continue
        t = p.read_text(encoding="utf-8")
        t = t.replace("com.bionicpanda.aquapets.game.ad", "com.bionicpanda.aquapets.game.FriendProfile")
        t = t.replace("com.bionicpanda.aquapets.game.ae", "com.bionicpanda.aquapets.game.FriendList")
        t = t.replace("com.bionicpanda.aquapets.game.j", "com.bionicpanda.aquapets.game.BaitDefinition")
        p.write_text(t, encoding="utf-8", newline="\n")
        print(f"patched {name}")


def main():
    patch_fish_sprite()
    patch_base_game_canvas()
    patch_tank_scene_controller()
    patch_activity_fqns()
    print("fix_chunk8_p0_corruption done")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
"""Batches 3-5 deobfuscation: FishSprite, TankSceneController, BaseGameCanvas wiring."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GAME = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game"


def read(rel):
    return (ROOT / rel).read_text(encoding="utf-8")


def write(rel, text):
    p = ROOT / rel
    p.write_text(text, encoding="utf-8", newline="\n")
    print("Wrote", rel)


def fish_sprite_roots():
    return r"(?:q(?:Var\d*)?|FishSprite(?:Var\d*)?|this\.h\.get\([^)]+\)|this\.fishSprites\.get\([^)]+\))"


def apply_fish_field_refs(text):
    root = fish_sprite_roots()
    fields = [
        ("s", "isBusy"),
        ("e", "swimSpeed"),
        ("i", "prefersUpperZone"),
        ("h", "verticalZonePreference"),
        ("t", "coinRewardMultiplier"),
        ("u", "fishId"),
        ("g", "isFleeingFromTap"),
        ("v", "acceptedFoodIds"),
    ]
    for old, new in fields:
        text = re.sub(rf"({root})\.{old}\b", rf"\1.{new}", text)
    return text


def batch3_fishsprite():
    q_path = GAME / "q.java"
    text = q_path.read_text(encoding="utf-8")

    text = text.replace("public class q extends am", "public class FishSprite extends am")
    text = text.replace("q.this", "FishSprite.this")
    text = text.replace("q.aa", "FishSprite.RANDOM")
    text = re.sub(r"\bnew q\(", "new FishSprite(", text)
    text = re.sub(r"com\.bionicpanda\.aquapets\.game\.q\b", "com.bionicpanda.aquapets.game.FishSprite", text)

    field_map = [
        ("f312a", "targetX"),
        ("b", "targetY"),
        ("c", "nextTargetX"),
        ("d", "nextTargetY"),
        ("e", "swimSpeed"),
        ("f", "facingRight"),
        ("g", "isFleeingFromTap"),
        ("h", "verticalZonePreference"),
        ("i", "prefersUpperZone"),
        ("j", "fleeMinX"),
        ("k", "fleeMaxX"),
        ("l", "wanderMinY"),
        ("m", "wanderMaxY"),
        ("n", "tankWidth"),
        ("o", "tankHeight"),
        ("p", "spriteWidth"),
        ("q", "scaleX"),
        ("r", "scaleY"),
        ("s", "isBusy"),
        ("t", "coinRewardMultiplier"),
        ("u", "fishId"),
        ("v", "acceptedFoodIds"),
        ("ab", "moveFinishedListener"),
        ("ac", "isGlowing"),
        ("ad", "glowPulsePhase"),
        ("ae", "isStartled"),
    ]
    text = re.sub(r"\baa\b", "RANDOM", text, count=1)  # static field declaration
    text = re.sub(r"\bprivate static final Random aa\b", "private static final Random RANDOM", text)
    text = re.sub(r"\baa\.nextFloat\(\)", "RANDOM.nextFloat()", text)

    for old, new in field_map:
        text = re.sub(rf"\bthis\.{old}\b", f"this.{new}", text)
        text = re.sub(rf"\bpublic (?:float|int|boolean|String|ArrayList<[^>]+>) {old}\b",
                      lambda m, n=new: m.group(0).replace(old, n), text)
        text = re.sub(rf"\bprivate (?:float|int|boolean|org\.anddev\.andengine\.d\.a\.e) {old}\b",
                      lambda m, o=old, n=new: m.group(0).replace(o, n), text)

    # Methods — signature-specific
    text = re.sub(r"\bpublic void a\(\) \{", "public void resetMovementState() {", text)
    text = re.sub(r"\bpublic void b\(\) \{", "public void wanderToRandomPoint() {", text)
    text = re.sub(r"\bpublic void a\(float f, float f2, float f3\) \{", "public void reactToNearbyTap(float f, float f2, float f3) {", text)
    text = re.sub(r"\bpublic void b\(float f\) \{", "public void fleeHorizontally(float f) {", text)
    text = re.sub(r"\bpublic void c\(float f\) \{", "public void moveToTargetAtSpeed(float f) {", text)
    text = re.sub(r"\bpublic void a\(float f, float f2, float f3, float f4, String str\) \{",
                  "public void swimToFoodPellet(float f, float f2, float f3, float f4, String str) {", text)
    text = re.sub(r"\bpublic void c\(\) \{", "public void startleAndFlee() {", text)
    text = re.sub(r"\bpublic void d\(\) \{", "public void startGlowing() {", text)
    text = re.sub(r"\bpublic void e\(\) \{", "public void stopGlowing() {", text)
    text = re.sub(r"\bpublic boolean f\(\) \{", "public boolean isGlowing() {", text)

    # Internal method calls
    text = text.replace(".b();", ".wanderToRandomPoint();")
    text = text.replace(".c();", ".startleAndFlee();")
    text = text.replace(".d();", ".startGlowing();")
    text = text.replace(".e();", ".stopGlowing();")
    text = re.sub(r"FishSprite\.this\.b\(\)", "FishSprite.this.wanderToRandomPoint()", text)
    text = re.sub(r"FishSprite\.this\.c\(\)", "FishSprite.this.startleAndFlee()", text)
    text = re.sub(r"FishSprite\.this\.e\(\)", "FishSprite.this.stopGlowing()", text)
    text = re.sub(r"FishSprite\.this\.a\(\)", "FishSprite.this.resetMovementState()", text)
    text = re.sub(r"\.b\(this\.f\)", ".fleeHorizontally(this.facingRight)", text)
    text = re.sub(r"\.c\(1\.0f\)", ".moveToTargetAtSpeed(1.0f)", text)
    text = re.sub(r"\.c\(4\.0f\)", ".moveToTargetAtSpeed(4.0f)", text)

    # Constructor call to resetMovementState at end
    text = re.sub(r"\n        a\(\);\n    \}\n\n    public void resetMovementState",
                  "\n        resetMovementState();\n    }\n\n    public void resetMovementState", text)

    fish_path = GAME / "FishSprite.java"
    fish_path.write_text(text, encoding="utf-8", newline="\n")
    q_path.unlink()
    print("Created FishSprite.java, removed q.java")

    # Update l.java for FishSprite types and refs
    l_rel = "app/src/main/java/com/bionicpanda/aquapets/game/l.java"
    lt = read(l_rel)
    lt = lt.replace("ArrayList<q>", "ArrayList<FishSprite>")
    lt = lt.replace("q qVar", "FishSprite qVar")
    lt = lt.replace("new q(", "new FishSprite(")
    lt = lt.replace("((q)", "((FishSprite)")
    lt = apply_fish_field_refs(lt)
    lt = re.sub(r"qVar(\d?)\.f\(\)", r"qVar\1.isGlowing()", lt)
    lt = re.sub(r"qVar(\d?)\.e\(\)", r"qVar\1.stopGlowing()", lt)
    lt = re.sub(r"this\.h\.get\(([^)]+)\)\.d\(\)", r"this.h.get(\1).startGlowing()", lt)
    lt = re.sub(r"this\.h\.get\(([^)]+)\)\.b\(\)", r"this.h.get(\1).wanderToRandomPoint()", lt)
    lt = re.sub(r"\)\.a\((l\.this\.J, l\.this\.K, l\.this\.f291a\.h\(\))\)",
                r").reactToNearbyTap(\1)", lt)
    lt = re.sub(
        r"\)\.a\((l\.this\.az\[i6\]), (l\.this\.aA\[i6\]), (l\.this\.aB\[i6\]), (l\.this\.ar\.b\(\)), (l\.this\.as\.f258a)\)",
        r").swimToFoodPellet(\1, \2, \3, \4, \5)", lt)
    lt = re.sub(r"\)\.b\((l\.b\.nextFloat\(\) - 0\.5f)\)", r").fleeHorizontally(\1)", lt)
    write(l_rel, lt)


def batch4_tankcontroller():
    l_rel = "app/src/main/java/com/bionicpanda/aquapets/game/l.java"
    text = read(l_rel)

    text = text.replace("public class l {", "public class TankSceneController {")
    text = re.sub(r"\bpublic l\(", "public TankSceneController(", text)
    text = re.sub(r"\bl\.this\b", "TankSceneController.this", text)
    text = re.sub(r"\bl\.b\b", "TankSceneController.b", text)
    text = re.sub(r"com\.bionicpanda\.aquapets\.game\.l\b", "com.bionicpanda.aquapets.game.TankSceneController", text)
    text = re.sub(r"// from class: com\.bionicpanda\.aquapets\.game\.l\.", "// from class: com.bionicpanda.aquapets.game.TankSceneController.", text)

    # High-confidence fields
    field_renames = [
        ("f291a", "camera"),
        ("h", "fishSprites"),
        ("aG", "fishCatalog"),
        ("g", "fishTextureRegions"),
        ("f", "fishSlotsByLayer"),
        ("j", "backgroundFar"),
        ("k", "backgroundMid"),
        ("l", "backgroundNear"),
        ("p", "backgroundTexture"),
        ("q", "fishSheetTexture"),
        ("ah", "hudTexture"),
        ("ai", "fontTexture"),
        ("ao", "gameFont"),
        ("ap", "parallaxScroller"),
        ("Q", "iconLevelStar"),
        ("R", "iconCoin"),
        ("S", "iconPearl"),
        ("W", "iconBackArrow"),
        ("X", "iconTankShop"),
        ("Y", "iconStorage"),
        ("Z", "iconMessage"),
        ("aa", "iconCamera"),
        ("ab", "iconWallpaper"),
        ("T", "levelText"),
        ("U", "coinText"),
        ("V", "pearlText"),
        ("ac", "storageLabel"),
        ("ad", "shopLabel"),
        ("ae", "shareLabel"),
        ("af", "messageLabel"),
        ("ag", "wallpaperLabel"),
        ("G", "touchScaleX"),
        ("H", "touchScaleY"),
        ("c", "screenWidth"),
        ("d", "screenHeight"),
        ("e", "virtualWorldWidth"),
        ("E", "isPortraitLayout"),
        ("F", "wasLandscapeAtStart"),
        ("ba", "isSceneActive"),
        ("bf", "isScreenshotMode"),
        ("aP", "hudLevel"),
        ("aQ", "hudCoins"),
        ("aR", "hudPearls"),
        ("aU", "finishListenerRef"),
        ("aV", "tankEventListenerRef"),
        ("aW", "coinListenerRef"),
        ("aH", "contextRef"),
        ("aI", "applicationRef"),
        ("aJ", "resourcesRef"),
        ("as", "currentFoodItem"),
        ("at", "dailyPearlFishIndex"),
        ("aq", "foodPelletProjectiles"),
        ("L", "fishToStartleIndices"),
        ("M", "fishToWanderIndices"),
        ("r", "lastShakeTimeMs"),
        ("s", "magnetometerX"),
        ("t", "magnetometerY"),
        ("u", "magnetometerZ"),
        ("v", "prevMagnetometerX"),
        ("w", "prevMagnetometerY"),
        ("x", "prevMagnetometerZ"),
    ]

    for old, new in field_renames:
        text = re.sub(rf"\bthis\.{old}\b", f"this.{new}", text)
        text = re.sub(rf"\bprivate ([\w\[\]<>,\s]+) {old};", rf"private \1 {new};", text)
        text = re.sub(rf"\bpublic ([\w\[\]<>,\s]+) {old};", rf"public \1 {new};", text)
        text = re.sub(rf"\bprotected ([\w\[\]<>,\s]+) {old};", rf"protected \1 {new};", text)
        text = re.sub(rf"\bfinal /\* synthetic \*/ TankSceneController {old};", rf"final /* synthetic */ TankSceneController {new};", text)

    # Public method renames (signature-specific)
    method_renames = [
        (r"\bpublic org\.anddev\.andengine\.c\.a a\(DisplayMetrics displayMetrics\)",
         "public org.anddev.andengine.c.a createEngine(DisplayMetrics displayMetrics)"),
        (r"\bpublic void a\(PlayerData playerData\)", "public void updateHudFromPlayerData(PlayerData playerData)"),
        (r"\bpublic void a\(boolean z\)", "public void setSceneActive(boolean z)"),
        (r"\bpublic void a\(com\.bionicpanda\.aquapets\.utilities\.m mVar\)", "public void setFinishListener(com.bionicpanda.aquapets.utilities.m mVar)"),
        (r"\bpublic void a\(com\.bionicpanda\.aquapets\.utilities\.n nVar\)", "public void setTankEventListener(com.bionicpanda.aquapets.utilities.n nVar)"),
        (r"\bpublic void a\(com\.bionicpanda\.aquapets\.utilities\.au auVar\)", "public void setCoinListener(com.bionicpanda.aquapets.utilities.au auVar)"),
        (r"\bpublic void a\(Map<String, Integer> map\)", "public void setFriendTreasureMap(Map<String, Integer> map)"),
        (r"\bpublic void a\(ar arVar\)", "public void loadTankBackground(ar arVar)"),
        (r"\bpublic void a\(\)", "public void loadOwnTankHudIcons()"),
        (r"\bpublic void a\(ab abVar\)", "public void enterFishFoodMode(ab abVar)"),
        (r"\bpublic void b\(\)", "public void loadFriendTankHudIcons()"),
        (r"\bpublic void c\(\)", "public void loadGiftTankHudIcons()"),
        (r"\bpublic void c\(boolean z\)", "public void setInvitedFriendMode(boolean z)"),
        (r"\bpublic void d\(\)", "public void buildGameFont()"),
        (r"\bpublic boolean b\(Map<String, Integer> map\)", "public boolean loadFishIntoTank(Map<String, Integer> map)"),
        (r"\bpublic void b\(boolean z\)", "public void setScreenshotMode(boolean z)"),
        (r"\bpublic void a\(org\.anddev\.andengine\.f\.c\.e eVar\)", "public void loadFishTexturesFromEngine(org.anddev.andengine.f.c.e eVar)"),
        (r"\bpublic org\.anddev\.andengine\.d\.c\.b a\(int i\)", "public org.anddev.andengine.d.c.b createScene(int i)"),
        (r"\bpublic org\.anddev\.andengine\.d\.c\.b a\(int i, String str\)", "public org.anddev.andengine.d.c.b createSceneWithFriend(int i, String str)"),
        (r"\bpublic org\.anddev\.andengine\.d\.c\.b a\(int i, String str, int i2, int i3, int i4\)",
         "public org.anddev.andengine.d.c.b createSceneWithParams(int i, String str, int i2, int i3, int i4)"),
        (r"\bpublic void a\(float f, float f2, float f3\)", "public void onTouchFeed(float f, float f2, float f3)"),
        (r"\bpublic void a\(float f\)", "public void onTouchScroll(float f)"),
        (r"\bpublic void a\(float f, float f2, List<String> list\)", "public void onTouchFeedFish(float f, float f2, List<String> list)"),
        (r"\bpublic void a\(float f, float f2\)", "public void onTouchDown(float f, float f2)"),
        (r"\bpublic void b\(float f\)", "public void setCameraScrollRatio(float f)"),
        (r"\bpublic void e\(\)", "public void centerCamera()"),
        (r"\bpublic void a\(SensorEvent sensorEvent\)", "public void onAccelerometerShake(SensorEvent sensorEvent)"),
        (r"\bpublic void f\(\)", "public void enableDailyPearlChest()"),
        (r"\bpublic void g\(\)", "public void hideOffscreenHudButtons()"),
        (r"\bpublic void a\(int i, int i2, int i3\)", "public void updateHudCounters(int i, int i2, int i3)"),
    ]

    for pat, repl in method_renames:
        text = re.sub(pat, repl, text, count=1)

    # Private helpers
    text = re.sub(r"\bprivate void j\(\)", "private void loadBaseHudTextures()", text, count=1)
    text = re.sub(r"\bprivate void a\(float f, float f2, int i, boolean z\)", "private void showFloatingRewardText(float f, float f2, int i, boolean z)", text, count=1)

    tank_path = GAME / "TankSceneController.java"
    tank_path.write_text(text, encoding="utf-8", newline="\n")
    (ROOT / l_rel).unlink()
    print("Created TankSceneController.java, removed l.java")

    # External references
    for rel in [
        "app/src/main/java/com/bionicpanda/aquapets/game/BaseGameCanvas.java",
        "app/src/main/java/com/bionicpanda/aquapets/game/m.java",
        "app/src/main/java/com/bionicpanda/aquapets/activity/LiveWallpaperActivity.java",
    ]:
        t = read(rel)
        t = t.replace("com.bionicpanda.aquapets.game.l", "com.bionicpanda.aquapets.game.TankSceneController")
        t = re.sub(r"\bprotected l h\b", "protected TankSceneController h", t)
        t = re.sub(r"\bprivate com\.bionicpanda\.aquapets\.game\.TankSceneController e\b",
                   "private com.bionicpanda.aquapets.game.TankSceneController tankController", t)
        t = t.replace("this.e = new com.bionicpanda.aquapets.game.TankSceneController", "this.tankController = new com.bionicpanda.aquapets.game.TankSceneController")
        t = re.sub(r"\bnew l\(", "new TankSceneController(", t)
        t = re.sub(r"\bm\(l lVar", "m(TankSceneController lVar", t)
        t = re.sub(r"final /\* synthetic \*/ l d", "final /* synthetic */ TankSceneController d", t)
        write(rel, t)


def batch5_wiring():
    rel = "app/src/main/java/com/bionicpanda/aquapets/game/BaseGameCanvas.java"
    text = read(rel)
    text = re.sub(r"\bprotected TankSceneController h\b", "protected TankSceneController tankSceneController", text)
    text = text.replace("this.h = new TankSceneController", "this.tankSceneController = new TankSceneController")
    text = re.sub(r"\bthis\.h\.", "this.tankSceneController.", text)

    # Rename controller method calls on tankSceneController
    call_map = [
        (r"\.setSceneActive\(", ".setSceneActive("),
        (r"\.loadFishTexturesFromEngine\(", ".loadFishTexturesFromEngine("),
        (r"\.buildGameFont\(", ".buildGameFont("),
        (r"\.onTouchFeed\(", ".onTouchFeed("),
        (r"\.onTouchScroll\(", ".onTouchScroll("),
        (r"\.onTouchFeedFish\(", ".onTouchFeedFish("),
        (r"\.createEngine\(", ".createEngine("),
        (r"\.updateHudCounters\(", ".updateHudCounters("),
        (r"\.onAccelerometerShake\(", ".onAccelerometerShake("),
        (r"\.setFinishListener\(", ".setFinishListener("),
        (r"\.setTankEventListener\(", ".setTankEventListener("),
        (r"\.setCoinListener\(", ".setCoinListener("),
    ]
    # Methods already renamed in batch4; batch5 only renames field h -> tankSceneController
    write(rel, text)

    # LiveWallpaperActivity uses tankController field already
    lw = read("app/src/main/java/com/bionicpanda/aquapets/activity/LiveWallpaperActivity.java")
    lw = re.sub(r"\bthis\.e\.", "this.tankController.", lw)
    write("app/src/main/java/com/bionicpanda/aquapets/activity/LiveWallpaperActivity.java", lw)


if __name__ == "__main__":
    batch3_fishsprite()
    batch4_tankcontroller()
    batch5_wiring()
    print("Batches 3-5 complete")

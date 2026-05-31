#!/usr/bin/env python3
"""Section 1: am/an/m/x sprite support renames."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GAME = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game"
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"


def read_game(name):
    return (GAME / name).read_text(encoding="utf-8")


def write_game(name, text):
    p = GAME / name
    p.write_text(text, encoding="utf-8", newline="\n")
    print("Wrote", p.name)


def patch_aquapets(rel, fn):
    p = ROOT / rel
    text = fn(p.read_text(encoding="utf-8"))
    p.write_text(text, encoding="utf-8", newline="\n")
    print("Patched", rel)


def main():
    # --- TiledAnimatedSprite (was am) ---
    am = read_game("am.java")
    am = am.replace("public class am extends", "public class TiledAnimatedSprite extends")
    am = am.replace("private an h", "private AnimationFinishedListener animationFinishedListener")
    am = re.sub(r"\bthis\.h\b", "this.animationFinishedListener", am)
    am = am.replace("public float w;", "public float parallaxDepth;")
    am = am.replace("protected float x;", "protected float parallaxOffsetX;")
    am = am.replace("protected boolean y;", "protected boolean mirrorHorizontally;")
    am = re.sub(r"\bthis\.w\b", "this.parallaxDepth", am)
    am = re.sub(r"\bthis\.x\b", "this.parallaxOffsetX", am)
    am = re.sub(r"\bthis\.y\b", "this.mirrorHorizontally", am)
    am = am.replace("(an) null", "(AnimationFinishedListener) null")
    am = re.sub(r"\ban anVar\b", "AnimationFinishedListener listener", am)
    am = re.sub(r"\banVar\b", "listener", am)
    am = re.sub(r"\bpublic am\b", "public TiledAnimatedSprite", am)
    am = am.replace("listener.a(this);", "listener.onAnimationFinished(this);")
    write_game("TiledAnimatedSprite.java", am)

    # --- AnimationFinishedListener (was an) ---
    an = read_game("an.java")
    an = an.replace("public interface an {", "public interface AnimationFinishedListener {")
    an = an.replace("void a(am amVar);", "void onAnimationFinished(TiledAnimatedSprite sprite);")
    write_game("AnimationFinishedListener.java", an)

    # --- TankFishSlot (was m) ---
    m = read_game("m.java")
    m = m.replace("class m {", "class TankFishSlot {")
    m = m.replace("FishDefinition f308a;", "FishDefinition fishDefinition;")
    m = m.replace("int b;", "int count;")
    m = m.replace("int c;", "int textureRegionIndex;")
    m = m.replace("final /* synthetic */ TankSceneController d;", "final /* synthetic */ TankSceneController tankSceneController;")
    m = m.replace("m(TankSceneController lVar", "TankFishSlot(TankSceneController lVar")
    m = re.sub(r"\bthis\.d\b", "this.tankSceneController", m)
    m = re.sub(r"\bthis\.f308a\b", "this.fishDefinition", m)
    m = re.sub(r"\bthis\.b\b", "this.count", m)
    m = re.sub(r"\bthis\.c\b", "this.textureRegionIndex", m)
    m = m.replace("public void a(int i) {", "public void addCount(int i) {")
    write_game("TankFishSlot.java", m)

    # --- FoodPelletProjectile (was x) ---
    x = read_game("x.java")
    x = x.replace("public class x extends am", "public class FoodPelletProjectile extends TiledAnimatedSprite")
    x = x.replace("com.bionicpanda.aquapets.game.x.", "com.bionicpanda.aquapets.game.FoodPelletProjectile.")
    x = x.replace("x.this", "FoodPelletProjectile.this")
    x = x.replace("public void a(float f, float f2) {", "public void setPosition(float f, float f2) {")
    x = x.replace("public boolean a() {", "public boolean isActive() {")
    x = x.replace("public void a(boolean z) {", "public void setActive(boolean z) {")
    x = x.replace("public void b(float f) {", "public void drop(float f) {")
    write_game("FoodPelletProjectile.java", x)

    # --- FishSprite ---
    patch_aquapets(
        "app/src/main/java/com/bionicpanda/aquapets/game/FishSprite.java",
        lambda t: t.replace("extends am", "extends TiledAnimatedSprite")
        .replace("this.w *", "this.parallaxDepth *")
        .replace("- this.x)", "- this.parallaxOffsetX)"),
    )

    # --- TankSceneController ---
    def patch_tsc(t):
        t = t.replace("private x[] foodPelletProjectiles;", "private FoodPelletProjectile[] foodPelletProjectiles;")
        t = t.replace("private ArrayList<m>[] fishSlotsByLayer;", "private ArrayList<TankFishSlot>[] fishSlotsByLayer;")
        t = t.replace("new m(this,", "new TankFishSlot(this,")
        t = t.replace("m mVar", "TankFishSlot slot")
        t = t.replace("mVar.", "slot.")
        t = t.replace(".get(this.bb).a(1)", ".get(this.bb).addCount(1)")
        t = t.replace("new x[5]", "new FoodPelletProjectile[5]")
        t = t.replace("new x(", "new FoodPelletProjectile(")
        t = t.replace("foodPelletProjectiles[i5].a()", "foodPelletProjectiles[i5].isActive()")
        t = t.replace("foodPelletProjectiles[i5].w = f7", "foodPelletProjectiles[i5].parallaxDepth = f7")
        t = t.replace(
            "foodPelletProjectiles[i6].b(TankSceneController.this.aB[i6])",
            "foodPelletProjectiles[i6].drop(TankSceneController.this.aB[i6])",
        )
        t = re.sub(r"(qVar2|qVar|this\.fishSprites\.get\([^)]+\))\.w\b", r"\1.parallaxDepth", t)
        return t

    patch_aquapets("app/src/main/java/com/bionicpanda/aquapets/game/TankSceneController.java", patch_tsc)

    for old in ("am.java", "an.java", "m.java", "x.java"):
        (GAME / old).unlink(missing_ok=True)
        print("Deleted", old)


if __name__ == "__main__":
    main()

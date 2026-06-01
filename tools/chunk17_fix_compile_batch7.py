#!/usr/bin/env python3
"""Chunk 17 batch 7: game sprite corruption, GameCanvasActivity, AndEngine FloatMath."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GAME = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game"
AND = ROOT / "app/src/main/java/org/anddev/andengine"


def patch_file(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in reps:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def patch_floatmath_tree() -> int:
    n = 0
    for path in AND.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        text = text.replace("FloatMath.ceil(", "(float) Math.ceil(")
        text = text.replace("FloatMath.floor(", "(float) Math.floor(")
        text = text.replace("FloatMath.sqrt(", "(float) Math.sqrt(")
        if text != orig:
            path.write_text(text, encoding="utf-8")
            n += 1
    return n


def main() -> None:
    changed: list[str] = []

    n = patch_floatmath_tree()
    if n:
        changed.append(f"AndEngine FloatMath ({n} files)")

    common_game = [
        ("org.anddev.andengine.d.PlayerAchievementCatalog", "org.anddev.andengine.d.b"),
        ("super(f, f2, cVar,", "super(f, f2, fishingMinigameVar,"),
    ]
    for path in GAME.glob("*.java"):
        if patch_file(path, common_game):
            changed.append(str(path.relative_to(ROOT)))

    gca = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/GameCanvasActivity.java"
    text = gca.read_text(encoding="utf-8")
    if "pendingTankReload" not in text:
        text = text.replace(
            "public class GameCanvasActivity extends BaseGameCanvas",
            "public class GameCanvasActivity extends BaseGameCanvas {\n\n    private boolean pendingTankReload",
            1,
        )
        # fix botched insert - do it properly
    gca_reps = [
        ("this.d.s()", "this.application.getTankBackgroundCatalog()"),
        ("this.d.u().a(", "this.application.u().getFood("),
        ("this.d.u().a()", "this.application.u().getAllFood()"),
        ("this.d.q", "this.application.lastServerCheckTimeMs"),
        ("this.d != null", "this.application != null"),
        ("this.d.getResources()", "getResources()"),
        ("this.e && c.tankChanged", "this.pendingTankReload && c.tankChanged"),
        ("this.e = true", "this.pendingTankReload = true"),
        ("this.e = false", "this.pendingTankReload = false"),
        ("this.d.s().a(", "this.application.getTankBackgroundCatalog().getBackground("),
    ]
    # Fix getBackground - catalog uses a() not getBackground - use getTankBackgroundCatalog().a(
    gca_reps = [
        ("this.d.s().a(", "this.application.getTankBackgroundCatalog().a("),
        ("this.d.s()", "this.application.getTankBackgroundCatalog()"),
        ("this.d.u().a(", "this.application.u().getFood("),
        ("this.d.u().a()", "this.application.u().getAllFood()"),
        ("this.d.q", "this.application.lastServerCheckTimeMs"),
        ("this.d != null", "this.application != null"),
        ("this.d.getResources()", "getResources()"),
        ("this.e && c.tankChanged", "this.pendingTankReload && c.tankChanged"),
        ("this.e = true", "this.pendingTankReload = true"),
        ("this.e = false", "this.pendingTankReload = false"),
    ]
    orig = gca.read_text(encoding="utf-8")
    text = orig
    if "private boolean pendingTankReload" not in text:
        text = text.replace(
            "    private static final Random l = new Random();\n",
            "    private static final Random l = new Random();\n    private boolean pendingTankReload;\n",
        )
    for old, new in gca_reps:
        text = text.replace(old, new)
    if text != orig:
        gca.write_text(text, encoding="utf-8")
        changed.append(str(gca.relative_to(ROOT)))

    if patch_file(GAME / "ParallaxScroller.java", [
        ("super.a(gl10, aVar);", "super.a(gl10, camera);"),
        ("public void a(GL10 gl10, org.anddev.andengine.c.a_.a engine)", "public void a(GL10 gl10, org.anddev.andengine.c.a_.a camera)"),
        ("arrayList.get(i2).a(gl10, f, aVar, this.d, this.e, this.f);", "arrayList.get(i2).a(gl10, f, camera, this.d, this.e, this.f);"),
        ("this.b.add(auVar);", "this.b.add(parallaxLayerVar);"),
    ]):
        changed.append("ParallaxScroller.java")

    if patch_file(GAME / "FoodPelletProjectile.java", [
        ("if (BaitDefinition < f)", "if (f < f)"),  # wrong - read jadx
    ]):
        pass

    # FoodPelletProjectile drop() corruption: BaitDefinition was param f compared wrong
    fpp = GAME / "FoodPelletProjectile.java"
    fpp_text = fpp.read_text(encoding="utf-8")
    fpp_orig = fpp_text
    fpp_text = fpp_text.replace("if (BaitDefinition < f)", "if (j() < f)")
    fpp_text = fpp_text.replace("this.J = f;", "this.parallaxOffsetX = f;")
    fpp_text = fpp_text.replace("this.K = f2;", "a_(f, f2);")
    if fpp_text != fpp_orig:
        fpp.write_text(fpp_text, encoding="utf-8")
        changed.append("FoodPelletProjectile.java")

    if patch_file(GAME / "TiledAnimatedSprite.java", [
        ("float h = aVar.h();", "float h = camera.h();"),
        ("gl10.glTranslatef((GlScreenshotCapture - this.parallaxOffsetX)", "gl10.glTranslatef((h - this.parallaxOffsetX)"),
        ("super.a_(gl10, aVar);", "super.a_(gl10, camera);"),
        ("public void a_(GL10 gl10, org.anddev.andengine.c.a_.a engine)", "public void a_(GL10 gl10, org.anddev.andengine.c.a_.a camera)"),
    ]):
        changed.append("TiledAnimatedSprite.java")

    print(f"Patched {len(changed)} items")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

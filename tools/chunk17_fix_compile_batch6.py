#!/usr/bin/env python3
"""Chunk 17 batch 6: AndEngine shadows, TankSceneController, Facebook compile fixes."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
TSC = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game/TankSceneController.java"


def patch_tsc() -> bool:
    text = TSC.read_text(encoding="utf-8")
    orig = text

    # Field R (iconCoin region) shadows com.bionicpanda.aquapets.R — iconCoin field already exists.
    text = text.replace("    private org.anddev.andengine.f.c.d_.b R;\n", "")

    if "storageLabel" not in text.split("private org.anddev.andengine.d.f.a hudLevelText")[0]:
        text = text.replace(
            "    private org.anddev.andengine.d.f.a hudLevelText;",
            "    private org.anddev.andengine.d.f.a storageLabel;\n"
            "    private org.anddev.andengine.d.f.a shareLabel;\n"
            "    private org.anddev.andengine.d.f.a messageLabel;\n"
            "    private org.anddev.andengine.d.f.a shopLabel;\n"
            "    private org.anddev.andengine.d.f.a wallpaperLabel;\n"
            "    private org.anddev.andengine.d.f.a hudLevelText;",
        )

    reps = [
        ("this.fishCatalog.a(", "this.fishCatalog.getFish("),
        ("applicationRef.get().u().a(", "applicationRef.get().getFoodCatalog().getFood("),
        ("a(this.tankEventListenerRef.get().c_());", "setFriendTreasureMap(this.tankEventListenerRef.get().c_());"),
        ("        e();\n        return scene;", "        centerCamera();\n        return scene;"),
        ("return a(i, PlayerData.csf, 0, 0, 0);", "return createSceneWithParams(i, PlayerData.csf, 0, 0, 0);"),
        ("return a(i, str, 0, 0, 0);", "return createSceneWithParams(i, str, 0, 0, 0);"),
        ("org.anddev.andengine.d.a_.TextureLoader[]", "org.anddev.andengine.d.a_.d[]"),
        ("slot.f308a", "slot.fishDefinition"),
        ("slot.b", "slot.count"),
        ("slot.c", "slot.textureRegionIndex"),
        (").getFood(list.get(i8)).c >", ").getFood(list.get(i8)).coinCost >"),
        (").getFood(list.get(i8)).c;", ").getFood(list.get(i8)).coinCost;"),
        (").getFood(list.get(i6)).o;", ").getFood(list.get(i6)).dailyPearlAmount;"),
        (").getFood(list.get(i10)).c <=", ").getFood(list.get(i10)).coinCost <="),
        (").getFood(list.get(i10)).c;", ").getFood(list.get(i10)).coinCost;"),
        (
            "nextInt = b.nextInt((a2.tankZonePreferred - a2.isStationary) + 1) + a2.isStationary;",
            "nextInt = b.nextInt((a2.maxSpecialReturn - a2.minSpecialReturn) + 1) + a2.minSpecialReturn;",
        ),
        (
            "nextInt = b.nextInt((a3.acceleration - a3.maxSpeed) + 1) + a3.maxSpeed;",
            "nextInt = b.nextInt((a3.maxNormalReturn - a3.minNormalReturn) + 1) + a3.minNormalReturn;",
        ),
        (
            "org.anddev.andengine.d.e.TextureLoader textureLoaderVar = new org.anddev.andengine.d.e.d(22.0f, 19.0f, this.iconBackArrow)",
            "org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d(22.0f, 19.0f, this.iconBackArrow)",
        ),
        (
            "        org.anddev.andengine.d.f.a textEntity = new org.anddev.andengine.d.f.a(this.screenWidth / 2, this.coinText.j() + this.coinText.v() + 8.0f, this.gameFont, format, org.anddev.andengine.g.e.CENTER, 26);\n        aVar.a_((this.screenWidth - aVar.d_()) - 14.0f, aVar.j());\n        this.hudSceneLayer.b((org.anddev.andengine.d.b) aVar);",
            "        org.anddev.andengine.d.f.a textEntity = new org.anddev.andengine.d.f.a(this.screenWidth / 2, this.coinText.j() + this.coinText.v() + 8.0f, this.gameFont, format, org.anddev.andengine.g.e.CENTER, 26);\n        textEntity.a_((this.screenWidth - textEntity.d_()) - 14.0f, textEntity.j());\n        this.hudSceneLayer.b((org.anddev.andengine.d.b) textEntity);",
        ),
        ("aVar.j() + aVar.v()", "textEntity.j() + textEntity.v()"),
        ("aVar.i()", "textEntity.i()"),
        ("aVar.j()", "textEntity.j()"),
        (
            "org.anddev.andengine.d.e.TextureLoader textureLoaderVar = new org.anddev.andengine.d.e.d((this.screenWidth - 14) - this.iconMessage.b(), textEntity.j() + textEntity.v(), this.iconMessage)",
            "org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d((this.screenWidth - 14) - this.iconMessage.b(), textEntity.j() + textEntity.v(), this.iconMessage)",
        ),
    ]
    for old, new in reps:
        text = text.replace(old, new)

    # showFloatingRewardText call sites (4-arg float reward popup)
    for old in [
        "a(this.fishFoodSprite.i(), this.fishFoodSprite.j(), nextInt2, true);",
        "a(qVar.i() + (qVar.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (qVar.d_() / 2.0f), qVar.j() - 10.0f, i9, false);",
    ]:
        text = text.replace(old, old.replace("a(", "showFloatingRewardText(", 1))

    text = text.replace(
        "a(this.fishSprites.get(i5).i() + (this.fishSprites.get(i5).parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (this.fishSprites.get(i5).d_() / 2.0f), this.fishSprites.get(i5).j() - 10.0f, i13, true);",
        "showFloatingRewardText(this.fishSprites.get(i5).i() + (this.fishSprites.get(i5).parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (this.fishSprites.get(i5).d_() / 2.0f), this.fishSprites.get(i5).j() - 10.0f, i13, true);",
    )

    if text != orig:
        TSC.write_text(text, encoding="utf-8")
        return True
    return False


def patch_file(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in reps:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []
    if patch_tsc():
        changed.append("TankSceneController.java")

    java_root = ROOT / "app/src/main/java"
    patches = [
        (java_root / "org/anddev/andengine/ui/activity/BaseGameActivity.java", [
            ('c.c("You have to add', 'org.anddev.andengine.g.c.c("You have to add'),
        ]),
        (java_root / "org/anddev/andengine/g/k.java", [
            ("FloatMath.sin(a2)", "(float) Math.sin(a2)"),
            ("FloatMath.cos(a2)", "(float) Math.cos(a2)"),
        ]),
        (java_root / "org/anddev/andengine/g/f.java", [
            ("FloatMath.sin(a2)", "(float) Math.sin(a2)"),
            ("FloatMath.cos(a2)", "(float) Math.cos(a2)"),
        ]),
        (java_root / "com/bionicpanda/aquapets/activity/FriendTankActivity.java", [
            ("FriendTankActivity.b.a(5);", "salesTracker.a(5);"),
        ]),
        (java_root / "com/bionicpanda/aquapets/activity/FishAchievementActivity.java", [
            (").f383a.b,", ").f383a.name,"),
            (").u().a(getResources());", ").getFoodCatalog().loadFromResources(getResources());"),
        ]),
        (java_root / "a/a/oauth/HttpOAuthProvider.java", [
            (
                "        return new HttpResponseAdapter(this.httpClient.execute((HttpUriRequest) bVar.e()));",
                "        try {\n            return new HttpResponseAdapter(this.httpClient.execute((HttpUriRequest) bVar.e()));\n        } catch (IOException e) {\n            throw new a.a.b.d(e);\n        }",
            ),
        ]),
        (java_root / "com/facebook/AuthorizationClient.java", [
            ("    class AuthDialogBuilder extends", "    static class AuthDialogBuilder extends"),
        ]),
        (java_root / "com/facebook/widget/WebDialog.java", [
            (
                "        public CONCRETE setTheme(int i) {\n            this.theme = i;\n            return this;\n        }",
                "        public CONCRETE setTheme(int i) {\n            this.theme = i;\n            return (CONCRETE) this;\n        }",
            ),
        ]),
        (java_root / "com/facebook/Session.java", [
            (
                "                    AuthorizationRequest.this.startActivityDelegate.startActivityForResult(intent, i);",
                "                    Session.AuthorizationRequest.this.startActivityDelegate.startActivityForResult(intent, i);",
            ),
            (
                "                    return AuthorizationRequest.this.startActivityDelegate.getActivityContext();",
                "                    return Session.AuthorizationRequest.this.startActivityDelegate.getActivityContext();",
            ),
        ]),
    ]
    for path, reps in patches:
        if patch_file(path, reps):
            changed.append(str(path.relative_to(ROOT)))

    print(f"Patched {len(changed)} files")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

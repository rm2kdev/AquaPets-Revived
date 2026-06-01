#!/usr/bin/env python3
"""Chunk 17 batch 8: GiftingActivity corruption, AndEngine compile fixes, BPApplication aliases."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch_file(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in reps:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def patch_gifting() -> bool:
    path = JAVA / "com/bionicpanda/aquapets/activity/GiftingActivity.java"
    text = path.read_text(encoding="utf-8")
    orig = text
    # afVar loop var declared as fishingCatchStateVar
    text = re.sub(r"\bafVar\b", "fishingCatchStateVar", text)
    text = re.sub(r"\bafVar2\b", "fishingCatchStateVar2", text)
    text = re.sub(r"\bafVar3\b", "fishingCatchStateVar3", text)
    text = text.replace("at.a(", "StringUtil.a(")
    text = text.replace("if (R &&", "if (isTabletGiftUi &&")
    text = text.replace("if (PlayerAchievementCatalog == null)", "if (b == null)")
    text = text.replace("if (BaitDefinition > 0)", "if (cost > 0)")
    text = text.replace("int j = fishingCatchStateVar.j();", "int cost = fishingCatchStateVar.j();")
    text = text.replace("j.coins -= j;", "j.coins -= cost;")
    text = text.replace("j.pearls -= j;", "j.pearls -= cost;")
    text = text.replace(".getFoodCatalog()", ".u()")
    text = text.replace(".getFish(getResources())", ".loadFromResources(getResources())")
    # private fields accessed from helper tasks in same package
    for field in ("K", "v", "E", "G", "H", "I", "B", "x"):
        text = text.replace(f"private boolean {field} ", f"boolean {field} ")
        text = text.replace(f"private ProgressBar {field}", f"ProgressBar {field}")
        text = text.replace(f"private int {field}", f"int {field}")
        text = text.replace(f"private com.bionicpanda.aquapets.utilities.GiftingFacebookHelper {field}",
                            f"com.bionicpanda.aquapets.utilities.GiftingFacebookHelper {field}")
        text = text.replace(f"private ArrayList<com.bionicpanda.aquapets.game.InviteContact> {field}",
                            f"ArrayList<com.bionicpanda.aquapets.game.InviteContact> {field}")
        text = text.replace(f"private InviteContactListAdapter {field}", f"InviteContactListAdapter {field}")
        text = text.replace(f"private FriendProfileListAdapter {field}", f"FriendProfileListAdapter {field}")
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    if patch_gifting():
        changed.append("GiftingActivity.java")

    patches: list[tuple[Path, list[tuple[str, str]]]] = [
        (JAVA / "com/bionicpanda/aquapets/game/FishSprite.java", [
            ("super(f, f2, fishingMinigameVar,", "super(f, f2, cVar,"),
        ]),
        (JAVA / "a/a/oauth/HttpOAuthProvider.java", [
            (
                "        try {\n            try {\n            return new HttpResponseAdapter(this.httpClient.execute((HttpUriRequest) bVar.e()));\n        } catch (IOException e) {\n            throw new a.a.b.d(e);\n        }\n        } catch (IOException e) {\n            throw new a.a.b.d(e);\n        }",
                "        try {\n            return new HttpResponseAdapter(this.httpClient.execute((HttpUriRequest) bVar.e()));\n        } catch (IOException e) {\n            throw new a.a.b.d(e);\n        }",
            ),
        ]),
        (JAVA / "org/anddev/andengine/ui/activity/BaseGameActivity.java", [
            ("org.anddev.andengine.g.org.anddev.andengine.g.c.c(", "org.anddev.andengine.g.c.c("),
        ]),
        (JAVA / "org/anddev/andengine/c/a.java", [
            ("org.anddev.andengine.sensor.b_.GAME", "org.anddev.andengine.sensor.b.GAME"),
            ("org.anddev.andengine.f.c.a_.a_.a_.a();", "// texture factory init stub"),
            ("private final org.anddev.andengine.c.c_.a l;", "final org.anddev.andengine.c.c_.a l;"),
        ]),
        (JAVA / "org/anddev/andengine/c/c_/a.java", [
            ("private e i = e.SCREEN_BRIGHT;", "private org.anddev.andengine.c.c_.e i = org.anddev.andengine.c.c_.e.SCREEN_BRIGHT;"),
        ]),
        (JAVA / "org/anddev/andengine/f/a_/a.java", [
            ("        b.a().a(this);", "        org.anddev.andengine.f.a_.b.a().a(this);"),
            ("        b.a().b(this);", "        org.anddev.andengine.f.a_.b.a().b(this);"),
        ]),
        (JAVA / "org/anddev/andengine/f/f/f.java", [
            ("semaphore2 = d.f641a;", "semaphore2 = org.anddev.andengine.f.f.d.f641a;"),
            ("semaphore = d.f641a;", "semaphore = org.anddev.andengine.f.f.d.f641a;"),
        ]),
        (JAVA / "org/anddev/andengine/f/f/d.java", [
            ("    private c c;", "    c c;"),
            ("    private h d;", "    h d;"),
        ]),
        (JAVA / "org/anddev/andengine/f/f/j.java", [
            ("    private final org.anddev.andengine.c.a f645a;", "    final org.anddev.andengine.c.a f645a;"),
        ]),
        (JAVA / "org/anddev/andengine/f/e/b.java", [
            ("Float.floatToRawIntBits(r9 + b)", "Float.floatToRawIntBits((float) b)"),
        ]),
        (JAVA / "org/anddev/andengine/a/a.java", [
            ("public abstract class a<T extends b> {", "public abstract class a<T> {"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/GameCanvasActivity.java", [
            ("this.application.lastServerCheckTimeMs", "this.application.q"),
            (").getFood()", ").getAllFood()"),
            ("foodItem.c", "foodItem.coinCost"),
            (").n)", ").dailyPearlChance)"),
            ("at.a(", "com.bionicpanda.aquapets.utilities.StringUtil.a("),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/GameMainMenuMessengerHandler.java", [
            ("this.f242a.aF = true;", "this.f242a.setFoodNotificationPending(true);"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/GameMainMenuActivity.java", [
            ("    private boolean aF = false;", "    private boolean aF = false;\n\n    void setFoodNotificationPending(boolean value) {\n        this.aF = value;\n    }"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/IconSelectionActivity.java", [
            ("SessionState.d(this.b.e);", "SessionState.d(this.b.iconName);"),
            ("BPApplication.b().userIcon = this.b.e;", "BPApplication.b().userIcon = this.b.iconName;"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/InviteContactListAdapter.java", [
            ("at.a(", "com.bionicpanda.aquapets.utilities.StringUtil.a("),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/LiveWallpaperActivity.java", [
            ("onTouchFeed(aVar.b(), aVar.c());", "onTouchFeed(aVar.b(), aVar.c(), System.currentTimeMillis());"),
            ('LogUtil.c("', 'com.bionicpanda.aquapets.utilities.LogUtil.c("'),
            ('LogUtil.a("', 'com.bionicpanda.aquapets.utilities.LogUtil.a("'),
            ("if (CategoryFishRequirement == null)", "if (u == null)"),
            ("HashMap hashMap = new HashMap(u.a());", "HashMap hashMap = new HashMap(u.getAllFood());"),
            ("foodItem.c", "foodItem.coinCost"),
            (")).n)", ")).dailyPearlChance)"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/utilities/BPApplication.java", [
            (
                "    public com.bionicpanda.aquapets.game.FishFoodCatalog u() {\n        return this.D;\n    }",
                "    public com.bionicpanda.aquapets.game.FishFoodCatalog u() {\n        return this.D;\n    }\n\n    public com.bionicpanda.aquapets.game.FishFoodCatalog getFoodCatalog() {\n        return this.D;\n    }",
            ),
        ]),
    ]

    for path, reps in patches:
        if patch_file(path, reps):
            changed.append(str(path.relative_to(ROOT)))

    # GiftingActivity case 3 PlayerAchievementCatalog - second occurrence uses b2
    gifting = JAVA / "com/bionicpanda/aquapets/activity/GiftingActivity.java"
    text = gifting.read_text(encoding="utf-8")
    # Fix duplicate b == null in case 3 where variable is b2
    text = text.replace(
        "com.bionicpanda.aquapets.game.FriendProfile b2 = this.J.b();\n                if (b == null)",
        "com.bionicpanda.aquapets.game.FriendProfile b2 = this.J.b();\n                if (b2 == null)",
    )
    gifting.write_text(text, encoding="utf-8")

    print(f"Patched {len(changed)} files")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

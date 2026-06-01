#!/usr/bin/env python3
"""Fix chunk-8/9 stale type references blocking compileDebugJavaWithJavac."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch(path: Path, replacements: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in replacements:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    gmm = JAVA / "com/bionicpanda/aquapets/activity/GameMainMenuActivity.java"
    if patch(
        gmm,
        [
            ("import android.view.ViewGroup;", "import android.view.View;\nimport android.view.ViewGroup;"),
            ("com.bionicpanda.aquapets.animation.b", "com.bionicpanda.aquapets.animation.PausableRotateAnimation"),
            ("com.bionicpanda.aquapets.animation.a", "com.bionicpanda.aquapets.animation.LoopingAnimationDrawable"),
            ("com.bionicpanda.aquapets.utilities.o", "com.bionicpanda.aquapets.utilities.GameMainMenuFacebookHelper"),
            ("    private n bh;\n    private p bi;", "    private GameMainMenuAnimationSetupTask animationSetupTask;\n    private GameMainMenuServerEventsLoadTask serverEventsLoadTask;"),
            ("new p()", "new GameMainMenuServerEventsLoadTask()"),
            ("new n()", "new GameMainMenuAnimationSetupTask()"),
        ],
    ):
        changed.append(str(gmm.relative_to(ROOT)))

    bait = JAVA / "com/bionicpanda/aquapets/widgets/BaitShopRowWidget.java"
    if patch(
        bait,
        [
            ("com.bionicpanda.aquapets.game.FriendRowWidget", "com.bionicpanda.aquapets.game.BaitDefinition"),
        ],
    ):
        changed.append(str(bait.relative_to(ROOT)))

    launcher = JAVA / "com/bionicpanda/aquapets/activity/BPLauncher.java"
    if patch(
        launcher,
        [
            ("import com.bionicpanda.aquapets.game.PlayerData;", "import com.bionicpanda.aquapets.game.PlayerData;\nimport com.bionicpanda.aquapets.utilities.TinidreamStatsHelper;"),
            ("    private PlayerAchievementDefinition n;", "    private BPLauncherInitTask n;"),
            ("        as.a(this, false);", "        TinidreamStatsHelper.a(this, false);"),
            ("        this.n = new PlayerAchievementDefinition();", "        this.n = new BPLauncherInitTask();"),
            ("            as.a();", "            TinidreamStatsHelper.a();"),
            ("            as.b();", "            TinidreamStatsHelper.b();"),
        ],
    ):
        changed.append(str(launcher.relative_to(ROOT)))

    fish_ach = JAVA / "com/bionicpanda/aquapets/activity/FishAchievementActivity.java"
    if patch(
        fish_ach,
        [
            (
                "import com.bionicpanda.aquapets.game.PlayerData;",
                "import com.bionicpanda.aquapets.game.BaitDefinition;\nimport com.bionicpanda.aquapets.game.GlScreenshotCapture;\nimport com.bionicpanda.aquapets.game.PlayerData;",
            ),
        ],
    ):
        changed.append(str(fish_ach.relative_to(ROOT)))

    iab = JAVA / "com/bionicpanda/aquapets/utilities/IabHelper.java"
    if patch(iab, [("com.a.a.a.FlurryAnalytics", "com.a.a.a.a")]):
        changed.append(str(iab.relative_to(ROOT)))

    for name in (
        "AmazonGetUserIdTask.java",
        "AmazonItemDataTask.java",
        "AmazonPurchaseTask.java",
        "AmazonPurchaseUpdatesTask.java",
    ):
        p = JAVA / "com/bionicpanda/aquapets/activity" / name
        if patch(
            p,
            [
                (
                    "CurrencyShopActivity.AnonymousClass1 anonymousClass1",
                    "Object unused",
                ),
            ],
        ):
            changed.append(str(p.relative_to(ROOT)))

    print(f"Patched {len(changed)} files:")
    for c in changed:
        print(f"  {c}")


if __name__ == "__main__":
    main()

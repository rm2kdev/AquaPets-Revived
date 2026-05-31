#!/usr/bin/env python3
"""Fix activity package corruption and FishNameComparator boolean misuse."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"

PLATFORM_UTIL = AQUAPETS / "utilities/PlatformUtil.java"

FOCUS_METHOD_FIXES = [
    (AQUAPETS / "utilities/BPActivity.java", "playerData"),
    (AQUAPETS / "game/BaseGameCanvas.java", "c"),
    (AQUAPETS / "utilities/BPListActivity.java", "j"),
    (AQUAPETS / "activity/ManageTankActivity.java", "this.x"),
    (AQUAPETS / "activity/SocialActivity.java", "this.f"),
    (AQUAPETS / "activity/LiveWallpaperEngine.java", None),
]

GIFTING_ACTIVITY = AQUAPETS / "activity/GiftingActivity.java"


def write_platform_util():
    if PLATFORM_UTIL.exists():
        return
    PLATFORM_UTIL.write_text(
        """package com.bionicpanda.aquapets.utilities;

import android.os.Build;

/** Honeycomb (API 11)+ feature gate used throughout legacy layout/rendering code. */
public final class PlatformUtil {
    public static final boolean IS_HONEYCOMB_OR_NEWER = Build.VERSION.SDK_INT >= 11;

    private PlatformUtil() {
    }
}
""",
        encoding="utf-8",
        newline="\n",
    )


def fix_activity():
    for path in ROOT.rglob("*"):
        if not path.is_file():
            continue
        if path.suffix not in {".java", ".xml", ".md", ".py"}:
            continue
        try:
            t = path.read_text(encoding="utf-8")
        except (UnicodeDecodeError, OSError):
            continue
        if "activity" not in t:
            continue
        t = t.replace("activity", "activity")
        path.write_text(t, encoding="utf-8", newline="\n")
        print(f"fixed activity in {path.relative_to(ROOT)}")


def fix_focus_methods():
    fixes = {
        AQUAPETS / "utilities/BPActivity.java": (
            r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && playerData\.musicOn\)",
            "if (hasFocus && playerData.musicOn)",
        ),
        AQUAPETS / "game/BaseGameCanvas.java": (
            r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && c\.musicOn\)",
            "if (hasFocus && c.musicOn)",
        ),
        AQUAPETS / "utilities/BPListActivity.java": (
            r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && j\.musicOn\)",
            "if (hasFocus && j.musicOn)",
        ),
        AQUAPETS / "activity/ManageTankActivity.java": (
            r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && this\.x\.musicOn\)",
            "if (hasFocus && this.x.musicOn)",
        ),
        AQUAPETS / "activity/SocialActivity.java": (
            r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && this\.f\.musicOn\)",
            "if (hasFocus && this.f.musicOn)",
        ),
        AQUAPETS / "activity/LiveWallpaperEngine.java": (
            r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && this\.b\.c\)",
            "if (hasFocus && this.b.c)",
        ),
    }
    for path, (pat, rep) in fixes.items():
        if not path.exists():
            continue
        t = path.read_text(encoding="utf-8")
        t = re.sub(pat, rep, t)
        if "onWindowFocusChanged(boolean z)" in t:
            t = t.replace("onWindowFocusChanged(boolean z)", "onWindowFocusChanged(boolean hasFocus)")
            t = t.replace("super.onWindowFocusChanged(z)", "super.onWindowFocusChanged(hasFocus)")
        path.write_text(t, encoding="utf-8", newline="\n")


def fix_gifting_focus_param():
    if not GIFTING_ACTIVITY.exists():
        return
    t = GIFTING_ACTIVITY.read_text(encoding="utf-8")
    t = re.sub(
        r"if \(PlatformUtil\.IS_HONEYCOMB_OR_NEWER && this\.D\.get\(this\.C\[this\.y\]\)\.l\(\)\)",
        "if (z && this.D.get(this.C[this.y]).l())",
        t,
    )
    GIFTING_ACTIVITY.write_text(t, encoding="utf-8", newline="\n")


def fix_social_refresh_task():
    path = AQUAPETS / "activity/SocialRefreshTask.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    t = t.replace("private FishNameComparator(", "private SocialRefreshTask(")
    path.write_text(t, encoding="utf-8", newline="\n")


def fix_platform_flag_usages():
    for path in AQUAPETS.rglob("*.java"):
        t = path.read_text(encoding="utf-8")
        orig = t
        # Skip comparator instantiation contexts
        t = t.replace("new com.bionicpanda.aquapets.game.FishNameComparator()", "@@FISH_NAME_COMPARATOR@@")
        t = t.replace("new FishNameComparator()", "@@FISH_NAME_COMPARATOR@@")
        t = re.sub(r"\bFishNameComparator\b", "PlatformUtil.IS_HONEYCOMB_OR_NEWER", t)
        t = t.replace("@@FISH_NAME_COMPARATOR@@", "new com.bionicpanda.aquapets.game.FishNameComparator()")
        if t != orig:
            if "PlatformUtil" in t and "import com.bionicpanda.aquapets.utilities.PlatformUtil" not in t:
                if t.startswith("package "):
                    t = re.sub(
                        r"(package [^;]+;\n)",
                        r"\1\nimport com.bionicpanda.aquapets.utilities.PlatformUtil;\n",
                        t,
                        count=1,
                    )
            path.write_text(t, encoding="utf-8", newline="\n")


def remove_stale_imports():
    gmm = AQUAPETS / "activity/GameMainMenuActivity.java"
    if gmm.exists():
        t = gmm.read_text(encoding="utf-8")
        t = t.replace("import com.bionicpanda.aquapets.utilities.at;\n", "")
        gmm.write_text(t, encoding="utf-8", newline="\n")


def fix_bpactivity_logging():
    for rel in ("utilities/BPActivity.java", "utilities/BPListActivity.java", "utilities/BPApplication.java"):
        path = AQUAPETS / rel
        if not path.exists():
            continue
        t = path.read_text(encoding="utf-8")
        t = t.replace("c.a(", "LogUtil.a(")
        t = t.replace("a.a(getApplicationContext()", "FlurryAnalytics.a(getApplicationContext()")
        t = t.replace("a.a();", "FlurryAnalytics.a();")
        if rel.endswith("BPListActivity.java"):
            t = t.replace("if (EglConfigChooserBase == null)", "if (j == null)")
        path.write_text(t, encoding="utf-8", newline="\n")


def main():
    write_platform_util()
    fix_activity()
    fix_bpactivity_logging()
    fix_social_refresh_task()
    fix_platform_flag_usages()
    fix_focus_methods()
    fix_gifting_focus_param()
    remove_stale_imports()
    print("chunk10_fix_corruption done")


if __name__ == "__main__":
    main()

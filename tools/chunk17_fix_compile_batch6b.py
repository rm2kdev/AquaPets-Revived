#!/usr/bin/env python3
"""Chunk 17 batch 6b: fix batch6 regressions (R shadows, slot.count, BPApplication.u())."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]


def patch_file(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in reps:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def dedupe_label_fields(tsc: Path) -> bool:
    text = tsc.read_text(encoding="utf-8")
    block = (
        "    private org.anddev.andengine.d.f.a storageLabel;\n"
        "    private org.anddev.andengine.d.f.a shareLabel;\n"
        "    private org.anddev.andengine.d.f.a messageLabel;\n"
        "    private org.anddev.andengine.d.f.a shopLabel;\n"
        "    private org.anddev.andengine.d.f.a wallpaperLabel;\n"
    )
    if text.count(block) > 1:
        text = text.replace(block, "", 1)
        tsc.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []
    java = ROOT / "app/src/main/java"

    if dedupe_label_fields(java / "com/bionicpanda/aquapets/game/TankSceneController.java"):
        changed.append("TankSceneController dedupe labels")

    patches = [
        (java / "org/anddev/andengine/ui/activity/BaseGameActivity.java", [
            (
                "org.anddev.andengine.g.org.anddev.andengine.g.org.anddev.andengine.g.c.c(",
                "org.anddev.andengine.g.c.c(",
            ),
            ('c.c("You have to add', 'org.anddev.andengine.g.c.c("You have to add'),
        ]),
        (java / "com/bionicpanda/aquapets/game/TankSceneController.java", [
            ("slot.textureRegionIndexount", "slot.count"),
            ("getFoodCatalog().getFood(", "u().getFood("),
            ("l.bg", "TankSceneController.bg"),
            ("R.string.", "com.bionicpanda.aquapets.R.string."),
            ("R.bool.", "com.bionicpanda.aquapets.R.bool."),
        ]),
        (java / "com/bionicpanda/aquapets/activity/FishAchievementActivity.java", [
            ("getFoodCatalog().loadFromResources", "u().loadFromResources"),
        ]),
        (java / "com/bionicpanda/aquapets/activity/GiftingActivity.java", [
            ("private static boolean R;", "private static boolean isTabletGiftUi;"),
            ("R = false", "isTabletGiftUi = false"),
            ("R = true", "isTabletGiftUi = true"),
            ("if (R)", "if (isTabletGiftUi)"),
        ]),
        (java / "com/bionicpanda/aquapets/activity/ManageTankActivity.java", [
            ("getFoodCatalog().loadFromResources", "u().loadFromResources"),
        ]),
        (java / "com/facebook/widget/WebDialog.java", [
            ("    public class FeedDialogBuilder extends", "    public static class FeedDialogBuilder extends"),
        ]),
    ]
    for path, reps in patches:
        if patch_file(path, reps):
            changed.append(str(path.relative_to(ROOT)))

    print(f"Patched {len(changed)} items")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

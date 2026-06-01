#!/usr/bin/env python3
"""Chunk 17 compile batch 3: catalogs, GMM R shadow, FishingIconResolver."""
from __future__ import annotations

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

    rod = JAVA / "com/bionicpanda/aquapets/game/RodCatalog.java"
    if patch(rod, [("apVar", "rodDefinitionVar"), ("akVar", "rodLootEntryVar")]):
        changed.append(str(rod.relative_to(ROOT)))

    bait = JAVA / "com/bionicpanda/aquapets/game/BaitCatalog.java"
    if patch(bait, [("jVar", "baitDefinitionVar")]):
        changed.append(str(bait.relative_to(ROOT)))

    gmm = JAVA / "com/bionicpanda/aquapets/activity/GameMainMenuActivity.java"
    if patch(
        gmm,
        [
            ("    public static boolean R;", "    public static boolean pendingRodPurchase;"),
            ("        R = false;", "        pendingRodPurchase = false;"),
            ("            if (R) {", "            if (pendingRodPurchase) {"),
            ("value.graphicPath", "value.d"),
            ("import com.bionicpanda.aquapets.R;\n", "import com.bionicpanda.aquapets.R;\nimport com.bionicpanda.aquapets.game.FishDefinition;\n"),
        ],
    ):
        changed.append(str(gmm.relative_to(ROOT)))

    fir = JAVA / "com/bionicpanda/aquapets/game/FishingIconResolver.java"
    if patch(
        fir,
        [
            ("            case BAIT:", "            case BAIT: // FishingRodState"),
            ("                v a3 = bPApplication.getFishCatalog().a(fishingCatchStateVar.b());", "                FishDefinition a3 = bPApplication.getFishCatalog().getFish(fishingCatchStateVar.b());"),
            ("                    str = a3.e;", "                    str = a3.iconName;"),
            ("            if (fishingCatchStateVar.getFishCatalog() && fishingCatchStateVar.h()) {", "            if (fishingCatchStateVar.m() && fishingCatchStateVar.h()) {"),
            (".getBaitCatalog().a(", ".getBaitCatalog().a("),  # keep
        ],
    ):
        changed.append(str(fir.relative_to(ROOT)))

    for name in ("GameMainMenuServerEventsLoadTask.java",):
        p = JAVA / "com/bionicpanda/aquapets/activity" / name
        if patch(p, [("    private ", "    ")]):
            changed.append(str(p.relative_to(ROOT)))

    # Fix remaining BPLauncher getFishCatalog if any
    bpl = JAVA / "com/bionicpanda/aquapets/activity/BPLauncher.java"
    if patch(
        bpl,
        [
            (").getFoodCatalog().getAllFood()", ").getFoodCatalog().getAllFood()"),
            ("getFishCatalog()", "m()"),
            (".getFish(", ".getFish("),
        ],
    ):
        changed.append(str(bpl.relative_to(ROOT)))

    print(f"Patched {len(changed)} files:")
    for c in changed:
        print(f"  {c}")


if __name__ == "__main__":
    main()

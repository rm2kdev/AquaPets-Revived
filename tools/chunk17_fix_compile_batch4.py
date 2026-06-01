#!/usr/bin/env python3
"""Chunk 17 batch 4: BPApplication getter aliases, GMM animation fields."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
BP = ROOT / "app/src/main/java/com/bionicpanda"


def patch_dir(base: Path, replacements: list[tuple[str, str]]) -> list[str]:
    changed = []
    for path in base.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in replacements:
            text = text.replace(old, new)
        if text != orig:
            path.write_text(text, encoding="utf-8")
            changed.append(str(path.relative_to(ROOT)))
    return changed


def main() -> None:
    common = [
        (".getBaitCatalog()", ".q()"),
        (".getFishCatalog()", ".m()"),
        (".getFoodCatalog()", ".u()"),
    ]
    changed = patch_dir(BP, common)

    gmm = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/GameMainMenuActivity.java"
    text = gmm.read_text(encoding="utf-8")
    orig = text
    text = text.replace("throwMeterAnimation", "C")
    text = text.replace("pullMeterAnimation", "M")
    text = text.replace("a2.name == 100", "a2.d == 100")
    if text != orig:
        gmm.write_text(text, encoding="utf-8")
        changed.append(str(gmm.relative_to(ROOT)))

    ff = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game/FishFoodCatalog.java"
    if patch_dir(ff.parent, [("foodItem.iconName = foodItem.l.substring", "foodItem.iconName = foodItem.iconName.substring")]):
        changed.append(str(ff.relative_to(ROOT)))

    bpl = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/BPLauncher.java"
    text = bpl.read_text(encoding="utf-8")
    orig = text
    text = text.replace("LogUtil.c(BaitDefinition +", 'LogUtil.c("sales=" + g +')
    if text != orig:
        bpl.write_text(text, encoding="utf-8")
        changed.append(str(bpl.relative_to(ROOT)))

    oauth = ROOT / "app/src/main/java/a/a/d/OAuthSignatureBase.java"
    text = oauth.read_text(encoding="utf-8")
    if "throws java.net.URISyntaxException" not in text and "protected void a(" in text:
        text = text.replace(
            "    protected void a(a.a.c.b bVar)",
            "    protected void a(a.a.c.b bVar) throws java.net.URISyntaxException",
        )
        oauth.write_text(text, encoding="utf-8")
        changed.append(str(oauth.relative_to(ROOT)))

    print(f"Patched {len(changed)} files")

if __name__ == "__main__":
    main()

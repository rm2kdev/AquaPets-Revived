#!/usr/bin/env python3
"""Fix achievement call sites after chunk1 rename."""
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"


def patch_file(text):
    text = text.replace("getAchievementCatalog().a().", "getAchievementCatalog().getAllAchievements().")
    text = text.replace("getCategoryCatalog().a().", "getCategoryCatalog().getAllCategories().")
    text = text.replace("getAchievementCatalog().a(getResources()", "getAchievementCatalog().loadFromResources(getResources()")
    text = text.replace("getAchievementCatalog().a(\"", "getAchievementCatalog().getAchievement(\"")
    text = re.sub(r"\(\(BPApplication\) getApplication\(\)\)\.n\(\)", "((BPApplication) getApplication()).getAchievementCatalog()", text)
    text = re.sub(r"\(\(BPApplication\) ([^)]+)\)\.n\(\)", r"((BPApplication) \1).getAchievementCatalog()", text)
    text = re.sub(r"\(\(BPApplication\) getApplication\(\)\)\.o\(\)", "((BPApplication) getApplication()).getCategoryCatalog()", text)
    text = re.sub(r"\(\(BPApplication\) ([^)]+)\)\.o\(\)", r"((BPApplication) \1).getCategoryCatalog()", text)
    text = text.replace(".f323a", ".id")
    text = text.replace(".f325a", ".fishId")
    text = text.replace(".f257a", ".id")
    text = text.replace(".n.entrySet", ".fishRequirements.entrySet")
    return text


def main():
    for path in AQUAPETS.rglob("*.java"):
        orig = path.read_text(encoding="utf-8")
        patched = patch_file(orig)
        if patched != orig:
            path.write_text(patched, encoding="utf-8", newline="\n")
            print(path.relative_to(ROOT))


if __name__ == "__main__":
    main()

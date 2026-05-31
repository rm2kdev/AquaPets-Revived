#!/usr/bin/env python3
"""Chunk 12: boundary-safe al->playerData fix for BPActivity static field stragglers."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
ACTIVITY = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity"

# Skip SocialActivity — its `al` is a local boolean flag, not PlayerData.
AL_FILES = [
    "BaitShopActivity.java",
    "CurrencyShopActivity.java",
    "GameMainMenuActivity.java",
    "IconSelectionActivity.java",
    "RegistrationActivity.java",
    "SettingsActivity.java",
    "RodShopActivity.java",
    "TankShopActivity.java",
    "TankShareActivity.java",
]

PATTERNS = [
    (re.compile(r"\.b\(al\)"), ".b(playerData)"),
    (re.compile(r",\s*al\s*,"), ", playerData,"),
    (re.compile(r",\s*al\s*\)"), ", playerData)"),
    (re.compile(r"\(\s*al\s*,"), "(playerData,"),
    (re.compile(r"=\s*al\s*;"), "= playerData;"),
]


def fix_al_refs():
    for name in AL_FILES:
        path = ACTIVITY / name
        if not path.exists():
            continue
        text = path.read_text(encoding="utf-8")
        updated = text
        for pattern, repl in PATTERNS:
            updated = pattern.sub(repl, updated)
        if updated != text:
            path.write_text(updated, encoding="utf-8", newline="\n")
            print(f"fixed al refs in {name}")


if __name__ == "__main__":
    fix_al_refs()
    print("Chunk 12 helper done.")

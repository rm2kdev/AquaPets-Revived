#!/usr/bin/env python3
"""Replace JADX Flurry mis-refs (AdCreative/FlurryFullscreenTakeoverActivity) in third-party sources."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"

REPLACEMENTS = [
    ("FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL", '"url"'),
    ("AdCreative.kAlignmentCenter", '"center"'),
    ("AdCreative.kFormatBanner", '"banner"'),
    ("AdCreative.kFixWidth", '"width"'),
]
IMPORT_PATTERN = re.compile(
    r"import com\.flurry\.android\.(?:AdCreative|FlurryFullscreenTakeoverActivity);\n"
)


def fix_file(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = IMPORT_PATTERN.sub("", text)
    for old, new in REPLACEMENTS:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed = 0
    for path in JAVA.rglob("*.java"):
        if fix_file(path):
            changed += 1
            print(path.relative_to(ROOT))
    print(f"Fixed {changed} files")


if __name__ == "__main__":
    main()

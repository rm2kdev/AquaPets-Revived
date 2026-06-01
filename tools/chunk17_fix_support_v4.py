#!/usr/bin/env python3
"""Fix android.support.v4 JADX shadowing (int i vs class i)."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SUPPORT = ROOT / "app/src/main/java/android/support"


def main() -> None:
    count = 0
    for path in SUPPORT.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        # int field/method param 'i' shadowing FragmentManager class 'i'
        if "i.f28a" in text:
            text = text.replace("i.f28a", "android.support.v4.app.i.f28a")
        if path.name == "c.java" and "i.JSON_DATA_TAG" in text:
            text = text.replace("i.JSON_DATA_TAG", '"data"')
        if text != orig:
            path.write_text(text, encoding="utf-8")
            count += 1
            print(path.relative_to(ROOT))
    print(f"Fixed {count} support files")


if __name__ == "__main__":
    main()

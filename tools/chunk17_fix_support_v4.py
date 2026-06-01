#!/usr/bin/env python3
"""Fix android.support.v4 JADX shadowing (int i vs class i).

Compile strategy (chunk 17): bundled sources under app/src/main/java/android/support/v4
are excluded in app/build.gradle; com.android.support:support-v4:28.0.0 supplies them.
This script remains for reverting double-FQN corruption if bundled sources are re-enabled.
"""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SUPPORT = ROOT / "app/src/main/java/android/support"


def main() -> None:
    count = 0
    for path in SUPPORT.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        # Undo accidental double-prefix from prior runs
        text = text.replace(
            "android.support.v4.app.android.support.v4.app.i.f28a",
            "android.support.v4.app.i.f28a",
        )
        # int field/method param 'i' shadowing FragmentManager class 'i'
        if "i.f28a" in text and "android.support.v4.app.i.f28a" not in text:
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

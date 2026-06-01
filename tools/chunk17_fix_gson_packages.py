#!/usr/bin/env python3
"""Update package declarations after manual rename com.google.b.a -> a_, b -> b_."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"

REPLACEMENTS = [
    ("package com.google.b.a;", "package com.google.b.a_;"),
    ("package com.google.b.b;", "package com.google.b.b_;"),
    ("com.google.b.a.", "com.google.b.a_."),
    ("com.google.b.b.", "com.google.b.b_."),
]


def main() -> None:
    n = 0
    for f in JAVA.rglob("*.java"):
        text = f.read_text(encoding="utf-8")
        orig = text
        for old, new in REPLACEMENTS:
            text = text.replace(old, new)
        if text != orig:
            f.write_text(text, encoding="utf-8")
            n += 1
    print(f"Updated {n} files")


if __name__ == "__main__":
    main()

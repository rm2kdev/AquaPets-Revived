#!/usr/bin/env python3
"""Rename package com.bionicpanda.aquapets.a -> animation."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
OLD = ROOT / "app/src/main/java/com/bionicpanda/aquapets/a"
NEW = ROOT / "app/src/main/java/com/bionicpanda/aquapets/animation"
OLD_PKG = "com.bionicpanda.aquapets.a"
NEW_PKG = "com.bionicpanda.aquapets.animation"


def main():
    if not OLD.exists():
        print("old animation package missing")
        return
    NEW.mkdir(parents=True, exist_ok=True)
    for path in OLD.glob("*.java"):
        t = path.read_text(encoding="utf-8")
        t = t.replace(f"package {OLD_PKG};", f"package {NEW_PKG};")
        (NEW / path.name).write_text(t, encoding="utf-8", newline="\n")
        path.unlink()
    try:
        OLD.rmdir()
    except OSError:
        pass

    aquapets = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
    for path in aquapets.rglob("*.java"):
        if path.parent.name == "animation":
            continue
        t = path.read_text(encoding="utf-8")
        orig = t
        t = t.replace(OLD_PKG + ".", NEW_PKG + ".")
        t = t.replace(OLD_PKG + ";", NEW_PKG + ";")
        if t != orig:
            path.write_text(t, encoding="utf-8", newline="\n")
    print("animation package rename done")


if __name__ == "__main__":
    main()

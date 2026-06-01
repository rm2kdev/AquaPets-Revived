#!/usr/bin/env python3
"""Fix JADX AndEngine package/type clashes by renaming conflicting subpackages.

When class org.anddev.andengine.P.X (file P/X.java) clashes with subpackage P.X/,
rename subpackage P.X -> P.X_ and update all references project-wide.
"""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
PACKAGES = [
    (ROOT / "app/src/main/java/org/anddev/andengine", "org.anddev.andengine"),
    (ROOT / "app/src/main/java/com/google/b", "com.google.b"),
]
SUFFIX = "_"


def find_clashes(base: Path, pkg_prefix: str) -> list[tuple[str, str]]:
    clashes: list[tuple[str, str]] = []
    for java_file in base.rglob("*.java"):
        rel = java_file.relative_to(base)
        parts = rel.parts
        if len(parts) < 1:
            continue
        simple = java_file.stem
        pkg_parts = parts[:-1]
        subdir = base / Path(*pkg_parts) / simple
        if subdir.is_dir():
            pkg = pkg_prefix + (("." + ".".join(pkg_parts)) if pkg_parts else "")
            clashes.append((pkg, simple))
    # deepest packages first
    clashes.sort(key=lambda x: len(x[0]), reverse=True)
    return clashes


def rename_subpackage(base: Path, pkg_prefix: str, pkg: str, simple: str) -> tuple[str, str]:
    rel_pkg = pkg.removeprefix(pkg_prefix + ".") if pkg != pkg_prefix else ""
    old_dir = (base / Path(*rel_pkg.split(".")) if rel_pkg else base) / simple
    new_name = simple + SUFFIX
    new_dir = base / Path(*rel_pkg.split(".")) / new_name
    if not old_dir.is_dir():
        return pkg, f"{pkg}.{new_name}"
    old_dir.rename(new_dir)
    old_pkg = f"{pkg}.{simple}"
    new_pkg = f"{pkg}.{new_name}"
    for f in new_dir.rglob("*.java"):
        text = f.read_text(encoding="utf-8")
        text = re.sub(
            rf"^package {re.escape(old_pkg)}\b",
            f"package {new_pkg}",
            text,
            flags=re.MULTILINE,
        )
        f.write_text(text, encoding="utf-8")
    return old_pkg, new_pkg


def replace_refs(old_pkg: str, new_pkg: str) -> None:
    needle = old_pkg + "."
    replacement = new_pkg + "."
    for root in (ROOT / "app/src/main/java",):
        for f in root.rglob("*.java"):
            text = f.read_text(encoding="utf-8")
            if needle not in text:
                continue
            patched = text.replace(needle, replacement)
            if patched != text:
                f.write_text(patched, encoding="utf-8")


def main() -> None:
    total = 0
    for base, pkg_prefix in PACKAGES:
        clashes = find_clashes(base, pkg_prefix)
        print(f"{pkg_prefix}: {len(clashes)} clashes")
        ordered = sorted(clashes, key=lambda x: len(x[0]), reverse=True)
        for pkg, simple in ordered:
            old_pkg, new_pkg = rename_subpackage(base, pkg_prefix, pkg, simple)
            print(f"  {old_pkg} -> {new_pkg}")
            replace_refs(old_pkg, new_pkg)
            total += 1
    print(f"Done ({total} renames)")


if __name__ == "__main__":
    main()

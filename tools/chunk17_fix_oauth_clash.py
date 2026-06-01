#!/usr/bin/env python3
"""Fix Signpost OAuth (package a.a) class/package name clashes from JADX.

JADX emits class a.a.a in a/a/a.java alongside subpackage a.a.a.* — illegal in
javac. Renames the four parent types in package a.a:

  a/a/a.java  class a  -> AbstractOAuthProvider.java
  a/a/b.java  class b  -> AbstractOAuthConsumer.java
  a/a/c.java  class c  -> OAuthHelper.java
  a/a/d.java  interface d -> OAuthConsumer.java

Run from repo root: python tools/chunk17_fix_oauth_clash.py
"""
from __future__ import annotations

import re
import shutil
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AA = ROOT / "app/src/main/java/a/a"
EXTRA = [
    ROOT / "app/src/main/java/com/bionicpanda/aquapets/game/TwitterOAuthRequestTask.java",
    ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/PrepareTwitterOAuthActivity.java",
    ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/TwitterOAuthVerifierTask.java",
]

RENAMES = [
    ("a.java", "AbstractOAuthProvider.java", "a", "AbstractOAuthProvider"),
    ("b.java", "AbstractOAuthConsumer.java", "b", "AbstractOAuthConsumer"),
    ("c.java", "OAuthHelper.java", "c", "OAuthHelper"),
    ("d.java", "OAuthConsumer.java", "d", "OAuthConsumer"),
]


def iter_targets() -> list[Path]:
    files = list(AA.rglob("*.java"))
    files.extend(p for p in EXTRA if p.is_file())
    return files


def apply_replacements(text: str) -> str:
    # Never touch package/import lines
    lines = []
    for line in text.splitlines(keepends=True):
        stripped = line.lstrip()
        if stripped.startswith("package ") or stripped.startswith("import "):
            lines.append(line)
            continue
        lines.append(line)
    text = "".join(lines)

    # FQN parent types (not subpackages a.a.a.*, a.a.b.*, etc.)
    text = re.sub(r"(?<![.\w])a\.a\.a(?![.\w])", "a.a.AbstractOAuthProvider", text)
    text = re.sub(r"(?<![.\w])a\.a\.b(?![.\w])", "a.a.AbstractOAuthConsumer", text)
    text = re.sub(r"(?<![.\w])a\.a\.c(?![.\w])", "a.a.OAuthHelper", text)
    text = re.sub(r"(?<![.\w])a\.a\.d(?![.\w])", "a.a.OAuthConsumer", text)

    # Static helpers on OAuthHelper (not new a.a.c.a() constructors)
    text = re.sub(r"(?<!new )a\.a\.OAuthHelper\.([a-z])\(", r"a.a.OAuthHelper.\1(", text)

    # Unqualified OAuthHelper static calls in package a.a
    text = re.sub(r"(?<![.\w])c\.([a-z])\(", r"OAuthHelper.\1(", text)

    text = text.replace("implements d ", "implements OAuthConsumer ")

    return text


def rename_source_files() -> None:
    for old, new, cls_old, cls_new in RENAMES:
        src = AA / old
        if not src.is_file() and (AA / new).is_file():
            src = AA / new
        if not src.is_file():
            continue
        text = src.read_text(encoding="utf-8")
        text = re.sub(
            rf"\b(public\s+)?(abstract\s+)?(class|interface)\s+{cls_old}\b",
            lambda m: f"{m.group(1) or ''}{m.group(2) or ''}{m.group(3)} {cls_new}",
            text,
            count=1,
        )
        # Fix constructor name
        text = re.sub(
            rf"\bpublic\s+{cls_old}\s*\(",
            f"public {cls_new}(",
            text,
            count=1,
        )
        text = apply_replacements(text)
        dst = AA / new
        dst.write_text(text, encoding="utf-8")
        if src != dst and src.is_file():
            src.unlink()


def main() -> None:
    rename_source_files()
    for path in iter_targets():
        if path.name in {r[1] for r in RENAMES}:
            continue
        if not path.is_file():
            continue
        original = path.read_text(encoding="utf-8")
        updated = apply_replacements(original)
        if updated != original:
            path.write_text(updated, encoding="utf-8")
    print("OAuth clash fix applied.")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
"""Repair prefix corruption from utilities.a -> FlurryAnalytics replacing utilities.aa etc."""
import os
import re

ROOT = os.path.join(os.path.dirname(__file__), "..", "app", "src", "main", "java", "com", "bionicpanda", "aquapets")
UTIL = os.path.join(ROOT, "utilities")

VALID = set()
for name in os.listdir(UTIL):
    if name.endswith(".java") and name.startswith("a") and name not in ("FlurryAnalytics.java",):
        VALID.add(name[:-5])

FQ = r"com\.bionicpanda\.aquapets\.utilities\.FlurryAnalytics([a-z][a-z0-9]*)"
SHORT = r"(?<![A-Za-z0-9_.])utilities\.FlurryAnalytics([a-z][a-z0-9]*)"


def target(suffix: str) -> str:
    original = "a" + suffix
    if original == "au":
        return "CoinListener"
    if original in VALID:
        return original
    return None


def repl(m, prefix):
    t = target(m.group(1))
    if t is None:
        return m.group(0)
    return f"{prefix}{t}"


def main():
    java_files = []
    for dirpath, _, files in os.walk(ROOT):
        for fn in files:
            if fn.endswith(".java"):
                java_files.append(os.path.join(dirpath, fn))
    for path in java_files:
        with open(path, encoding="utf-8") as f:
            content = f.read()
        original = content
        content = re.sub(FQ, lambda m: repl(m, "com.bionicpanda.aquapets.utilities."), content)
        content = re.sub(SHORT, lambda m: repl(m, "utilities."), content)
        if content != original:
            with open(path, "w", encoding="utf-8", newline="\n") as f:
                f.write(content)
            print(f"Repaired {path}")


if __name__ == "__main__":
    main()

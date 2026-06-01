#!/usr/bin/env python3
"""Fix stale utilities letter-class imports missed by chunk7."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"

REPLACEMENTS = [
    ("com.bionicpanda.aquapets.utilities.ag", "com.bionicpanda.aquapets.utilities.IabPurchaseFinishedListener"),
    ("com.bionicpanda.aquapets.utilities.ah", "com.bionicpanda.aquapets.utilities.IabSetupFinishedListener"),
    ("com.bionicpanda.aquapets.utilities.ai", "com.bionicpanda.aquapets.utilities.IabListener"),
    ("com.bionicpanda.aquapets.utilities.aj", "com.bionicpanda.aquapets.utilities.IabResult"),
    ("com.bionicpanda.aquapets.utilities.an", "com.bionicpanda.aquapets.utilities.IabPurchaseInfo"),
    ("com.bionicpanda.aquapets.utilities.as", "com.bionicpanda.aquapets.utilities.TinidreamStatsHelper"),
    ("com.bionicpanda.aquapets.utilities.ad", "com.bionicpanda.aquapets.utilities.IabHelper"),
    ("com.bionicpanda.aquapets.utilities.at", "com.bionicpanda.aquapets.utilities.StringUtil"),
]

# Unqualified type names in CurrencyShopActivity fields
TYPE_REPLACEMENTS = [
    (r"\bag\b", "IabPurchaseFinishedListener"),
    (r"\bah\b", "IabSetupFinishedListener"),
    (r"\bai\b", "IabListener"),
    (r"\baj\b", "IabResult"),
    (r"\ban\b", "IabPurchaseInfo"),
    (r"\bas\b", "TinidreamStatsHelper"),
    (r"\bad\b", "IabHelper"),
]


def main() -> None:
    for path in JAVA.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in REPLACEMENTS:
            text = text.replace(old, new)
        if path.name == "CurrencyShopActivity.java":
            for pat, repl in TYPE_REPLACEMENTS:
                text = re.sub(pat, repl, text)
        if text != orig:
            path.write_text(text, encoding="utf-8")
            print("updated", path.relative_to(ROOT))


if __name__ == "__main__":
    main()

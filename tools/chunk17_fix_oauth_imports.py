#!/usr/bin/env python3
"""Add imports to fix a.a.* FQN ambiguity inside single-letter classes/packages."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AA = ROOT / "app/src/main/java/a/a"

IMPORTS_BY_FILE = {
    "a/a/a.java": ["import a.a.AbstractOAuthConsumer;"],
    "a/a/b.java": ["import a.a.AbstractOAuthProvider;"],
    "a/a/a/a.java": ["import a.a.AbstractOAuthConsumer;"],
    "a/a/a/b.java": ["import a.a.AbstractOAuthProvider;"],
    "d/e.java": ["import a.a.c.a;", "import a.a.c.b;"],
    "d/a.java": ["import a.a.c.a;", "import a.a.c.b;"],
    "d/b.java": ["import a.a.c.a;", "import a.a.c.b;"],
    "d/c.java": ["import a.a.c.a;", "import a.a.c.b;"],
    "d/d.java": ["import a.a.c.a;", "import a.a.c.b;"],
    "f.java": ["import a.a.c.b;", "import a.a.c.c;"],
}

REPLACES = [
    (r"extends a\.a\.AbstractOAuthConsumer\b", "extends AbstractOAuthConsumer"),
    (r"extends a\.a\.AbstractOAuthProvider\b", "extends AbstractOAuthProvider"),
    (r"\ba\.a\.c\.b\b", "b"),
    (r"\ba\.a\.c\.a\b", "a"),
    (r"\ba\.a\.c\.c\b", "c"),
]


def add_imports(text: str, imports: list[str]) -> str:
    for imp in imports:
        if imp in text:
            continue
        text = text.replace("package ", f"{imp}\npackage ", 1)
    return text


def main() -> None:
    for rel, imports in IMPORTS_BY_FILE.items():
        path = AA / rel
        if not path.is_file():
            continue
        text = path.read_text(encoding="utf-8")
        text = add_imports(text, imports)
        for pat, repl in REPLACES:
            text = re.sub(pat, repl, text)
        path.write_text(text, encoding="utf-8")
    print("OAuth import ambiguity fixes applied.")


if __name__ == "__main__":
    main()

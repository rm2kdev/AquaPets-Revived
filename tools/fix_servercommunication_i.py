#!/usr/bin/env python3
"""Replace stale servercommunication.i references with ApiRequestTask."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1] / "app" / "src" / "main" / "java"

OLD_IMPORT = "import com.bionicpanda.aquapets.servercommunication.i;"
NEW_IMPORT = "import com.bionicpanda.aquapets.servercommunication.ApiRequestTask;"

REPLACEMENTS = [
    ("com.bionicpanda.aquapets.servercommunication.i", "com.bionicpanda.aquapets.servercommunication.ApiRequestTask"),
]


def main() -> None:
    count = 0
    for path in ROOT.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        original = text
        text = text.replace(OLD_IMPORT, NEW_IMPORT)
        for old, new in REPLACEMENTS:
            text = text.replace(old, new)
        if text != original:
            path.write_text(text, encoding="utf-8")
            count += 1
            print(path.relative_to(ROOT))
    print(f"updated {count} files")


if __name__ == "__main__":
    main()

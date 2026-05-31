#!/usr/bin/env python3
"""Fix constructors whose name does not match the enclosing class (chunk-8 fallout)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / "app/src/main/java/com/bionicpanda/aquapets"


def fix_file(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    m = re.search(r"public\s+class\s+(\w+)", text)
    if not m:
        return False
    class_name = m.group(1)
    pattern = re.compile(rf"(public|private|protected)\s+(?!{class_name}\b)(\w+)\s*\(")
    if not pattern.search(text):
        return False
    new_text = pattern.sub(rf"\1 {class_name}(", text)
    # package-private constructors (no modifier)
    pkg_pattern = re.compile(
        rf"^(\s+)(?!{class_name}\b|public|private|protected|static|final|void|int|boolean|long|float|double|char|if|for|while|switch|try|catch|return|throw|new|synchronized|native|abstract|class|interface|enum|import|package)([A-Za-z_]\w*)\s*\(",
        re.M,
    )
    new_text = pkg_pattern.sub(rf"\1{class_name}(", new_text)
    if new_text != text:
        path.write_text(new_text, encoding="utf-8", newline="\n")
        print(f"fixed constructors in {path.relative_to(ROOT)}")
        return True
    return False


def main():
    count = 0
    for path in SRC.rglob("*.java"):
        if fix_file(path):
            count += 1
    print(f"done ({count} files)")


if __name__ == "__main__":
    main()

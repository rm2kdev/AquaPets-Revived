"""Fix chunk9 field-rename corruption in GameMainMenuActivity.

Renaming UI fields `f`, `h`, `g`, `j` to descriptive names broke calls to
BPActivity.f(int) showDialog helper and local methods h(int), g(int), j()/j(int).
"""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GMM = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/GameMainMenuActivity.java"

text = GMM.read_text(encoding="utf-8")

replacements = [
    ("achievementButtonContainer(", "f("),
    ("sideIconsContainer(3)", "h(3)"),
    ("notificationContainer(100)", "g(100)"),
    ("baitButtonImg(", "j("),
]

for old, new in replacements:
    text = text.replace(old, new)

GMM.write_text(text, encoding="utf-8", newline="\n")
print("Patched", GMM)

#!/usr/bin/env python3
"""Fix chunk-8 AndEngine type corruption in aquapets game + ApiClient imports."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
BP = ROOT / "app/src/main/java/com/bionicpanda/aquapets"

REPLACEMENTS = [
    ("org.anddev.andengine.f.c.d_.FishingMinigame", "org.anddev.andengine.f.c.d_.c"),
    ("org.anddev.andengine.f.c.d.FishingMinigame", "org.anddev.andengine.f.c.d_.c"),
    ("org.anddev.andengine.f.c.TextureAtlas", "com.bionicpanda.aquapets.game.TextureAtlas"),
    ("org.anddev.andengine.f.b.FishingMinigame", "com.bionicpanda.aquapets.game.FishingMinigame"),
    (
        "org.anddev.andengine.f.c.a_.a_.a_.PlayerAchievementCatalog",
        "org.anddev.andengine.f.c.a_.a_.a_.b",
    ),
    ("com.bionicpanda.aquapets.utilities.ServerErrorEvent", "com.bionicpanda.aquapets.servercommunication.ServerErrorEvent"),
    ("import android.net.http.AndroidHttpClient;", "import org.apache.http.impl.client.DefaultHttpClient;"),
    ("AndroidHttpClient", "DefaultHttpClient"),
    ("org.anddev.andengine.c.A", "org.anddev.andengine.c.a"),
    ("com.bionicpanda.aquapets.utilities.f", "com.bionicpanda.aquapets.utilities.ApiResponseCallback"),
    ("com.google.b.TankBackgroundDefinition", "com.google.b.ar"),
    ("com.google.b.RodCatalog", "com.google.b.aq"),
]


def main() -> None:
    changed = []
    for f in BP.rglob("*.java"):
        text = f.read_text(encoding="utf-8")
        orig = text
        for old, new in REPLACEMENTS:
            text = text.replace(old, new)
        if text != orig:
            f.write_text(text, encoding="utf-8")
            changed.append(str(f.relative_to(ROOT)))
    print(f"Patched {len(changed)} files")


if __name__ == "__main__":
    main()

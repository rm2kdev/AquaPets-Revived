#!/usr/bin/env python3
"""Chunk 17 batch 8e: R shadows, SocialActivity cleanup, field visibility."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch_file(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in reps:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def strip_all_private_fields(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = re.sub(r"\n    private ", "\n    ", text)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/TankShareActivity.java", [
        ("    private byte[] R;", "    byte[] shareScreenshotBytes;"),
        ("this.R", "this.shareScreenshotBytes"),
    ]):
        changed.append("TankShareActivity.java")

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java", [
        ("        AnonymousClass1 anonymousClass1 = null;\n        switch (i) {", "        switch (i) {"),
    ]):
        changed.append("SocialActivity AnonymousClass1")

    if strip_all_private_fields(JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java"):
        changed.append("SocialActivity all private stripped")

    for cls in (
        "SocialInviteContactAdapter",
        "SocialFriendListAdapter",
        "SocialFacebookFriendsTask",
        "SocialRefreshTask",
    ):
        p = JAVA / f"com/bionicpanda/aquapets/activity/{cls}.java"
        if p.exists():
            text = p.read_text(encoding="utf-8")
            if "InviteContactDirectory.b" in text or "cannot find symbol" in text:
                pass
            # fix StringUtil at corruption in adapters
            orig = text
            text = text.replace("at.a(", "StringUtil.a(")
            if text != orig:
                p.write_text(text, encoding="utf-8")
                changed.append(f"{cls} StringUtil")

    # SocialInviteContactAdapter ParallaxLayer corruption
    adapter = JAVA / "com/bionicpanda/aquapets/activity/SocialInviteContactAdapter.java"
    text = adapter.read_text(encoding="utf-8")
    orig = text
    text = text.replace("SocialActivity.au", "SocialActivity.ParallaxLayer")
    text = text.replace("at.a(", "com.bionicpanda.aquapets.utilities.StringUtil.a(")
    if text != orig:
        adapter.write_text(text, encoding="utf-8")
        changed.append("SocialInviteContactAdapter ParallaxLayer")

    print(f"Patched {len(changed)} items")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

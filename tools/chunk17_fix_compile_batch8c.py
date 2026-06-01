#!/usr/bin/env python3
"""Chunk 17 batch 8c: SocialActivity R shadow, FishDefinition sell price, OAuth, visibility."""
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


def strip_private_constructor(path: Path, class_name: str) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = text.replace(f"    private {class_name}(", f"    {class_name}(")
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    if patch_file(JAVA / "com/bionicpanda/aquapets/game/FishDefinition.java", [
        (
            "    public int getRarityBaseValue() {",
            "    public int a() {\n        return getRarityBaseValue();\n    }\n\n    public int getRarityBaseValue() {",
        ),
    ]):
        changed.append("FishDefinition.java")

    patches = [
        (JAVA / "a/a/oauth/HttpResponseAdapter.java", [
            (
                "    public InputStream a() {\n        return this.response.getEntity().getContent();\n    }",
                "    public InputStream a() {\n        try {\n            return this.response.getEntity().getContent();\n        } catch (java.io.IOException e) {\n            throw new RuntimeException(e);\n        }\n    }",
            ),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/ManageTankActivity.java", [
            ("a2.category(120);", "a2.a(120);"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/SettingsActivity.java", [
            ("new Messenger(new y(this));", "new Messenger(new SettingsMessengerHandler(this));"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java", [
            ("    private ImageView R;", "    private ImageView shopBadgeIcon;"),
            ("this.R =", "this.shopBadgeIcon ="),
            ("    private static RodCatalog af;", "    private static SocialFacebookHelper af;"),
            ("    private static String RodCatalog;", "    private static String pendingFacebookId;"),
            ("RodCatalog = af.b();", "pendingFacebookId = af.b();"),
            ("if (!at.a(RodCatalog))", "if (!StringUtil.a(pendingFacebookId))"),
            ("this.f.fbId = RodCatalog;", "this.f.fbId = pendingFacebookId;"),
            ("RodCatalog = null;", "pendingFacebookId = null;"),
        ]),
    ]
    for path, reps in patches:
        if patch_file(path, reps):
            changed.append(str(path.relative_to(ROOT)))

    social = JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java"
    text = social.read_text(encoding="utf-8")
    orig = text
    text = re.sub(r"\bat\.a\(", "StringUtil.a(", text)
    if text != orig:
        social.write_text(text, encoding="utf-8")
        changed.append("SocialActivity StringUtil")

    for path, cls in [
        (JAVA / "com/bionicpanda/aquapets/activity/TwitterOAuthVerifierTask.java", "TwitterOAuthVerifierTask"),
        (JAVA / "com/bionicpanda/aquapets/activity/SocialRefreshTask.java", "SocialRefreshTask"),
    ]:
        if strip_private_constructor(path, cls):
            changed.append(f"{cls} constructor")

    bpl = JAVA / "com/bionicpanda/aquapets/activity/BPLauncher.java"
    text = bpl.read_text(encoding="utf-8")
    orig = text
    text = re.sub(r"private (com\.bionicpanda\.aquapets\.[\w\.]+ )([ok])\b", r"\1 \2", text)
    text = re.sub(r"private (ProgressBar )([ok])\b", r"\1 \2", text)
    if text != orig:
        bpl.write_text(text, encoding="utf-8")
        changed.append("BPLauncher.java")

    print(f"Patched {len(changed)} items")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

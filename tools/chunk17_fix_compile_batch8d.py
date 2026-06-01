#!/usr/bin/env python3
"""Chunk 17 batch 8d: SocialActivity visibility, OAuth, BPLauncher, misc."""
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


def strip_private_static_fields(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    # package-private static fields accessed from adapters in same package
    text = re.sub(
        r"private static (ArrayList<[^>]+>|ArrayList<String>|boolean|String|RodCatalog|SocialFacebookHelper|com\.[^;]+) ",
        r"static \1 ",
        text,
    )
    text = re.sub(r"private static Resources ", "static Resources ", text)
    text = re.sub(r"private static int ", "static int ", text)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def strip_private_instance_fields(path: Path, names: list[str]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for name in names:
        text = re.sub(rf"private ([\w<>,\s\.]+) {name}\b", rf"\1 {name}", text)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def strip_private_constructors(path: Path, class_name: str) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = text.replace(f"    private {class_name}(", f"    {class_name}(")
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java", [
        ("this.R.setImageResource", "this.shopBadgeIcon.setImageResource"),
        ("this.q.addView(this.R,", "this.q.addView(this.shopBadgeIcon,"),
        ('hashMap.put("fbid", RodCatalog);', 'hashMap.put("fbid", pendingFacebookId);'),
    ]):
        changed.append("SocialActivity.java")

    if strip_private_static_fields(JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java"):
        changed.append("SocialActivity static fields")

    if strip_private_instance_fields(
        JAVA / "com/bionicpanda/aquapets/activity/SocialActivity.java",
        ["f", "av", "aD", "ay", "ax"],
    ):
        changed.append("SocialActivity instance fields")

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/BPLauncher.java", [
        ("    private static boolean k;", "    static boolean k;"),
        ("    private HashMap<String, HashMap<String, SaleItem>> o;", "    HashMap<String, HashMap<String, SaleItem>> o;"),
    ]):
        changed.append("BPLauncher.java")

    if patch_file(JAVA / "a/a/OAuthHelper.java", [
        (
            "    public static a.a.c.a a(InputStream inputStream) {\n        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));\n        StringBuilder sb = new StringBuilder();\n        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {\n            sb.append(readLine);\n        }\n        return c(sb.toString());\n    }",
            "    public static a.a.c.a a(InputStream inputStream) {\n        try {\n            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));\n            StringBuilder sb = new StringBuilder();\n            for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {\n                sb.append(readLine);\n            }\n            return c(sb.toString());\n        } catch (java.io.IOException e) {\n            throw new RuntimeException(e);\n        }\n    }",
        ),
    ]):
        changed.append("OAuthHelper.java")

    for cls in ("SocialFacebookFriendsTask", "GiftingFacebookFriendsTask"):
        p = JAVA / f"com/bionicpanda/aquapets/activity/{cls}.java"
        if p.exists() and strip_private_constructors(p, cls):
            changed.append(cls)

    print(f"Patched {len(changed)} items")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
"""Chunk 17 batch 8b: follow-up compile fixes after batch8."""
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


def strip_private_fields(path: Path, fields: list[str]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for field in fields:
        text = re.sub(rf"private ([\w<>,\s\.]+) {field}\b", rf"\1 {field}", text)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    patches: list[tuple[Path, list[tuple[str, str]]]] = [
        (JAVA / "org/anddev/andengine/a/a.java", [
            ("public abstract class a<T> {", "public abstract class a<T extends b> {"),
        ]),
        (JAVA / "org/anddev/andengine/audio/sound/Sound.java", [
            ("public interface Sound {", "public interface Sound extends org.anddev.andengine.a.b {\n    default void a() {}\n    default void b() {}"),
        ]),
        (JAVA / "org/anddev/andengine/audio/music/Music.java", [
            ("public interface Music {", "public interface Music extends org.anddev.andengine.a.b {\n    default void a() {}\n    default void b() {}"),
        ]),
        (JAVA / "org/anddev/andengine/f/f/d.java", [
            ("    private static final Semaphore f641a = new Semaphore(1);", "    static final Semaphore f641a = new Semaphore(1);"),
        ]),
        (JAVA / "a/a/oauth/HttpRequestAdapter.java", [
            (
                "    public InputStream d() {\n        if (this.entity == null) {\n            return null;\n        }\n        return this.entity.getContent();\n    }",
                "    public InputStream d() {\n        if (this.entity == null) {\n            return null;\n        }\n        try {\n            return this.entity.getContent();\n        } catch (java.io.IOException e) {\n            throw new RuntimeException(e);\n        }\n    }",
            ),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/GiftingActivity.java", [
            ("d(-j);", "d(-cost);"),
            ("e(-j);", "e(-cost);"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/LiveWallpaperActivity.java", [
            ("com.bionicpanda.aquapets.utilities.com.bionicpanda.aquapets.utilities.LogUtil", "com.bionicpanda.aquapets.utilities.LogUtil"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/LiveWallpaperEngine.java", [
            ("        super(liveWallpaperActivity);", "        super((android.service.wallpaper.WallpaperService) liveWallpaperActivity);"),
            ("        if (hasFocus && this.b.c) {", "        if (z && this.b != null && this.b.c) {"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/LiveWallpaperGlEngine.java", [
            ("        aVar = liveWallpaperActivity.f615a;\n        this.c = new org.anddev.andengine.f.f.j(aVar);",
             "        this.c = new org.anddev.andengine.f.f.j(liveWallpaperActivity.i());"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/utilities/GlRenderThreadGuard.java", [
            ("    private GlRenderThreadGuard(GlRenderThread wVar) {", "    GlRenderThreadGuard(GlRenderThread wVar) {"),
        ]),
        (JAVA / "com/bionicpanda/aquapets/activity/ManageTankActivity.java", [
            ("this.L.maxSpeed", "this.L.f"),
            ("this.L.iconName", "this.L.e"),
            ("this.L.category", "this.L.c"),
            ("this.L.name", "this.L.b"),
            (").getFish(getResources())", ").loadFromResources(getResources())"),
        ]),
    ]

    for path, reps in patches:
        if patch_file(path, reps):
            changed.append(str(path.relative_to(ROOT)))

    if strip_private_fields(JAVA / "com/bionicpanda/aquapets/utilities/GlRenderThread.java", ["e"]):
        changed.append("GlRenderThread.java (e field)")

    if strip_private_fields(
        JAVA / "com/bionicpanda/aquapets/activity/ManageTankActivity.java",
        ["H", "I", "J", "K", "p", "x"],
    ):
        changed.append("ManageTankActivity.java (field visibility)")

    # LiveWallpaperGlEngine unused import cleanup not required for compile

    print(f"Patched {len(changed)} items")
    for p in changed:
        print(f"  {p}")


if __name__ == "__main__":
    main()

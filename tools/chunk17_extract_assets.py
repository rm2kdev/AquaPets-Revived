#!/usr/bin/env python3
"""Extract res/ drawables and assets/ from the original APK into app/src/main/.

Uses zipfile (no apktool required). Maps APK res/drawable-* paths to the
Gradle source tree, preserving density qualifiers (e.g. drawable-hdpi-v4).

Usage (from repo root):
    python tools/chunk17_extract_assets.py
    python tools/chunk17_extract_assets.py --apk path/to.apk --dry-run
"""
from __future__ import annotations

import argparse
import shutil
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_APK = ROOT / "aqua-pets1-3-22.apk"
RES_OUT = ROOT / "app/src/main/res"
ASSETS_OUT = ROOT / "app/src/main/assets"


def extract_drawables(zf: zipfile.ZipFile, dry_run: bool) -> dict[str, int]:
    counts: dict[str, int] = {}
    apk_names = set(zf.namelist())
    for name in sorted(apk_names):
        if not name.startswith("res/drawable") or not name.endswith(".png"):
            continue
        # res/drawable-hdpi/foo.png -> drawable-hdpi-v4/foo.png when -v4 folder exists
        rel = name[len("res/") :]
        parts = rel.split("/", 1)
        if len(parts) == 2 and parts[0].startswith("drawable-") and not parts[0].endswith("-v4"):
            v4_folder = parts[0] + "-v4"
            if (RES_OUT / v4_folder).is_dir():
                rel = v4_folder + "/" + parts[1]
        # foo.png and foo.9.png share one resource name; prefer the nine-patch entry.
        if rel.endswith(".png") and not rel.endswith(".9.png"):
            nine_rel = rel[:-4] + ".9.png"
            apk_nine = "res/" + nine_rel
            if apk_nine in apk_names:
                continue
        dest = RES_OUT / rel
        counts[dest.parent.name] = counts.get(dest.parent.name, 0) + 1
        if dry_run:
            continue
        dest.parent.mkdir(parents=True, exist_ok=True)
        with zf.open(name) as src, open(dest, "wb") as out:
            shutil.copyfileobj(src, out)
    return counts


def extract_assets(zf: zipfile.ZipFile, dry_run: bool) -> int:
    n = 0
    for name in zf.namelist():
        if not name.startswith("assets/") or name.endswith("/"):
            continue
        rel = name[len("assets/") :]
        dest = ASSETS_OUT / rel
        n += 1
        if dry_run:
            continue
        dest.parent.mkdir(parents=True, exist_ok=True)
        with zf.open(name) as src, open(dest, "wb") as out:
            shutil.copyfileobj(src, out)
    return n


def count_pngs(res_dir: Path) -> int:
    return sum(1 for _ in res_dir.rglob("*.png")) if res_dir.is_dir() else 0


def main() -> None:
    p = argparse.ArgumentParser(description="Extract APK drawables and assets")
    p.add_argument("--apk", type=Path, default=DEFAULT_APK)
    p.add_argument("--dry-run", action="store_true")
    args = p.parse_args()

    if not args.apk.is_file():
        raise SystemExit(f"APK not found: {args.apk}")

    with zipfile.ZipFile(args.apk) as zf:
        drawable_counts = extract_drawables(zf, args.dry_run)
        asset_count = extract_assets(zf, args.dry_run)

    total_png = sum(drawable_counts.values())
    print(f"APK: {args.apk.name}")
    print(f"Extracted PNGs: {total_png} across {len(drawable_counts)} drawable folders")
    for folder, c in sorted(drawable_counts.items()):
        print(f"  {folder}: {c}")
    print(f"Extracted asset files: {asset_count}")
    if not args.dry_run:
        print(f"On disk PNG count: {count_pngs(RES_OUT)}")
        font = ASSETS_OUT / "fonts/wonkers.ttf"
        print(f"wonkers.ttf present: {font.is_file()}")


if __name__ == "__main__":
    main()

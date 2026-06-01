#!/usr/bin/env python3
"""Extract nine-patch drawables from APK, skipping plain-PNG duplicates.

APK stores some nine-patches as foo.9.png; aapt2 treats foo.9.png and foo.png as
the same resource name. This script overwrites .9.png from APK and removes
conflicting plain .png siblings.
"""
from __future__ import annotations

import shutil
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
APK = ROOT / "aqua-pets1-3-22.apk"
RES_OUT = ROOT / "app/src/main/res"

NINE_PATCH_NAMES = {
    "com_facebook_button_grey_focused",
    "com_facebook_button_grey_normal",
    "com_facebook_button_grey_pressed",
    "com_facebook_list_divider",
    "com_facebook_list_section_header_background",
    "com_facebook_picker_list_focused",
    "com_facebook_picker_list_longpressed",
    "com_facebook_picker_list_pressed",
    "com_facebook_picker_list_selector_disabled",
    "button_dialog",
    "button_dialog_blue",
    "button_dialog_press",
    "button_gray_dialog",
    "button_gray_dialog_press",
}


def map_dest(apk_path: str) -> Path | None:
    if not apk_path.startswith("res/drawable") or not apk_path.endswith(".png"):
        return None
    rel = apk_path[len("res/") :]
    parts = rel.split("/", 1)
    if len(parts) != 2:
        return None
    folder, filename = parts
    if folder.startswith("drawable-") and not folder.endswith("-v4"):
        v4 = folder + "-v4"
        if (RES_OUT / v4).is_dir():
            folder = v4
    base = filename
    if base.endswith(".9.png"):
        base = base[:-6]  # strip .9.png
    elif base.endswith(".png"):
        base = base[:-4]
    if base not in NINE_PATCH_NAMES:
        return None
    if filename.endswith(".9.png"):
        return RES_OUT / folder / filename
    return None


def demote_nine_patch(path: Path) -> None:
    """Write PNG bytes as a plain drawable (aapt2 rejects some legacy nine-patches)."""
    plain = path.with_name(path.name.replace(".9.png", ".png"))
    plain.write_bytes(path.read_bytes())
    path.unlink(missing_ok=True)
    print(f"  demoted {plain.relative_to(ROOT)} ({plain.stat().st_size} bytes)")


def main() -> None:
    if not APK.is_file():
        raise SystemExit(f"APK not found: {APK}")

    extracted = 0
    removed = 0
    demoted = 0
    with zipfile.ZipFile(APK) as zf:
        for name in zf.namelist():
            dest = map_dest(name)
            if dest is None or not name.endswith(".9.png"):
                continue
            dest.parent.mkdir(parents=True, exist_ok=True)
            with zf.open(name) as src, open(dest, "wb") as out:
                shutil.copyfileobj(src, out)
            extracted += 1
            plain = dest.with_name(dest.name.replace(".9.png", ".png"))
            if plain.is_file():
                plain.unlink()
                removed += 1

    for folder in RES_OUT.iterdir():
        if not folder.is_dir() or not folder.name.startswith("drawable"):
            continue
        for nine in folder.glob("*.9.png"):
            base = nine.name.replace(".9.png", "")
            if base in NINE_PATCH_NAMES:
                demote_nine_patch(nine)
                demoted += 1

    print(f"Extracted {extracted} from APK, removed {removed} plain dupes, demoted {demoted} to plain PNG")


if __name__ == "__main__":
    main()

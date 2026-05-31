#!/usr/bin/env python3
"""Repair chunk-8 ScreenshotCaptureCallback loop-index corruption (per-file)."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / "app/src/main/java/com/bionicpanda/aquapets"


def patch(path: Path, replacements: list[tuple[str, str]], label: str):
    text = path.read_text(encoding="utf-8")
    original = text
    for old, new in replacements:
        if old not in text:
            raise SystemExit(f"{label}: missing expected fragment: {old!r}")
        text = text.replace(old, new)
    if text != original:
        path.write_text(text, encoding="utf-8", newline="\n")
        print(f"patched {path.relative_to(ROOT)}")


def main():
    patch(
        SRC / "game/PlayerData.java",
        [
            ("XP_TO_NEXT_LEVEL[i] = (ScreenshotCaptureCallback / 10) * 100;", "XP_TO_NEXT_LEVEL[i] = (i / 10) * 100;"),
            ("        if (ScreenshotCaptureCallback > 0) {\n            addBaitToInventory", "        if (i > 0) {\n            addBaitToInventory"),
        ],
        "PlayerData",
    )
    patch(
        SRC / "utilities/Base64Exception.java",
        [
            ("public ScreenshotCaptureCallback()", "public Base64Exception()"),
            ("public ScreenshotCaptureCallback(String str)", "public Base64Exception(String str)"),
        ],
        "Base64Exception",
    )
    patch(
        SRC / "activity/FishopediaFishListAdapter.java",
        [("public ScreenshotCaptureCallback(Context context)", "public FishopediaFishListAdapter(Context context)")],
        "FishopediaFishListAdapter",
    )
    for widget, param in [
        ("widgets/FriendRowWidget.java", "i"),
        ("widgets/InventoryFishRowWidget.java", "i"),
        ("widgets/InviteContactRowWidget.java", "i"),
    ]:
        p = SRC / widget
        t = p.read_text(encoding="utf-8")
        t2 = t.replace("ScreenshotCaptureCallback +", f"{param} +")
        if t2 != t:
            p.write_text(t2, encoding="utf-8", newline="\n")
            print(f"patched {p.relative_to(ROOT)}")

    patch(
        SRC / "widgets/CurrencyRowWidget.java",
        [
            ("this.d.setId(ScreenshotCaptureCallback + 9700);", "this.d.setId(i + 9700);"),
            ("layoutParams.addRule(1, ScreenshotCaptureCallback + 9000);", "layoutParams.addRule(1, i + 9000);"),
            ("layoutParams.addRule(3, ScreenshotCaptureCallback + 9700);", "layoutParams.addRule(3, i + 9700);"),
        ],
        "CurrencyRowWidget",
    )
    patch(
        SRC / "widgets/MessageRowWidget.java",
        [
            ("ScreenshotCaptureCallback % 2 == 0", "i % 2 == 0"),
        ],
        "MessageRowWidget",
    )
    patch(
        SRC / "widgets/CategoryRowWidget.java",
        [
            ("ScreenshotCaptureCallback * 100", "i * 100"),
        ],
        "CategoryRowWidget",
    )
    patch(
        SRC / "game/TankWallCommentStore.java",
        [("while (ScreenshotCaptureCallback < jSONArray.length())", "while (i < jSONArray.length())")],
        "TankWallCommentStore",
    )
    patch(
        SRC / "game/FishingCatchState.java",
        [("if (ScreenshotCaptureCallback == 0)", "if (i == 0)")],
        "FishingCatchState",
    )
    patch(
        SRC / "game/TutorialTipState.java",
        [
            ("if (TextureLoader > 22)", "if (d > 22)"),
            ("if (TextureLoader < 0)", "if (d < 0)"),
            ("if (ScreenshotCaptureCallback > 0 && i <= 22)", "if (i > 0 && i <= 22)"),
            ("if (TextureAtlas && d == 16)", "if (e && d == 16)"),
        ],
        "TutorialTipState",
    )
    patch(
        SRC / "activity/SocialActivity.java",
        [("if (ScreenshotCaptureCallback < (ParallaxLayer == 4 ? aB.size() : aA.size()))", "if (i < (ParallaxLayer == 4 ? aB.size() : aA.size()))")],
        "SocialActivity",
    )
    patch(
        SRC / "servercommunication/ApiRequestTask.java",
        [("if (ScreenshotCaptureCallback >= length)", "if (i >= length)")],
        "ApiRequestTask",
    )
    patch(
        SRC / "activity/GiftingActivity.java",
        [("if (ScreenshotCaptureCallback >= 10000 && i <= this.D.size() + 10000)", "if (i >= 10000 && i <= this.D.size() + 10000)")],
        "GiftingActivity",
    )
    for adapter in ("InviteContactListAdapter.java", "FriendProfileListAdapter.java"):
        patch(
            SRC / "activity" / adapter,
            [("if (ScreenshotCaptureCallback == 0)", "if (i == 0)")],
            adapter,
        )
    for shop in ("RodShopActivity.java", "TankShopActivity.java"):
        p = SRC / "activity" / shop
        t = p.read_text(encoding="utf-8")
        t2 = t.replace("ScreenshotCaptureCallback", "i")
        # onKeyDown already uses int i param — safe for both loop counter and keycode checks
        if t2 != t:
            p.write_text(t2, encoding="utf-8", newline="\n")
            print(f"patched {p.relative_to(ROOT)}")
    patch(
        SRC / "activity/TankShareActivity.java",
        [
            ("if (ScreenshotCaptureCallback == 2)", "if (i == 2)"),
            ("if (ScreenshotCaptureCallback != 4)", "if (i != 4)"),
        ],
        "TankShareActivity",
    )
    patch(
        SRC / "activity/ManageTankActivity.java",
        [("if (ScreenshotCaptureCallback != 4)", "if (i != 4)")],
        "ManageTankActivity",
    )
    print("done")


if __name__ == "__main__":
    main()

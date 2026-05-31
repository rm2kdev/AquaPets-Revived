#!/usr/bin/env python3
"""Fix same-package type references after deobfuscation rename."""
import os
import re

ROOT = os.path.join(os.path.dirname(__file__), "..", "app", "src", "main", "java", "com", "bionicpanda", "aquapets")

RENAMES = {
    "widgets": {
        "a": "AchievementRowWidget", "b": "AquaPetsDialog", "c": "AquaPetsDialogBuilder",
        "d": "BaitShopRowWidget", "e": "CurrencyRowWidget", "f": "CategoryFishRowWidget",
        "g": "CategoryRowWidget", "h": "FishopediaRowWidget", "i": "FishFoodShopRowWidget",
        "j": "FriendRowWidget", "k": "InventoryFishRowWidget", "l": "InviteContactRowWidget",
        "m": "TankManageFishRowWidget", "n": "RodShopRowWidget", "o": "TankBackgroundShopRowWidget",
        "p": "MessageRowWidget",
    },
    "utilities": {
        "m": "FinishListener", "n": "TankEventListener", "au": "CoinListener",
        "y": "GameCanvasListener", "z": "OwnTankSceneListener", "u": "FriendTankEventListener",
        "v": "FriendTankSceneListener", "a": "FlurryAnalytics", "b": "SoundLoaderTask",
        "c": "LogUtil", "d": "FacebookLoginHelper", "e": "FacebookSessionCallback",
    },
    "servercommunication": {
        "m": "ApiClient", "g": "SessionState", "a": "ServerEvent", "b": "ServerEventListener",
        "c": "FriendRequestEvent", "d": "MessageEvent", "e": "NewsEvent", "f": "ServerErrorEvent",
        "h": "GiftEvent", "i": "ApiRequestTask", "j": "HttpMethod", "k": "TapjoyPearlEvent",
        "l": "TransactionLogWriter",
    },
}


def pkg_path(package: str) -> str:
    return os.path.join(ROOT, package.replace(".", os.sep))


def w(old: str) -> str:
    return rf"(?<![A-Za-z0-9_]){re.escape(old)}(?![A-Za-z0-9_])"


def fix_file(content: str, mapping: dict) -> str:
    for old in sorted(mapping, key=len, reverse=True):
        new = mapping[old]
        content = re.sub(rf"\bextends\s+{re.escape(old)}\b", f"extends {new}", content)
        content = re.sub(rf"\bimplements\s+{re.escape(old)}\b", f"implements {new}", content)
        content = re.sub(rf"\bnew\s+{re.escape(old)}\s*\(", f"new {new}(", content)
        content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*[;=]", rf"{new} \1;", content)
        content = re.sub(rf"\bComparable<{re.escape(old)}>", f"Comparable<{new}>", content)
        content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*\)", rf"{new} \1)", content)
        content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*,", rf"{new} \1,", content)
        content = re.sub(rf"\(\s*{re.escape(old)}\s+\w", rf"({new} ", content)
        content = re.sub(rf",\s*{re.escape(old)}\s+\w", rf", {new} ", content)
        content = re.sub(rf"\bpublic\s+{re.escape(old)}\s*\(", f"public {new}(", content)
        content = re.sub(rf"\bprotected\s+{re.escape(old)}\s*\(", f"protected {new}(", content)
        content = re.sub(rf"\bprivate\s+{re.escape(old)}\s*\(", f"private {new}(", content)
        content = re.sub(rf"\breturn\s+new\s+{re.escape(old)}\b", f"return new {new}", content)
        content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*\(", rf"{new} \1(", content)
        content = re.sub(rf"\b{re.escape(old)}\.class\b", f"{new}.class", content)
        content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*=", rf"{new} \1=", content)
    return content


def main():
    for package, mapping in RENAMES.items():
        base = pkg_path(package)
        for name in os.listdir(base):
            if not name.endswith(".java"):
                continue
            path = os.path.join(base, name)
            with open(path, encoding="utf-8") as f:
                content = f.read()
            updated = fix_file(content, mapping)
            if updated != content:
                with open(path, "w", encoding="utf-8", newline="\n") as f:
                    f.write(updated)
                print(f"Fixed {path}")


if __name__ == "__main__":
    main()

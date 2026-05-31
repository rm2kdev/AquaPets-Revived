#!/usr/bin/env python3
"""Deobfuscate widgets (section 8), utilities callbacks+batch (section 9), server comm (section 10)."""
import os
import re

ROOT = os.path.join(os.path.dirname(__file__), "..", "app", "src", "main", "java", "com", "bionicpanda", "aquapets")

RENAMES = {
    "widgets": {
        "a": "AchievementRowWidget",
        "b": "AquaPetsDialog",
        "c": "AquaPetsDialogBuilder",
        "d": "BaitShopRowWidget",
        "e": "CurrencyRowWidget",
        "f": "CategoryFishRowWidget",
        "g": "CategoryRowWidget",
        "h": "FishopediaRowWidget",
        "i": "FishFoodShopRowWidget",
        "j": "FriendRowWidget",
        "k": "InventoryFishRowWidget",
        "l": "InviteContactRowWidget",
        "m": "TankManageFishRowWidget",
        "n": "RodShopRowWidget",
        "o": "TankBackgroundShopRowWidget",
        "p": "MessageRowWidget",
    },
    "utilities": {
        "m": "FinishListener",
        "n": "TankEventListener",
        "au": "CoinListener",
        "y": "GameCanvasListener",
        "z": "OwnTankSceneListener",
        "u": "FriendTankEventListener",
        "v": "FriendTankSceneListener",
        "a": "FlurryAnalytics",
        "b": "SoundLoaderTask",
        "c": "LogUtil",
        "d": "FacebookLoginHelper",
        "e": "FacebookSessionCallback",
    },
    "servercommunication": {
        "m": "ApiClient",
        "g": "SessionState",
        "a": "ServerEvent",
        "b": "ServerEventListener",
        "c": "FriendRequestEvent",
        "d": "MessageEvent",
        "e": "NewsEvent",
        "f": "ServerErrorEvent",
        "h": "GiftEvent",
        "i": "ApiRequestTask",
        "j": "HttpMethod",
        "k": "TapjoyPearlEvent",
        "l": "TransactionLogWriter",
    },
}


def pkg_path(package: str) -> str:
    return os.path.join(ROOT, package.replace(".", os.sep))


def word(old: str) -> str:
    return rf"(?<![A-Za-z0-9_]){re.escape(old)}(?![A-Za-z0-9_])"


def rename_class_in_file(content: str, old: str, new: str, package: str) -> str:
    pkg = f"com.bionicpanda.aquapets.{package}"
    content = re.sub(
        rf"\b(public\s+)?(abstract\s+)?(class|interface|enum)\s+{re.escape(old)}\b",
        lambda m: f"{m.group(1) or ''}{m.group(2) or ''}{m.group(3)} {new}",
        content,
        count=1,
    )
    content = content.replace(f"{pkg}.{old}.", f"{pkg}.{new}.")
    content = re.sub(word(old) + r"\.this\b", f"{new}.this", content)
    content = re.sub(rf"\bnew\s+{re.escape(old)}\s*\(", f"new {new}(", content)
    content = re.sub(rf"\bextends\s+{re.escape(old)}\b", f"extends {new}", content)
    content = re.sub(rf"\bimplements\s+{re.escape(old)}\b", f"implements {new}", content)
    content = re.sub(rf"\binstanceof\s+{re.escape(old)}\b", f"instanceof {new}", content)
    content = re.sub(rf"Comparable<{re.escape(old)}>", f"Comparable<{new}>", content)
    # same-package type uses: return types, params, fields, casts
    content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*[;=]", rf"{new} \1;", content)
    content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*\(", rf"{new} \1(", content)
    content = re.sub(rf"\(\s*{re.escape(old)}\s+\w", rf"({new} ", content)
    content = re.sub(rf",\s*{re.escape(old)}\s+\w", rf", {new} ", content)
    content = re.sub(rf"\b{re.escape(old)}\s+(\w+)\s*\)", rf"{new} \1)", content)
    return content


def rename_files():
    for package, mapping in RENAMES.items():
        base = pkg_path(package)
        # longer symbols first (e.g. au before a)
        for old in sorted(mapping, key=len, reverse=True):
            new = mapping[old]
            old_path = os.path.join(base, f"{old}.java")
            new_path = os.path.join(base, f"{new}.java")
            if not os.path.isfile(old_path):
                print(f"SKIP missing: {old_path}")
                continue
            if os.path.isfile(new_path):
                os.remove(new_path)
            with open(old_path, encoding="utf-8") as f:
                content = f.read()
            content = rename_class_in_file(content, old, new, package)
            with open(new_path, "w", encoding="utf-8", newline="\n") as f:
                f.write(content)
            os.remove(old_path)
            print(f"Renamed {package}/{old}.java -> {new}.java")


def replace_refs_in_all_files():
    java_files = []
    for dirpath, _, filenames in os.walk(ROOT):
        for fn in filenames:
            if fn.endswith(".java"):
                java_files.append(os.path.join(dirpath, fn))

    for package, mapping in RENAMES.items():
        pkg = f"com.bionicpanda.aquapets.{package}"
        for old in sorted(mapping, key=len, reverse=True):
            new = mapping[old]
            fq_old = f"{pkg}.{old}"
            fq_new = f"{pkg}.{new}"
            short_old = f"{package}.{old}"
            short_new = f"{package}.{new}"
            for path in java_files:
                with open(path, encoding="utf-8") as f:
                    content = f.read()
                original = content
                content = re.sub(re.escape(fq_old) + r"(?![A-Za-z0-9_])", fq_new, content)
                content = re.sub(word(short_old), short_new, content)
                if content != original:
                    with open(path, "w", encoding="utf-8", newline="\n") as f:
                        f.write(content)


def main():
    rename_files()
    replace_refs_in_all_files()
    print("Done.")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
"""Fix remaining unqualified game type references after FQN sweep."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"
FQN_GAME = "com.bionicpanda.aquapets.game."

TYPE_RENAMES = [
    ("az", "TankWallCommentStore"),
    ("ax", "FishFoodSprite"),
    ("aw", "DailyTipCatalog"),
    ("av", "DailyTipDefinition"),
    ("ay", "TutorialTipState"),
    ("aq", "RodCatalog"),
    ("ap", "RodDefinition"),
    ("ab", "FishFoodItem"),
    ("ac", "FishFoodCatalog"),
    ("ad", "FriendProfile"),
    ("ae", "FriendList"),
    ("am", "TiledAnimatedSprite"),
    ("an", "AnimationFinishedListener"),
    ("at", "ParallaxScroller"),
    ("au", "ParallaxLayer"),
    ("ai", "EntityLayer"),
    ("af", "FishingCatchState"),
    ("ag", "FishingRodState"),
    ("ah", "FishingIconResolver"),
    ("ak", "RodLootEntry"),
    ("al", "TwitterOAuthRequestTask"),
    ("ao", "PlayerDataXmlHandler"),
    ("aa", "FishCategoryComparator"),
    ("ar", "TankBackgroundDefinition"),
    ("as", "TankBackgroundCatalog"),
    ("aj", "RodLootTableRegistry"),
    ("w", "FishCatalog"),
    ("x", "FoodPelletProjectile"),
    ("v", "FishDefinition"),
    ("q", "FishSprite"),
    ("l", "TankSceneController"),
    ("m", "TankFishSlot"),
    ("j", "BaitDefinition"),
    ("k", "BaitCatalog"),
    ("o", "InviteContact"),
    ("p", "InviteContactDirectory"),
    ("n", "TankWallComment"),
    ("y", "FishRarityComparator"),
    ("z", "FishNameComparator"),
    ("r", "FishIdComparator"),
    ("a", "PlayerAchievementDefinition"),
    ("b", "PlayerAchievementCatalog"),
    ("s", "CategoryAchievementDefinition"),
    ("t", "CategoryAchievementCatalog"),
    ("u", "CategoryFishRequirement"),
    ("c", "FishingMinigame"),
    ("d", "TextureLoader"),
    ("e", "TextureAtlas"),
    ("f", "ScreenshotHelper"),
    ("g", "RenderHelper"),
    ("h", "GlScreenshotCapture"),
    ("i", "ScreenshotCaptureCallback"),
]

# Files where `new ar()` is Gson, not TankBackgroundDefinition
GSON_AR_FILES = {
    "ApiRequestTask.java",
    "FriendTankActivity.java",
}


def type_patterns(old, new):
    pats = [
        (rf"\bpublic {re.escape(old)}\b", f"public {new}"),
        (rf"\bprivate {re.escape(old)}\b", f"private {new}"),
        (rf"\bprotected {re.escape(old)}\b", f"protected {new}"),
        (rf"\bstatic {re.escape(old)}\b", f"static {new}"),
        (rf"\bnew {re.escape(old)}\(", f"new {new}("),
        (rf"\b{re.escape(old)}\[\]", f"{new}[]"),
        (rf"\bArrayList<{re.escape(old)}>", f"ArrayList<{new}>"),
        (rf"\bHashMap<String, {re.escape(old)}>", f"HashMap<String, {new}>"),
        (rf"\bMap<String, {re.escape(old)}>", f"Map<String, {new}>"),
        (rf"\bIterator<{re.escape(old)}>", f"Iterator<{new}>"),
        (rf"\bComparator<{re.escape(old)}>", f"Comparator<{new}>"),
        (rf"\bComparable<{re.escape(old)}>", f"Comparable<{new}>"),
        (rf"\({re.escape(old)} ", f"({new} "),
        (rf", {re.escape(old)} ", f", {new} "),
        (rf" {re.escape(old)} {re.escape(old)}Var\b", f" {new} {new[0].lower()}{new[1:]}Var"),
        (rf" {re.escape(old)} {re.escape(old)}Var2\b", f" {new} {new[0].lower()}{new[1:]}Var2"),
        (rf" {re.escape(old)} next\b", f" {new} next"),
        (rf" {re.escape(old)} value\b", f" {new} value"),
        (rf" {re.escape(old)} a2\b", f" {new} a2"),
        (rf" {re.escape(old)} s\b", f" {new} s"),
        (rf" {re.escape(old)} {re.escape(old)}Var\b", f" {new} {new[0].lower()}{new[1:]}Var"),
        (rf"\b{re.escape(old)} {re.escape(old)}Var\b", f"{new} {new[0].lower()}{new[1:]}Var"),
        (rf"return {re.escape(old)}\.", f"return {new}."),
    ]
    if len(old) > 1:
        pats.append((rf"(?<![A-Za-z0-9_]){re.escape(old)}(?![A-Za-z0-9_])", new))
    return pats


def patch_file(text, old, new, skip_gson_ar=False):
    if skip_gson_ar and old == "ar":
        # skip new ar() gson calls
        text = re.sub(rf"\bpublic {re.escape(old)}\b", f"public {new}", text)
        text = re.sub(rf"\bprivate {re.escape(old)}\b", f"private {new}", text)
        text = re.sub(rf"\bprotected {re.escape(old)}\b", f"protected {new}", text)
        text = re.sub(rf"\bstatic {re.escape(old)}\b", f"static {new}", text)
        text = re.sub(rf"\bArrayList<{re.escape(old)}>", f"ArrayList<{new}>", text)
        text = re.sub(rf"\({re.escape(old)} ", f"({new} ", text)
        text = re.sub(rf", {re.escape(old)} ", f", {new} ", text)
        text = re.sub(rf" {re.escape(old)} value\b", f" {new} value", text)
        text = re.sub(rf" {re.escape(old)} a2\b", f" {new} a2", text)
        text = re.sub(rf" {re.escape(old)} B\b", f" {new} B", text)
        text = re.sub(rf" {re.escape(old)} c\b", f" {new} c", text)
        text = re.sub(rf" {re.escape(old)} r\b", f" {new} r", text)
        return text
    for pat, repl in type_patterns(old, new):
        text = re.sub(pat, repl, text)
    return text


def uses_game_type(text, old, new):
    if re.search(rf"import {re.escape(FQN_GAME)}{re.escape(new)}\s*;", text):
        return True
    if re.search(rf"import {re.escape(FQN_GAME)}{re.escape(old)}\s*;", text):
        return True
    if re.search(rf"{re.escape(FQN_GAME)}{re.escape(new)}\b", text):
        return True
    return False


def patch_constructors(text):
    text = re.sub(r"\bpublic k\(\)", "public BaitCatalog()", text)
    text = re.sub(r"\bpublic k\(", "public BaitCatalog(", text)
    text = re.sub(r"\bpublic ap a\(", "public RodDefinition a(", text)
    text = re.sub(r"\bpublic j a\(", "public BaitDefinition a(", text)
    text = re.sub(r"\bpublic af a\(", "public FishingCatchState a(", text)
    text = re.sub(r"\bpublic ag c\(\)", "public FishingRodState c()", text)
    return text


def targeted():
    patches = {
        AQUAPETS / "activity/TankShareActivity.java": [
            ("private static ap U", "private static com.bionicpanda.aquapets.utilities.TankShareFacebookHelper U"),
        ],
        AQUAPETS / "servercommunication/FriendRequestEvent.java": [
            ("public ad e", "public FriendProfile e"),
            ("new ad()", "new FriendProfile()"),
        ],
        AQUAPETS / "widgets/FriendRowWidget.java": [
            ("import com.bionicpanda.aquapets.game.FriendProfile;", "import com.bionicpanda.aquapets.game.FriendProfile;"),
            ("public ad f385a", "public FriendProfile f385a"),
            ("FriendRowWidget(Context context, ad adVar", "FriendRowWidget(Context context, FriendProfile adVar"),
            ("void a(ad adVar", "void a(FriendProfile adVar"),
            ("String a(Context context, ad adVar)", "String a(Context context, FriendProfile adVar"),
        ],
    }
    for path, replacements in patches.items():
        if not path.exists():
            continue
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in replacements:
            text = text.replace(old, new)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def main():
    ordered = sorted(TYPE_RENAMES, key=lambda x: len(x[0]), reverse=True)

    for path in GAME.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in ordered:
            text = patch_file(text, old, new)
        text = patch_constructors(text)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")

    for path in AQUAPETS.rglob("*.java"):
        if path.parts[-2] == "game":
            continue
        text = path.read_text(encoding="utf-8")
        orig = text
        skip_gson = path.name in GSON_AR_FILES
        for old, new in ordered:
            if uses_game_type(text, old, new) or re.search(
                rf"\b(public |private |protected |static |new |ArrayList<|Iterator<|HashMap<String, )?{re.escape(old)}\b", text
            ):
                # only patch if file references the short type in type-like contexts
                if re.search(rf"\b{re.escape(old)} (value|next|Var|a2|s|c|r|B|e|f385a|U)\b", text) or re.search(
                    rf"\b(private|public|protected|static) {re.escape(old)}\b", text
                ) or re.search(rf"\bnew {re.escape(old)}\(", text) or re.search(rf"ArrayList<{re.escape(old)}>", text) or re.search(
                    rf"\({re.escape(old)} ", text
                ) or re.search(rf", {re.escape(old)} ", text) or re.search(rf" {re.escape(old)} {re.escape(old)}Var", text):
                    text = patch_file(text, old, new, skip_gson_ar=skip_gson)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")

    targeted()
    print("chunk8_fix_short_types done")


if __name__ == "__main__":
    main()

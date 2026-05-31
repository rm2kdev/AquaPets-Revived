#!/usr/bin/env python3
"""Chunk 7: remaining utilities letter classes (IAB, EGL, Facebook, helpers)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
UTILITIES = AQUAPETS / "utilities"
FQN_PREFIX = "com.bionicpanda.aquapets.utilities."

# Longer symbols first where listed; dependency order handled in rename_file extras.
RENAMES = [
    ("aj", "IabResult"),
    ("ac", "IabException"),
    ("an", "IabPurchaseInfo"),
    ("ao", "IabSecurityHelper"),
    ("ad", "IabHelper"),
    ("ag", "IabPurchaseFinishedListener"),
    ("ah", "IabSetupFinishedListener"),
    ("ae", "IabConsumeFinishedListener"),
    ("af", "IabQueryInventoryFinishedListener"),
    ("ai", "IabListener"),
    ("at", "StringUtil"),
    ("ar", "SoundEffectPlayer"),
    ("as", "TinidreamStatsHelper"),
    ("am", "PlayerDataSaveHelper"),
    ("al", "NotificationApiCallback"),
    ("ak", "NotificationServiceHandler"),
    ("aa", "GiftingFacebookHelper"),
    ("ap", "TankShareFacebookHelper"),
    ("aq", "SocialFacebookHelper"),
    ("ab", "FoodDropListener"),
    ("h", "Base64Util"),
    ("i", "Base64Exception"),
    ("j", "EglConfigChooserBase"),
    ("k", "ComponentSizeEglConfigChooser"),
    ("l", "DefaultEglConfigChooser"),
    ("p", "DefaultEglContextFactory"),
    ("q", "DefaultEglWindowSurfaceFactory"),
    ("s", "EglHelper"),
    ("x", "GlRenderThreadGuard"),
    ("w", "GlRenderThread"),
    ("f", "ApiResponseCallback"),
    ("g", "ScreenshotCaptureCallback"),
    ("r", "DeviceRegistrationJsonBuilder"),
    ("t", "Sha1HashUtil"),
    ("o", "GameMainMenuFacebookHelper"),
]

RENAME_EXTRAS = {
    "k": [(r"\bextends j\b", "extends EglConfigChooserBase")],
    "l": [(r"\bextends k\b", "extends ComponentSizeEglConfigChooser")],
    "x": [
        (r"\bw wVar\b", "GlRenderThread wVar"),
        (r"\bprivate x\(w wVar\)", "private GlRenderThreadGuard(GlRenderThread wVar)"),
    ],
    "w": [
        (r"\bextends u\b", "extends LiveWallpaperEngine"),  # no-op guard
        (r"\bprivate w e\b", "private GlRenderThread e"),
        (r"\bprivate s u\b", "private EglHelper u"),
        (r"\bprivate final x d\b", "private final GlRenderThreadGuard d"),
        (r"\bnew x\(this\)", "new GlRenderThreadGuard(this)"),
        (r"\bw\(org", "GlRenderThread(org"),
    ],
}


def replace_fqn_safe(text, old, new):
    pattern = rf"com\.bionicpanda\.aquapets\.utilities\.{re.escape(old)}(?![a-z])"
    return re.sub(pattern, FQN_PREFIX + new, text)


def rename_file(old, new):
    old_p = UTILITIES / f"{old}.java"
    new_p = UTILITIES / f"{new}.java"
    if not old_p.exists():
        return
    text = old_p.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {old}\b", f"class {new}", text)
    text = re.sub(rf"\binterface {old}\b", f"interface {new}", text)
    for pattern, repl in RENAME_EXTRAS.get(old, []):
        text = re.sub(pattern, repl, text)
    new_p.write_text(text, encoding="utf-8", newline="\n")
    old_p.unlink()
    print(f"{old}.java -> {new}.java")


def replace_fqn_all():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in RENAMES:
            text = replace_fqn_safe(text, old, new)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_short_names_in_file(text, old, new):
    if len(old) == 1:
        patterns = [
            (rf"\bextends {re.escape(old)}\b", f"extends {new}"),
            (rf"\bimplements {re.escape(old)}\b", f"implements {new}"),
            (rf"\bnew {re.escape(old)}\(", f"new {new}("),
            (rf"\({re.escape(old)} ", f"({new} "),
            (rf", {re.escape(old)} ", f", {new} "),
            (rf" {re.escape(old)} (\w+[;=])", rf" {new} \1"),
            (rf" {re.escape(old)} (\w+\))", rf" {new} \1"),
            (rf"throws {re.escape(old)}\b", f"throws {new}"),
            (rf"catch \({re.escape(old)} ", f"catch ({new} "),
        ]
        for pat, repl in patterns:
            text = re.sub(pat, repl, text)
        return text
    return re.sub(rf"(?<![A-Za-z0-9_]){re.escape(old)}(?![A-Za-z0-9_])", new, text)


def patch_imported_and_utilities_short_names():
    ordered = sorted(RENAMES, key=lambda x: len(x[0]), reverse=True)
    for path in AQUAPETS.rglob("*.java"):
        rel = path.relative_to(AQUAPETS)
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in ordered:
            import_pat = rf"import com\.bionicpanda\.aquapets\.utilities\.{re.escape(old)}\s*;"
            has_import = re.search(import_pat, text) is not None
            in_renamed_file = path.name == f"{new}.java"
            if has_import or in_renamed_file:
                if has_import:
                    text = re.sub(import_pat, f"import {FQN_PREFIX}{new};", text)
                if len(old) == 1 or in_renamed_file:
                    text = patch_short_names_in_file(text, old, new)
                elif has_import:
                    text = patch_short_names_in_file(text, old, new)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_targeted():
    patches = {
        AQUAPETS / "activity/GameMainMenuActivity.java": [
            ("private com.bionicpanda.aquapets.utilities.o aM", "private com.bionicpanda.aquapets.utilities.GameMainMenuFacebookHelper aM"),
            ("new com.bionicpanda.aquapets.utilities.o(this)", "new com.bionicpanda.aquapets.utilities.GameMainMenuFacebookHelper(this)"),
        ],
        AQUAPETS / "activity/GiftingActivity.java": [
            ("private com.bionicpanda.aquapets.utilities.aa B", "private com.bionicpanda.aquapets.utilities.GiftingFacebookHelper B"),
            ("new com.bionicpanda.aquapets.utilities.aa(this)", "new com.bionicpanda.aquapets.utilities.GiftingFacebookHelper(this)"),
        ],
        AQUAPETS / "activity/TankShareActivity.java": [
            ("import com.bionicpanda.aquapets.utilities.ap;", "import com.bionicpanda.aquapets.utilities.TankShareFacebookHelper;"),
            ("new ap(this)", "new TankShareFacebookHelper(this)"),
        ],
        AQUAPETS / "activity/SocialActivity.java": [
            ("import com.bionicpanda.aquapets.utilities.aq;", "import com.bionicpanda.aquapets.utilities.SocialFacebookHelper;"),
            ("new aq(this)", "new SocialFacebookHelper(this)"),
        ],
        AQUAPETS / "activity/CurrencyShopActivity.java": [
            ("private com.bionicpanda.aquapets.utilities.ad F", "private com.bionicpanda.aquapets.utilities.IabHelper F"),
            ("new com.bionicpanda.aquapets.utilities.ad(this", "new com.bionicpanda.aquapets.utilities.IabHelper(this"),
            ("ai h = new ai()", "IabListener h = new IabListener()"),
            ("ag i = new ag()", "IabPurchaseFinishedListener i = new IabPurchaseFinishedListener()"),
            ("new ah()", "new IabSetupFinishedListener()"),
            ("void a(aj ajVar, an anVar)", "void a(IabResult ajVar, IabPurchaseInfo anVar)"),
            ("void a(an anVar, aj ajVar)", "void a(IabPurchaseInfo anVar, IabResult ajVar)"),
            ("void a(aj ajVar)", "void a(IabResult ajVar)"),
            ("boolean a(an anVar)", "boolean a(IabPurchaseInfo anVar)"),
        ],
        AQUAPETS / "utilities/NotificationService.java": [
            ("new ak(this)", "new NotificationServiceHandler(this)"),
            ("n = new al()", "n = new NotificationApiCallback()"),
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


def verify():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        for old, new in RENAMES:
            if re.search(rf"com\.bionicpanda\.aquapets\.utilities\.{old}(?![a-z])", text):
                raise SystemExit(f"Stale FQN in {path}: utilities.{old}")

    friend = AQUAPETS / "servercommunication/FriendRequestEvent.java"
    if friend.exists():
        t = friend.read_text(encoding="utf-8")
        if "IabHelper" in t or "utilities.ad" in t:
            raise SystemExit("FriendRequestEvent corrupted by utilities.ad rename")
        if "import com.bionicpanda.aquapets.game.ad" not in t and "FriendProfile" not in t:
            raise SystemExit("FriendRequestEvent missing game FriendProfile reference")

    twitter = AQUAPETS / "activity/TwitterOAuthVerifierTask.java"
    if twitter.exists():
        t = twitter.read_text(encoding="utf-8")
        if "GlRenderThreadGuard" in t or "utilities.GlRenderThreadGuard" in t:
            raise SystemExit("TwitterOAuthVerifierTask corrupted by utilities.x rename")


def main():
    for old, new in RENAMES:
        rename_file(old, new)
    replace_fqn_all()
    patch_imported_and_utilities_short_names()
    patch_targeted()
    verify()
    print("chunk7 done")


if __name__ == "__main__":
    main()

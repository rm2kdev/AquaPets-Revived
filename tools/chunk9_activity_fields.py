#!/usr/bin/env python3
"""Chunk 9: BPActivity playerData fix + GameMainMenuActivity UI field renames."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GMM = AQUAPETS / "activity/GameMainMenuActivity.java"
BP = AQUAPETS / "utilities/BPActivity.java"

GMM_FIELD_RENAMES = [
    (r"\bRelativeLayout f74a\b", "RelativeLayout mainMenuLayout"),
    (r"\bView A\b", "View mainMenuRoot"),
    (r"\bImageView B\b", "ImageView throwMeterIndicator"),
    (r"\bRelativeLayout b\b", "RelativeLayout currencyBar"),
    (r"\bRelativeLayout c\b", "RelativeLayout tankButtonContainer"),
    (r"\bRelativeLayout d\b", "RelativeLayout rodButtonContainer"),
    (r"\bRelativeLayout e\b", "RelativeLayout baitButtonContainer"),
    (r"\bRelativeLayout f\b", "RelativeLayout achievementButtonContainer"),
    (r"\bLinearLayout g\b", "LinearLayout notificationContainer"),
    (r"\bLinearLayout h\b", "LinearLayout sideIconsContainer"),
    (r"\bImageView i\b", "ImageView rodButtonImg"),
    (r"\bImageView j\b", "ImageView baitButtonImg"),
    (r"\bImageView k\b", "ImageView helpButton"),
    (r"\bImageView l\b", "ImageView pearlIcon"),
    (r"\bImageView m\b", "ImageView settingsIcon"),
    (r"\bImageView n\b", "ImageView socialIcon"),
    (r"\bImageView o\b", "ImageView giftingIcon"),
    (r"\bImageView p\b", "ImageView messagingIcon"),
    (r"\bProgressBar q\b", "ProgressBar levelProgress"),
    (r"\bTextProgressBar r\b", "TextProgressBar gameBar"),
    (r"\bTextView s\b", "TextView coinText"),
    (r"\bTextView t\b", "TextView pearlText"),
    (r"\bTextView u\b", "TextView levelText"),
    (r"\bTextView v\b", "TextView mainBaitQuantity"),
    (r"\bTextView w\b", "TextView mainTankQuantity"),
    (r"\bTextView x\b", "TextView mainBaitTimer"),
    (r"\bView y\b", "View throwMeter"),
    (r"\bView z\b", "View pullMeter"),
    (r"\bTextView D\b", "TextView maxLevelText"),
    (r"\bProgressBar E\b", "ProgressBar energyBar"),
    (r"\bProgressBar F\b", "ProgressBar luckBar"),
    (r"\bTextView G\b", "TextView energyCounter"),
    (r"\bTextView H\b", "TextView energyTimer"),
    (r"\bTextView I\b", "TextView luckAmount"),
    (r"\bTextView J\b", "TextView luckTimer"),
    (r"\bImageView K\b", "ImageView luckIcon"),
    (r"\bImageView L\b", "ImageView pullMeterIndicator"),
    (r"\bImageView ap\b", "ImageView fishermanImg"),
    (r"\bcom\.bionicpanda\.aquapets\.animation\.PausableRotateAnimation C\b", "com.bionicpanda.aquapets.animation.PausableRotateAnimation throwMeterAnimation"),
    (r"\bcom\.bionicpanda\.aquapets\.animation\.PausableRotateAnimation M\b", "com.bionicpanda.aquapets.animation.PausableRotateAnimation pullMeterAnimation"),
    (r"\bGameMainMenuAnimationSetupTask bh\b", "GameMainMenuAnimationSetupTask animationSetupTask"),
    (r"\bGameMainMenuServerEventsLoadTask bi\b", "GameMainMenuServerEventsLoadTask serverEventsLoadTask"),
]

GMM_USAGE = [
    ("this.f74a", "this.mainMenuLayout"),
    ("this.A", "this.mainMenuRoot"),
    ("this.B", "this.throwMeterIndicator"),
    ("this.b", "this.currencyBar"),
    ("this.c", "this.tankButtonContainer"),
    ("this.d", "this.rodButtonContainer"),
    ("this.e", "this.baitButtonContainer"),
    ("this.f", "this.achievementButtonContainer"),
    ("this.g", "this.notificationContainer"),
    ("this.h", "this.sideIconsContainer"),
    ("this.i", "this.rodButtonImg"),
    ("this.j", "this.baitButtonImg"),
    ("this.k", "this.helpButton"),
    ("this.l", "this.pearlIcon"),
    ("this.m", "this.settingsIcon"),
    ("this.n", "this.socialIcon"),
    ("this.o", "this.giftingIcon"),
    ("this.p", "this.messagingIcon"),
    ("this.q", "this.levelProgress"),
    ("this.r", "this.gameBar"),
    ("this.s", "this.coinText"),
    ("this.t", "this.pearlText"),
    ("this.u", "this.levelText"),
    ("this.v", "this.mainBaitQuantity"),
    ("this.w", "this.mainTankQuantity"),
    ("this.x", "this.mainBaitTimer"),
    ("this.y", "this.throwMeter"),
    ("this.z", "this.pullMeter"),
    ("this.D", "this.maxLevelText"),
    ("this.E", "this.energyBar"),
    ("this.F", "this.luckBar"),
    ("this.G", "this.energyCounter"),
    ("this.H", "this.energyTimer"),
    ("this.I", "this.luckAmount"),
    ("this.J", "this.luckTimer"),
    ("this.K", "this.luckIcon"),
    ("this.L", "this.pullMeterIndicator"),
    ("this.ap", "this.fishermanImg"),
    ("this.C", "this.throwMeterAnimation"),
    ("this.M", "this.pullMeterAnimation"),
    ("this.bh", "this.animationSetupTask"),
    ("this.bi", "this.serverEventsLoadTask"),
    ("GameMainMenuActivity.this.f74a", "GameMainMenuActivity.this.mainMenuLayout"),
    ("GameMainMenuActivity.this.A", "GameMainMenuActivity.this.mainMenuRoot"),
    ("GameMainMenuActivity.this.B", "GameMainMenuActivity.this.throwMeterIndicator"),
    ("GameMainMenuActivity.this.b", "GameMainMenuActivity.this.currencyBar"),
    ("GameMainMenuActivity.this.c", "GameMainMenuActivity.this.tankButtonContainer"),
    ("GameMainMenuActivity.this.d", "GameMainMenuActivity.this.rodButtonContainer"),
    ("GameMainMenuActivity.this.e", "GameMainMenuActivity.this.baitButtonContainer"),
    ("GameMainMenuActivity.this.f", "GameMainMenuActivity.this.achievementButtonContainer"),
    ("GameMainMenuActivity.this.g", "GameMainMenuActivity.this.notificationContainer"),
    ("GameMainMenuActivity.this.h", "GameMainMenuActivity.this.sideIconsContainer"),
    ("GameMainMenuActivity.this.i", "GameMainMenuActivity.this.rodButtonImg"),
    ("GameMainMenuActivity.this.j", "GameMainMenuActivity.this.baitButtonImg"),
    ("GameMainMenuActivity.this.k", "GameMainMenuActivity.this.helpButton"),
    ("GameMainMenuActivity.this.l", "GameMainMenuActivity.this.pearlIcon"),
    ("GameMainMenuActivity.this.m", "GameMainMenuActivity.this.settingsIcon"),
    ("GameMainMenuActivity.this.n", "GameMainMenuActivity.this.socialIcon"),
    ("GameMainMenuActivity.this.o", "GameMainMenuActivity.this.giftingIcon"),
    ("GameMainMenuActivity.this.p", "GameMainMenuActivity.this.messagingIcon"),
    ("GameMainMenuActivity.this.q", "GameMainMenuActivity.this.levelProgress"),
    ("GameMainMenuActivity.this.r", "GameMainMenuActivity.this.gameBar"),
    ("GameMainMenuActivity.this.s", "GameMainMenuActivity.this.coinText"),
    ("GameMainMenuActivity.this.t", "GameMainMenuActivity.this.pearlText"),
    ("GameMainMenuActivity.this.u", "GameMainMenuActivity.this.levelText"),
    ("GameMainMenuActivity.this.v", "GameMainMenuActivity.this.mainBaitQuantity"),
    ("GameMainMenuActivity.this.w", "GameMainMenuActivity.this.mainTankQuantity"),
    ("GameMainMenuActivity.this.x", "GameMainMenuActivity.this.mainBaitTimer"),
    ("GameMainMenuActivity.this.y", "GameMainMenuActivity.this.throwMeter"),
    ("GameMainMenuActivity.this.z", "GameMainMenuActivity.this.pullMeter"),
    ("GameMainMenuActivity.this.D", "GameMainMenuActivity.this.maxLevelText"),
    ("GameMainMenuActivity.this.E", "GameMainMenuActivity.this.energyBar"),
    ("GameMainMenuActivity.this.F", "GameMainMenuActivity.this.luckBar"),
    ("GameMainMenuActivity.this.G", "GameMainMenuActivity.this.energyCounter"),
    ("GameMainMenuActivity.this.H", "GameMainMenuActivity.this.energyTimer"),
    ("GameMainMenuActivity.this.I", "GameMainMenuActivity.this.luckAmount"),
    ("GameMainMenuActivity.this.J", "GameMainMenuActivity.this.luckTimer"),
    ("GameMainMenuActivity.this.K", "GameMainMenuActivity.this.luckIcon"),
    ("GameMainMenuActivity.this.L", "GameMainMenuActivity.this.pullMeterIndicator"),
    ("GameMainMenuActivity.this.ap", "GameMainMenuActivity.this.fishermanImg"),
    ("GameMainMenuActivity.this.C", "GameMainMenuActivity.this.throwMeterAnimation"),
    ("GameMainMenuActivity.this.M", "GameMainMenuActivity.this.pullMeterAnimation"),
    ("GameMainMenuActivity.this.bh", "GameMainMenuActivity.this.animationSetupTask"),
    ("GameMainMenuActivity.this.bi", "GameMainMenuActivity.this.serverEventsLoadTask"),
]


def fix_bpactivity_player_data():
    if not BP.exists():
        return
    t = BP.read_text(encoding="utf-8")
    t = t.replace("protected static PlayerData TwitterOAuthRequestTask", "protected static PlayerData playerData")
    t = re.sub(r"\bTwitterOAuthRequestTask\b", "playerData", t)
    BP.write_text(t, encoding="utf-8", newline="\n")


def replace_activity_al_refs():
    for path in AQUAPETS.rglob("*.java"):
        t = path.read_text(encoding="utf-8")
        orig = t
        # ActivityName.al -> ActivityName.playerData (static PlayerData on BPActivity)
        t = re.sub(r"\b([A-Z][A-Za-z0-9_]+)\.al\b", r"\1.playerData", t)
        if t != orig:
            path.write_text(t, encoding="utf-8", newline="\n")


def safe_this_replace(text, old_field, new_field):
    """Replace this.field without matching longer field names like this.mainMenuLayout."""
    pattern = rf"this\.{re.escape(old_field)}(?![a-zA-Z0-9_])"
    return re.sub(pattern, f"this.{new_field}", text)


def safe_outer_replace(text, old_field, new_field):
    pattern = rf"GameMainMenuActivity\.this\.{re.escape(old_field)}(?![a-zA-Z0-9_])"
    return re.sub(pattern, f"GameMainMenuActivity.this.{new_field}", text)


def rename_gmm_fields():
    if not GMM.exists():
        return
    t = GMM.read_text(encoding="utf-8")
    for pat, rep in GMM_FIELD_RENAMES:
        t = re.sub(pat, rep, t)
    # Longest field names first to avoid prefix collisions in declarations only;
    # usage replacements use boundary-safe this. prefix matching.
    usage_pairs = sorted(GMM_USAGE, key=lambda p: len(p[0]), reverse=True)
    for old, new in usage_pairs:
        if old.startswith("GameMainMenuActivity.this."):
            field = old[len("GameMainMenuActivity.this.") :]
            new_field = new[len("GameMainMenuActivity.this.") :]
            t = safe_outer_replace(t, field, new_field)
        elif old.startswith("this."):
            field = old[len("this.") :]
            new_field = new[len("this.") :]
            t = safe_this_replace(t, field, new_field)
    GMM.write_text(t, encoding="utf-8", newline="\n")


def replace_bare_al_refs():
    activity_dir = AQUAPETS / "activity"
    skip = {"SocialActivity.java"}
    for path in activity_dir.glob("*.java"):
        if path.name in skip:
            continue
        t = path.read_text(encoding="utf-8")
        orig = t
        t = re.sub(r"(?<![.\w])al\.", "playerData.", t)
        t = re.sub(r"(?<![.\w])al = ", "playerData = ", t)
        if t != orig:
            path.write_text(t, encoding="utf-8", newline="\n")


def main():
    fix_bpactivity_player_data()
    replace_activity_al_refs()
    replace_bare_al_refs()
    rename_gmm_fields()
    print("chunk9 done")


if __name__ == "__main__":
    main()

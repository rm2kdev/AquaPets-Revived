#!/usr/bin/env python3
"""Restore GameMainMenuActivity onCreateDialog/onPrepareDialog from APK JADX output."""
from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / "tools/jadx_gmm_restructure/sources/com/bionicpanda/aquapets/activity/GameMainMenuActivity.java"
GMM = ROOT / "app/src/main/java/com/bionicpanda/aquapets/activity/GameMainMenuActivity.java"

ON_CREATE_START = 2187  # @Override before onCreateDialog
ON_CREATE_END = 2792
ON_PREPARE_START = 2934
ON_PREPARE_END = 3301

REPLACEMENTS = [
    ("com.bionicpanda.aquapets.widgets.c", "com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder"),
    ("com.bionicpanda.aquapets.widgets.b", "com.bionicpanda.aquapets.widgets.AquaPetsDialog"),
    ("com.bionicpanda.aquapets.utilities.c.", "com.bionicpanda.aquapets.utilities.LogUtil."),
    ("com.bionicpanda.aquapets.utilities.a.", "com.bionicpanda.aquapets.utilities.FlurryAnalytics."),
    ("com.bionicpanda.aquapets.game.ay.", "com.bionicpanda.aquapets.game.TutorialTipState."),
    ("com.bionicpanda.aquapets.servercommunication.h", "com.bionicpanda.aquapets.servercommunication.GiftEvent"),
    ("com.bionicpanda.aquapets.servercommunication.e", "com.bionicpanda.aquapets.servercommunication.NewsEvent"),
    ("com.bionicpanda.aquapets.servercommunication.a", "com.bionicpanda.aquapets.servercommunication.ServerEvent"),
    ("com.bionicpanda.aquapets.game.af", "com.bionicpanda.aquapets.game.FishingCatchState"),
    ("com.bionicpanda.aquapets.game.ag", "com.bionicpanda.aquapets.game.FishingRodState"),
    ("com.bionicpanda.aquapets.game.ah", "com.bionicpanda.aquapets.game.FishingIconResolver"),
    ("com.bionicpanda.aquapets.servercommunication.m.", "com.bionicpanda.aquapets.servercommunication.ApiClient."),
    ("com.bionicpanda.aquapets.servercommunication.c", "com.bionicpanda.aquapets.servercommunication.FriendRequestEvent"),
    ("com.bionicpanda.aquapets.servercommunication.d", "com.bionicpanda.aquapets.servercommunication.MessageEvent"),
    ("com.bionicpanda.aquapets.servercommunication.g.d()", "com.bionicpanda.aquapets.servercommunication.SessionState.d()"),
    ("BPApplication.d.", "BPApplication.pendingPlayerAchievement."),
    ("BPApplication.e.", "BPApplication.pendingCategoryAchievement."),
    ("GameMainMenuActivity.al", "GameMainMenuActivity.playerData"),
    ("GameMainMenuActivity.this.ak.a(", "GameMainMenuActivity.this.playSoundEffect("),
    ("GameMainMenuActivity.this.ar.a(", "GameMainMenuActivity.this.playSoundEffect("),
    ("this.ak.a(", "playSoundEffect("),
    ("this.ar.a(", "playSoundEffect("),
    ("GameMainMenuActivity.this.y.", "GameMainMenuActivity.this.throwMeter."),
    ("GameMainMenuActivity.this.z.", "GameMainMenuActivity.this.pullMeter."),
    ("this.y.", "this.throwMeter."),
    ("this.z.", "this.pullMeter."),
    ("BPApplication.f338a.r", "BPApplication.f338a.rarity"),
    ("BPApplication.f338a.f326a", "BPApplication.f338a.id"),
    ("BPApplication.f338a.s", "BPApplication.f338a.displaySize"),
    # name before isNew — reversing order corrupts name → isNewame
    ("BPApplication.f338a.b", "BPApplication.f338a.name"),
    ("BPApplication.f338a.e", "BPApplication.f338a.graphicPath"),
    ("BPApplication.f338a.m", "BPApplication.f338a.description"),
    ("BPApplication.f338a.n", "BPApplication.f338a.isNew"),
    ("BPApplication.f338a.u", "BPApplication.f338a.flockSize"),
    (" ay.a()", " TutorialTipState.a()"),
    (" ay.b()", " TutorialTipState.b()"),
    (" ay.c()", " TutorialTipState.c()"),
    (" ay.d()", " TutorialTipState.d()"),
    (" ay.e()", " TutorialTipState.e()"),
    ("(ay.a()", "(TutorialTipState.a()"),
    ("(ay.b()", "(TutorialTipState.b()"),
    ("(ay.c()", "(TutorialTipState.c()"),
    ("ay.d();", "TutorialTipState.d();"),
    ("ay.e();", "TutorialTipState.e();"),
    ("ag.FISH", "FishingRodState.FISH"),
    ("ag.BAIT", "FishingRodState.BAIT"),
    ("ag.PEARL", "FishingRodState.PEARL"),
    ("ag.COIN", "FishingRodState.COIN"),
    (".t().a()", ".getDailyTipCatalog().getRandomTip()"),
    ("av a5 =", "DailyTipDefinition a5 ="),
    ("av a3 =", "DailyTipDefinition a3 ="),
    ("al = BPApplication.b();\n", ""),
    (" af a2", " FishingCatchState a2"),
    (" af a3", " FishingCatchState a3"),
    (" af a5", " FishingCatchState a5"),
    (" af a7", " FishingCatchState a7"),
    (" ah v =", "FishingIconResolver giftCatalog ="),
    (" v.a(", " giftCatalog.a("),
    (" v.a(hVar2", " giftCatalog.a(hVar2"),
    (" al.", " playerData."),
    ("(al.", "(playerData."),
    (", al.", ", playerData."),
]


def extract_lines(path: Path, start: int, end: int) -> str:
    lines = path.read_text(encoding="utf-8").splitlines()
    chunk = lines[start - 1 : end]
    return "\n".join(chunk) + "\n"


def apply_replacements(text: str) -> str:
    for old, new in REPLACEMENTS:
        text = text.replace(old, new)
    return text


def patch_gmm(on_create: str, on_prepare: str) -> None:
    text = GMM.read_text(encoding="utf-8")
    stub_pattern = re.compile(
        r"    /\* JADX WARN: Removed duplicated region for block: B:91:0x09d1.*?"
        r"throw new UnsupportedOperationException\(\"Method not decompiled: com\.bionicpanda\.aquapets\.activity\.GameMainMenuActivity\.onCreateDialog\(int\):android\.app\.Dialog\"\);\s*\n    \}\s*\n\s*\n"
        r"    @Override // android\.app\.Activity\s*\n"
        r"    public void onActivityResult",
        re.DOTALL,
    )
    replacement = on_create.rstrip() + "\n\n    @Override // android.app.Activity\n    public void onActivityResult"
    text, n = stub_pattern.subn(replacement, text, count=1)
    if n != 1:
        raise SystemExit(f"onCreateDialog stub replace failed (count={n})")

    stub_pattern2 = re.compile(
        r"    /\* JADX WARN: Removed duplicated region for block: B:84:0x067b.*?"
        r"throw new UnsupportedOperationException\(\"Method not decompiled: com\.bionicpanda\.aquapets\.activity\.GameMainMenuActivity\.onPrepareDialog\(int, android\.app\.Dialog\):void\"\);\s*\n    \}\s*\n\s*\n"
        r"    private void aP\(\)",
        re.DOTALL,
    )
    replacement2 = on_prepare.rstrip() + "\n\n    private void aP()"
    text, n2 = stub_pattern2.subn(replacement2, text, count=1)
    if n2 != 1:
        raise SystemExit(f"onPrepareDialog stub replace failed (count={n2})")

    if "import android.app.Dialog;" not in text:
        text = text.replace(
            "import android.app.AlertDialog;",
            "import android.app.AlertDialog;\nimport android.app.Dialog;",
        )

    GMM.write_text(text, encoding="utf-8", newline="\n")
    print(f"Patched {GMM}")


def main() -> None:
    on_create = apply_replacements(extract_lines(SRC, ON_CREATE_START, ON_CREATE_END))
    on_prepare = apply_replacements(extract_lines(SRC, ON_PREPARE_START, ON_PREPARE_END))
    patch_gmm(on_create, on_prepare)


if __name__ == "__main__":
    main()

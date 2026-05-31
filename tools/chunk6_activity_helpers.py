#!/usr/bin/env python3
"""Chunk 6: remaining activity helpers (Amazon IAP, Facebook, main menu, wallpaper)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
ACTIVITY = AQUAPETS / "activity"
FQN = "com.bionicpanda.aquapets.activity."

RENAMES = [
    ("ad", "TankShareFacebookCallback"),
    ("c", "AmazonPurchasingObserver"),
    ("d", "AmazonGetUserIdTask"),
    ("e", "AmazonItemDataTask"),
    ("g", "AmazonPurchaseUpdatesTask"),
    ("i", "FishopediaFishListAdapter"),
    ("l", "BragAlbumFacebookCallback"),
    ("m", "GameMainMenuMessengerHandler"),
    ("n", "GameMainMenuAnimationSetupTask"),
    ("o", "BragPostFacebookCallback"),
    ("p", "GameMainMenuServerEventsLoadTask"),
    ("u", "LiveWallpaperEngine"),
    ("v", "LiveWallpaperGlEngine"),
    ("w", "ManageTankFishAdapter"),
    ("x", "TwitterOAuthVerifierTask"),
    ("y", "SettingsMessengerHandler"),
    ("z", "SocialRefreshTask"),
]


def replace_fqn_safe(text, old, new):
    pattern = rf"com\.bionicpanda\.aquapets\.activity\.{re.escape(old)}(?![a-z])"
    return re.sub(pattern, FQN + new, text)


def rename_file(old, new):
    old_p = ACTIVITY / f"{old}.java"
    new_p = ACTIVITY / f"{new}.java"
    if not old_p.exists():
        return
    text = old_p.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {old}\b", f"class {new}", text)
    if old == "v":
        text = re.sub(r"\bextends u\b", "extends LiveWallpaperEngine", text)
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


def patch_amazon_chain():
    observer = ACTIVITY / "AmazonPurchasingObserver.java"
    if observer.exists():
        t = observer.read_text(encoding="utf-8")
        t = t.replace("new d(this", "new AmazonGetUserIdTask(this")
        t = t.replace("new e(this", "new AmazonItemDataTask(this")
        t = t.replace("new g(this", "new AmazonPurchaseUpdatesTask(this")
        t = re.sub(r"\bpublic c\(", "public AmazonPurchasingObserver(", t)
        observer.write_text(t, encoding="utf-8", newline="\n")

    task_patches = [
        ("AmazonGetUserIdTask", "d"),
        ("AmazonItemDataTask", "e"),
        ("AmazonPurchaseUpdatesTask", "g"),
    ]
    for task_name, old_short in task_patches:
        path = ACTIVITY / f"{task_name}.java"
        if not path.exists():
            continue
        t = path.read_text(encoding="utf-8")
        t = t.replace("final /* synthetic */ c", "final /* synthetic */ AmazonPurchasingObserver")
        t = re.sub(rf"\bprivate {old_short}\(c cVar\)", f"private {task_name}(AmazonPurchasingObserver cVar)", t)
        t = re.sub(
            rf"/\* synthetic \*/ {old_short}\(c cVar",
            f"/* synthetic */ {task_name}(AmazonPurchasingObserver cVar",
            t,
        )
        path.write_text(t, encoding="utf-8", newline="\n")


def patch_activity_short_names():
    patches = {
        ACTIVITY / "CurrencyShopActivity.java": [
            ("new c(this, this)", "new AmazonPurchasingObserver(this, this)"),
        ],
        ACTIVITY / "TankShareActivity.java": [
            ("new ad(this)", "new TankShareFacebookCallback(this)"),
        ],
        ACTIVITY / "GameMainMenuActivity.java": [
            ("private n bh;", "private GameMainMenuAnimationSetupTask bh;"),
            ("private p bi;", "private GameMainMenuServerEventsLoadTask bi;"),
            ("this.bi = new p();", "this.bi = new GameMainMenuServerEventsLoadTask();"),
            ("this.bh = new n();", "this.bh = new GameMainMenuAnimationSetupTask();"),
            ("new Messenger(new m(this))", "new Messenger(new GameMainMenuMessengerHandler(this))"),
            ("new l(this)", "new BragAlbumFacebookCallback(this)"),
            ("new o(this)", "new BragPostFacebookCallback(this)"),
        ],
        ACTIVITY / "FishAchievementActivity.java": [
            ("private i K;", "private FishopediaFishListAdapter K;"),
            ("new i(getApplicationContext())", "new FishopediaFishListAdapter(getApplicationContext())"),
        ],
        ACTIVITY / "ManageTankActivity.java": [
            ("private w I;", "private ManageTankFishAdapter I;"),
            ("new w(getApplicationContext(), this)", "new ManageTankFishAdapter(getApplicationContext(), this)"),
        ],
        ACTIVITY / "SettingsActivity.java": [
            ("new y(this)", "new SettingsMessengerHandler(this)"),
        ],
        ACTIVITY / "SocialActivity.java": [
            ("new z(this)", "new SocialRefreshTask(this)"),
        ],
        ACTIVITY / "PrepareTwitterOAuthActivity.java": [
            ("new x(this)", "new TwitterOAuthVerifierTask(this)"),
        ],
        ACTIVITY / "LiveWallpaperActivity.java": [
            ("return new v(this, this);", "return new LiveWallpaperGlEngine(this, this);"),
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
            if re.search(rf"com\.bionicpanda\.aquapets\.activity\.{old}(?![a-z])", text):
                raise SystemExit(f"Stale FQN in {path}: activity.{old}")

    friend = AQUAPETS / "servercommunication/FriendRequestEvent.java"
    if friend.exists():
        t = friend.read_text(encoding="utf-8")
        if "TankShareFacebookCallback" in t:
            raise SystemExit("FriendRequestEvent corrupted (game.ad -> activity.ad)")

    api = AQUAPETS / "servercommunication/ApiRequestTask.java"
    if api.exists():
        t = api.read_text(encoding="utf-8")
        if "GameMainMenuAnimationSetupTask" in t:
            raise SystemExit("ApiRequestTask corrupted (servercommunication.n -> activity.n)")

    util_w = AQUAPETS / "utilities/w.java"
    if util_w.exists():
        t = util_w.read_text(encoding="utf-8")
        if "TwitterOAuthVerifierTask" in t:
            raise SystemExit("utilities/w.java corrupted by activity.x rename")


def main():
    for old, new in RENAMES:
        rename_file(old, new)
    replace_fqn_all()
    patch_amazon_chain()
    patch_activity_short_names()
    verify()
    print("chunk6 done")


if __name__ == "__main__":
    main()

#!/usr/bin/env python3
"""Chunk 5: activity helper adapters and async tasks."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
ACTIVITY = AQUAPETS / "activity"
FQN = "com.bionicpanda.aquapets.activity."

RENAMES = [
    ("ab", "SocialInviteContactAdapter"),
    ("ac", "SocialFacebookFriendsTask"),
    ("ae", "TankWallCommentAdapter"),
    ("aa", "SocialFriendListAdapter"),
    ("k", "CategoryFishAchievementAdapter"),
    ("q", "InviteContactListAdapter"),
    ("r", "FriendProfileListAdapter"),
    ("s", "GiftingFacebookFriendsTask"),
    ("t", "GiftingContactsLoadTask"),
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


def patch_friend_profile_adapter():
    path = ACTIVITY / "FriendProfileListAdapter.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    t = t.replace("ArrayList<com.bionicpanda.aquapets.game.ad>", "ArrayList<com.bionicpanda.aquapets.game.FriendProfile>")
    t = t.replace("com.bionicpanda.aquapets.game.ad ", "com.bionicpanda.aquapets.game.FriendProfile ")
    t = t.replace("(com.bionicpanda.aquapets.game.ad)", "(com.bionicpanda.aquapets.game.FriendProfile)")
    path.write_text(t, encoding="utf-8", newline="\n")


def patch_activity_short_names():
    patches = {
        ACTIVITY / "GiftingActivity.java": [
            ("private q H;", "private InviteContactListAdapter H;"),
            ("private q I;", "private InviteContactListAdapter I;"),
            ("private r J;", "private FriendProfileListAdapter J;"),
            ("new q(this,", "new InviteContactListAdapter(this,"),
            ("new r(this,", "new FriendProfileListAdapter(this,"),
            ("new s(this)", "new GiftingFacebookFriendsTask(this)"),
            ("new t(this)", "new GiftingContactsLoadTask(this)"),
        ],
        ACTIVITY / "SocialActivity.java": [
            ("private ab aD;", "private SocialInviteContactAdapter aD;"),
            ("private aa ay;", "private SocialFriendListAdapter ay;"),
            ("new ab(", "new SocialInviteContactAdapter("),
            ("new aa(", "new SocialFriendListAdapter("),
            ("new ac(this)", "new SocialFacebookFriendsTask(this)"),
        ],
        ACTIVITY / "FishAchievementActivity.java": [
            ("private k G;", "private CategoryFishAchievementAdapter G;"),
            ("new k(", "new CategoryFishAchievementAdapter("),
        ],
        ACTIVITY / "TankWallActivity.java": [
            ("private ae r;", "private TankWallCommentAdapter r;"),
            ("new ae(this)", "new TankWallCommentAdapter(this)"),
        ],
        ACTIVITY / "SocialFacebookFriendsTask.java": [
            ("new ab(this.f227a)", "new SocialInviteContactAdapter(this.f227a)"),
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
    ad = AQUAPETS / "utilities/ad.java"
    if ad.exists() and "SocialFacebookFriendsTask" in ad.read_text(encoding="utf-8"):
        raise SystemExit("utilities/ad.java corrupted by activity.ac rename")


def main():
    for old, new in RENAMES:
        rename_file(old, new)
    replace_fqn_all()
    patch_friend_profile_adapter()
    patch_activity_short_names()
    verify()
    print("chunk5 done")


if __name__ == "__main__":
    main()

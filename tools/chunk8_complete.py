#!/usr/bin/env python3
"""Chunk 8: final class-level deobfuscation — stale FQNs, last letter classes, cleanup."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"
FQN_GAME = "com.bionicpanda.aquapets.game."
FQN_SERVER = "com.bionicpanda.aquapets.servercommunication."
FQN_ANIM = "com.bionicpanda.aquapets.a."

# Longer symbols first (boundary-safe FQN replace)
GAME_FQN = [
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

ANIM_FQN = [
    ("a", "LoopingAnimationDrawable"),
    ("b", "PausableRotateAnimation"),
]

FILE_RENAMES = [
    (GAME / "al.java", GAME / "TwitterOAuthRequestTask.java", "al", "TwitterOAuthRequestTask"),
    (GAME / "ao.java", GAME / "PlayerDataXmlHandler.java", "ao", "PlayerDataXmlHandler"),
    (AQUAPETS / "servercommunication/n.java", AQUAPETS / "servercommunication/VersionUpdateEvent.java", "n", "VersionUpdateEvent"),
    (AQUAPETS / "a/a.java", AQUAPETS / "a/LoopingAnimationDrawable.java", "a", "LoopingAnimationDrawable"),
    (AQUAPETS / "a/b.java", AQUAPETS / "a/PausableRotateAnimation.java", "b", "PausableRotateAnimation"),
]

GAME_DELETE = {
    "w.java": "FishCatalog.java",
    "ab.java": "FishFoodItem.java",
    "ac.java": "FishFoodCatalog.java",
    "am.java": "TiledAnimatedSprite.java",
    "an.java": "AnimationFinishedListener.java",
    "m.java": "TankFishSlot.java",
    "x.java": "FoodPelletProjectile.java",
    "j.java": "BaitDefinition.java",
    "k.java": "BaitCatalog.java",
    "ak.java": "RodLootEntry.java",
    "ap.java": "RodDefinition.java",
    "aq.java": "RodCatalog.java",
    "ar.java": "TankBackgroundDefinition.java",
    "as.java": "TankBackgroundCatalog.java",
    "ad.java": "FriendProfile.java",
    "ae.java": "FriendList.java",
    "at.java": "ParallaxScroller.java",
    "au.java": "ParallaxLayer.java",
    "ai.java": "EntityLayer.java",
    "d.java": "TextureLoader.java",
    "e.java": "TextureAtlas.java",
    "f.java": "ScreenshotHelper.java",
    "g.java": "RenderHelper.java",
    "c.java": "FishingMinigame.java",
    "af.java": "FishingCatchState.java",
    "ag.java": "FishingRodState.java",
    "ah.java": "FishingIconResolver.java",
    "y.java": "FishRarityComparator.java",
    "z.java": "FishNameComparator.java",
    "r.java": "FishIdComparator.java",
    "aa.java": "FishCategoryComparator.java",
    "l.java": "TankSceneController.java",
    "q.java": "FishSprite.java",
    "v.java": "FishDefinition.java",
    "ax.java": "FishFoodSprite.java",
    "a.java": "PlayerAchievementDefinition.java",
    "b.java": "PlayerAchievementCatalog.java",
    "s.java": "CategoryAchievementDefinition.java",
    "t.java": "CategoryAchievementCatalog.java",
    "u.java": "CategoryFishRequirement.java",
    "o.java": "InviteContact.java",
    "p.java": "InviteContactDirectory.java",
    "n.java": "TankWallComment.java",
    "az.java": "TankWallCommentStore.java",
    "av.java": "DailyTipDefinition.java",
    "aw.java": "DailyTipCatalog.java",
    "ay.java": "TutorialTipState.java",
    "aj.java": "RodLootTableRegistry.java",
    "h.java": "GlScreenshotCapture.java",
    "i.java": "ScreenshotCaptureCallback.java",
    "al.java": "TwitterOAuthRequestTask.java",
    "ao.java": "PlayerDataXmlHandler.java",
}

ACTIVITY_DELETE = {
    "a.java": "BPLauncherInitTask.java",
    "b.java": "SalesDataLoadTask.java",
    "ab.java": "SocialInviteContactAdapter.java",
    "ac.java": "SocialFacebookFriendsTask.java",
    "ae.java": "TankWallCommentAdapter.java",
    "aa.java": "SocialFriendListAdapter.java",
    "k.java": "CategoryFishAchievementAdapter.java",
    "q.java": "InviteContactListAdapter.java",
    "r.java": "FriendProfileListAdapter.java",
    "s.java": "GiftingFacebookFriendsTask.java",
    "t.java": "GiftingContactsLoadTask.java",
    "ad.java": "TankShareFacebookCallback.java",
    "c.java": "AmazonPurchasingObserver.java",
    "d.java": "AmazonGetUserIdTask.java",
    "e.java": "AmazonItemDataTask.java",
    "g.java": "AmazonPurchaseUpdatesTask.java",
    "i.java": "FishopediaFishListAdapter.java",
    "l.java": "BragAlbumFacebookCallback.java",
    "m.java": "GameMainMenuMessengerHandler.java",
    "n.java": "GameMainMenuAnimationSetupTask.java",
    "o.java": "BragPostFacebookCallback.java",
    "p.java": "GameMainMenuServerEventsLoadTask.java",
    "u.java": "LiveWallpaperEngine.java",
    "v.java": "LiveWallpaperGlEngine.java",
    "w.java": "ManageTankFishAdapter.java",
    "x.java": "TwitterOAuthVerifierTask.java",
    "y.java": "SettingsMessengerHandler.java",
    "z.java": "SocialRefreshTask.java",
}

WIDGET_DELETE = {
    "a.java": "AchievementRowWidget.java",
    "b.java": "AquaPetsDialog.java",
    "c.java": "AquaPetsDialogBuilder.java",
    "d.java": "BaitShopRowWidget.java",
    "e.java": "CurrencyRowWidget.java",
    "f.java": "CategoryFishRowWidget.java",
    "g.java": "CategoryRowWidget.java",
    "h.java": "FishopediaRowWidget.java",
    "i.java": "FishFoodShopRowWidget.java",
    "j.java": "FriendRowWidget.java",
    "k.java": "InventoryFishRowWidget.java",
    "l.java": "InviteContactRowWidget.java",
    "m.java": "TankManageFishRowWidget.java",
    "n.java": "RodShopRowWidget.java",
    "o.java": "TankBackgroundShopRowWidget.java",
    "p.java": "MessageRowWidget.java",
}

SERVER_DELETE = {
    "m.java": "ApiClient.java",
    "g.java": "SessionState.java",
    "a.java": "ServerEvent.java",
    "b.java": "ServerEventListener.java",
    "c.java": "FriendRequestEvent.java",
    "d.java": "MessageEvent.java",
    "e.java": "NewsEvent.java",
    "f.java": "ServerErrorEvent.java",
    "h.java": "GiftEvent.java",
    "i.java": "ApiRequestTask.java",
    "j.java": "HttpMethod.java",
    "k.java": "TapjoyPearlEvent.java",
    "l.java": "TransactionLogWriter.java",
    "n.java": "VersionUpdateEvent.java",
}

UTIL_DELETE = {
    "m.java": "FinishListener.java",
    "n.java": "TankEventListener.java",
}


def replace_game_fqn(text):
    for old, new in GAME_FQN:
        text = re.sub(rf"com\.bionicpanda\.aquapets\.game\.{re.escape(old)}(?![a-z])", FQN_GAME + new, text)
    return text


def replace_anim_fqn(text):
    for old, new in ANIM_FQN:
        text = re.sub(rf"com\.bionicpanda\.aquapets\.a\.{re.escape(old)}(?![a-z])", FQN_ANIM + new, text)
    return text


def replace_server_n(text):
    return re.sub(
        r"com\.bionicpanda\.aquapets\.servercommunication\.n(?![a-z])",
        FQN_SERVER + "VersionUpdateEvent",
        text,
    )


def patch_import_short_names(text, pkg_prefix, renames):
    ordered = sorted(renames, key=lambda x: len(x[0]), reverse=True)
    for old, new in ordered:
        import_pat = rf"import {re.escape(pkg_prefix)}{re.escape(old)}\s*;"
        if not re.search(import_pat, text):
            continue
        text = re.sub(import_pat, f"import {pkg_prefix}{new};", text)
        if len(old) == 1:
            patterns = [
                (rf"\bnew {re.escape(old)}\(", f"new {new}("),
                (rf"\b{re.escape(old)} {re.escape(old)}\b", f"{new} {new}"),
                (rf"\b{re.escape(old)} (\w+[;=])", rf"{new} \1"),
                (rf"\({re.escape(old)} ", f"({new} "),
                (rf", {re.escape(old)} ", f", {new} "),
                (rf"Comparator<{re.escape(old)}>", f"Comparator<{new}>"),
                (rf"Comparable<{re.escape(old)}>", f"Comparable<{new}>"),
                (rf"ArrayList<{re.escape(old)}>", f"ArrayList<{new}>"),
                (rf" {re.escape(old)}\.", f" {new}."),
            ]
            for pat, repl in patterns:
                text = re.sub(pat, repl, text)
        else:
            text = re.sub(rf"(?<![A-Za-z0-9_]){re.escape(old)}(?![A-Za-z0-9_])", new, text)
    return text


def rename_class_file(old_path, new_path, old_class, new_class):
    if not old_path.exists():
        return False
    text = old_path.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {re.escape(old_class)}\b", f"class {new_class}", text)
    text = re.sub(rf"\benum {re.escape(old_class)}\b", f"enum {new_class}", text)
    new_path.write_text(text, encoding="utf-8", newline="\n")
    if old_path != new_path:
        old_path.unlink()
    print(f"{old_path.name} -> {new_path.name}")
    return True


def delete_duplicates(folder, mapping):
    for old, new in mapping.items():
        old_p = folder / old
        new_p = folder / new
        if new_p.exists() and old_p.exists():
            old_p.unlink()
            print(f"deleted duplicate {old_p.relative_to(ROOT)}")


def patch_internal_types():
    rod = GAME / "FishingRodState.java"
    if rod.exists():
        t = rod.read_text(encoding="utf-8")
        t = re.sub(r"\bpublic enum ag\b", "public enum FishingRodState", t)
        rod.write_text(t, encoding="utf-8", newline="\n")

    sprite = GAME / "FishSprite.java"
    if sprite.exists():
        t = sprite.read_text(encoding="utf-8")
        t = re.sub(r"\bextends am\b", "extends TiledAnimatedSprite", t)
        sprite.write_text(t, encoding="utf-8", newline="\n")

    fp = GAME / "FriendProfile.java"
    if fp.exists():
        t = fp.read_text(encoding="utf-8")
        t = t.replace("Comparator<ad>", "Comparator<FriendProfile>")
        t = t.replace("compare(ad adVar, ad adVar2)", "compare(FriendProfile adVar, FriendProfile adVar2)")
        fp.write_text(t, encoding="utf-8", newline="\n")

    catch = GAME / "FishingCatchState.java"
    if catch.exists():
        t = catch.read_text(encoding="utf-8")
        t = re.sub(r"\bag\.UNKNOWN\b", "FishingRodState.UNKNOWN", t)
        t = re.sub(r"\bag\.(\w+)", r"FishingRodState.\1", t)
        t = re.sub(r"\bprotected ag\b", "protected FishingRodState", t)
        catch.write_text(t, encoding="utf-8", newline="\n")

    pd = GAME / "PlayerData.java"
    if pd.exists():
        t = pd.read_text(encoding="utf-8")
        t = t.replace("new ao(this)", "new PlayerDataXmlHandler(this)")
        t = re.sub(r"\bnew ao\b", "new PlayerDataXmlHandler", t)
        pd.write_text(t, encoding="utf-8", newline="\n")

    twitter = AQUAPETS / "activity/PrepareTwitterOAuthActivity.java"
    if twitter.exists():
        t = twitter.read_text(encoding="utf-8")
        t = t.replace("import com.bionicpanda.aquapets.game.al;", "import com.bionicpanda.aquapets.game.TwitterOAuthRequestTask;")
        t = re.sub(r"\bnew al\(", "new TwitterOAuthRequestTask(", t)
        twitter.write_text(t, encoding="utf-8", newline="\n")

    api = AQUAPETS / "servercommunication/ApiRequestTask.java"
    if api.exists():
        t = api.read_text(encoding="utf-8")
        t = t.replace('new n()', 'new VersionUpdateEvent()')
        if "import com.bionicpanda.aquapets.servercommunication.VersionUpdateEvent" not in t:
            t = t.replace(
                "import com.bionicpanda.aquapets.servercommunication.SessionState;",
                "import com.bionicpanda.aquapets.servercommunication.SessionState;\nimport com.bionicpanda.aquapets.servercommunication.VersionUpdateEvent;",
            )
        api.write_text(t, encoding="utf-8", newline="\n")


def verify():
    stale_game = []
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        for old, _ in GAME_FQN:
            if re.search(rf"com\.bionicpanda\.aquapets\.game\.{old}(?![a-z])", text):
                stale_game.append(f"{path}: game.{old}")
    if stale_game:
        raise SystemExit("Stale game FQNs remain:\n" + "\n".join(stale_game[:20]))

    for path in [GAME / "al.java", GAME / "ao.java", AQUAPETS / "servercommunication/n.java", AQUAPETS / "a/a.java", AQUAPETS / "a/b.java"]:
        if path.exists():
            raise SystemExit(f"Unrenamed file still exists: {path}")

    friend = AQUAPETS / "servercommunication/FriendRequestEvent.java"
    if friend.exists() and "IabHelper" in friend.read_text(encoding="utf-8"):
        raise SystemExit("FriendRequestEvent corrupted")


def main():
    for old_path, new_path, old_class, new_class in FILE_RENAMES:
        rename_class_file(old_path, new_path, old_class, new_class)

    delete_duplicates(GAME, GAME_DELETE)
    delete_duplicates(AQUAPETS / "activity", ACTIVITY_DELETE)
    delete_duplicates(AQUAPETS / "widgets", WIDGET_DELETE)
    delete_duplicates(AQUAPETS / "servercommunication", SERVER_DELETE)
    delete_duplicates(AQUAPETS / "utilities", UTIL_DELETE)

    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        text = replace_game_fqn(text)
        text = replace_anim_fqn(text)
        text = replace_server_n(text)
        text = patch_import_short_names(text, FQN_GAME, GAME_FQN)
        text = patch_import_short_names(text, FQN_ANIM, ANIM_FQN)
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")

    patch_internal_types()

    # Run fix_stale_refs TankSceneController / BaseGameCanvas patches
    import subprocess
    subprocess.run(["python", str(ROOT / "tools/fix_stale_refs.py")], check=True, cwd=ROOT)

    verify()
    print("chunk8 complete")


if __name__ == "__main__":
    main()

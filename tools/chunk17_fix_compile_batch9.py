#!/usr/bin/env python3
"""Chunk 17 batch 9: Gson migration, ApiClient/ApiRequestTask, dialogs, Facebook static inners."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch_file(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in reps:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def strip_private_fields(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = re.sub(r"\n    private ", "\n    ", text)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def fix_apiclient_sessionstate(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = text.replace("g.setMessage", "__G_TASK__.setMessage")
    text = text.replace("g.setup", "__G_TASK__.setup")
    text = text.replace("g.execute", "__G_TASK__.execute")
    text = text.replace("g.", "SessionState.")
    text = text.replace("__G_TASK__", "g")
    text = text.replace("t.setup", "__T_TASK__.setup")
    text = text.replace("t.setMessage", "__T_TASK__.setMessage")
    text = text.replace("t.execute", "__T_TASK__.execute")
    text = text.replace("t.a(", "Sha1HashUtil.a(")
    text = text.replace("__T_TASK__", "t")
    text = text.replace("at.", "StringUtil.")
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def fix_gson_in_file(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = re.sub(r"\s*@com\.google\.b\.a_\.c\([^)]+\)\r?\n", "\n", text)
    text = text.replace("import com.google.b.ar;", "import com.google.gson.GsonBuilder;\nimport com.google.gson.Gson;")
    text = text.replace("com.google.b.aq", "com.google.gson.Gson")
    text = text.replace(
        "new com.google.gson.GsonBuilder().a(1.0319d).a()",
        "new GsonBuilder().setVersion(1.0319).create()",
    )
    text = text.replace(
        "new com.google.gson.GsonBuilder().setVersion(1.0319).create()",
        "new GsonBuilder().setVersion(1.0319).create()",
    )
    text = text.replace(
        "new com.google.b.ar().a(1.0319d).a()",
        "new GsonBuilder().setVersion(1.0319).create()",
    )
    text = text.replace(
        "new com.google.b.aq().a(str, SalesDataModel.class)",
        "new Gson().fromJson(str, SalesDataModel.class)",
    )
    text = text.replace(
        "(PlayerData) new GsonBuilder().setVersion(1.0319).create().a(str, PlayerData.class)",
        "new GsonBuilder().setVersion(1.0319).create().fromJson(str, PlayerData.class)",
    )
    text = text.replace(
        "new GsonBuilder().setVersion(1.0319).create().b(this, PlayerData.class)",
        "new GsonBuilder().setVersion(1.0319).create().toJson(this, PlayerData.class)",
    )
    text = text.replace(
        "new GsonBuilder().setVersion(1.0319).create().b(this, TankData.class)",
        "new GsonBuilder().setVersion(1.0319).create().toJson(this, TankData.class)",
    )
    # encodedPlayer round-trip
    text = text.replace(
        "com.google.gson.Gson a2 = new GsonBuilder().setVersion(1.0319).create();\n"
        "        PlayerData playerData = (PlayerData) a2.a(a2.b(this, PlayerData.class), PlayerData.class);",
        "Gson gson = new GsonBuilder().setVersion(1.0319).create();\n"
        "        PlayerData playerData = gson.fromJson(gson.toJson(this, PlayerData.class), PlayerData.class);",
    )
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    gradle = ROOT / "app/build.gradle"
    gt = gradle.read_text(encoding="utf-8")
    if "com.google.code.gson:gson" not in gt:
        gt = gt.replace(
            'exclude \'com/google/a/**\'',
            "exclude 'com/google/a/**'\n                exclude 'com/google/b/**'",
        )
        gt = gt.replace(
            'implementation "commons-codec:commons-codec:1.15"',
            'implementation "commons-codec:commons-codec:1.15"\n'
            '    implementation "com.google.code.gson:gson:2.2.4"',
        )
        gradle.write_text(gt, encoding="utf-8")
        changed.append("build.gradle gson")

    if strip_private_fields(JAVA / "com/bionicpanda/aquapets/widgets/AquaPetsDialog.java"):
        changed.append("AquaPetsDialog fields")

    if fix_apiclient_sessionstate(JAVA / "com/bionicpanda/aquapets/servercommunication/ApiClient.java"):
        changed.append("ApiClient SessionState")

    api_task = JAVA / "com/bionicpanda/aquapets/servercommunication/ApiRequestTask.java"
    if patch_file(api_task, [
        ("at.", "StringUtil."),
        ("g.d(", "SessionState.d("),
        ("g.e(", "SessionState.e("),
        ("g.c(", "SessionState.c("),
        ("ae.a(str)", "FriendList.a(str)"),
        ("ae.b()", "FriendList.b()"),
        ("(i) this.k", "(ApiRequestTask) this.k"),
        ("MessageEvent dVar; new MessageEvent();", "MessageEvent dVar = new MessageEvent();"),
        ("NewsEvent eVar; new NewsEvent();", "NewsEvent eVar = new NewsEvent();"),
        ("FriendRequestEvent cVar; new FriendRequestEvent();", "FriendRequestEvent cVar = new FriendRequestEvent();"),
        ("TapjoyPearlEvent kVar; new TapjoyPearlEvent();", "TapjoyPearlEvent kVar = new TapjoyPearlEvent();"),
        ("GiftEvent hVar; new GiftEvent();", "GiftEvent hVar = new GiftEvent();"),
        (
            "PlayerData playerData = (PlayerData) new ar().a(1.0319d).a().a(str, PlayerData.class);",
            "PlayerData playerData = new GsonBuilder().setVersion(1.0319).create().fromJson(str, PlayerData.class);",
        ),
    ]):
        changed.append("ApiRequestTask")
    if patch_file(api_task, [
        ("import com.google.b.ar;", "import com.google.gson.GsonBuilder;"),
    ]):
        changed.append("ApiRequestTask import")

    if patch_file(JAVA / "com/bionicpanda/aquapets/game/FriendList.java", [
        ("adVar", "friendProfileVar"),
    ]):
        changed.append("FriendList")

    for p in (
        JAVA / "com/bionicpanda/aquapets/game/PlayerData.java",
        JAVA / "com/bionicpanda/aquapets/game/TankData.java",
        JAVA / "com/bionicpanda/aquapets/game/PlayerDataXmlHandler.java",
        JAVA / "com/bionicpanda/aquapets/game/SalesDataModel.java",
        JAVA / "com/bionicpanda/aquapets/activity/FriendTankActivity.java",
    ):
        if fix_gson_in_file(p):
            changed.append(p.name)

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/FriendTankActivity.java", [
        ("import com.google.gson.GsonBuilder;\nimport com.google.gson.Gson;", "import com.google.gson.GsonBuilder;"),
    ]):
        pass

    if patch_file(JAVA / "com/bionicpanda/aquapets/utilities/Sha1HashUtil.java", [
        (
            "    public static String a(Object[] objArr, String str) {",
            "    public static String a(String[] strArr, String str) {\n"
            "        return a((Object[]) strArr, str);\n"
            "    }\n\n"
            "    public static String a(Object[] objArr, String str) {",
        ),
    ]):
        changed.append("Sha1HashUtil")

    if patch_file(JAVA / "com/bionicpanda/aquapets/game/FishFoodItem.java", [
        ("    public float n;\n", "    public float n;\n    public String p;\n"),
        (
            "        this.n = this.dailyPearlChance;\n",
            "        this.n = this.dailyPearlChance;\n        this.p = this.description;\n",
        ),
    ]):
        changed.append("FishFoodItem.p alias")

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/TankShopActivity.java", [
        (
            "((BPApplication) getApplication()).u().a().entrySet()",
            "((BPApplication) getApplication()).getFoodCatalog().getAllFood().entrySet()",
        ),
        (
            "TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements",
            "TankShopActivity.this.E == null && (TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements",
        ),
        (" != null) {", ") != null) {"),
        ("GameMainMenuActivity.R", "GameMainMenuActivity.pendingRodPurchase"),
    ]):
        changed.append("TankShopActivity")

    # Fix broken achievement if — use simpler == fix
    tsa = JAVA / "com/bionicpanda/aquapets/activity/TankShopActivity.java"
    ttext = tsa.read_text(encoding="utf-8")
    torig = ttext
    ttext = ttext.replace(
        "TankShopActivity.this.E == null && (TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements",
        "((TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements",
    )
    ttext = re.sub(
        r"if \(\(\(TankShopActivity\.this\.E = TankShopActivity\.playerData\.checkForPlayerAchievements\([^)]+\)\) != null\)",
        lambda m: m.group(0).replace("((", "if ((").replace(") != null)", " != null)"),
        ttext,
    )
    # simpler: assignment-in-if should be separate
    ttext = ttext.replace(
        "if (TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements(((BPApplication) TankShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) TankShopActivity.this.getApplication()).m()) != null) {",
        "TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements(((BPApplication) TankShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) TankShopActivity.this.getApplication()).m());\n                        if (TankShopActivity.this.E != null) {",
    )
    ttext = ttext.replace(
        "if ((TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements(((BPApplication) TankShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) TankShopActivity.this.getApplication()).m())) != null) {",
        "TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements(((BPApplication) TankShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) TankShopActivity.this.getApplication()).m());\n                        if (TankShopActivity.this.E != null) {",
    )
    if ttext != torig:
        tsa.write_text(ttext, encoding="utf-8")
        changed.append("TankShopActivity achievement if")

    if patch_file(JAVA / "com/bionicpanda/aquapets/activity/TwitterOAuthVerifierTask.java", [
        ("GameMainMenuActivity.R", "GameMainMenuActivity.pendingRodPurchase"),
    ]):
        changed.append("TwitterOAuthVerifierTask")

    if strip_private_fields(JAVA / "com/bionicpanda/aquapets/activity/PrepareTwitterOAuthActivity.java"):
        changed.append("PrepareTwitterOAuthActivity fields")

    if strip_private_fields(JAVA / "com/bionicpanda/aquapets/utilities/NotificationService.java"):
        changed.append("NotificationService fields")

    if patch_file(JAVA / "com/facebook/widget/ImageRequest.java", [
        ("    class Builder {", "    static class Builder {"),
    ]):
        changed.append("ImageRequest.Builder static")

    if patch_file(JAVA / "com/facebook/widget/LoginButton.java", [
        ("    class LoginButtonProperties {", "    static class LoginButtonProperties {"),
    ]):
        changed.append("LoginButtonProperties static")

    if patch_file(JAVA / "com/a/a/a/b.java", [
        (
            "    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {",
            "    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {",
        ),
    ]):
        changed.append("IInAppBillingService onTransact throws")

    # PlayerDataXmlHandler gson field type + builder
    if patch_file(JAVA / "com/bionicpanda/aquapets/game/PlayerDataXmlHandler.java", [
        ("this.c.a(", "this.c.fromJson("),
        ("this.c.b(", "this.c.toJson("),
    ]):
        changed.append("PlayerDataXmlHandler gson methods")

    print("Patched:", ", ".join(changed) if changed else "(none)")


if __name__ == "__main__":
    main()

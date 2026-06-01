#!/usr/bin/env python3
"""Chunk 17 batch 9f: HttpMethod shadow, gson leftovers, visibility."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch(path: Path, reps: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for a, b in reps:
        text = text.replace(a, b)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def strip_private(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    text = re.sub(r"\n    private ", "\n    ", text)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []
    api = JAVA / "com/bionicpanda/aquapets/servercommunication/ApiClient.java"
    text = api.read_text(encoding="utf-8")
    orig = text
    if "import com.bionicpanda.aquapets.servercommunication.HttpMethod;" not in text:
        text = text.replace(
            "import com.bionicpanda.aquapets.servercommunication.SessionState;",
            "import com.bionicpanda.aquapets.servercommunication.HttpMethod;\n"
            "import com.bionicpanda.aquapets.servercommunication.SessionState;",
        )
    text = re.sub(r", j\.(POST|GET|JSON_POST)", r", HttpMethod.\1", text)
    text = text.replace("i.JSON_BODY_TAG", "ApiRequestTask.JSON_BODY_TAG")
    if text != orig:
        api.write_text(text, encoding="utf-8")
        changed.append("ApiClient HttpMethod")

    if patch(JAVA / "com/bionicpanda/aquapets/game/SalesDataModel.java", [
        ("new com.google.gson.Gson().a(str, SalesDataModel.class)", "new Gson().fromJson(str, SalesDataModel.class)"),
    ]):
        changed.append("SalesDataModel")

    tvd = JAVA / "com/bionicpanda/aquapets/game/TankViewData.java"
    t = tvd.read_text(encoding="utf-8")
    t2 = re.sub(r"\s*@com\.google\.b\.a_\.c\([^)]+\)\r?\n", "\n", t)
    if t2 != t:
        tvd.write_text(t2, encoding="utf-8")
        changed.append("TankViewData")

    for cls in (
        "activity/TankWallActivity.java",
        "widgets/CategoryRowWidget.java",
        "widgets/FriendRowWidget.java",
        "widgets/FishFoodShopRowWidget.java",
        "activity/SocialInviteContactAdapter.java",
        "activity/SocialFriendListAdapter.java",
        "activity/TankShareFacebookCallback.java",
        "activity/TankWallActivity.java",
        "activity/FriendTankActivity.java",
        "utilities/ComponentSizeEglConfigChooser.java",
        "utilities/EglConfigChooserBase.java",
        "utilities/NotificationService.java",
    ):
        if strip_private(JAVA / f"com/bionicpanda/aquapets/{cls}"):
            changed.append(cls)

    # PlayerData fields used by inner XML handler
    pd = JAVA / "com/bionicpanda/aquapets/game/PlayerData.java"
    pt = pd.read_text(encoding="utf-8")
    po = pt
    pt = re.sub(
        r"private (List<TankData> playerTanks|int currentTankIndex|int defaultTankIndex|"
        r"TankViewData friendsTanksViewed)",
        r"\1",
        pt,
    )
    pt = pt.replace("    private static String checkString", "    static String checkString")
    if pt != po:
        pd.write_text(pt, encoding="utf-8")
        changed.append("PlayerData handler fields")

    for http_file in (
        JAVA / "com/bionicpanda/aquapets/servercommunication/ApiRequestTask.java",
        JAVA / "com/bionicpanda/aquapets/servercommunication/ApiClient.java",
    ):
        ht = http_file.read_text(encoding="utf-8")
        ho = ht
        ht = re.sub(
            r"DefaultHttpClient newInstance = DefaultHttpClient\.newInstance\([^)]+\);",
            "DefaultHttpClient newInstance = new DefaultHttpClient();",
            ht,
        )
        ht = ht.replace("newInstance.close();", "newInstance.getConnectionManager().shutdown();")
        ht = ht.replace("this.f == j.JSON_POST", "this.f == HttpMethod.JSON_POST")
        if "import com.bionicpanda.aquapets.servercommunication.HttpMethod;" not in ht and http_file.name == "ApiRequestTask.java":
            ht = ht.replace(
                "import com.bionicpanda.aquapets.utilities.StringUtil;",
                "import com.bionicpanda.aquapets.servercommunication.HttpMethod;\n"
                "import com.bionicpanda.aquapets.utilities.StringUtil;",
            )
        if ht != ho:
            http_file.write_text(ht, encoding="utf-8")
            changed.append(http_file.name + " http")

    if patch(JAVA / "com/bionicpanda/aquapets/activity/FriendTankActivity.java", [
        ("new GsonBuilder().setVersion(1.0319).create().a(", "new GsonBuilder().setVersion(1.0319).create().fromJson("),
        ("import com.google.gson.GsonBuilder;", "import com.google.gson.GsonBuilder;\nimport com.google.gson.Gson;"),
    ]):
        changed.append("FriendTankActivity")

    print("Patched:", ", ".join(changed) if changed else "(none)")


if __name__ == "__main__":
    main()

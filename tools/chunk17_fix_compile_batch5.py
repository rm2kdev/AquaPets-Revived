#!/usr/bin/env python3
"""Chunk 17 batch 5: GMM/catalog/access fixes + Facebook SDK compile stubs."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
BP = ROOT / "app/src/main/java/com/bionicpanda"
FB = ROOT / "app/src/main/java/com/facebook"


def patch_file(path: Path, replacements: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in replacements:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def patch_bionicpanda() -> list[str]:
    changed: list[str] = []

    common = [
        (".m().a(", ".m().getFish("),
    ]
    for path in BP.rglob("*.java"):
        if patch_file(path, common):
            changed.append(str(path.relative_to(ROOT)))

    gmm = BP / "aquapets/activity/GameMainMenuActivity.java"
    gmm_fixes = [
        ("private com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aq;", "com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aq;"),
        ("private Handler ar;", "Handler ar;"),
        ("if (a2.name == i)", "if (a2.b == i)"),
        ("a2.name(getApplicationContext())", "a2.a(getApplicationContext())"),
        ("if (value.name == 600)", "if (value.b == 600)"),
        ("new Messenger(new m(this))", "new Messenger(new GameMainMenuMessengerHandler(this))"),
        ('LogUtil.a("Twitter Success = " + R,', 'LogUtil.a("Twitter Success = " + pendingRodPurchase,'),
        ("GameMainMenuActivity.this.D.setVisibility", "GameMainMenuActivity.this.maxLevelText.setVisibility"),
        ("if (playerData.bragAlbumID == null || at.a(", "if (playerData.bragAlbumID == null || com.bionicpanda.aquapets.utilities.StringUtil.a("),
        ("new l(this)", "new BragAlbumFacebookCallback(this)"),
        ("new o(this)", "new BragPostFacebookCallback(this)"),
        ("this.aO.e,", "this.aO.iconName,"),
        ("this.aO.e,", "this.aO.iconName,"),
        ("this.aO.b,", "this.aO.name,"),
        ("this.aO.b)", "this.aO.name)"),
        ("final com.bionicpanda.aquapets.servercommunication.GiftEvent hVar2", "com.bionicpanda.aquapets.servercommunication.GiftEvent hVar2"),
        ("if (giftCatalog.a(hVar2.g) == null) {\n                            r2++;", "if (giftCatalog.a(hVar2.g) == null) {\n                            giftSkipCount++;"),
        ("} while (r2 < this.aX.size());", "} while (giftSkipCount < this.aX.size());"),
    ]
    if patch_file(gmm, gmm_fixes):
        changed.append(str(gmm.relative_to(ROOT)))

    text = gmm.read_text(encoding="utf-8")
    if "import com.bionicpanda.aquapets.game.FishingIconResolver;" not in text:
        text = text.replace(
            "import com.bionicpanda.aquapets.game.FishDefinition;",
            "import com.bionicpanda.aquapets.game.FishDefinition;\nimport com.bionicpanda.aquapets.game.FishingIconResolver;",
        )
        gmm.write_text(text, encoding="utf-8")
        if str(gmm.relative_to(ROOT)) not in changed:
            changed.append(str(gmm.relative_to(ROOT)))

    # declare giftSkipCount in onCreateDialog case 29
    text = gmm.read_text(encoding="utf-8")
    needle = "case 29:\n                   FishingIconResolver giftCatalog"
    if needle in text and "giftSkipCount" not in text[text.find("case 29:") : text.find("case 29:") + 800]:
        text = text.replace(
            needle,
            "case 29:\n                    int giftSkipCount = 0;\n                   FishingIconResolver giftCatalog",
            1,
        )
        gmm.write_text(text, encoding="utf-8")

    # fish-caught dialog r2 -> hasTankSpace
    text = gmm.read_text(encoding="utf-8")
    if "int hasTankSpace" not in text and "r2 = playerData.getTankContentsSize()" in text:
        text = text.replace(
            "r2 = playerData.getTankContentsSize()",
            "int hasTankSpace = playerData.getTankContentsSize()",
        )
        text = text.replace("r2 != 0", "hasTankSpace != 0")
        text = text.replace("if (r2 != 0", "if (hasTankSpace != 0")
        gmm.write_text(text, encoding="utf-8")
        changed.append(str(gmm.relative_to(ROOT)))

    files = [
        (BP / "aquapets/game/FishFoodCatalog.java", [("foodItem.l.indexOf", "foodItem.iconName.indexOf")]),
        (BP / "aquapets/activity/BPLauncher.java", [("AnonymousClass1 anonymousClass1 = null;\n        ", "")]),
        (BP / "aquapets/activity/BPLauncherInitTask.java", [(".getTipCatalog()", ".getDailyTipCatalog()")]),
        (BP / "aquapets/activity/AmazonPurchaseTask.java", [("grantAmazonPurchase", "c")]),
        (BP / "aquapets/animation/PausableRotateAnimation.java", [("c.a(", "LogUtil.a(")]),
        (BP / "aquapets/activity/GameMainMenuAnimationSetupTask.java", [
            ("private GameMainMenuAnimationSetupTask()", "GameMainMenuAnimationSetupTask()"),
        ]),
        (ROOT / "app/src/main/java/a/a/d/OAuthSignatureBase.java", [
            (
                "    public String b() {\n        int lastIndexOf;\n        URI uri = new URI(this.f13a.b());",
                "    public String b() {\n        int lastIndexOf;\n        URI uri;\n        try {\n            uri = new URI(this.f13a.b());\n        } catch (java.net.URISyntaxException e) {\n            throw new a.a.b.d(e);\n        }",
            ),
        ]),
    ]
    for path, reps in files:
        if patch_file(path, reps):
            changed.append(str(path.relative_to(ROOT)))

    brag = BP / "aquapets/activity/BragAlbumFacebookCallback.java"
    brag.write_text(
        brag.read_text(encoding="utf-8")
        .replace("playerData = GameMainMenuActivity.playerData;", "playerData = BPApplication.b();")
        .replace("playerData2 = GameMainMenuActivity.playerData;", "playerData2 = BPApplication.b();")
        .replace("this.f241a.ar.post(this.f241a.ai);", "this.f241a.ar.post(this.f241a.ai);  // ar package-visible")
        ,
        encoding="utf-8",
    )
    changed.append(str(brag.relative_to(ROOT)))

    # CurrencyShopActivity: Amazon grant helper (package-visible, mirrors IAB consume)
    csa = BP / "aquapets/activity/CurrencyShopActivity.java"
    text = csa.read_text(encoding="utf-8")
    if "void c(String str)" not in text and "void a(String str)" in text:
        grant_method = '''
    void c(String str) {
        boolean z;
        if (str.equalsIgnoreCase(A[2][0])) {
            playerData.pearls += Integer.parseInt(A[1][0]);
            c(Integer.parseInt(A[1][0]));
            x = 0;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][1])) {
            playerData.pearls += Integer.parseInt(A[1][1]);
            c(Integer.parseInt(A[1][1]));
            x = 1;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][2])) {
            playerData.pearls += Integer.parseInt(A[1][2]);
            c(Integer.parseInt(A[1][2]));
            x = 2;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][3])) {
            playerData.pearls += Integer.parseInt(A[1][3]);
            c(Integer.parseInt(A[1][3]));
            x = 3;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][4])) {
            playerData.coins += Integer.parseInt(A[1][4]);
            b(Integer.parseInt(A[1][4]));
            x = 4;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][5])) {
            playerData.coins += Integer.parseInt(A[1][5]);
            b(Integer.parseInt(A[1][5]));
            x = 5;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][6])) {
            playerData.coins += Integer.parseInt(A[1][6]);
            b(Integer.parseInt(A[1][6]));
            x = 6;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f(0);
            playerData.purchased = true;
            ((BPApplication) getApplication()).b(playerData);
        }
    }

'''
        text = text.replace("\n    void a(String str) {", grant_method + "\n    void a(String str) {")
        csa.write_text(text, encoding="utf-8")
        changed.append(str(csa.relative_to(ROOT)))

    return changed


def patch_facebook() -> list[str]:
    changed: list[str] = []

    fre = FB / "FacebookRequestError.java"
    text = fre.read_text(encoding="utf-8")
    text = text.replace("import com.bionicpanda.aquapets.servercommunication.i;\n", "")
    text = text.replace("i.JSON_CODE_TAG", "CODE_KEY")
    text = text.replace("    class Range {", "    static class Range {")
    fre.write_text(text, encoding="utf-8")
    changed.append(str(fre.relative_to(ROOT)))

    rat = FB / "RequestAsyncTask.java"
    text = rat.read_text(encoding="utf-8")
    text = text.replace(
        "                    executeOnExecutorMethod = method;\n                    return;",
        "                    executeOnExecutorMethod = method;\n                    break;",
    )
    text = text.replace("super.onPostExecute((RequestAsyncTask) list);", "super.onPostExecute(list);")
    rat.write_text(text, encoding="utf-8")
    changed.append(str(rat.relative_to(ROOT)))

    flc = FB / "internal/FileLruCache.java"
    text = flc.read_text(encoding="utf-8")
    text = text.replace("    class BufferFile {", "    static class BufferFile {")
    text = text.replace("    final class StreamHeader {", "    static class StreamHeader {")
    text = text.replace("    public final class Limits {", "    public static class Limits {")
    flc.write_text(text, encoding="utf-8")
    changed.append(str(flc.relative_to(ROOT)))

    session = FB / "Session.java"
    text = session.read_text(encoding="utf-8")
    text = text.replace("    public final class OpenRequest extends", "    public static final class OpenRequest extends")
    session.write_text(text, encoding="utf-8")
    changed.append(str(session.relative_to(ROOT)))

    wd = FB / "widget/WebDialog.java"
    text = wd.read_text(encoding="utf-8")
    text = text.replace("    public class FeedDialogBuilder extends", "    public static class FeedDialogBuilder extends")
    wd.write_text(text, encoding="utf-8")
    changed.append(str(wd.relative_to(ROOT)))

    go = FB / "model/GraphObject.java"
    text = go.read_text(encoding="utf-8")
    text = text.replace("    public final class Factory {", "    public static final class Factory {")
    text = text.replace("        final class GraphObjectProxy", "        static final class GraphObjectProxy")
    text = text.replace("        final class GraphObjectListImpl", "        static final class GraphObjectListImpl")
    text = text.replace("            if (obj == 0) {", "            if (obj == null) {")
    text = text.replace("            return obj;\n        }", "            return (U) obj;\n        }")
    text = text.replace(
        "                    return cls.isAssignableFrom(this.itemType) ? this : Factory.createList(this.state, cls);",
        "                    return (GraphObjectList<U>) (cls.isAssignableFrom(this.itemType) ? this : Factory.createList(this.state, cls));",
    )
    # Fix setter branch: use Object instead of JSONArray for mixed types
    old_setter = """                if (length == 1) {
                    Object obj = objArr[0];
                    if (GraphObject.class.isAssignableFrom(obj.getClass())) {
                        jSONArray = ((GraphObject) obj).getInnerJSONObject();
                    } else if (GraphObjectList.class.isAssignableFrom(obj.getClass())) {
                        jSONArray = ((GraphObjectList) obj).getInnerJSONArray();
                    } else if (Iterable.class.isAssignableFrom(obj.getClass())) {
                        jSONArray = new JSONArray();
                        for (Object obj2 : (Iterable) obj) {
                            if (GraphObject.class.isAssignableFrom(obj2.getClass())) {
                                jSONArray.put(((GraphObject) obj2).getInnerJSONObject());
                            } else {
                                jSONArray.put(obj2);
                            }
                        }
                    } else {
                        jSONArray = obj;
                    }
                    ((JSONObject) this.state).putOpt(value, jSONArray);
                    return null;
                }"""
    new_setter = """                if (length == 1) {
                    Object obj = objArr[0];
                    Object putValue;
                    if (GraphObject.class.isAssignableFrom(obj.getClass())) {
                        putValue = ((GraphObject) obj).getInnerJSONObject();
                    } else if (GraphObjectList.class.isAssignableFrom(obj.getClass())) {
                        putValue = ((GraphObjectList) obj).getInnerJSONArray();
                    } else if (Iterable.class.isAssignableFrom(obj.getClass())) {
                        JSONArray arr = new JSONArray();
                        for (Object obj2 : (Iterable) obj) {
                            if (GraphObject.class.isAssignableFrom(obj2.getClass())) {
                                arr.put(((GraphObject) obj2).getInnerJSONObject());
                            } else {
                                arr.put(obj2);
                            }
                        }
                        putValue = arr;
                    } else {
                        putValue = obj;
                    }
                    ((JSONObject) this.state).putOpt(value, putValue);
                    return null;
                }"""
    text = text.replace(old_setter, new_setter)
    text = text.replace("                JSONArray jSONArray;\n                String name = method.getName();", "                String name = method.getName();")
    go.write_text(text, encoding="utf-8")
    changed.append(str(go.relative_to(ROOT)))

    fsc = BP / "aquapets/utilities/FacebookSessionCallback.java"
    text = fsc.read_text(encoding="utf-8")
    text = text.replace("class FacebookSessionCallback", "public class FacebookSessionCallback")
    text = text.replace("    private FacebookSessionCallback(", "    public FacebookSessionCallback(")
    fsc.write_text(text, encoding="utf-8")
    changed.append(str(fsc.relative_to(ROOT)))

    return changed


def main() -> None:
    changed = patch_bionicpanda() + patch_facebook()
    print(f"Patched {len(changed)} files")
    for p in sorted(set(changed)):
        print(f"  {p}")


if __name__ == "__main__":
    main()

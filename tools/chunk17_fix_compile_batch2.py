#!/usr/bin/env python3
"""Chunk 17 compile batch 2: catalog corruption, ApiClient callbacks, BPLauncher."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch_file(path: Path, replacements: list[tuple[str, str]]) -> bool:
    text = path.read_text(encoding="utf-8")
    orig = text
    for old, new in replacements:
        text = text.replace(old, new)
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed: list[str] = []

    api_files = [
        JAVA / "com/bionicpanda/aquapets/servercommunication/ApiClient.java",
        JAVA / "com/bionicpanda/aquapets/servercommunication/ApiRequestTask.java",
    ]
    for p in api_files:
        if patch_file(
            p,
            [
                (
                    "com.bionicpanda.aquapets.servercommunication.ServerErrorEvent fVar",
                    "com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar",
                ),
            ],
        ):
            changed.append(str(p.relative_to(ROOT)))

    fish_food_catalog = JAVA / "com/bionicpanda/aquapets/game/FishFoodCatalog.java"
    if patch_file(
        fish_food_catalog,
        [
            ("        a(resources);", "        loadFromResources(resources);"),
            ("foodItem.b =", "foodItem.name ="),
            ("foodItem.c =", "foodItem.coinCost ="),
            ("foodItem.e =", "foodItem.currencyType ="),
            ("foodItem.f =", "foodItem.minNormalReturn ="),
            ("foodItem.g =", "foodItem.maxNormalReturn ="),
            ("foodItem.h =", "foodItem.normalReturnCurrency ="),
            ("foodItem.i =", "foodItem.minSpecialReturn ="),
            ("foodItem.j =", "foodItem.maxSpecialReturn ="),
            ("foodItem.k =", "foodItem.specialReturnCurrency ="),
            ("foodItem.m =", "foodItem.graphicPath ="),
            ("foodItem.l =", "foodItem.iconName ="),
            ("foodItem.n =", "foodItem.dailyPearlChance ="),
            ("foodItem.o =", "foodItem.dailyPearlAmount ="),
            ("foodItem.p =", "foodItem.description ="),
        ],
    ):
        changed.append(str(fish_food_catalog.relative_to(ROOT)))

    fish_food_item = JAVA / "com/bionicpanda/aquapets/game/FishFoodItem.java"
    if patch_file(
        fish_food_item,
        [
            ("coinCosturrencyType", "currencyType"),
            ("coinCostoinCost", "coinCost"),
        ],
    ):
        changed.append(str(fish_food_item.relative_to(ROOT)))

    fish_catalog = JAVA / "com/bionicpanda/aquapets/game/FishCatalog.java"
    if patch_file(fish_catalog, [("        a(resources);", "        loadFromResources(resources);")]):
        changed.append(str(fish_catalog.relative_to(ROOT)))

    fishing_icon = JAVA / "com/bionicpanda/aquapets/game/FishingIconResolver.java"
    text = fishing_icon.read_text(encoding="utf-8")
    orig = text
    text = text.replace("afVar", "fishingCatchStateVar")
    text = text.replace(
        "        switch (fishingCatchStateVar.c) {\n            case BAIT:",
        "        switch (fishingCatchStateVar.c()) {\n            case BAIT:",
    )
    if text != orig:
        fishing_icon.write_text(text, encoding="utf-8")
        changed.append(str(fishing_icon.relative_to(ROOT)))

    server_event = JAVA / "com/bionicpanda/aquapets/servercommunication/ServerEvent.java"
    if patch_file(
        server_event,
        [
            ("    public int compareTo(ServerEvent Var) {", "    public int compareTo(ServerEvent aVar) {"),
        ],
    ):
        changed.append(str(server_event.relative_to(ROOT)))

    bp_app = JAVA / "com/bionicpanda/aquapets/utilities/BPApplication.java"
    if patch_file(
        bp_app,
        [
            ("        AnonymousClass1 anonymousClass1 = null;\n        o = null;", "        o = null;"),
        ],
    ):
        changed.append(str(bp_app.relative_to(ROOT)))

    sha1 = JAVA / "com/bionicpanda/aquapets/utilities/Sha1HashUtil.java"
    if patch_file(
        sha1,
        [
            (
                "public class Sha1HashUtil {",
                "public class Sha1HashUtil {\n"
                "    public static void a(BPApplication bPApplication, String str) {\n"
                "    }\n\n"
                "    public static void a(BPApplication bPApplication) {\n"
                "    }\n",
            ),
        ],
    ):
        changed.append(str(sha1.relative_to(ROOT)))

    for ctor_file in (
        "com/bionicpanda/aquapets/utilities/SoundLoaderTask.java",
        "com/bionicpanda/aquapets/activity/BPLauncherInitTask.java",
        "com/bionicpanda/aquapets/activity/SalesDataLoadTask.java",
    ):
        p = JAVA / ctor_file
        if patch_file(p, [("    private ", "    ")]):
            changed.append(str(p.relative_to(ROOT)))

    bpl = JAVA / "com/bionicpanda/aquapets/activity/BPLauncher.java"
    if patch_file(
        bpl,
        [
            ("at.a(", "StringUtil.a("),
            ("if (BaitDefinition && f55a && k)", "if (g && f55a && k)"),
            ("if (RenderHelper ||", "if (j ||"),
            ("if (BaitDefinition && k)", "if (g && k)"),
            ("new PlayerAchievementCatalog(this)", "new SalesDataLoadTask(this)"),
            ("Iterator<Map.Entry<String, ar>>", "Iterator<Map.Entry<String, TankBackgroundDefinition>>"),
            ("                ar value4 = it4.next().getValue();", "                TankBackgroundDefinition value4 = it4.next().getValue();"),
            (").u().a()", ").getFoodCatalog().getAllFood()"),
            (").s().a()", ").getTankBackgroundCatalog().a()"),
            ("value3.d = value3.c;", "value3.originalCoinCost = value3.coinCost;"),
            ("value3.c = saleItem3.purchaseCost;", "value3.coinCost = saleItem3.purchaseCost;"),
            ("value3.q = true;", "value3.onSale = true;"),
        ],
    ):
        changed.append(str(bpl.relative_to(ROOT)))

    init_task = JAVA / "com/bionicpanda/aquapets/activity/BPLauncherInitTask.java"
    if patch_file(
        init_task,
        [
            (".getFishCatalog().a(", ".m().getFish("),
            ("getFishCatalog()", "m()"),
        ],
    ):
        changed.append(str(init_task.relative_to(ROOT)))

    oauth_provider = JAVA / "a/a/AbstractOAuthProvider.java"
    if patch_file(
        oauth_provider,
        [
            (
                "    protected void a(int i, a.a.c.c cVar) {",
                "    protected void a(int i, a.a.c.c cVar) throws java.io.IOException {",
            ),
        ],
    ):
        changed.append(str(oauth_provider.relative_to(ROOT)))

    # Activity sound player + playerData stale refs
    for path in (JAVA / "com/bionicpanda/aquapets/activity").glob("*.java"):
        if patch_file(path, [("this.ak.a(", "this.ar.a(")]):
            changed.append(str(path.relative_to(ROOT)))

    print(f"Patched {len(changed)} files:")
    for c in changed:
        print(f"  {c}")


if __name__ == "__main__":
    main()

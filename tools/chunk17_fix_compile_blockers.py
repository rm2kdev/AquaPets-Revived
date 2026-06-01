#!/usr/bin/env python3
"""Fix chunk-17 compile blockers: CurrencyShop, PlayerData, IabHelper, OAuth, Amazon."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"


def patch(path: Path, replacements: list[tuple[str, str]]) -> bool:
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

    csa = JAVA / "com/bionicpanda/aquapets/activity/CurrencyShopActivity.java"
    if patch(
        csa,
        [
            (
                "import com.amazon.inapp.purchasing.PurchasingManager;",
                "import com.amazon.inapp.purchasing.PurchasingManager;\n"
                "import com.bionicpanda.aquapets.activity.AmazonPurchasingObserver;",
            ),
            ("new c(this, this)", "new AmazonPurchasingObserver(this, this)"),
            ("this.ak.a(", "this.ar.a("),
            ("al = BPApplication.b()", "playerData = BPApplication.b()"),
            ("al.musicOn", "playerData.musicOn"),
            ("al.pearls", "playerData.pearls"),
            ("al.coins", "playerData.coins"),
            ("al.level", "playerData.level"),
            ("al.getDeviceInfo()", "playerData.getDeviceInfo()"),
            ("/* synthetic */ class AnonymousClass6", "static /* synthetic */ class AnonymousClass6"),
        ],
    ):
        changed.append(str(csa.relative_to(ROOT)))

    pd = JAVA / "com/bionicpanda/aquapets/game/PlayerData.java"
    if patch(
        pd,
        [
            ("fishCatalog.getFish(str).c", "fishCatalog.getFish(str).category"),
            (
                "Integer valueOf = Integer.valueOf(r0.intValue() - 1);",
                "Integer valueOf = Integer.valueOf(getTank().get(str).intValue() - 1);",
            ),
            (
                "ArrayList<String> arrayList = wVar.a(str).u;",
                "ArrayList<String> arrayList = fishCatalogVar.getFish(str).schoolMateIds;",
            ),
        ],
    ):
        changed.append(str(pd.relative_to(ROOT)))

    handler = JAVA / "com/bionicpanda/aquapets/game/PlayerDataXmlHandler.java"
    if patch(handler, [("private PlayerDataXmlHandler(", "PlayerDataXmlHandler(")]):
        changed.append(str(handler.relative_to(ROOT)))

    iab = JAVA / "com/bionicpanda/aquapets/utilities/IabHelper.java"
    if patch(
        iab,
        [
            ("if (Base64Exception != this.k)", "if (i != this.k)"),
            ("if (PlayerAchievementCatalog == 0)", "if (b == 0)"),
            ("if (Base64Exception <= -1000)", "if (i <= -1000)"),
            ("if (Base64Exception < 0 || i >= split.length)", "if (i < 0 || i >= split.length)"),
        ],
    ):
        changed.append(str(iab.relative_to(ROOT)))

    pm = JAVA / "com/amazon/inapp/purchasing/PurchasingManager.java"
    if patch(
        pm,
        [
            (
                "    public static void registerObserver(final PurchasingObserver purchasingObserver) {",
                "    public static void registerObserver(final PurchasingObserver purchasingObserver) {\n"
                "        final PurchasingObserver observer = purchasingObserver;",
            ),
            (
                "PurchasingObserver.this.onSdkAvailable(ImplementationFactory.isSandboxMode());",
                "observer.onSdkAvailable(ImplementationFactory.isSandboxMode());",
            ),
        ],
    ):
        changed.append(str(pm.relative_to(ROOT)))

    oauth_base = JAVA / "a/a/b/b.java"
    if patch(oauth_base, [("extends Exception", "extends RuntimeException")]):
        changed.append(str(oauth_base.relative_to(ROOT)))

    print(f"Patched {len(changed)} files:")
    for c in changed:
        print(f"  {c}")


if __name__ == "__main__":
    main()

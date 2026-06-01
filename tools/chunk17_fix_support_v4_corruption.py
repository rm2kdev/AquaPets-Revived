#!/usr/bin/env python3
"""Repair JADX-corrupted android.support.v4 sources (shadowing, missing ctors)."""
from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SUPPORT = ROOT / "app/src/main/java/android/support"
BP = ROOT / "app/src/main/java/com/bionicpanda/aquapets"


def write_if_changed(path: Path, text: str) -> bool:
    orig = path.read_text(encoding="utf-8")
    if text != orig:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def fix_q() -> bool:
    path = SUPPORT / "v4/view/q.java"
    text = path.read_text(encoding="utf-8")
    old = """    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 16 || Build.VERSION.CODENAME.equals("JellyBean")) {
            f45a = new v();
            return;
        }
        if (i >= 14) {
            f45a = new u();
            return;
        }
        if (i >= 11) {
            f45a = new t();
        } else if (i >= 9) {
            f45a = new s();
        } else {
            f45a = new r();
        }
    }"""
    new = """    static {
        int sdk = Build.VERSION.SDK_INT;
        if (sdk >= 16 || Build.VERSION.CODENAME.equals("JellyBean")) {
            f45a = new v();
        } else if (sdk >= 14) {
            f45a = new u();
        } else if (sdk >= 11) {
            f45a = new t();
        } else if (sdk >= 9) {
            f45a = new s();
        } else {
            f45a = new r();
        }
    }"""
    return write_if_changed(path, text.replace(old, new))


def fix_fragment() -> bool:
    path = SUPPORT / "v4/app/Fragment.java"
    text = path.read_text(encoding="utf-8")
    text = text.replace("    public class SavedState implements Parcelable {",
                        "    public static class SavedState implements Parcelable {")
    return write_if_changed(path, text)


def fix_fragment_activity() -> bool:
    path = SUPPORT / "v4/app/FragmentActivity.java"
    text = path.read_text(encoding="utf-8")
    text = text.replace("        byte b = 0;\n        if (!\"fragment\".equals(str)) {",
                        "        if (!\"fragment\".equals(str)) {")
    text = text.replace("obtainStyledAttributes(attributeSet, e.f26a)",
                        "obtainStyledAttributes(attributeSet, android.support.v4.app.e.f26a)")
    text = text.replace("        int id = 0 != 0 ? (b == true ? 1 : 0).getId() : 0;",
                        "        int id = 0;")
    return write_if_changed(path, text)


def fix_app_b() -> bool:
    path = SUPPORT / "v4/app/b.java"
    text = path.read_text(encoding="utf-8")
    text = text.replace("android.support.v4.app.android.support.v4.app.i.f28a",
                        "android.support.v4.app.i.f28a")
    text = re.sub(r"(?<![.\w])i\.c\(", "android.support.v4.app.i.c(", text)
    return write_if_changed(path, text)


def fix_app_n() -> bool:
    path = SUPPORT / "v4/app/n.java"
    text = path.read_text(encoding="utf-8")
    text = text.replace("m.f31a", "android.support.v4.app.m.f31a")
    return write_if_changed(path, text)


def fix_app_m() -> bool:
    path = SUPPORT / "v4/app/m.java"
    text = path.read_text(encoding="utf-8")
    text = text.replace("            a2 = c(i, bundle, lVar);",
                        "            a2 = c(i, bundle, (l) lVar);")
    text = text.replace("            a2.c = lVar;",
                        "            a2.c = (l) lVar;")
    return write_if_changed(path, text)


def fix_view_pager() -> bool:
    path = SUPPORT / "v4/view/ViewPager.java"
    text = path.read_text(encoding="utf-8")

    ctor = """
    public ViewPager(Context context) {
        this(context, null);
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new ArrayList<>();
        this.e = new ac();
        this.f = new Rect();
        this.l = new Scroller(context, c);
        this.x = 1;
        this.N = new android.support.v4.d.a(context);
        this.O = new android.support.v4.d.a(context);
        this.K = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
        this.I = 400;
        this.J = 25;
        this.L = android.view.ViewConfiguration.get(context).getScaledPagingTouchSlop();
        setFocusable(true);
        setWillNotDraw(false);
        setDescendantFocusability(262144);
    }

"""
    if "public ViewPager(Context context)" not in text:
        text = text.replace("    private boolean z;\n\n    private void d(int i) {",
                            "    private boolean z;\n" + ctor + "    private void d(int i) {")

    text = text.replace("private static final int[] f38a = {R.attr.layout_gravity};",
                        "private static final int[] f38a = {android.R.attr.layout_gravity};")
    text = text.replace("    public class SavedState extends View.BaseSavedState {",
                        "    public static class SavedState extends View.BaseSavedState {")

    text = re.sub(r"(?<![.\w])q\.a\(", "android.support.v4.view.q.a(", text)
    text = re.sub(r"(?<![.\w])q\.b\(", "android.support.v4.view.q.b(", text)
    text = re.sub(r"(?<![.\w])l\.a\(", "android.support.v4.view.l.a(", text)

    motion = re.compile(r"(?<![.\w])f\.(a|b|c|d)\(")
    text = motion.sub(r"android.support.v4.view.f.\1(", text)

    text = text.replace(
        "    private boolean b(float f) {\n        boolean z;\n        float f2;",
        "    private boolean b(float f) {\n        boolean r2 = false;\n        boolean z;\n        float f2;",
    )

    return write_if_changed(path, text)


def fix_aquapets_stale() -> list[str]:
    changed: list[str] = []

    for path in BP.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        if "extends BPActivity" in text or path.name.endswith("Activity.java"):
            text = re.sub(r"\bal = BPApplication\.b\(\)", "playerData = BPApplication.b()", text)
            text = re.sub(r"\bal\.", "playerData.", text)
            text = re.sub(r"\bal\.musicOn", "playerData.musicOn", text)
        if path.name == "TankBackgroundCatalog.java":
            text = text.replace("arVar", "tankBackgroundDefinitionVar")
        if text != orig:
            path.write_text(text, encoding="utf-8")
            changed.append(str(path.relative_to(ROOT)))
    return changed


def main() -> None:
    fixes = [
        ("v4/view/q.java", fix_q()),
        ("v4/app/Fragment.java", fix_fragment()),
        ("v4/app/FragmentActivity.java", fix_fragment_activity()),
        ("v4/app/b.java", fix_app_b()),
        ("v4/app/n.java", fix_app_n()),
        ("v4/app/m.java", fix_app_m()),
        ("v4/view/ViewPager.java", fix_view_pager()),
    ]
    for name, ok in fixes:
        if ok:
            print(f"fixed {name}")
    aquapets = fix_aquapets_stale()
    print(f"fixed {len(aquapets)} aquapets files")
    for p in aquapets:
        print(f"  {p}")


if __name__ == "__main__":
    main()

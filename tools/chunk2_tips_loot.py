#!/usr/bin/env python3
"""Chunk 2: tips + rod loot types ay/aw/av/aj."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"
FQN = "com.bionicpanda.aquapets.game."

RENAMES = [
    ("av", "DailyTipDefinition"),
    ("aw", "DailyTipCatalog"),
    ("aj", "RodLootTableRegistry"),
    ("ay", "TutorialTipState"),
]


def replace_fqn_safe(text, old, new):
    pattern = rf"com\.bionicpanda\.aquapets\.game\.{re.escape(old)}(?![a-z])"
    return re.sub(pattern, FQN + new, text)


def rename_file(old, new):
    old_p = GAME / f"{old}.java"
    new_p = GAME / f"{new}.java"
    if not old_p.exists():
        return
    text = old_p.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {old}\b", f"class {new}", text)
    text = re.sub(rf"Comparable<{old}>", f"Comparable<{new}>", text)
    text = re.sub(rf"compareTo\({old} ", f"compareTo({new} ", text)
    text = re.sub(rf"\b{new} clone\(\)", f"{new} clone()", text)
    new_p.write_text(text, encoding="utf-8", newline="\n")
    old_p.unlink()
    print(f"{old}.java -> {new}.java")


def write_daily_tip_definition():
    (GAME / "DailyTipDefinition.java").write_text(
        """package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class DailyTipDefinition implements Cloneable, Comparable<DailyTipDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public String id;
    public String b;
    public String c;
    public String d;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(DailyTipDefinition other) {
        return this.id.compareToIgnoreCase(other.id);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DailyTipDefinition clone() {
        DailyTipDefinition clone = new DailyTipDefinition();
        clone.id = this.id;
        clone.b = this.b;
        clone.c = this.c;
        clone.d = this.d;
        return clone;
    }
}
""",
        encoding="utf-8",
        newline="\n",
    )


def write_daily_tip_catalog():
    (GAME / "DailyTipCatalog.java").write_text(
        """package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes.dex */
public class DailyTipCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, DailyTipDefinition> tipsById;

    public DailyTipDefinition getRandomTip() {
        Random random = new Random();
        Object[] array = this.tipsById.values().toArray();
        return (DailyTipDefinition) array[random.nextInt(array.length)];
    }

    public DailyTipCatalog() {
    }

    public DailyTipCatalog(Resources resources) {
        loadFromResources(resources);
    }

    public void loadFromResources(Resources resources) {
        this.tipsById = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.dailytips);
        try {
            DailyTipDefinition tip = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (tip != null) {
                            this.tipsById.put(tip.id, tip);
                        }
                        tip = new DailyTipDefinition();
                    } else if (xml.getName().equalsIgnoreCase("title")) {
                        tip.c = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        tip.id = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        tip.b = xml.nextText();
                        tip.b = tip.b.substring(0, tip.b.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        tip.d = xml.nextText();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN TIP TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (tip != null) {
                this.tipsById.put(tip.id, tip);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD TIP XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}
""",
        encoding="utf-8",
        newline="\n",
    )


def write_rod_loot_table_registry():
    (GAME / "RodLootTableRegistry.java").write_text(
        """package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class RodLootTableRegistry {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, Integer> lootTableXmlByRodId;
    private ArrayList<String> b;

    public RodLootTableRegistry() {
    }

    public RodLootTableRegistry(Resources resources) {
        loadRodTableIds(resources);
    }

    public void loadRodTableIds(Resources resources) {
        this.lootTableXmlByRodId = new HashMap<>();
        this.lootTableXmlByRodId.put("loot_rod_01", Integer.valueOf(R.xml.loot_rod_01));
        this.lootTableXmlByRodId.put("loot_rod_02", Integer.valueOf(R.xml.loot_rod_02));
        this.lootTableXmlByRodId.put("loot_rod_03", Integer.valueOf(R.xml.loot_rod_03));
        this.lootTableXmlByRodId.put("loot_rod_04", Integer.valueOf(R.xml.loot_rod_04));
        this.lootTableXmlByRodId.put("loot_rod_05", Integer.valueOf(R.xml.loot_rod_05));
        this.lootTableXmlByRodId.put("loot_rod_06", Integer.valueOf(R.xml.loot_rod_06));
        this.lootTableXmlByRodId.put("loot_rod_07", Integer.valueOf(R.xml.loot_rod_07));
        this.lootTableXmlByRodId.put("loot_rod_08", Integer.valueOf(R.xml.loot_rod_08));
        this.lootTableXmlByRodId.put("loot_rod_09", Integer.valueOf(R.xml.loot_rod_09));
        this.lootTableXmlByRodId.put("loot_rod_10", Integer.valueOf(R.xml.loot_rod_10));
        this.lootTableXmlByRodId.put("loot_rod_11", Integer.valueOf(R.xml.loot_rod_11));
        this.lootTableXmlByRodId.put("loot_rod_12", Integer.valueOf(R.xml.loot_rod_12));
        this.lootTableXmlByRodId.put("loot_rod_13", Integer.valueOf(R.xml.loot_rod_13));
        this.lootTableXmlByRodId.put("loot_rod_14", Integer.valueOf(R.xml.loot_rod_14));
        this.lootTableXmlByRodId.put("loot_rod_15", Integer.valueOf(R.xml.loot_rod_15));
        this.lootTableXmlByRodId.put("loot_rod_16", Integer.valueOf(R.xml.loot_rod_16));
        this.lootTableXmlByRodId.put("loot_rod_17", Integer.valueOf(R.xml.loot_rod_17));
        this.lootTableXmlByRodId.put("loot_rod_18", Integer.valueOf(R.xml.loot_rod_18));
        this.lootTableXmlByRodId.put("loot_rod_19", Integer.valueOf(R.xml.loot_rod_19));
        this.lootTableXmlByRodId.put("loot_rod_20", Integer.valueOf(R.xml.loot_rod_20));
        this.lootTableXmlByRodId.put("loot_rod_21", Integer.valueOf(R.xml.loot_rod_21));
    }

    public ArrayList<String> getCurrentLootTable() {
        return this.b;
    }

    public void loadLootTableForRod(Resources resources, String str) {
        this.b = parseLootTable(resources, this.lootTableXmlByRodId.get(str).intValue());
    }

    public ArrayList<String> parseLootTable(Resources resources, int i) {
        XmlResourceParser xml = resources.getXml(i);
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("id")) {
                        String nextText = xml.nextText();
                        if (nextText.length() <= 1) {
                            com.bionicpanda.aquapets.utilities.LogUtil.a("=========SINGLE CHARACTER FISH ID IN LOOT TABLE: " + nextText + "  " + i, new Object[0]);
                        }
                        arrayList.add(nextText);
                    }
                }
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD LOOT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            e.printStackTrace();
        }
        return arrayList;
    }
}
""",
        encoding="utf-8",
        newline="\n",
    )


def write_tutorial_tip_state():
    text = (GAME / "TutorialTipState.java").read_text(encoding="utf-8") if (GAME / "TutorialTipState.java").exists() else ""
    if not text:
        text = (GAME / "ay.java").read_text(encoding="utf-8")
    text = text.replace("public class ay", "public class TutorialTipState")
    (GAME / "TutorialTipState.java").write_text(text, encoding="utf-8", newline="\n")
    ay = GAME / "ay.java"
    if ay.exists():
        ay.unlink()


def replace_fqn_all():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in RENAMES:
            text = replace_fqn_safe(text, old, new)
        text = re.sub(r"\bay\.", "TutorialTipState.", text)
        text = text.replace("import com.bionicpanda.aquapets.game.aw;", "import com.bionicpanda.aquapets.game.DailyTipCatalog;")
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def patch_bp_application():
    p = AQUAPETS / "utilities/BPApplication.java"
    t = p.read_text(encoding="utf-8")
    t = t.replace("import com.bionicpanda.aquapets.game.aw;", "import com.bionicpanda.aquapets.game.DailyTipCatalog;")
    t = t.replace("private aw C;", "private DailyTipCatalog dailyTipCatalog;")
    t = t.replace("private com.bionicpanda.aquapets.game.aj A;", "private com.bionicpanda.aquapets.game.RodLootTableRegistry rodLootTableRegistry;")
    t = t.replace("a(new aw(resources));", "setDailyTipCatalog(new DailyTipCatalog(resources));")
    t = t.replace("a(new com.bionicpanda.aquapets.game.aj(resources));", "setRodLootTableRegistry(new com.bionicpanda.aquapets.game.RodLootTableRegistry(resources));")
    t = t.replace(
        "public com.bionicpanda.aquapets.game.aj r()",
        "public com.bionicpanda.aquapets.game.RodLootTableRegistry getRodLootTableRegistry()",
    )
    t = t.replace(
        "public void a(com.bionicpanda.aquapets.game.aj ajVar)",
        "public void setRodLootTableRegistry(com.bionicpanda.aquapets.game.RodLootTableRegistry registry)",
    )
    t = t.replace("this.A = ajVar;", "this.rodLootTableRegistry = registry;")
    t = t.replace("return this.A;", "return this.rodLootTableRegistry;")
    t = t.replace("public aw t()", "public DailyTipCatalog getDailyTipCatalog()")
    t = t.replace("public void a(aw awVar)", "public void setDailyTipCatalog(DailyTipCatalog catalog)")
    t = t.replace("this.C = awVar;", "this.dailyTipCatalog = catalog;")
    t = t.replace("return this.C;", "return this.dailyTipCatalog;")
    p.write_text(t, encoding="utf-8", newline="\n")


def patch_call_sites():
    for path in AQUAPETS.rglob("*.java"):
        if path.name == "BPApplication.java":
            continue
        text = path.read_text(encoding="utf-8")
        orig = text
        text = text.replace(".r().", ".getRodLootTableRegistry().")
        text = text.replace(".r())", ".getRodLootTableRegistry())")
        text = text.replace(".t().", ".getDailyTipCatalog().")
        text = text.replace(".t())", ".getDailyTipCatalog())")
        text = text.replace("getRodLootTableRegistry().a()", "getRodLootTableRegistry().getCurrentLootTable()")
        text = text.replace("getRodLootTableRegistry().a(getResources()", "getRodLootTableRegistry().loadLootTableForRod(getResources()")
        text = text.replace("getDailyTipCatalog().a()", "getDailyTipCatalog().getRandomTip()")
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def verify():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        for old, new in RENAMES:
            if re.search(rf"com\.bionicpanda\.aquapets\.game\.{old}(?![a-z])", text):
                raise SystemExit(f"Stale reference in {path}: game.{old}")


def main():
    for old, new in RENAMES:
        if old in ("av", "aw", "aj"):
            rename_file(old, new)
    write_daily_tip_definition()
    write_daily_tip_catalog()
    write_rod_loot_table_registry()
    write_tutorial_tip_state()
    replace_fqn_all()
    patch_bp_application()
    patch_call_sites()
    verify()
    print("chunk2 done")


if __name__ == "__main__":
    main()

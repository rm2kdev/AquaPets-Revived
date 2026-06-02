package com.bionicpanda.aquapets.game;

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
        if (str == null || this.lootTableXmlByRodId == null) {
            this.b = new ArrayList<>();
            return;
        }
        String key = str.trim();
        Integer xmlId = this.lootTableXmlByRodId.get(key);
        if (xmlId == null) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Unknown loot table id: " + key, new Object[0]);
            this.b = new ArrayList<>();
            return;
        }
        this.b = parseLootTable(resources, xmlId.intValue());
    }

    public ArrayList<String> parseLootTable(Resources resources, int i) {
        XmlResourceParser xml = resources.getXml(i);
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("id")) {
                        String nextText = xml.nextText();
                        if (nextText != null) {
                            nextText = nextText.trim();
                        }
                        if (nextText == null || nextText.isEmpty()) {
                            continue;
                        }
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

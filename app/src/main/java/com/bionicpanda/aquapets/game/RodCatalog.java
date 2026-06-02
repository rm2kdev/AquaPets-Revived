package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class RodCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, RodDefinition> f272a;

    private static int parseXmlInt(String s) {
        return Integer.parseInt(s.trim());
    }

    private static String trimIconBase(String icon) {
        String trimmed = icon.trim();
        int dot = trimmed.indexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    public RodDefinition a(String str) {
        if (str == null) {
            return null;
        }
        String trimmed = str.trim();
        com.bionicpanda.aquapets.utilities.LogUtil.a("GET ROD " + trimmed, new Object[0]);
        RodDefinition rodDefinition = this.f272a.get(trimmed);
        return rodDefinition != null ? rodDefinition : this.f272a.get(str);
    }

    public HashMap<String, RodDefinition> a() {
        return this.f272a;
    }

    public RodCatalog() {
    }

    public RodCatalog(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f272a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.rods);
        try {
            RodLootEntry rodLootEntryVar = null;
            RodDefinition rodDefinitionVar = null;
            char c = 65535;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (rodDefinitionVar != null) {
                            rodDefinitionVar.l = rodDefinitionVar.k;
                            this.f272a.put(rodDefinitionVar.f271a, rodDefinitionVar);
                        }
                        rodDefinitionVar = new RodDefinition();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        rodDefinitionVar.b = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        rodDefinitionVar.p = Boolean.parseBoolean(xml.nextText().trim());
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        rodDefinitionVar.o = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        if (rodLootEntryVar == null) {
                            rodDefinitionVar.f271a = xml.nextText().trim();
                        } else {
                            rodLootEntryVar.f267a = xml.nextText().trim();
                        }
                    } else if (xml.getName().equalsIgnoreCase("weight")) {
                        rodLootEntryVar.b = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        rodDefinitionVar.c = trimIconBase(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("purchaseCurrency")) {
                        rodDefinitionVar.n = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("purchaseCost")) {
                        rodDefinitionVar.k = parseXmlInt(xml.nextText());
                        rodDefinitionVar.l = rodDefinitionVar.k;
                    } else if (xml.getName().equalsIgnoreCase("maxBonus")) {
                        rodDefinitionVar.m = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("meterSpeed")) {
                        rodDefinitionVar.h = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("meterVariance")) {
                        rodDefinitionVar.i = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("requiredLevel")) {
                        rodDefinitionVar.j = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("lootTablesMorning")) {
                        c = 0;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesDay")) {
                        c = 1;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesEvening")) {
                        c = 2;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesNight")) {
                        c = 3;
                    } else if (xml.getName().equalsIgnoreCase("lootTable")) {
                        rodLootEntryVar = new RodLootEntry();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN ROD TABLE: " + xml.getName(), new Object[0]);
                    }
                } else if (eventType == 3) {
                    if (xml.getName().equalsIgnoreCase("lootTable")) {
                        switch (c) {
                            case 0:
                                rodDefinitionVar.d.add(rodLootEntryVar);
                                rodLootEntryVar = null;
                                break;
                            case 1:
                                rodDefinitionVar.e.add(rodLootEntryVar);
                                rodLootEntryVar = null;
                                break;
                            case 2:
                                rodDefinitionVar.f.add(rodLootEntryVar);
                                rodLootEntryVar = null;
                                break;
                            case 3:
                                rodDefinitionVar.g.add(rodLootEntryVar);
                                rodLootEntryVar = null;
                                break;
                            default:
                                com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTED TO ADD LOOT TABLE WHILE TYPE WASNT SET", new Object[0]);
                                break;
                        }
                    } else if (xml.getName().equalsIgnoreCase("lootTablesMorning")) {
                        c = 65535;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesDay")) {
                        c = 65535;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesEvening")) {
                        c = 65535;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesNight")) {
                        c = 65535;
                    }
                }
            }
            if (rodDefinitionVar != null) {
                rodDefinitionVar.l = rodDefinitionVar.k;
                this.f272a.put(rodDefinitionVar.f271a, rodDefinitionVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
            e.printStackTrace();
        }
    }
}

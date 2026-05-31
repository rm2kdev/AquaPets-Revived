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

    public RodDefinition a(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("GET ROD " + str, new Object[0]);
        return this.f272a.get(str);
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
                        if (apVar != null) {
                            this.f272a.put(apVar.f271a, apVar);
                        }
                        apVar = new RodDefinition();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        apVar.b = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        apVar.p = Boolean.parseBoolean(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        apVar.o = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        if (akVar == null) {
                            apVar.f271a = xml.nextText();
                        } else {
                            akVar.f267a = xml.nextText();
                        }
                    } else if (xml.getName().equalsIgnoreCase("weight")) {
                        akVar.b = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        apVar.c = xml.nextText();
                        apVar.c = apVar.c.substring(0, apVar.c.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("purchaseCurrency")) {
                        apVar.n = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("purchaseCost")) {
                        apVar.k = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("maxBonus")) {
                        apVar.m = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("meterSpeed")) {
                        apVar.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("meterVariance")) {
                        apVar.i = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("requiredLevel")) {
                        apVar.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("lootTablesMorning")) {
                        c = 0;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesDay")) {
                        c = 1;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesEvening")) {
                        c = 2;
                    } else if (xml.getName().equalsIgnoreCase("lootTablesNight")) {
                        c = 3;
                    } else if (xml.getName().equalsIgnoreCase("lootTable")) {
                        akVar = new RodLootEntry();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN ROD TABLE: " + xml.getName(), new Object[0]);
                    }
                } else if (eventType == 3) {
                    if (xml.getName().equalsIgnoreCase("lootTable")) {
                        switch (c) {
                            case 0:
                                apVar.d.add(akVar);
                                akVar = null;
                                break;
                            case 1:
                                apVar.e.add(akVar);
                                akVar = null;
                                break;
                            case 2:
                                apVar.f.add(akVar);
                                akVar = null;
                                break;
                            case 3:
                                apVar.g.add(akVar);
                                akVar = null;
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
            if (apVar != null) {
                this.f272a.put(apVar.f271a, apVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

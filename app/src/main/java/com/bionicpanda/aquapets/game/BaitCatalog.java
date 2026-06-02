package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class BaitCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, BaitDefinition> f290a;

    private static int parseXmlInt(String s) {
        return Integer.parseInt(s.trim());
    }

    private static String trimIconBase(String icon) {
        String trimmed = icon.trim();
        int dot = trimmed.indexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    public BaitDefinition a(String str) {
        if (str == null) {
            return null;
        }
        String trimmed = str.trim();
        BaitDefinition baitDefinition = this.f290a.get(trimmed);
        return baitDefinition != null ? baitDefinition : this.f290a.get(str);
    }

    public HashMap<String, BaitDefinition> a() {
        return this.f290a;
    }

    public BaitCatalog() {
    }

    public BaitCatalog(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f290a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.baits);
        try {
            BaitDefinition baitDefinitionVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (baitDefinitionVar != null) {
                            baitDefinitionVar.g = baitDefinitionVar.f;
                            this.f290a.put(baitDefinitionVar.f289a, baitDefinitionVar);
                        }
                        baitDefinitionVar = new BaitDefinition();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        baitDefinitionVar.f289a = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        baitDefinitionVar.c = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        baitDefinitionVar.d = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        baitDefinitionVar.b = trimIconBase(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("purchaseCurrency")) {
                        baitDefinitionVar.i = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("purchaseCost")) {
                        baitDefinitionVar.f = parseXmlInt(xml.nextText());
                        baitDefinitionVar.g = baitDefinitionVar.f;
                    } else if (xml.getName().equalsIgnoreCase("rateCommon")) {
                        baitDefinitionVar.j = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateUncommon")) {
                        baitDefinitionVar.k = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateRare")) {
                        baitDefinitionVar.l = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateLegendary")) {
                        baitDefinitionVar.m = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("purchaseQuantity")) {
                        baitDefinitionVar.h = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("requiredLevel")) {
                        baitDefinitionVar.e = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("luckBonus")) {
                        baitDefinitionVar.n = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        baitDefinitionVar.p = Boolean.parseBoolean(xml.nextText().trim());
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN BAIT TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (baitDefinitionVar != null) {
                baitDefinitionVar.g = baitDefinitionVar.f;
                this.f290a.put(baitDefinitionVar.f289a, baitDefinitionVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD BAIT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            e.printStackTrace();
        }
    }
}

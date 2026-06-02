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
                            this.f290a.put(baitDefinitionVar.f289a, baitDefinitionVar);
                        }
                        baitDefinitionVar = new BaitDefinition();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        baitDefinitionVar.f289a = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        baitDefinitionVar.c = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        baitDefinitionVar.d = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        baitDefinitionVar.b = xml.nextText();
                        baitDefinitionVar.b = baitDefinitionVar.b.substring(0, baitDefinitionVar.b.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("purchaseCurrency")) {
                        baitDefinitionVar.i = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("purchaseCost")) {
                        baitDefinitionVar.f = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateCommon")) {
                        baitDefinitionVar.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateUncommon")) {
                        baitDefinitionVar.k = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateRare")) {
                        baitDefinitionVar.l = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateLegendary")) {
                        baitDefinitionVar.m = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("purchaseQuantity")) {
                        baitDefinitionVar.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("requiredLevel")) {
                        baitDefinitionVar.e = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("luckBonus")) {
                        baitDefinitionVar.n = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        baitDefinitionVar.p = Boolean.parseBoolean(xml.nextText());
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN BAIT TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (baitDefinitionVar != null) {
                this.f290a.put(baitDefinitionVar.f289a, baitDefinitionVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD BAIT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            e.printStackTrace();
        }
    }
}

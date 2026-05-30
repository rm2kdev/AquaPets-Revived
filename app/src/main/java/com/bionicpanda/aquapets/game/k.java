package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, j> f290a;

    public j a(String str) {
        return this.f290a.get(str);
    }

    public HashMap<String, j> a() {
        return this.f290a;
    }

    public k() {
    }

    public k(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f290a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.baits);
        try {
            j jVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (jVar != null) {
                            this.f290a.put(jVar.f289a, jVar);
                        }
                        jVar = new j();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        jVar.f289a = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        jVar.c = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        jVar.d = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        jVar.b = xml.nextText();
                        jVar.b = jVar.b.substring(0, jVar.b.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("purchaseCurrency")) {
                        jVar.i = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("purchaseCost")) {
                        jVar.f = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateCommon")) {
                        jVar.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateUncommon")) {
                        jVar.k = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateRare")) {
                        jVar.l = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("rateLegendary")) {
                        jVar.m = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("purchaseQuantity")) {
                        jVar.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("requiredLevel")) {
                        jVar.e = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("luckBonus")) {
                        jVar.n = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        jVar.p = Boolean.parseBoolean(xml.nextText());
                    } else {
                        com.bionicpanda.aquapets.utilities.c.a("UNKNOWN TAG IN BAIT TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (jVar != null) {
                this.f290a.put(jVar.f289a, jVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.a("FAILED TO LOAD BAIT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.c.b(e);
            e.printStackTrace();
        }
    }
}

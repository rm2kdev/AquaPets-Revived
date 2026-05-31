package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, a> f284a;

    public a a(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("GET ROD " + str, new Object[0]);
        return this.f284a.get(str);
    }

    public HashMap<String, a> a() {
        return this.f284a;
    }

    public b() {
    }

    public b(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f284a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.achievements);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (aVar != null) {
                            this.f284a.put(aVar.f257a, aVar);
                        }
                        aVar = new a();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        aVar.c = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        aVar.f257a = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("RewardType")) {
                        aVar.f = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Action")) {
                        aVar.g = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Type")) {
                        aVar.i = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Order")) {
                        aVar.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("ActionQuantity")) {
                        aVar.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("RewardQuantity")) {
                        aVar.e = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        aVar.b = xml.nextText();
                        aVar.b = aVar.b.substring(0, aVar.b.indexOf("."));
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN ACHIEVEMENT TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (aVar != null) {
                this.f284a.put(aVar.f257a, aVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

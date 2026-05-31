package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    u f324a = null;
    private HashMap<String, s> b;

    public HashMap<String, s> a() {
        return this.b;
    }

    public t() {
    }

    public t(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        String str;
        s sVar;
        this.b = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.fishcategorylist);
        try {
            int eventType = xml.getEventType();
            s sVar2 = null;
            String str2 = PlayerData.csf;
            while (eventType != 1) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (sVar2 != null) {
                            this.b.put(sVar2.f323a, sVar2);
                        }
                        str = str2;
                        sVar = new s();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        sVar2.c = xml.nextText();
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        sVar2.f323a = xml.nextText();
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("reward")) {
                        sVar2.g = Integer.parseInt(xml.nextText());
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("RewardType")) {
                        sVar2.f = xml.nextText();
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("Action")) {
                        sVar2.i = xml.nextText();
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("Type")) {
                        sVar2.k = xml.nextText();
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("Order")) {
                        sVar2.l = Integer.parseInt(xml.nextText());
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("ActionQuantity")) {
                        sVar2.j = Integer.parseInt(xml.nextText());
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("RewardQuantity")) {
                        sVar2.e = Integer.parseInt(xml.nextText());
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        sVar2.b = xml.nextText();
                        sVar2.b = sVar2.b.substring(0, sVar2.b.indexOf("."));
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        sVar2.m = xml.nextText();
                        str = str2;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("fishID")) {
                        String nextText = xml.nextText();
                        sVar2.n.put(nextText, new u(nextText));
                        str = nextText;
                        sVar = sVar2;
                    } else if (xml.getName().equalsIgnoreCase("count")) {
                        sVar2.n.get(str2).b = Integer.parseInt(xml.nextText());
                        str = str2;
                        sVar = sVar2;
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN ACHIEVEMENT TABLE: " + xml.getName(), new Object[0]);
                    }
                    String str3 = str;
                    eventType = xml.next();
                    sVar2 = sVar;
                    str2 = str3;
                }
                str = str2;
                sVar = sVar2;
                String str32 = str;
                eventType = xml.next();
                sVar2 = sVar;
                str2 = str32;
            }
            if (sVar2 != null) {
                this.b.put(sVar2.f323a, sVar2);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

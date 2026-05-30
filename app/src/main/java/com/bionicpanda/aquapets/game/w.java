package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, v> f327a;

    public HashMap<String, v> a() {
        return this.f327a;
    }

    public w() {
    }

    public w(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        v vVar;
        this.f327a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.fishopedia);
        try {
            int eventType = xml.getEventType();
            v vVar2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (vVar2 != null) {
                            this.f327a.put(vVar2.f326a, vVar2);
                        }
                        v vVar3 = new v();
                        vVar3.u = new ArrayList<>();
                        vVar3.t = new ArrayList<>();
                        vVar = vVar3;
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        vVar2.b = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("category")) {
                        vVar2.c = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("accel")) {
                        vVar2.g = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("maxspeed")) {
                        vVar2.f = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("graphic")) {
                        vVar2.d = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        vVar2.m = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        vVar2.f326a = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_DISPLAY_AD_SIZE)) {
                        vVar2.s = Integer.parseInt(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        vVar2.e = xml.nextText();
                        vVar2.e = vVar2.e.substring(0, vVar2.e.indexOf("."));
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("parallaxHome")) {
                        vVar2.h = 5 - Integer.parseInt(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("parallaxMoves")) {
                        vVar2.i = !Boolean.parseBoolean(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("tankZonePreferred")) {
                        vVar2.j = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("tankZoneElasticity")) {
                        vVar2.l = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("tankZoneAbove")) {
                        vVar2.k = Boolean.parseBoolean(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("avoidID")) {
                        vVar2.p = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("harassID")) {
                        vVar2.q = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("rarity")) {
                        vVar2.r = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.i.JSON_DATA_TAG)) {
                        for (String str : xml.nextText().split(",")) {
                            vVar2.u.add(str);
                        }
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("flocks")) {
                        vVar2.o = Integer.parseInt(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("eatsFood")) {
                        for (String str2 : xml.nextText().split(",")) {
                            vVar2.t.add(str2);
                        }
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        vVar2.n = Boolean.parseBoolean(xml.nextText());
                        vVar = vVar2;
                    } else {
                        com.bionicpanda.aquapets.utilities.c.a("UNKNOWN TAG IN FISH TABLE: " + xml.getName(), new Object[0]);
                    }
                    v vVar4 = vVar;
                    eventType = xml.next();
                    vVar2 = vVar4;
                }
                vVar = vVar2;
                v vVar42 = vVar;
                eventType = xml.next();
                vVar2 = vVar42;
            }
            if (vVar2 != null) {
                this.f327a.put(vVar2.f326a, vVar2);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }

    public v a(String str) {
        return this.f327a.get(str);
    }
}

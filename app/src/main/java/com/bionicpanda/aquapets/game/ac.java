package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ac {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, ab> f259a;

    public ab a(String str) {
        return this.f259a.get(str);
    }

    public HashMap<String, ab> a() {
        return this.f259a;
    }

    public ac() {
    }

    public ac(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f259a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.food);
        try {
            ab abVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (abVar != null) {
                            this.f259a.put(abVar.f258a, abVar);
                        }
                        abVar = new ab();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        abVar.f258a = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Name")) {
                        abVar.b = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Cost")) {
                        abVar.c = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("CostCurrency")) {
                        abVar.e = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("MinNormalReturn")) {
                        abVar.f = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxNormalReturn")) {
                        abVar.g = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("NormalReturnCurrency")) {
                        abVar.h = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("MinSpecialReturn")) {
                        abVar.i = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxSpecialReturn")) {
                        abVar.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("SpecialReturnCurrency")) {
                        abVar.k = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Graphic")) {
                        abVar.m = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Icon")) {
                        abVar.l = xml.nextText();
                        abVar.l = abVar.l.substring(0, abVar.l.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlChance")) {
                        abVar.n = Float.parseFloat(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlAmount")) {
                        abVar.o = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("Description")) {
                        abVar.p = xml.nextText();
                    } else {
                        com.bionicpanda.aquapets.utilities.c.a("UNKNOWN TAG IN FOOD TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (abVar != null) {
                this.f259a.put(abVar.f258a, abVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.a("FAILED TO LOAD BAIT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.c.b(e);
            e.printStackTrace();
        }
    }
}

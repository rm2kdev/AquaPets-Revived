package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes.dex */
public class aw {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, av> f278a;

    public av a() {
        Random random = new Random();
        Object[] array = this.f278a.values().toArray();
        return (av) array[random.nextInt(array.length)];
    }

    public aw() {
    }

    public aw(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f278a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.dailytips);
        try {
            av avVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (avVar != null) {
                            this.f278a.put(avVar.f277a, avVar);
                        }
                        avVar = new av();
                    } else if (xml.getName().equalsIgnoreCase("title")) {
                        avVar.c = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        avVar.f277a = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        avVar.b = xml.nextText();
                        avVar.b = avVar.b.substring(0, avVar.b.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        avVar.d = xml.nextText();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN TIP TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (avVar != null) {
                this.f278a.put(avVar.f277a, avVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD TIP XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

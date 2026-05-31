package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.facebook.internal.ServerProtocol;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class TankBackgroundCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, TankBackgroundDefinition> f274a;

    public TankBackgroundDefinition a(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("GET TANK DATA " + str, new Object[0]);
        return this.f274a.get(str);
    }

    public HashMap<String, TankBackgroundDefinition> a() {
        return this.f274a;
    }

    public TankBackgroundCatalog() {
    }

    public TankBackgroundCatalog(Resources resources) {
        a(resources);
    }

    public void a(Resources resources) {
        this.f274a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.tankstore);
        try {
            TankBackgroundDefinition tankBackgroundDefinitionVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (arVar != null) {
                            this.f274a.put(arVar.d, arVar);
                        }
                        arVar = new TankBackgroundDefinition();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        arVar.e = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        arVar.k = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        arVar.d = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        arVar.f = xml.nextText();
                        arVar.f = arVar.f.substring(0, arVar.f.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("currency")) {
                        arVar.j = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("cost")) {
                        arVar.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("levelRequired")) {
                        arVar.g = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase(ServerProtocol.DIALOG_PARAM_TYPE)) {
                        arVar.p = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgTop")) {
                        arVar.l = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgMid")) {
                        arVar.m = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgFront")) {
                        arVar.n = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgColor")) {
                        arVar.o = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        arVar.r = Boolean.parseBoolean(xml.nextText());
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN TANK STORETABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (arVar != null) {
                this.f274a.put(arVar.d, arVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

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
                        if (tankBackgroundDefinitionVar != null) {
                            this.f274a.put(tankBackgroundDefinitionVar.d, tankBackgroundDefinitionVar);
                        }
                        tankBackgroundDefinitionVar = new TankBackgroundDefinition();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        tankBackgroundDefinitionVar.e = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        tankBackgroundDefinitionVar.k = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        tankBackgroundDefinitionVar.d = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        tankBackgroundDefinitionVar.f = xml.nextText();
                        tankBackgroundDefinitionVar.f = tankBackgroundDefinitionVar.f.substring(0, tankBackgroundDefinitionVar.f.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("currency")) {
                        tankBackgroundDefinitionVar.j = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("cost")) {
                        tankBackgroundDefinitionVar.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("levelRequired")) {
                        tankBackgroundDefinitionVar.g = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase(ServerProtocol.DIALOG_PARAM_TYPE)) {
                        tankBackgroundDefinitionVar.p = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgTop")) {
                        tankBackgroundDefinitionVar.l = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgMid")) {
                        tankBackgroundDefinitionVar.m = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgFront")) {
                        tankBackgroundDefinitionVar.n = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("bgColor")) {
                        tankBackgroundDefinitionVar.o = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        tankBackgroundDefinitionVar.r = Boolean.parseBoolean(xml.nextText());
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN TANK STORETABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (tankBackgroundDefinitionVar != null) {
                this.f274a.put(tankBackgroundDefinitionVar.d, tankBackgroundDefinitionVar);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

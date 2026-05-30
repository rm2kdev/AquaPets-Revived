package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.internal.ServerProtocol;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class ah {

    /* renamed from: a, reason: collision with root package name */
    protected HashMap<String, af> f264a;

    public ah() {
    }

    public ah(BPApplication bPApplication, Resources resources) {
        a(bPApplication, resources);
    }

    public void a(BPApplication bPApplication, Resources resources) {
        this.f264a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.gifts);
        af afVar = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    if ("record".equals(name)) {
                        if (afVar != null) {
                            a(afVar, bPApplication, resources);
                            com.bionicpanda.aquapets.utilities.c.a(String.format("Adding Gift: %s", afVar), new Object[0]);
                            this.f264a.put(afVar.f262a, afVar);
                        }
                        afVar = new af();
                    } else if ("id".equals(name)) {
                        afVar.a(xml.nextText());
                    } else if ("entry".equals(name)) {
                        afVar.b(xml.nextText());
                    } else if (ServerProtocol.DIALOG_PARAM_TYPE.equals(name)) {
                        String nextText = xml.nextText();
                        if (ag.BAIT.toString().equalsIgnoreCase(nextText)) {
                            afVar.a(ag.BAIT);
                        } else if (ag.FISH.toString().equalsIgnoreCase(nextText)) {
                            afVar.a(ag.FISH);
                        } else if (ag.COIN.toString().equalsIgnoreCase(nextText)) {
                            afVar.a(ag.COIN);
                        } else if (ag.PEARL.toString().equalsIgnoreCase(nextText)) {
                            afVar.a(ag.PEARL);
                        } else {
                            com.bionicpanda.aquapets.utilities.c.a(String.format("WARNING: Encountered invalid gift type: %s", nextText), new Object[0]);
                        }
                    } else if ("level".equals(name)) {
                        afVar.a(Integer.parseInt(xml.nextText()));
                    } else if (TapjoyConstants.TJC_EVENT_IAP_QUANTITY.equals(name)) {
                        afVar.c(Integer.parseInt(xml.nextText()));
                    } else if ("refund_only".equals(name)) {
                        afVar.a(Boolean.parseBoolean(xml.nextText()));
                    } else if ("is_visible".equals(name)) {
                        afVar.b(Boolean.parseBoolean(xml.nextText()));
                    } else if ("currency_type".equals(name)) {
                        afVar.c(xml.nextText());
                        b(afVar, bPApplication, resources);
                    } else if ("currency_amount".equals(name)) {
                        afVar.d(Integer.parseInt(xml.nextText()));
                    }
                }
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.a("ERROR: Error parsing Gift data...", new Object[0]);
            com.bionicpanda.aquapets.utilities.c.b(e);
        }
        if (afVar != null) {
            a(afVar, bPApplication, resources);
            com.bionicpanda.aquapets.utilities.c.a(String.format("Adding Gift: %s", afVar), new Object[0]);
            this.f264a.put(afVar.a(), afVar);
        }
    }

    protected void a(af afVar, BPApplication bPApplication, Resources resources) {
        String str = "icon_fish_unknown";
        switch (afVar.c) {
            case BAIT:
                j a2 = bPApplication.q().a(afVar.b());
                if (a2 != null) {
                    str = a2.b;
                    break;
                } else {
                    com.bionicpanda.aquapets.utilities.c.a(String.format("WARNING: Attempting to set an icon for a BAIT which does not exist in the dictionary! (%s)", afVar.b()), new Object[0]);
                    break;
                }
            case FISH:
                v a3 = bPApplication.m().a(afVar.b());
                if (a3 != null) {
                    str = a3.e;
                    break;
                } else {
                    com.bionicpanda.aquapets.utilities.c.a(String.format("WARNING: Attempting to set an icon for a FISH which does not exist in the dictionary! (%s)", afVar.b()), new Object[0]);
                    break;
                }
            case COIN:
                str = "icon_coin_big";
                break;
            case PEARL:
                str = "icon_pearl_big";
                break;
            default:
                com.bionicpanda.aquapets.utilities.c.a(String.format("WARNING: Attempting to set an icon for a Gift with an invalid type: %s", afVar.c.toString()), new Object[0]);
                break;
        }
        afVar.b(resources.getIdentifier(str, "drawable", bPApplication.getPackageName()));
    }

    protected void b(af afVar, BPApplication bPApplication, Resources resources) {
        if (afVar.i.equalsIgnoreCase("coins")) {
            afVar.e(resources.getIdentifier("icon_coin_xs", "drawable", bPApplication.getPackageName()));
        } else if (afVar.i.equalsIgnoreCase("pearls")) {
            afVar.e(resources.getIdentifier("icon_pearl_xs", "drawable", bPApplication.getPackageName()));
        }
    }

    public af a(String str) {
        return this.f264a.get(str);
    }

    public HashMap<String, af> a(boolean z, boolean z2) {
        HashMap<String, af> hashMap = new HashMap<>();
        for (Map.Entry<String, af> entry : this.f264a.entrySet()) {
            String key = entry.getKey();
            af value = entry.getValue();
            if ((z && !value.g()) || (z2 && value.g())) {
                hashMap.put(key, value);
            }
        }
        return hashMap;
    }

    public String[] b(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a(z, z2).values());
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            af afVar = (af) it.next();
            if (afVar.m() && afVar.h()) {
                arrayList2.add(afVar.a());
            }
        }
        return (String[]) arrayList2.toArray(new String[0]);
    }
}

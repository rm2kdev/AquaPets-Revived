package com.bionicpanda.aquapets.game;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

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
public class FishingIconResolver {

    /* renamed from: a, reason: collision with root package name */
    protected HashMap<String, FishingCatchState> f264a;

    public FishingIconResolver() {
    }

    public FishingIconResolver(BPApplication bPApplication, Resources resources) {
        a(bPApplication, resources);
    }

    public void a(BPApplication bPApplication, Resources resources) {
        this.f264a = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.gifts);
        FishingCatchState fishingCatchStateVar = null;
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    if ("record".equalsIgnoreCase(name)) {
                        if (fishingCatchStateVar != null) {
                            a(fishingCatchStateVar, bPApplication, resources);
                            com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("Adding Gift: %s", fishingCatchStateVar), new Object[0]);
                            this.f264a.put(fishingCatchStateVar.f262a, fishingCatchStateVar);
                        }
                        fishingCatchStateVar = new FishingCatchState();
                    } else if ("id".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.a(xml.nextText().trim());
                    } else if ("entry".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.b(xml.nextText().trim());
                    } else if (ServerProtocol.DIALOG_PARAM_TYPE.equalsIgnoreCase(name)) {
                        String nextText = xml.nextText().trim();
                        if (FishingRodState.BAIT.toString().equalsIgnoreCase(nextText)) {
                            fishingCatchStateVar.a(FishingRodState.BAIT);
                        } else if (FishingRodState.FISH.toString().equalsIgnoreCase(nextText)) {
                            fishingCatchStateVar.a(FishingRodState.FISH);
                        } else if (FishingRodState.COIN.toString().equalsIgnoreCase(nextText)) {
                            fishingCatchStateVar.a(FishingRodState.COIN);
                        } else if (FishingRodState.PEARL.toString().equalsIgnoreCase(nextText)) {
                            fishingCatchStateVar.a(FishingRodState.PEARL);
                        } else {
                            com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("WARNING: Encountered invalid gift type: %s", nextText), new Object[0]);
                        }
                    } else if ("level".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.a(Integer.parseInt(xml.nextText().trim()));
                    } else if (TapjoyConstants.TJC_EVENT_IAP_QUANTITY.equalsIgnoreCase(name)) {
                        fishingCatchStateVar.c(Integer.parseInt(xml.nextText().trim()));
                    } else if ("refund_only".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.a(Boolean.parseBoolean(xml.nextText().trim()));
                    } else if ("is_visible".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.b(Boolean.parseBoolean(xml.nextText().trim()));
                    } else if ("currency_type".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.c(xml.nextText().trim());
                        b(fishingCatchStateVar, bPApplication, resources);
                    } else if ("currency_amount".equalsIgnoreCase(name)) {
                        fishingCatchStateVar.d(Integer.parseInt(xml.nextText().trim()));
                    }
                }
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR: Error parsing Gift data...", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
        }
        if (fishingCatchStateVar != null) {
            a(fishingCatchStateVar, bPApplication, resources);
            com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("Adding Gift: %s", fishingCatchStateVar), new Object[0]);
            this.f264a.put(fishingCatchStateVar.a(), fishingCatchStateVar);
        }
    }

    protected void a(FishingCatchState fishingCatchStateVar, BPApplication bPApplication, Resources resources) {
        String str = "icon_fish_unknown";
        FishingRodState type = fishingCatchStateVar.c();
        if (FishingRodState.BAIT.equals(type)) {
            BaitDefinition a2 = bPApplication.q().a(fishingCatchStateVar.b());
            if (a2 != null) {
                str = a2.b;
            } else {
                com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("WARNING: Attempting to set AnimationFinishedListener icon for a BAIT which does not exist in the dictionary! (%s)", fishingCatchStateVar.b()), new Object[0]);
            }
        } else if (FishingRodState.FISH.equals(type)) {
            FishDefinition a3 = bPApplication.m().getFish(fishingCatchStateVar.b());
            if (a3 != null) {
                str = a3.iconName;
            } else {
                com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("WARNING: Attempting to set AnimationFinishedListener icon for a FISH which does not exist in the dictionary! (%s)", fishingCatchStateVar.b()), new Object[0]);
            }
        } else if (FishingRodState.COIN.equals(type)) {
            str = "icon_coin_big";
        } else if (FishingRodState.PEARL.equals(type)) {
            str = "icon_pearl_big";
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("WARNING: Attempting to set AnimationFinishedListener icon for a Gift with AnimationFinishedListener invalid type: %s", fishingCatchStateVar.c.toString()), new Object[0]);
        }
        fishingCatchStateVar.b(resources.getIdentifier(str, "drawable", bPApplication.getPackageName()));
    }

    protected void b(FishingCatchState fishingCatchStateVar, BPApplication bPApplication, Resources resources) {
        if (fishingCatchStateVar.i.equalsIgnoreCase("coins")) {
            fishingCatchStateVar.e(resources.getIdentifier("icon_coin_xs", "drawable", bPApplication.getPackageName()));
        } else if (fishingCatchStateVar.i.equalsIgnoreCase("pearls")) {
            fishingCatchStateVar.e(resources.getIdentifier("icon_pearl_xs", "drawable", bPApplication.getPackageName()));
        }
    }

    public FishingCatchState a(String str) {
        return this.f264a.get(str);
    }

    public HashMap<String, FishingCatchState> a(boolean z, boolean z2) {
        HashMap<String, FishingCatchState> hashMap = new HashMap<>();
        for (Map.Entry<String, FishingCatchState> entry : this.f264a.entrySet()) {
            String key = entry.getKey();
            FishingCatchState value = entry.getValue();
            if ((PlatformUtil.IS_HONEYCOMB_OR_NEWER && !value.g()) || (z2 && value.g())) {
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
            FishingCatchState fishingCatchStateVar = (FishingCatchState) it.next();
            if (fishingCatchStateVar.m() && fishingCatchStateVar.h()) {
                arrayList2.add(fishingCatchStateVar.a());
            }
        }
        return (String[]) arrayList2.toArray(new String[0]);
    }
}

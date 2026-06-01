package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class FishCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, FishDefinition> fishById;

    public HashMap<String, FishDefinition> getAllFish() {
        return this.fishById;
    }

    public FishCatalog() {
    }

    public FishCatalog(Resources resources) {
        loadFromResources(resources);
    }

    public void loadFromResources(Resources resources) {
        FishDefinition vVar;
        this.fishById = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.fishopedia);
        try {
            int eventType = xml.getEventType();
            FishDefinition vVar2 = null;
            while (eventType != 1) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (vVar2 != null) {
                            this.fishById.put(vVar2.id, vVar2);
                        }
                        FishDefinition vVar3 = new FishDefinition();
                        vVar3.schoolMateIds = new ArrayList<>();
                        vVar3.acceptedFoodIds = new ArrayList<>();
                        vVar = vVar3;
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        vVar2.name = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("category")) {
                        vVar2.category = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("accel")) {
                        vVar2.acceleration = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("maxspeed")) {
                        vVar2.maxSpeed = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("graphic")) {
                        vVar2.graphicPath = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        vVar2.description = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        vVar2.id = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_DISPLAY_AD_SIZE)) {
                        vVar2.displaySize = Integer.parseInt(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        vVar2.iconName = xml.nextText();
                        vVar2.iconName = vVar2.iconName.substring(0, vVar2.iconName.indexOf("."));
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("parallaxHome")) {
                        vVar2.parallaxLayer = 5 - Integer.parseInt(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("parallaxMoves")) {
                        vVar2.isStationary = !Boolean.parseBoolean(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("tankZonePreferred")) {
                        vVar2.tankZonePreferred = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("tankZoneElasticity")) {
                        vVar2.tankZoneElasticity = Float.parseFloat(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("tankZoneAbove")) {
                        vVar2.prefersUpperTankZone = Boolean.parseBoolean(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("avoidID")) {
                        vVar2.avoidFishId = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("harassID")) {
                        vVar2.harassFishId = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("rarity")) {
                        vVar2.rarity = xml.nextText();
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.ApiRequestTask.JSON_DATA_TAG)) {
                        for (String str : xml.nextText().split(",")) {
                            vVar2.schoolMateIds.add(str);
                        }
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("flocks")) {
                        vVar2.flockSize = Integer.parseInt(xml.nextText());
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("eatsFood")) {
                        for (String str2 : xml.nextText().split(",")) {
                            vVar2.acceptedFoodIds.add(str2);
                        }
                        vVar = vVar2;
                    } else if (xml.getName().equalsIgnoreCase("new")) {
                        vVar2.isNew = Boolean.parseBoolean(xml.nextText());
                        vVar = vVar2;
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN FISH TABLE: " + xml.getName(), new Object[0]);
                    }
                    FishDefinition vVar4 = vVar;
                    eventType = xml.next();
                    vVar2 = vVar4;
                }
                vVar = vVar2;
                FishDefinition vVar42 = vVar;
                eventType = xml.next();
                vVar2 = vVar42;
            }
            if (vVar2 != null) {
                this.fishById.put(vVar2.id, vVar2);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }

    public FishDefinition getFish(String str) {
        return this.fishById.get(str);
    }
}

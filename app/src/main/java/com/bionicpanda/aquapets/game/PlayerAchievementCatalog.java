package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class PlayerAchievementCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, PlayerAchievementDefinition> achievementsById;

    private static int parseXmlInt(String s) {
        return Integer.parseInt(s.trim());
    }

    private static String trimIconBase(String icon) {
        String trimmed = icon.trim();
        int dot = trimmed.indexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    public PlayerAchievementDefinition getAchievement(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("GET ROD " + str, new Object[0]);
        return this.achievementsById.get(str);
    }

    public HashMap<String, PlayerAchievementDefinition> getAllAchievements() {
        return this.achievementsById;
    }

    public PlayerAchievementCatalog() {
    }

    public PlayerAchievementCatalog(Resources resources) {
        loadFromResources(resources);
    }

    public void loadFromResources(Resources resources) {
        this.achievementsById = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.achievements);
        try {
            PlayerAchievementDefinition achievement = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (achievement != null) {
                            this.achievementsById.put(achievement.id, achievement);
                        }
                        achievement = new PlayerAchievementDefinition();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        achievement.c = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        achievement.id = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("RewardType")) {
                        achievement.f = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Action")) {
                        achievement.g = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Type")) {
                        achievement.i = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Order")) {
                        achievement.j = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("ActionQuantity")) {
                        achievement.h = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("RewardQuantity")) {
                        achievement.e = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        achievement.b = trimIconBase(xml.nextText());
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN ACHIEVEMENT TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (achievement != null) {
                this.achievementsById.put(achievement.id, achievement);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

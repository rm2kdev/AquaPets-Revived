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
                        achievement.c = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        achievement.id = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("RewardType")) {
                        achievement.f = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Action")) {
                        achievement.g = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Type")) {
                        achievement.i = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Order")) {
                        achievement.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("ActionQuantity")) {
                        achievement.h = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("RewardQuantity")) {
                        achievement.e = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        achievement.b = xml.nextText();
                        achievement.b = achievement.b.substring(0, achievement.b.indexOf("."));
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

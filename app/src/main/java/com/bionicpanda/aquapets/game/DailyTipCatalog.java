package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes.dex */
public class DailyTipCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, DailyTipDefinition> tipsById;

    private static String trimIconBase(String icon) {
        String trimmed = icon.trim();
        int dot = trimmed.indexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    public DailyTipDefinition getRandomTip() {
        Random random = new Random();
        Object[] array = this.tipsById.values().toArray();
        return (DailyTipDefinition) array[random.nextInt(array.length)];
    }

    public DailyTipCatalog() {
    }

    public DailyTipCatalog(Resources resources) {
        loadFromResources(resources);
    }

    public void loadFromResources(Resources resources) {
        this.tipsById = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.dailytips);
        try {
            DailyTipDefinition tip = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (tip != null) {
                            this.tipsById.put(tip.id, tip);
                        }
                        tip = new DailyTipDefinition();
                    } else if (xml.getName().equalsIgnoreCase("title")) {
                        tip.c = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        tip.id = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        tip.b = trimIconBase(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        tip.d = xml.nextText().trim();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN TIP TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (tip != null) {
                this.tipsById.put(tip.id, tip);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD TIP XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

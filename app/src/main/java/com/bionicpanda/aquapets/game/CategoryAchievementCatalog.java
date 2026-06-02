package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class CategoryAchievementCatalog {

    /* renamed from: a, reason: collision with root package name */
    CategoryFishRequirement currentFishScratch = null;
    private HashMap<String, CategoryAchievementDefinition> categoriesById;

    private static int parseXmlInt(String s) {
        return Integer.parseInt(s.trim());
    }

    private static String trimIconBase(String icon) {
        String trimmed = icon.trim();
        int dot = trimmed.indexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    public HashMap<String, CategoryAchievementDefinition> getAllCategories() {
        return this.categoriesById;
    }

    public CategoryAchievementCatalog() {
    }

    public CategoryAchievementCatalog(Resources resources) {
        loadFromResources(resources);
    }

    public void loadFromResources(Resources resources) {
        String str = PlayerData.csf;
        CategoryAchievementDefinition category = null;
        this.categoriesById = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.fishcategorylist);
        try {
            int eventType = xml.getEventType();
            CategoryAchievementDefinition currentCategory = null;
            String str2 = PlayerData.csf;
            while (eventType != 1) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (currentCategory != null) {
                            this.categoriesById.put(currentCategory.id, currentCategory);
                        }
                        str = str2;
                        category = new CategoryAchievementDefinition();
                    } else if (xml.getName().equalsIgnoreCase(TapjoyConstants.TJC_EVENT_IAP_NAME)) {
                        currentCategory.c = xml.nextText().trim();
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        currentCategory.id = xml.nextText().trim();
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("reward")) {
                        currentCategory.g = parseXmlInt(xml.nextText());
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("RewardType")) {
                        currentCategory.f = xml.nextText().trim();
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("Action")) {
                        currentCategory.i = xml.nextText().trim();
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("Type")) {
                        currentCategory.k = xml.nextText().trim();
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("Order")) {
                        currentCategory.sortOrder = parseXmlInt(xml.nextText());
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("ActionQuantity")) {
                        currentCategory.j = parseXmlInt(xml.nextText());
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("RewardQuantity")) {
                        currentCategory.e = parseXmlInt(xml.nextText());
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("icon")) {
                        currentCategory.b = trimIconBase(xml.nextText());
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("description")) {
                        currentCategory.m = xml.nextText().trim();
                        str = str2;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("fishID")) {
                        String nextText = xml.nextText().trim();
                        currentCategory.fishRequirements.put(nextText, new CategoryFishRequirement(nextText));
                        str = nextText;
                        category = currentCategory;
                    } else if (xml.getName().equalsIgnoreCase("count")) {
                        currentCategory.fishRequirements.get(str2).b = parseXmlInt(xml.nextText());
                        str = str2;
                        category = currentCategory;
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN ACHIEVEMENT TABLE: " + xml.getName(), new Object[0]);
                        str = str2;
                        category = currentCategory;
                    }
                    currentCategory = category;
                    str2 = str;
                }
                eventType = xml.next();
            }
            if (currentCategory != null) {
                this.categoriesById.put(currentCategory.id, currentCategory);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD XML " + e.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e.getStackTrace().toString(), new Object[0]);
        }
    }
}

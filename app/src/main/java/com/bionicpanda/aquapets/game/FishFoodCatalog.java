package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class FishFoodCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, FishFoodItem> foodById;

    private static int parseXmlInt(String s) {
        return Integer.parseInt(s.trim());
    }

    private static float parseXmlFloat(String s) {
        return Float.parseFloat(s.trim());
    }

    private static String trimIconBase(String icon) {
        String trimmed = icon.trim();
        int dot = trimmed.indexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    public FishFoodItem getFood(String str) {
        return this.foodById.get(str);
    }

    public HashMap<String, FishFoodItem> getAllFood() {
        return this.foodById;
    }

    public FishFoodCatalog() {
    }

    public FishFoodCatalog(Resources resources) {
        loadFromResources(resources);
    }

    public void loadFromResources(Resources resources) {
        this.foodById = new HashMap<>();
        XmlResourceParser xml = resources.getXml(R.xml.food);
        try {
            FishFoodItem foodItem = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    if (xml.getName().equalsIgnoreCase("record")) {
                        if (foodItem != null) {
                            foodItem.syncLegacyFieldAliases();
                            this.foodById.put(foodItem.id, foodItem);
                        }
                        foodItem = new FishFoodItem();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        foodItem.id = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Name")) {
                        foodItem.name = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Cost")) {
                        foodItem.coinCost = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("CostCurrency")) {
                        foodItem.currencyType = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("MinNormalReturn")) {
                        foodItem.minNormalReturn = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxNormalReturn")) {
                        foodItem.maxNormalReturn = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("NormalReturnCurrency")) {
                        foodItem.normalReturnCurrency = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("MinSpecialReturn")) {
                        foodItem.minSpecialReturn = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxSpecialReturn")) {
                        foodItem.maxSpecialReturn = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("SpecialReturnCurrency")) {
                        foodItem.specialReturnCurrency = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Graphic")) {
                        foodItem.graphicPath = xml.nextText().trim();
                    } else if (xml.getName().equalsIgnoreCase("Icon")) {
                        foodItem.iconName = trimIconBase(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlChance")) {
                        foodItem.dailyPearlChance = parseXmlFloat(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlAmount")) {
                        foodItem.dailyPearlAmount = parseXmlInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("Description")) {
                        foodItem.description = xml.nextText().trim();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN FOOD TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (foodItem != null) {
                foodItem.syncLegacyFieldAliases();
                this.foodById.put(foodItem.id, foodItem);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD BAIT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            e.printStackTrace();
        }
    }
}

package com.bionicpanda.aquapets.game;

import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import com.bionicpanda.aquapets.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class FishFoodCatalog {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<String, FishFoodItem> foodById;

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
                        foodItem.id = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Name")) {
                        foodItem.name = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Cost")) {
                        foodItem.coinCost = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("CostCurrency")) {
                        foodItem.currencyType = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("MinNormalReturn")) {
                        foodItem.minNormalReturn = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxNormalReturn")) {
                        foodItem.maxNormalReturn = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("NormalReturnCurrency")) {
                        foodItem.normalReturnCurrency = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("MinSpecialReturn")) {
                        foodItem.minSpecialReturn = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxSpecialReturn")) {
                        foodItem.maxSpecialReturn = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("SpecialReturnCurrency")) {
                        foodItem.specialReturnCurrency = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Graphic")) {
                        foodItem.graphicPath = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Icon")) {
                        foodItem.iconName = xml.nextText();
                        foodItem.iconName = foodItem.iconName.substring(0, foodItem.iconName.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlChance")) {
                        foodItem.dailyPearlChance = Float.parseFloat(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlAmount")) {
                        foodItem.dailyPearlAmount = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("Description")) {
                        foodItem.description = xml.nextText();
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

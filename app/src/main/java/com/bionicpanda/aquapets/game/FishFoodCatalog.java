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
        a(resources);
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
                            this.foodById.put(foodItem.id, foodItem);
                        }
                        foodItem = new FishFoodItem();
                    } else if (xml.getName().equalsIgnoreCase("ID")) {
                        foodItem.id = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Name")) {
                        foodItem.b = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Cost")) {
                        foodItem.c = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("CostCurrency")) {
                        foodItem.e = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("MinNormalReturn")) {
                        foodItem.f = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxNormalReturn")) {
                        foodItem.g = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("NormalReturnCurrency")) {
                        foodItem.h = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("MinSpecialReturn")) {
                        foodItem.i = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("MaxSpecialReturn")) {
                        foodItem.j = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("SpecialReturnCurrency")) {
                        foodItem.k = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Graphic")) {
                        foodItem.m = xml.nextText();
                    } else if (xml.getName().equalsIgnoreCase("Icon")) {
                        foodItem.l = xml.nextText();
                        foodItem.l = foodItem.l.substring(0, foodItem.l.indexOf("."));
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlChance")) {
                        foodItem.n = Float.parseFloat(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("DailyPearlAmount")) {
                        foodItem.o = Integer.parseInt(xml.nextText());
                    } else if (xml.getName().equalsIgnoreCase("Description")) {
                        foodItem.p = xml.nextText();
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UNKNOWN TAG IN FOOD TABLE: " + xml.getName(), new Object[0]);
                    }
                }
            }
            if (foodItem != null) {
                this.foodById.put(foodItem.id, foodItem);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD BAIT TABLE:", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            e.printStackTrace();
        }
    }
}

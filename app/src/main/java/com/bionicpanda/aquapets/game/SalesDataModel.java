package com.bionicpanda.aquapets.game;

import com.bionicpanda.aquapets.utilities.SaleItem;
import com.bionicpanda.aquapets.utilities.Sales;
import com.google.gson.Gson;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SalesDataModel {
    public static final String BAIT_MAP = "baitMap";
    public static final String FOOD_MAP = "foodMap";
    public static final String ROD_MAP = "rodMap";
    public static final String TANK_MAP = "tankMap";
    private Sales sales;

    public static HashMap<String, HashMap<String, SaleItem>> fromJson(String str) {
        SalesDataModel salesDataModel = (SalesDataModel) new Gson().fromJson(str, SalesDataModel.class);
        HashMap<String, SaleItem> hashMap = new HashMap<>();
        for (SaleItem saleItem : salesDataModel.sales.rods) {
            hashMap.put(saleItem.itemId, saleItem);
        }
        HashMap<String, SaleItem> hashMap2 = new HashMap<>();
        for (SaleItem saleItem2 : salesDataModel.sales.baits) {
            hashMap2.put(saleItem2.itemId, saleItem2);
        }
        HashMap<String, SaleItem> hashMap3 = new HashMap<>();
        for (SaleItem saleItem3 : salesDataModel.sales.foods) {
            hashMap3.put(saleItem3.itemId, saleItem3);
        }
        HashMap<String, SaleItem> hashMap4 = new HashMap<>();
        for (SaleItem saleItem4 : salesDataModel.sales.backgrounds) {
            hashMap4.put(saleItem4.itemId, saleItem4);
        }
        HashMap<String, HashMap<String, SaleItem>> hashMap5 = new HashMap<>();
        hashMap5.put(ROD_MAP, hashMap);
        hashMap5.put(BAIT_MAP, hashMap2);
        hashMap5.put(FOOD_MAP, hashMap3);
        hashMap5.put(TANK_MAP, hashMap4);
        return hashMap5;
    }
}

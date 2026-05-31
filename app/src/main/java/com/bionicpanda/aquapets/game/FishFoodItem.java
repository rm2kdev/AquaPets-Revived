package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class FishFoodItem implements Comparable<FishFoodItem> {

    /* renamed from: a, reason: collision with root package name */
    public String id;
    public String name;
    public int coinCost;
    public int originalCoinCost;
    public String currencyType;
    public int minNormalReturn;
    public int maxNormalReturn;
    public String normalReturnCurrency;
    public int minSpecialReturn;
    public int maxSpecialReturn;
    public String specialReturnCurrency;
    public String iconName;
    public String graphicPath;
    public float dailyPearlChance;
    public int dailyPearlAmount;
    public String description;
    public boolean onSale;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FishFoodItem other) {
        if (this.coinCosturrencyType.equalsIgnoreCase("pearls") && other.coinCosturrencyType.equalsIgnoreCase("coins")) {
            return 1;
        }
        if ((!this.coinCosturrencyType.equalsIgnoreCase("coins") || !other.coinCosturrencyType.equalsIgnoreCase("pearls")) && this.coinCostoinCost >= other.coinCostoinCost) {
            return this.coinCostoinCost <= other.coinCostoinCost ? 0 : 1;
        }
        return -1;
    }
}

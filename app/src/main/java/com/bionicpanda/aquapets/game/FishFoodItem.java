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

    /** Legacy decompiled field aliases — kept for JADX call sites; synced in {@link FishFoodCatalog}. */
    public String b;
    public int c;
    public String e;
    public String l;
    public float n;
    public String p;
    public String d;
    public boolean q;

    public void syncLegacyFieldAliases() {
        this.b = this.name;
        this.c = this.coinCost;
        this.e = this.currencyType;
        this.l = this.iconName;
        this.n = this.dailyPearlChance;
        this.p = this.description;
        this.d = String.valueOf(this.coinCost);
        this.q = this.onSale;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FishFoodItem other) {
        if (this.currencyType.equalsIgnoreCase("pearls") && other.currencyType.equalsIgnoreCase("coins")) {
            return 1;
        }
        if ((!this.currencyType.equalsIgnoreCase("coins") || !other.currencyType.equalsIgnoreCase("pearls")) && this.coinCost >= other.coinCost) {
            return this.coinCost <= other.coinCost ? 0 : 1;
        }
        return -1;
    }
}

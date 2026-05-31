package com.bionicpanda.aquapets.game;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class RodDefinition implements Comparable<RodDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public String f271a;
    public String b;
    public String c;
    public ArrayList<RodLootEntry> d = new ArrayList<>();
    public ArrayList<RodLootEntry> e = new ArrayList<>();
    public ArrayList<RodLootEntry> f = new ArrayList<>();
    public ArrayList<RodLootEntry> g = new ArrayList<>();
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public String n;
    public String o;
    public boolean p;
    public boolean q;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(RodDefinition apVar) {
        if (this.n.equalsIgnoreCase("pearls") && apVar.n.equalsIgnoreCase("coins")) {
            return 1;
        }
        if ((!this.n.equalsIgnoreCase("coins") || !apVar.n.equalsIgnoreCase("pearls")) && this.k >= apVar.k) {
            return this.k <= apVar.k ? 0 : 1;
        }
        return -1;
    }

    public String toString() {
        return "RodData [ID=" + this.f271a + ", name=" + this.b + ", icon=" + this.c + ", lootTableMorning=" + this.d + ", lootTableDay=" + this.e + ", lootTableEvening=" + this.f + ", lootTableNight=" + this.g + ", meterSpeed=" + this.h + ", meterVariance=" + this.i + ", requiredLevel=" + this.j + ", purchaseCost=" + this.k + ", maxBonus=" + this.m + ", purchaseCurrency=" + this.n + ", description=" + this.o + ", isNew=" + this.p + ", onSale=" + this.q + "]";
    }
}

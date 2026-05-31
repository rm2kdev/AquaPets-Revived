package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class FishFoodItem implements Comparable<FishFoodItem> {

    /* renamed from: a, reason: collision with root package name */
    public String id;
    public String b;
    public int c;
    public int d;
    public String e;
    public int f;
    public int g;
    public String h;
    public int i;
    public int j;
    public String k;
    public String l;
    public String m;
    public float n;
    public int o;
    public String p;
    public boolean q;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FishFoodItem other) {
        if (this.e.equalsIgnoreCase("pearls") && other.e.equalsIgnoreCase("coins")) {
            return 1;
        }
        if ((!this.e.equalsIgnoreCase("coins") || !other.e.equalsIgnoreCase("pearls")) && this.c >= other.c) {
            return this.c <= other.c ? 0 : 1;
        }
        return -1;
    }
}

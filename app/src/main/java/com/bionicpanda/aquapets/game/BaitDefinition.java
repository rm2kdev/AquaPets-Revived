package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class BaitDefinition implements Comparable<BaitDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public String f289a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int g;
    public int h;
    public String i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(BaitDefinition jVar) {
        if (this.i.equalsIgnoreCase("pearls") && jVar.i.equalsIgnoreCase("coins")) {
            return 1;
        }
        if ((!this.i.equalsIgnoreCase("coins") || !jVar.i.equalsIgnoreCase("pearls")) && this.f >= jVar.f) {
            return this.f <= jVar.f ? 0 : 1;
        }
        return -1;
    }
}

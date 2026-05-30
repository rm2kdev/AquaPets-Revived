package com.bionicpanda.aquapets.game;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class v implements Cloneable, Comparable<v> {

    /* renamed from: a, reason: collision with root package name */
    public String f326a;
    public String b;
    public String c;
    public String d;
    public String e;
    public float f;
    public float g;
    public int h;
    public boolean i;
    public float j;
    public boolean k;
    public float l;
    public String m;
    public String p;
    public String q;
    public String r;
    public int s;
    public boolean n = false;
    public int o = 0;
    public ArrayList<String> t = new ArrayList<>();
    public ArrayList<String> u = new ArrayList<>();

    public int a() {
        if (this.r.equalsIgnoreCase("common")) {
            return 1;
        }
        if (this.r.equalsIgnoreCase("uncommon")) {
            return 5;
        }
        if (this.r.equalsIgnoreCase("rare")) {
            return 25;
        }
        if (this.r.equalsIgnoreCase("gift")) {
            return 0;
        }
        return 75;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(v vVar) {
        return this.b.compareToIgnoreCase(vVar.b);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v clone() {
        v vVar = new v();
        vVar.f326a = this.f326a;
        vVar.b = this.b;
        vVar.c = this.c;
        vVar.d = this.d;
        vVar.e = this.e;
        vVar.f = this.f;
        vVar.g = this.g;
        vVar.h = this.h;
        vVar.i = this.i;
        vVar.j = this.j;
        vVar.k = this.k;
        vVar.l = this.l;
        vVar.m = this.m;
        vVar.o = 0;
        vVar.p = this.p;
        vVar.q = this.q;
        vVar.r = this.r;
        vVar.s = this.s;
        vVar.t = new ArrayList<>(this.t);
        vVar.u = new ArrayList<>(this.u);
        vVar.n = this.n;
        return vVar;
    }
}

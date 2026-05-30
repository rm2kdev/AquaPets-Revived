package com.bionicpanda.aquapets.game;

import java.util.HashMap;

/* loaded from: classes.dex */
public class s implements Cloneable, Comparable<s> {

    /* renamed from: a, reason: collision with root package name */
    public String f323a;
    public String b;
    public String c;
    public int d;
    public int e;
    public String f;
    public int g;
    public String h;
    public String i;
    public int j;
    public String k;
    public int l;
    public String m;
    public HashMap<String, u> n = new HashMap<>();

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        if (this.l < sVar.l) {
            return -1;
        }
        if (this.l > sVar.l) {
            return 1;
        }
        return 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public s clone() {
        s sVar = new s();
        sVar.f323a = this.f323a;
        sVar.b = this.b;
        sVar.c = this.c;
        sVar.g = this.g;
        sVar.f = this.f;
        sVar.d = this.d;
        sVar.e = this.e;
        sVar.h = this.h;
        sVar.i = this.i;
        sVar.j = this.j;
        sVar.k = this.k;
        sVar.m = this.m;
        sVar.n = this.n;
        return sVar;
    }
}

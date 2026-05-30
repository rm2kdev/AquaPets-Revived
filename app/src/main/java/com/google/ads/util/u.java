package com.google.ads.util;

/* loaded from: classes.dex */
public abstract class u<T> {

    /* renamed from: a, reason: collision with root package name */
    protected T f497a;
    protected final String b;
    final /* synthetic */ t c;

    private u(t tVar, String str) {
        this(tVar, str, (Object) null);
    }

    private u(t tVar, String str, T t) {
        this.c = tVar;
        this.b = str;
        tVar.a(this);
        this.f497a = t;
    }

    public String toString() {
        return this.c.toString() + "." + this.b + " = " + this.f497a;
    }
}

package com.google.ads.util;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public final class w<T> extends u<T> {
    final /* synthetic */ t d;
    private boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(t tVar, String str) {
        super(tVar, str);
        this.d = tVar;
        this.e = false;
        this.e = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(t tVar, String str, T t) {
        super(tVar, str, t);
        this.d = tVar;
        this.e = false;
        this.e = false;
    }

    public synchronized T a() {
        return this.f497a;
    }

    public synchronized void a(T t) {
        g.d("State changed - " + this.d.toString() + "." + this.b + ": '" + t + "' <-- '" + this.f497a + "'.");
        this.f497a = t;
        this.e = true;
    }

    @Override // com.google.ads.util.u
    public String toString() {
        return super.toString() + (this.e ? " (*)" : PlayerData.csf);
    }
}

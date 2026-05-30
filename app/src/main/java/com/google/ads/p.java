package com.google.ads;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<com.google.ads.b.m> f475a;

    public p(com.google.ads.b.m mVar) {
        this.f475a = new WeakReference<>(mVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        com.google.ads.b.m mVar = this.f475a.get();
        if (mVar == null) {
            com.google.ads.util.g.a("The ad must be gone, so cancelling the refresh timer.");
        } else {
            mVar.x();
        }
    }
}

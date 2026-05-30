package com.google.ads.b;

import com.google.ads.bk;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<b> f418a;

    public c(b bVar) {
        this.f418a = new WeakReference<>(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f418a.get();
        if (bVar == null) {
            com.google.ads.util.g.d("The video must be gone, so cancelling the timeupdate task.");
        } else {
            bVar.f();
            bk.a().c.a().postDelayed(this, 250L);
        }
    }

    public void a() {
        bk.a().c.a().postDelayed(this, 250L);
    }
}

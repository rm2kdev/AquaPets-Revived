package com.google.ads;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;

/* loaded from: classes.dex */
public class be {

    /* renamed from: a, reason: collision with root package name */
    final com.google.ads.b.r f452a;
    private final bb b;
    private boolean c;
    private boolean d;
    private bd e;
    private final ba f;
    private com.google.ads.c.b<?, ?> g;
    private boolean h;
    private boolean i;
    private View j;
    private final String k;
    private final d l;
    private final HashMap<String, String> m;

    public be(ba baVar, com.google.ads.b.r rVar, bb bbVar, String str, d dVar, HashMap<String, String> hashMap) {
        com.google.ads.util.e.b(TextUtils.isEmpty(str));
        this.f = baVar;
        this.f452a = rVar;
        this.b = bbVar;
        this.k = str;
        this.l = dVar;
        this.m = hashMap;
        this.c = false;
        this.d = false;
        this.e = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.j = null;
    }

    public synchronized void a(Activity activity) {
        com.google.ads.util.e.b(this.h, "startLoadAdTask has already been called.");
        this.h = true;
        bk.a().c.a().post(new bf(this, activity, this.k, this.l, this.m));
    }

    public synchronized void a() {
        com.google.ads.util.e.a(this.h, "destroy() called but startLoadAdTask has not been called.");
        bk.a().c.a().post(new Runnable() { // from class: com.google.ads.be.1
            @Override // java.lang.Runnable
            public void run() {
                if (be.this.i()) {
                    com.google.ads.util.e.a(be.this.g);
                    try {
                        be.this.g.a();
                        com.google.ads.util.g.a("Called destroy() for adapter with class: " + be.this.g.getClass().getName());
                    } catch (Throwable th) {
                        com.google.ads.util.g.b("Error while destroying adapter (" + be.this.g() + "):", th);
                    }
                }
            }
        });
    }

    public synchronized boolean b() {
        return this.c;
    }

    public synchronized boolean c() {
        com.google.ads.util.e.a(this.c, "isLoadAdTaskSuccessful() called when isLoadAdTaskDone() is false.");
        return this.d;
    }

    public synchronized bd d() {
        return this.e == null ? bd.TIMEOUT : this.e;
    }

    public synchronized View e() {
        com.google.ads.util.e.a(this.c, "getAdView() called when isLoadAdTaskDone() is false.");
        return this.j;
    }

    public synchronized void f() {
        com.google.ads.util.e.a(this.f452a.a());
        try {
            final com.google.ads.c.e eVar = (com.google.ads.c.e) this.g;
            bk.a().c.a().post(new Runnable() { // from class: com.google.ads.be.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        eVar.d();
                    } catch (Throwable th) {
                        com.google.ads.util.g.b("Error while telling adapter (" + be.this.g() + ") ad to show interstitial: ", th);
                    }
                }
            });
        } catch (ClassCastException e) {
            com.google.ads.util.g.b("In Ambassador.show(): ambassador.adapter does not implement the MediationInterstitialAdapter interface.", e);
        }
    }

    public synchronized String g() {
        return this.g != null ? this.g.getClass().getName() : "\"adapter was not created.\"";
    }

    synchronized void a(boolean z, bd bdVar) {
        this.d = z;
        this.c = true;
        this.e = bdVar;
        notify();
    }

    synchronized void a(com.google.ads.c.b<?, ?> bVar) {
        this.g = bVar;
    }

    synchronized void h() {
        this.i = true;
    }

    synchronized boolean i() {
        return this.i;
    }
}

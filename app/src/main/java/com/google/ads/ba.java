package com.google.ads;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class ba {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.ads.b.m f446a;
    private be b;
    private final Object c;
    private Thread d;
    private final Object e;
    private boolean f;
    private final Object g;

    public ba(com.google.ads.b.m mVar) {
        this.b = null;
        this.c = new Object();
        this.d = null;
        this.e = new Object();
        this.f = false;
        this.g = new Object();
        com.google.ads.util.e.a(mVar);
        this.f446a = mVar;
    }

    public boolean a() {
        boolean z;
        synchronized (this.e) {
            z = this.d != null;
        }
        return z;
    }

    public void a(final ay ayVar, final d dVar) {
        synchronized (this.e) {
            if (a()) {
                com.google.ads.util.g.c("Mediation thread is not done executing previous mediation  request. Ignoring new mediation request");
                return;
            }
            if (ayVar.d()) {
                this.f446a.a(ayVar.e());
                if (!this.f446a.r()) {
                    this.f446a.f();
                }
            } else if (this.f446a.r()) {
                this.f446a.e();
            }
            a(ayVar, this.f446a);
            this.d = new Thread(new Runnable() { // from class: com.google.ads.ba.1
                @Override // java.lang.Runnable
                public void run() {
                    ba.this.b(ayVar, dVar);
                    synchronized (ba.this.e) {
                        ba.this.d = null;
                    }
                }
            });
            this.d.start();
        }
    }

    public static boolean a(ay ayVar, com.google.ads.b.m mVar) {
        if (ayVar.j() == null) {
            return true;
        }
        if (mVar.h().b()) {
            if (ayVar.j().a()) {
                return true;
            }
            com.google.ads.util.g.e("InterstitialAd received a mediation response corresponding to a non-interstitial ad. Make sure you specify 'interstitial' as the ad-type in the mediation UI.");
            return false;
        }
        g c = mVar.h().g.a().c();
        if (ayVar.j().a()) {
            com.google.ads.util.g.e("AdView received a mediation response corresponding to an interstitial ad. Make sure you specify the banner ad size corresponding to the AdSize you used in your AdView  (" + c + ") in the ad-type field in the mediation UI.");
            return false;
        }
        g c2 = ayVar.j().c();
        if (c2 == c) {
            return true;
        }
        com.google.ads.util.g.e("Mediation server returned ad size: '" + c2 + "', while the AdView was created with ad size: '" + c + "'. Using the ad-size passed to the AdView on creation.");
        return false;
    }

    public boolean b() {
        com.google.ads.util.e.a(this.f446a.h().b());
        be d = d();
        if (d != null) {
            d.f();
            return true;
        }
        com.google.ads.util.g.b("There is no ad ready to show.");
        return false;
    }

    protected ba() {
        this.b = null;
        this.c = new Object();
        this.d = null;
        this.e = new Object();
        this.f = false;
        this.g = new Object();
        this.f446a = null;
    }

    private boolean c() {
        boolean z;
        synchronized (this.g) {
            z = this.f;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final ay ayVar, d dVar) {
        synchronized (this.e) {
            com.google.ads.util.e.a(Thread.currentThread(), this.d);
        }
        List<k> f = ayVar.f();
        long b = ayVar.a() ? ayVar.b() : 10000L;
        for (k kVar : f) {
            com.google.ads.util.g.a("Looking to fetch ads from network: " + kVar.b());
            List<String> c = kVar.c();
            HashMap<String, String> e = kVar.e();
            List<String> d = kVar.d();
            String a2 = kVar.a();
            String b2 = kVar.b();
            String c2 = ayVar.c();
            if (d == null) {
                d = ayVar.g();
            }
            bb bbVar = new bb(a2, b2, c2, d, ayVar.h(), ayVar.i());
            for (String str : c) {
                Activity a3 = this.f446a.h().c.a();
                if (a3 == null) {
                    com.google.ads.util.g.a("Activity is null while mediating.  Terminating mediation thread.");
                    return;
                }
                this.f446a.m().c();
                if (!a(str, a3, dVar, bbVar, e, b)) {
                    if (c()) {
                        com.google.ads.util.g.a("GWController.destroy() called. Terminating mediation thread.");
                        return;
                    }
                } else {
                    return;
                }
            }
        }
        bk.a().c.a().post(new Runnable() { // from class: com.google.ads.ba.2
            @Override // java.lang.Runnable
            public void run() {
                ba.this.f446a.b(ayVar);
            }
        });
    }

    private boolean a(String str, Activity activity, d dVar, final bb bbVar, HashMap<String, String> hashMap, long j) {
        final be beVar = new be(this, this.f446a.h().g.a(), bbVar, str, dVar, hashMap);
        synchronized (beVar) {
            beVar.a(activity);
            while (!beVar.b() && j > 0) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    beVar.wait(j);
                    j -= SystemClock.elapsedRealtime() - elapsedRealtime;
                } catch (InterruptedException e) {
                    com.google.ads.util.g.a("Interrupted while waiting for ad network to load ad using adapter class: " + str);
                }
            }
            this.f446a.m().a(beVar.d());
            if (beVar.b() && beVar.c()) {
                final View e2 = this.f446a.h().b() ? null : beVar.e();
                bk.a().c.a().post(new Runnable() { // from class: com.google.ads.ba.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!ba.this.b(beVar)) {
                            ba.this.f446a.a(e2, beVar, bbVar, false);
                        } else {
                            com.google.ads.util.g.a("Trying to switch GWAdNetworkAmbassadors, but GWController().destroy() has been called. Destroying the new ambassador and terminating mediation.");
                        }
                    }
                });
                return true;
            }
            if (!beVar.b()) {
                com.google.ads.util.g.a("Timeout occurred in adapter class: " + beVar.g());
            }
            beVar.a();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(be beVar) {
        boolean z;
        synchronized (this.g) {
            if (c()) {
                beVar.a();
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    private be d() {
        be beVar;
        synchronized (this.c) {
            beVar = this.b;
        }
        return beVar;
    }

    public void a(be beVar) {
        synchronized (this.c) {
            if (this.b != beVar) {
                if (this.b != null) {
                    this.b.a();
                }
                this.b = beVar;
            }
        }
    }
}

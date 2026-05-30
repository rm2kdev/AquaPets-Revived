package com.google.ads;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class bf implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final be f455a;
    private final String b;
    private final d c;
    private final HashMap<String, String> d;
    private final boolean e;
    private final WeakReference<Activity> f;

    private static boolean a(Map<String, String> map) {
        String remove = map.remove("gwhirl_share_location");
        if ("1".equals(remove)) {
            return true;
        }
        if (remove != null && !"0".equals(remove)) {
            com.google.ads.util.g.b("Received an illegal value, '" + remove + "', for the special share location parameter from mediation server (expected '0' or '1'). Will not share the location.");
        }
        return false;
    }

    public bf(be beVar, Activity activity, String str, d dVar, HashMap<String, String> hashMap) {
        this.f455a = beVar;
        this.b = str;
        this.f = new WeakReference<>(activity);
        this.c = dVar;
        this.d = new HashMap<>(hashMap);
        this.e = a(this.d);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.google.ads.util.g.a("Trying to instantiate: " + this.b);
            a((com.google.ads.c.b) bc.a(this.b, com.google.ads.c.b.class));
        } catch (ClassNotFoundException e) {
            a("Cannot find adapter class '" + this.b + "'. Did you link the ad network's mediation adapter? Skipping ad network.", e, bd.NOT_FOUND);
        } catch (Throwable th) {
            a("Error while creating adapter and loading ad from ad network. Skipping ad network.", th, bd.EXCEPTION);
        }
    }

    private void a(String str, Throwable th, bd bdVar) {
        com.google.ads.util.g.b(str, th);
        this.f455a.a(false, bdVar);
    }

    private <T extends com.google.ads.c.j, U extends com.google.ads.c.g> void a(com.google.ads.c.b<T, U> bVar) {
        U u;
        Activity activity = this.f.get();
        if (activity == null) {
            throw new bg("Activity became null while trying to instantiate adapter.");
        }
        this.f455a.a((com.google.ads.c.b<?, ?>) bVar);
        Class<U> c = bVar.c();
        if (c != null) {
            U newInstance = c.newInstance();
            newInstance.a(this.d);
            u = newInstance;
        } else {
            u = null;
        }
        Class<T> b = bVar.b();
        com.google.ads.c.j jVar = b != null ? (com.google.ads.c.j) this.c.a(b) : null;
        com.google.ads.c.a aVar = new com.google.ads.c.a(this.c, activity, this.e);
        if (this.f455a.f452a.a()) {
            if (!(bVar instanceof com.google.ads.c.e)) {
                throw new bg("Adapter " + this.b + " doesn't support the MediationInterstitialAdapter interface.");
            }
            ((com.google.ads.c.e) bVar).a(new bi(this.f455a), activity, u, aVar, jVar);
        } else {
            if (!(bVar instanceof com.google.ads.c.c)) {
                throw new bg("Adapter " + this.b + " doesn't support the MediationBannerAdapter interface");
            }
            ((com.google.ads.c.c) bVar).a(new bh(this.f455a), activity, u, this.f455a.f452a.c(), aVar, jVar);
        }
        this.f455a.h();
    }
}

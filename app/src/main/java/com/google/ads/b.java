package com.google.ads;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;

/* loaded from: classes.dex */
public class b {
    public boolean a() {
        Object obj;
        AdActivity adActivity;
        boolean z;
        obj = AdActivity.b;
        synchronized (obj) {
            adActivity = AdActivity.e;
            z = adActivity != null;
        }
        return z;
    }

    public boolean b() {
        Object obj;
        AdActivity adActivity;
        boolean z;
        obj = AdActivity.b;
        synchronized (obj) {
            adActivity = AdActivity.c;
            z = adActivity != null;
        }
        return z;
    }

    public void a(com.google.ads.b.m mVar, com.google.ads.b.n nVar) {
        Object obj;
        com.google.ads.b.m mVar2;
        com.google.ads.b.m mVar3;
        obj = AdActivity.b;
        synchronized (obj) {
            mVar2 = AdActivity.d;
            if (mVar2 == null) {
                com.google.ads.b.m unused = AdActivity.d = mVar;
            } else {
                mVar3 = AdActivity.d;
                if (mVar3 != mVar) {
                    com.google.ads.util.g.b("Tried to launch a new AdActivity with a different AdManager.");
                    return;
                }
            }
            Activity a2 = mVar.h().c.a();
            if (a2 == null) {
                com.google.ads.util.g.e("activity was null while launching an AdActivity.");
                return;
            }
            Intent intent = new Intent(a2.getApplicationContext(), (Class<?>) AdActivity.class);
            intent.putExtra("com.google.ads.AdOpener", nVar.a());
            try {
                com.google.ads.util.g.a("Launching AdActivity.");
                a2.startActivity(intent);
            } catch (ActivityNotFoundException e) {
                com.google.ads.util.g.b("Activity not found.", e);
            }
        }
    }
}

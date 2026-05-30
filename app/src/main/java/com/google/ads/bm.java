package com.google.ads;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class bm extends com.google.ads.util.t {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.ads.util.v<a> f461a;
    public final com.google.ads.util.v<com.google.ads.b.m> b;
    public final com.google.ads.util.x<Activity> c;
    public final com.google.ads.util.v<bk> d;
    public final com.google.ads.util.v<com.google.ads.b.a> e;
    public final com.google.ads.util.v<Context> f;
    public final com.google.ads.util.v<com.google.ads.b.r> g;
    public final com.google.ads.util.v<String> h;
    public final com.google.ads.util.v<ViewGroup> i;
    public final com.google.ads.util.v<AdView> j;
    public final com.google.ads.util.v<i> k;
    public final com.google.ads.util.w<bj> l = new com.google.ads.util.w<>(this, "currentAd", null);
    public final com.google.ads.util.w<bj> m = new com.google.ads.util.w<>(this, "nextAd", null);
    public final com.google.ads.util.w<c> o = new com.google.ads.util.w<>(this, "adListener");
    public final com.google.ads.util.w<h> p = new com.google.ads.util.w<>(this, "appEventListener");
    public final com.google.ads.util.w<j> q = new com.google.ads.util.w<>(this, "swipeableEventListener");
    public final com.google.ads.util.w<ah> r = new com.google.ads.util.w<>(this, "spamSignals", null);
    public final com.google.ads.util.w<aj> s = new com.google.ads.util.w<>(this, "spamSignalsUtil", null);
    public final com.google.ads.util.w<Boolean> t = new com.google.ads.util.w<>(this, "usesManualImpressions", false);
    public final com.google.ads.util.w<g[]> n = new com.google.ads.util.w<>(this, "adSizes", null);

    public boolean a() {
        return !b();
    }

    public boolean b() {
        return this.g.a().a();
    }

    public bm(bk bkVar, a aVar, AdView adView, i iVar, String str, Activity activity, Context context, ViewGroup viewGroup, com.google.ads.b.r rVar, com.google.ads.b.m mVar) {
        com.google.ads.b.a aVar2 = null;
        this.d = new com.google.ads.util.v<>(this, "appState", bkVar);
        this.f461a = new com.google.ads.util.v<>(this, "ad", aVar);
        this.j = new com.google.ads.util.v<>(this, "adView", adView);
        this.g = new com.google.ads.util.v<>(this, "adType", rVar);
        this.h = new com.google.ads.util.v<>(this, "adUnitId", str);
        this.c = new com.google.ads.util.x<>(this, "activity", activity);
        this.k = new com.google.ads.util.v<>(this, "interstitialAd", iVar);
        this.i = new com.google.ads.util.v<>(this, "bannerContainer", viewGroup);
        this.f = new com.google.ads.util.v<>(this, "applicationContext", context);
        this.b = new com.google.ads.util.v<>(this, "adManager", mVar);
        if (rVar != null && rVar.b()) {
            aVar2 = new com.google.ads.b.a(this);
        }
        this.e = new com.google.ads.util.v<>(this, "activationOverlay", aVar2);
    }
}

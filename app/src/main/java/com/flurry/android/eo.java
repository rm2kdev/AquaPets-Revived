package com.flurry.android;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
final class eo extends Cdo {
    private static final String p = eo.class.getSimpleName();
    private final boolean bU;
    private final String gn;
    private final com.google.ads.i go;
    private final String q;

    public eo(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit, Bundle bundle) {
        super(context, flurryAds, cwVar, adUnit);
        this.q = bundle.getString("com.flurry.admob.MY_AD_UNIT_ID");
        this.gn = bundle.getString("com.flurry.admob.MYTEST_AD_DEVICE_ID");
        this.bU = bundle.getBoolean("com.flurry.admob.test");
        this.go = new com.google.ads.i((Activity) getContext(), this.q);
        this.go.a(new gm(this));
    }

    @Override // com.flurry.android.ae
    public final void M() {
        com.google.ads.d dVar = new com.google.ads.d();
        if (this.bU) {
            Log.d(p, "Admob AdView set to Test Mode.");
            dVar.a(com.google.ads.d.f466a);
            if (!TextUtils.isEmpty(this.gn)) {
                dVar.a(this.gn);
            }
        }
        this.go.a(dVar);
    }
}

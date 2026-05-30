package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
abstract class ae {
    static final String p = ae.class.getSimpleName();
    private final Context Q;
    private final FlurryAds R;
    private final cw S;
    private final AdUnit T;

    public abstract void M();

    public ae(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit) {
        this.Q = context;
        this.R = flurryAds;
        this.S = cwVar;
        this.T = adUnit;
    }

    public final Context getContext() {
        return this.Q;
    }

    public final FlurryAds J() {
        return this.R;
    }

    public final cw K() {
        return this.S;
    }

    public final AdUnit L() {
        return this.T;
    }
}

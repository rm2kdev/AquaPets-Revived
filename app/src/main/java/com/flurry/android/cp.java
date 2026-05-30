package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
final class cp extends fp {
    private /* synthetic */ String eG;
    private /* synthetic */ Context n;

    cp(FlurryAds flurryAds, Context context, String str) {
        this.n = context;
        this.eG = str;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        FlurryAds.i(this.n, this.eG);
    }
}

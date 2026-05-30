package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
final class cl extends fp {
    private /* synthetic */ FlurryAds du;
    private /* synthetic */ String eE;
    private /* synthetic */ v eF;
    private /* synthetic */ Context n;

    cl(FlurryAds flurryAds, Context context, String str, v vVar) {
        this.du = flurryAds;
        this.n = context;
        this.eE = str;
        this.eF = vVar;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        this.du.a(this.n, this.eE, this.eF.h());
    }
}

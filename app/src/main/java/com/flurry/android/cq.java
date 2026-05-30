package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
final class cq extends fp {
    private /* synthetic */ FlurryAds du;
    private /* synthetic */ String eH;
    private /* synthetic */ boolean eI = true;
    private /* synthetic */ AdUnit eJ;
    private /* synthetic */ Context n;

    cq(FlurryAds flurryAds, Context context, String str, boolean z, AdUnit adUnit) {
        this.du = flurryAds;
        this.n = context;
        this.eH = str;
        this.eJ = adUnit;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        String h = this.du.h(this.n, this.eH);
        if (h != null) {
            this.du.a(this.n, h, this.eI, this.eJ);
        } else {
            cy.g(FlurryAds.p, "Redirect URL could not be found for: " + this.eH);
        }
    }
}

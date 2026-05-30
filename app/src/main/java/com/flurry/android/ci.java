package com.flurry.android;

/* loaded from: classes.dex */
final class ci extends fp {
    private /* synthetic */ FlurryAds du;

    ci(FlurryAds flurryAds) {
        this.du = flurryAds;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        this.du.B("/postAdLog.do");
    }
}

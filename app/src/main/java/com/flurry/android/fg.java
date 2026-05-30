package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
final class fg implements ba {
    /* synthetic */ fg() {
        this((byte) 0);
    }

    private fg(byte b) {
    }

    @Override // com.flurry.android.ba
    public final ae a(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit) {
        return new ag(context, flurryAds, cwVar, adUnit);
    }
}

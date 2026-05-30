package com.flurry.android;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
final class ag extends ae {
    public ag(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit) {
        super(context, flurryAds, cwVar, adUnit);
    }

    @Override // com.flurry.android.ae
    public final void M() {
        if (!J().a(getContext(), new Intent(getContext(), (Class<?>) FlurryFullscreenTakeoverActivity.class), L().getAdSpace().toString())) {
            cy.d(p, "Unable to launch FlurryFullscreenTakeoverActivity. Fix by declaring this Activity in your AndroidManifest.xml");
        }
    }
}

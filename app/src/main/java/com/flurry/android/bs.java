package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
final class bs extends fm {
    private final ae dL;

    public bs(ae aeVar, AdUnit adUnit) {
        super(adUnit);
        this.dL = aeVar;
    }

    @Override // com.flurry.android.fm
    public final void a(Context context, ViewGroup viewGroup) {
        if (this.dL != null) {
            this.dL.M();
        }
    }
}

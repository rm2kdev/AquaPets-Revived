package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.AbsoluteLayout;

/* loaded from: classes.dex */
final class fq extends cd {
    fq() {
    }

    @Override // com.flurry.android.cd
    public final ViewGroup.LayoutParams a(Context context, AdSpaceLayout adSpaceLayout) {
        return new AbsoluteLayout.LayoutParams(b(context, adSpaceLayout), c(context, adSpaceLayout), 0, 0);
    }
}

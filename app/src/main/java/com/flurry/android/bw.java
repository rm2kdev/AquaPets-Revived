package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
final class bw extends cd {
    bw() {
    }

    @Override // com.flurry.android.cd
    public final ViewGroup.LayoutParams a(Context context, AdSpaceLayout adSpaceLayout) {
        return new LinearLayout.LayoutParams(b(context, adSpaceLayout), c(context, adSpaceLayout));
    }
}

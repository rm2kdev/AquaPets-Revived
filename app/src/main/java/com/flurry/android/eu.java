package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
final class eu extends cd {
    eu() {
    }

    @Override // com.flurry.android.cd
    public final ViewGroup.LayoutParams a(Context context, AdSpaceLayout adSpaceLayout) {
        return new FrameLayout.LayoutParams(b(context, adSpaceLayout), c(context, adSpaceLayout), 17);
    }
}

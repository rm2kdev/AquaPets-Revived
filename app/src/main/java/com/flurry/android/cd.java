package com.flurry.android;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
abstract class cd {
    public abstract ViewGroup.LayoutParams a(Context context, AdSpaceLayout adSpaceLayout);

    /* synthetic */ cd() {
        this((byte) 0);
    }

    private cd(byte b) {
    }

    public final int b(Context context, AdSpaceLayout adSpaceLayout) {
        if (adSpaceLayout.getAdWidth().intValue() != 0) {
            return fl.b(context, adSpaceLayout.getAdWidth().intValue());
        }
        return -1;
    }

    public final int c(Context context, AdSpaceLayout adSpaceLayout) {
        return adSpaceLayout.getAdHeight().intValue() != 0 ? fl.b(context, adSpaceLayout.getAdHeight().intValue()) : m();
    }

    public int m() {
        return -2;
    }
}

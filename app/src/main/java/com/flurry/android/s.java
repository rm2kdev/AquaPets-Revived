package com.flurry.android;

import android.view.Window;

/* loaded from: classes.dex */
final class s {
    s() {
    }

    public static void a(Window window) {
        if (window != null && n.SDK_INT >= 11) {
            window.setFlags(16777216, 16777216);
        }
    }
}

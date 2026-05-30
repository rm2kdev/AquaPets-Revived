package com.google.ads.util;

import android.annotation.TargetApi;
import android.webkit.WebSettings;
import com.google.ads.bm;

@TargetApi(17)
/* loaded from: classes.dex */
public final class s {
    public static void a(WebSettings webSettings, bm bmVar) {
        p.a(webSettings, bmVar);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }
}

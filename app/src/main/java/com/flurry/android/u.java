package com.flurry.android;

import android.util.Log;
import com.jumptap.adtag.JtAdView;
import com.jumptap.adtag.JtAdViewListener;
import java.util.Collections;

/* loaded from: classes.dex */
final class u implements JtAdViewListener {
    private /* synthetic */ e aa;

    u(e eVar) {
        this.aa = eVar;
    }

    public final void onNoAdFound(JtAdView jtAdView, int i) {
        String str;
        this.aa.onRenderFailed(Collections.emptyMap());
        str = e.p;
        Log.d(str, "Jumptap AdView no ad found.");
    }

    public final void onNewAd(JtAdView jtAdView, int i, String str) {
        String str2;
        this.aa.onAdShown(Collections.emptyMap());
        str2 = e.p;
        Log.d(str2, "Jumptap AdView new ad.");
    }

    public final void onInterstitialDismissed(JtAdView jtAdView, int i) {
        String str;
        this.aa.onAdClosed(Collections.emptyMap());
        str = e.p;
        Log.d(str, "Jumptap AdView dismissed.");
    }

    public final void onFocusChange(JtAdView jtAdView, int i, boolean z) {
        String str;
        str = e.p;
        Log.d(str, "Jumptap AdView focus changed.");
    }

    public final void onAdError(JtAdView jtAdView, int i, int i2) {
        String str;
        str = e.p;
        Log.d(str, "Jumptap AdView error.");
        this.aa.onRenderFailed(Collections.emptyMap());
    }
}

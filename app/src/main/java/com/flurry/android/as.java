package com.flurry.android;

import android.util.Log;
import com.mobclix.android.sdk.MobclixAdView;
import com.mobclix.android.sdk.MobclixAdViewListener;
import java.util.Collections;

/* loaded from: classes.dex */
final class as implements MobclixAdViewListener {
    private /* synthetic */ fc cT;

    as(fc fcVar) {
        this.cT = fcVar;
    }

    public final void onSuccessfulLoad(MobclixAdView mobclixAdView) {
        String str;
        this.cT.onAdShown(Collections.emptyMap());
        str = fc.p;
        Log.d(str, "Mobclix AdView ad successfully loaded.");
    }

    public final void onFailedLoad(MobclixAdView mobclixAdView, int i) {
        String str;
        this.cT.onRenderFailed(Collections.emptyMap());
        str = fc.p;
        Log.d(str, "Mobclix AdView ad failed to load.");
    }

    public final boolean onOpenAllocationLoad(MobclixAdView mobclixAdView, int i) {
        String str;
        str = fc.p;
        Log.d(str, "Mobclix AdView loaded an open allocation ad.");
        return true;
    }

    public final void onAdClick(MobclixAdView mobclixAdView) {
        String str;
        this.cT.onAdClicked(Collections.emptyMap());
        str = fc.p;
        Log.d(str, "Mobclix AdView ad clicked.");
    }

    public final void onCustomAdTouchThrough(MobclixAdView mobclixAdView, String str) {
        String str2;
        this.cT.onAdClicked(Collections.emptyMap());
        str2 = fc.p;
        Log.d(str2, "Mobclix AdView custom ad clicked.");
    }

    public final String keywords() {
        String str;
        str = fc.p;
        Log.d(str, "Mobclix keyword callback.");
        return null;
    }

    public final String query() {
        String str;
        str = fc.p;
        Log.d(str, "Mobclix query callback.");
        return null;
    }
}

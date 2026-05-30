package com.flurry.android;

import android.util.Log;
import java.util.Collections;

/* loaded from: classes.dex */
final class gm implements com.google.ads.c {
    private /* synthetic */ eo iH;

    /* synthetic */ gm(eo eoVar) {
        this(eoVar, (byte) 0);
    }

    private gm(eo eoVar, byte b) {
        this.iH = eoVar;
    }

    @Override // com.google.ads.c
    public final void onReceiveAd(com.google.ads.a aVar) {
        com.google.ads.i iVar;
        String str;
        com.google.ads.i iVar2;
        iVar = this.iH.go;
        if (aVar == iVar) {
            str = eo.p;
            Log.d(str, "Admob Interstitial received takeover.");
            this.iH.onAdShown(Collections.emptyMap());
            iVar2 = this.iH.go;
            iVar2.a();
        }
    }

    @Override // com.google.ads.c
    public final void onFailedToReceiveAd(com.google.ads.a aVar, com.google.ads.e eVar) {
        String str;
        this.iH.onRenderFailed(Collections.emptyMap());
        str = eo.p;
        Log.d(str, "Admob Interstitial failed to receive takeover.");
    }

    @Override // com.google.ads.c
    public final void onPresentScreen(com.google.ads.a aVar) {
        String str;
        str = eo.p;
        Log.d(str, "Admob Interstitial present on screen.");
    }

    @Override // com.google.ads.c
    public final void onDismissScreen(com.google.ads.a aVar) {
        String str;
        this.iH.onAdClosed(Collections.emptyMap());
        str = eo.p;
        Log.i(str, "Admob Interstitial dismissed from screen.");
    }

    @Override // com.google.ads.c
    public final void onLeaveApplication(com.google.ads.a aVar) {
        String str;
        this.iH.onAdClicked(Collections.emptyMap());
        str = eo.p;
        Log.i(str, "Admob Interstitial leave application.");
    }
}

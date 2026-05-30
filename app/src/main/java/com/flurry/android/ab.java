package com.flurry.android;

import android.view.View;
import android.webkit.WebChromeClient;

/* loaded from: classes.dex */
final class ab extends WebChromeClient {
    private /* synthetic */ cf bR;

    /* synthetic */ ab(cf cfVar) {
        this(cfVar, (byte) 0);
    }

    private ab(cf cfVar, byte b) {
        this.bR = cfVar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        aq aqVar;
        aq aqVar2;
        this.bR.et = true;
        aqVar = this.bR.ez;
        if (aqVar != null) {
            aqVar2 = this.bR.ez;
            aqVar2.a(this.bR, view, aqVar2.u.getRequestedOrientation(), new bo(customViewCallback));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        aq aqVar;
        aq aqVar2;
        this.bR.et = true;
        aqVar = this.bR.ez;
        if (aqVar != null) {
            aqVar2 = this.bR.ez;
            aqVar2.a(this.bR, view, i, new bo(customViewCallback));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        aq aqVar;
        aq aqVar2;
        aqVar = this.bR.ez;
        if (aqVar != null) {
            aqVar2 = this.bR.ez;
            aqVar2.U();
        }
        this.bR.et = false;
    }
}

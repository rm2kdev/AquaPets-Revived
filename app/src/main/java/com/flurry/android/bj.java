package com.flurry.android;

import android.content.DialogInterface;
import android.webkit.WebView;

/* loaded from: classes.dex */
final class bj implements DialogInterface.OnDismissListener {
    private /* synthetic */ ft dp;

    bj(ft ftVar) {
        this.dp = ftVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        WebView webView;
        WebView webView2;
        webView = this.dp.eq;
        if (webView != null) {
            webView2 = this.dp.eq;
            webView2.loadUrl("javascript:if(window.mraid){window.mraid.close();};");
        }
    }
}

package com.flurry.android;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes.dex */
final class db extends WebViewClient {
    private /* synthetic */ cf bR;

    /* synthetic */ db(cf cfVar) {
        this(cfVar, (byte) 0);
    }

    private db(cf cfVar, byte b) {
        this.bR = cfVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebView webView2;
        h hVar;
        boolean z;
        h hVar2;
        boolean z2;
        String str2 = "shouldOverrideUrlLoading: url = " + str;
        if (str != null && webView != null) {
            webView2 = this.bR.eq;
            if (webView == webView2) {
                hVar = this.bR.ex;
                if (hVar != null) {
                    hVar2 = this.bR.ex;
                    cf cfVar = this.bR;
                    z2 = this.bR.eA;
                    z = hVar2.a(cfVar, str, z2);
                } else {
                    z = false;
                }
                this.bR.eA = false;
                return z;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebView webView2;
        boolean z;
        h hVar;
        h hVar2;
        boolean z2;
        String str2 = "onPageStarted: url = " + str;
        if (str != null && webView != null) {
            webView2 = this.bR.eq;
            if (webView == webView2) {
                z = this.bR.eA;
                if (z) {
                    boolean z3 = false;
                    hVar = this.bR.ex;
                    if (hVar != null) {
                        hVar2 = this.bR.ex;
                        cf cfVar = this.bR;
                        z2 = this.bR.eA;
                        z3 = hVar2.a(cfVar, str, z2);
                    }
                    if (z3) {
                        webView.stopLoading();
                    }
                }
                this.bR.eA = true;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebView webView2;
        String str2 = "onPageFinished: url = " + str;
        if (str != null && webView != null) {
            webView2 = this.bR.eq;
            if (webView == webView2) {
                this.bR.eA = false;
            }
        }
    }
}

package com.flurry.android;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tapjoy.TapjoyConstants;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class gg extends WebViewClient {
    private /* synthetic */ ft dp;

    /* synthetic */ gg(ft ftVar) {
        this(ftVar, (byte) 0);
    }

    private gg(ft ftVar, byte b) {
        this.dp = ftVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        WebView webView2;
        WebView webView3;
        boolean z;
        String lastPathSegment;
        boolean z2;
        String str2 = "onLoadResource: url = " + str;
        super.onLoadResource(webView, str);
        if (str != null && webView != null) {
            webView2 = this.dp.eq;
            if (webView == webView2) {
                webView3 = this.dp.eq;
                if (!str.equalsIgnoreCase(webView3.getUrl())) {
                    ft.c(this.dp);
                }
                z = this.dp.hW;
                if (!z && (lastPathSegment = Uri.parse(str).getLastPathSegment()) != null && lastPathSegment.equalsIgnoreCase("mraid.js")) {
                    this.dp.hW = true;
                    ft.e(this.dp);
                    z2 = this.dp.hV;
                    if (z2) {
                        ft.g(this.dp);
                        ft.h(this.dp);
                    }
                }
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebView webView2;
        String str2 = "onPageStarted: url = " + str;
        if (str != null && webView != null) {
            webView2 = this.dp.eq;
            if (webView == webView2) {
                this.dp.hP = false;
                this.dp.hX = false;
                this.dp.hV = false;
                this.dp.hW = false;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebView webView2;
        WebView webView3;
        boolean z;
        WebView webView4;
        String str2 = "onPageFinished: url = " + str;
        if (str != null && webView != null) {
            webView2 = this.dp.eq;
            if (webView == webView2) {
                ft.c(this.dp);
                ft.k(this.dp);
                ft ftVar = this.dp;
                webView3 = this.dp.eq;
                if (!ftVar.a(webView3) && (this.dp.bw() == 2 || this.dp.bw() == 1)) {
                    ft ftVar2 = this.dp;
                    webView4 = this.dp.eq;
                    ftVar2.addView(webView4);
                }
                this.dp.hV = true;
                z = this.dp.hW;
                if (z) {
                    ft.g(this.dp);
                    ft.h(this.dp);
                }
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebView webView2;
        WebView webView3;
        Context context;
        Context context2;
        String str2;
        Context context3;
        WebView webView4;
        List list;
        AdUnit J;
        cw I;
        String str3 = "shouldOverrideUrlLoading: url = " + str;
        if (str != null && webView != null) {
            webView2 = this.dp.eq;
            if (webView == webView2) {
                webView3 = this.dp.eq;
                String currentDir = UriUtils.currentDir(webView3.getUrl());
                if (!TextUtils.isEmpty(currentDir) && str.startsWith(currentDir)) {
                    String substring = str.substring(currentDir.length());
                    Uri parse = Uri.parse(substring);
                    if (parse.isHierarchical() && !TextUtils.isEmpty(parse.getScheme()) && !TextUtils.isEmpty(parse.getAuthority())) {
                        String str4 = "shouldOverrideUrlLoading: target url = " + substring;
                        str = substring;
                    }
                }
                Uri parse2 = Uri.parse(str);
                if (parse2.getScheme() != null && parse2.getScheme().equals("flurry")) {
                    String queryParameter = parse2.getQueryParameter("event");
                    if (queryParameter != null) {
                        list = this.dp.f2if;
                        list.add(queryParameter);
                        Map<String, String> H = fl.H(parse2.getEncodedQuery());
                        if (H.containsKey(TapjoyConstants.TJC_GUID)) {
                            J = this.dp.J(H.get(TapjoyConstants.TJC_GUID));
                            I = this.dp.I(H.get(TapjoyConstants.TJC_GUID));
                            if (J != null && I != null) {
                                this.dp.a(queryParameter, H, J, I, 0, 0);
                            }
                        } else {
                            this.dp.a(queryParameter, H, this.dp.T, this.dp.S, this.dp.U, 0);
                        }
                    }
                    return true;
                }
                this.dp.a("clicked", Collections.emptyMap(), this.dp.T, this.dp.S, this.dp.U, 0);
                if (this.dp.bz()) {
                    webView4 = this.dp.eq;
                    webView4.loadUrl(str);
                    return true;
                }
                String obj = this.dp.T.getAdSpace().toString();
                context = this.dp.Q;
                Intent intent = new Intent(context, (Class<?>) FlurryFullscreenTakeoverActivity.class);
                intent.putExtra(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL, str);
                FlurryAds flurryAds = this.dp.R;
                context2 = this.dp.Q;
                if (!flurryAds.a(context2, intent, obj)) {
                    str2 = this.dp.p;
                    cy.d(str2, "Unable to launch FlurryFullscreenTakeoverActivity, falling back to browser. Fix by declaring this Activity in your AndroidManifest.xml");
                    FlurryAds flurryAds2 = this.dp.R;
                    context3 = this.dp.Q;
                    flurryAds2.c(context3, str, obj);
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.dp.a("renderFailed", Collections.emptyMap(), this.dp.T, this.dp.S, this.dp.U, 0);
    }
}

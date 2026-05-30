package com.google.ads;

import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class br implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        if (webView instanceof com.google.ads.b.d) {
            ((com.google.ads.b.d) webView).f();
        } else {
            com.google.ads.util.g.b("Trying to close WebView that isn't an AdWebView");
        }
    }
}

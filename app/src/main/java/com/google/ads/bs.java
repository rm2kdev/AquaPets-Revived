package com.google.ads;

import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class bs implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        if (webView instanceof com.google.ads.b.d) {
            ((com.google.ads.b.d) webView).c("1".equals(hashMap.get("custom_close")));
        } else {
            com.google.ads.util.g.b("Trying to set a custom close icon on a WebView that isn't an AdWebView");
        }
    }
}

package com.google.ads;

import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class bx implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        com.google.ads.util.g.c("Received log message: <\"string\": \"" + hashMap.get("string") + "\", \"afmaNotifyDt\": \"" + hashMap.get("afma_notify_dt") + "\">");
    }
}

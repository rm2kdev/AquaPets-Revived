package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class bt implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        String str = hashMap.get("u");
        if (TextUtils.isEmpty(str)) {
            com.google.ads.util.g.e("Could not get URL from track gmsg.");
        } else {
            new Thread(new o(str, mVar.h().f.a())).start();
        }
    }
}

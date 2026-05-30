package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class l implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        if (webView instanceof com.google.ads.b.a) {
            try {
                int parseInt = !TextUtils.isEmpty(hashMap.get("w")) ? Integer.parseInt(hashMap.get("w")) : -1;
                int parseInt2 = !TextUtils.isEmpty(hashMap.get("h")) ? Integer.parseInt(hashMap.get("h")) : -1;
                int parseInt3 = !TextUtils.isEmpty(hashMap.get("x")) ? Integer.parseInt(hashMap.get("x")) : -1;
                int parseInt4 = TextUtils.isEmpty(hashMap.get("y")) ? -1 : Integer.parseInt(hashMap.get("y"));
                if (hashMap.get("a") != null && hashMap.get("a").equals("1")) {
                    mVar.a(null, true, parseInt3, parseInt4, parseInt, parseInt2);
                    return;
                } else if (hashMap.get("a") != null && hashMap.get("a").equals("0")) {
                    mVar.a(null, false, parseInt3, parseInt4, parseInt, parseInt2);
                    return;
                } else {
                    mVar.a(parseInt3, parseInt4, parseInt, parseInt2);
                    return;
                }
            } catch (NumberFormatException e) {
                com.google.ads.util.g.d("Invalid number format in activation overlay response.", e);
                return;
            }
        }
        com.google.ads.util.g.b("Trying to activate an overlay when this is not an overlay.");
    }
}

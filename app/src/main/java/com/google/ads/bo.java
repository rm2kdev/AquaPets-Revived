package com.google.ads;

import android.webkit.WebView;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;

/* loaded from: classes.dex */
public class bo implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        String str = hashMap.get(TapjoyConstants.TJC_EVENT_IAP_NAME);
        if (str == null) {
            com.google.ads.util.g.b("Error: App event with no name parameter.");
        } else {
            mVar.a(str, hashMap.get("info"));
        }
    }
}

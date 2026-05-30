package com.google.ads;

import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class m implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        if (mVar.h().c.a() == null) {
            com.google.ads.util.g.e("Activity was null while responding to touch gmsg.");
            return;
        }
        String str = hashMap.get("tx");
        String str2 = hashMap.get("ty");
        String str3 = hashMap.get("td");
        try {
            int parseInt = Integer.parseInt(str);
            int parseInt2 = Integer.parseInt(str2);
            int parseInt3 = Integer.parseInt(str3);
            ah a2 = mVar.h().r.a();
            if (a2 != null) {
                a2.a(parseInt, parseInt2, parseInt3);
            }
        } catch (NumberFormatException e) {
            com.google.ads.util.g.e("Could not parse touch parameters from gmsg.");
        }
    }
}

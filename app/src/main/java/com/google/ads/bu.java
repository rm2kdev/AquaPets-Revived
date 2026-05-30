package com.google.ads;

import android.webkit.WebView;
import com.facebook.internal.ServerProtocol;
import java.util.HashMap;

/* loaded from: classes.dex */
public class bu implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        com.google.ads.util.g.e("Invalid " + hashMap.get(ServerProtocol.DIALOG_PARAM_TYPE) + " request error: " + hashMap.get("errors"));
        com.google.ads.b.g j = mVar.j();
        if (j != null) {
            j.a(e.INVALID_REQUEST);
        }
    }
}

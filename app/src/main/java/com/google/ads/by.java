package com.google.ads;

import android.webkit.WebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public class by implements bn {

    /* renamed from: a, reason: collision with root package name */
    private b f463a;

    public by() {
        this(new b());
    }

    public by(b bVar) {
        this.f463a = bVar;
    }

    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        String str = hashMap.get("a");
        if (str == null) {
            com.google.ads.util.g.a("Could not get the action parameter for open GMSG.");
            return;
        }
        if (str.equals("webapp")) {
            this.f463a.a(mVar, new com.google.ads.b.n("webapp", hashMap));
        } else if (str.equals("expand")) {
            this.f463a.a(mVar, new com.google.ads.b.n("expand", hashMap));
        } else {
            this.f463a.a(mVar, new com.google.ads.b.n("intent", hashMap));
        }
    }
}

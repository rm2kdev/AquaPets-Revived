package com.google.ads;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public class bq implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        Uri uri;
        aj a2;
        Uri parse;
        String host;
        String str = hashMap.get("u");
        if (str == null) {
            com.google.ads.util.g.e("Could not get URL from click gmsg.");
            return;
        }
        com.google.ads.b.q m = mVar.m();
        if (m != null && (host = (parse = Uri.parse(str)).getHost()) != null && host.toLowerCase(Locale.US).endsWith(".admob.com")) {
            String str2 = null;
            String path = parse.getPath();
            if (path != null) {
                String[] split = path.split("/");
                if (split.length >= 4) {
                    str2 = split[2] + "/" + split[3];
                }
            }
            m.a(str2);
        }
        bm h = mVar.h();
        Context a3 = h.f.a();
        Uri parse2 = Uri.parse(str);
        try {
            a2 = h.s.a();
        } catch (ak e) {
            com.google.ads.util.g.e("Unable to append parameter to URL: " + str);
        }
        if (a2 != null && a2.a(parse2)) {
            uri = a2.a(parse2, a3);
            new Thread(new o(uri.toString(), a3)).start();
        }
        uri = parse2;
        new Thread(new o(uri.toString(), a3)).start();
    }
}

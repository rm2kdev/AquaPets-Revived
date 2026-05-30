package com.google.ads.b;

import android.net.Uri;
import android.webkit.WebView;
import com.flurry.android.FlurryFullscreenTakeoverActivity;
import com.google.ads.bn;
import com.google.ads.bo;
import com.google.ads.bp;
import com.google.ads.bq;
import com.google.ads.br;
import com.google.ads.bs;
import com.google.ads.bt;
import com.google.ads.bu;
import com.google.ads.bv;
import com.google.ads.bw;
import com.google.ads.bx;
import com.google.ads.by;
import com.google.ads.util.AdUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e {
    private static final e e = new e();

    /* renamed from: a, reason: collision with root package name */
    public static final com.google.ads.util.o<e> f422a = new com.google.ads.util.o<e>() { // from class: com.google.ads.b.e.2
        @Override // com.google.ads.util.o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e b() {
            return e.e;
        }
    };
    public static final Map<String, bn> b = Collections.unmodifiableMap(new HashMap<String, bn>() { // from class: com.google.ads.b.e.3
        {
            put("/invalidRequest", new bu());
            put("/loadAdURL", new bv());
            put("/loadSdkConstants", new bw());
            put("/log", new bx());
        }
    });
    public static final Map<String, bn> c = Collections.unmodifiableMap(new HashMap<String, bn>() { // from class: com.google.ads.b.e.4
        {
            put("/log", new bx());
            put("/setNativeActivationOverlay", new com.google.ads.l());
        }
    });
    public static final Map<String, bn> d = Collections.unmodifiableMap(new HashMap<String, bn>() { // from class: com.google.ads.b.e.1
        {
            put("/open", new by());
            put("/canOpenURLs", new bp());
            put("/close", new br());
            put("/customClose", new bs());
            put("/appEvent", new bo());
            put("/log", new bx());
            put("/click", new bq());
            put("/httpTrack", new bt());
            put("/touch", new com.google.ads.m());
            put("/video", new com.google.ads.n());
        }
    });

    public String a(Uri uri, HashMap<String, String> hashMap) {
        if (c(uri)) {
            String host = uri.getHost();
            if (host == null) {
                com.google.ads.util.g.e("An error occurred while parsing the AMSG parameters.");
                return null;
            }
            if (host.equals("launch")) {
                hashMap.put("a", "intent");
                hashMap.put("u", hashMap.get(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL));
                hashMap.remove(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL);
                return "/open";
            }
            if (host.equals("closecanvas")) {
                return "/close";
            }
            if (host.equals("log")) {
                return "/log";
            }
            com.google.ads.util.g.e("An error occurred while parsing the AMSG: " + uri.toString());
            return null;
        }
        if (b(uri)) {
            return uri.getPath();
        }
        com.google.ads.util.g.e("Message was neither a GMSG nor an AMSG.");
        return null;
    }

    public void a(m mVar, Map<String, bn> map, Uri uri, WebView webView) {
        HashMap<String, String> b2 = AdUtil.b(uri);
        if (b2 == null) {
            com.google.ads.util.g.e("An error occurred while parsing the message parameters.");
            return;
        }
        String a2 = a(uri, b2);
        if (a2 == null) {
            com.google.ads.util.g.e("An error occurred while parsing the message.");
            return;
        }
        bn bnVar = map.get(a2);
        if (bnVar == null) {
            com.google.ads.util.g.e("No AdResponse found, <message: " + a2 + ">");
        } else {
            bnVar.a(mVar, b2, webView);
        }
    }

    public boolean a(Uri uri) {
        if (uri == null || !uri.isHierarchical()) {
            return false;
        }
        return b(uri) || c(uri);
    }

    public boolean b(Uri uri) {
        String authority;
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("gmsg") && (authority = uri.getAuthority()) != null && authority.equals("mobileads.google.com");
    }

    public boolean c(Uri uri) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("admob");
    }

    public void a(WebView webView, String str, String str2) {
        if (str2 != null) {
            a(webView, "AFMA_ReceiveMessage('" + str + "', " + str2 + ");");
        } else {
            a(webView, "AFMA_ReceiveMessage('" + str + "');");
        }
    }

    public void a(WebView webView, String str) {
        com.google.ads.util.g.a("Sending JS to a WebView: " + str);
        webView.loadUrl("javascript:" + str);
    }

    public void a(WebView webView, Map<String, Boolean> map) {
        a(webView, "openableURLs", new JSONObject(map).toString());
    }

    public void a(WebView webView) {
        a(webView, "onshow", "{'version': 'afma-sdk-a-v6.4.1'}");
    }

    public void b(WebView webView) {
        a(webView, "onhide", null);
    }
}

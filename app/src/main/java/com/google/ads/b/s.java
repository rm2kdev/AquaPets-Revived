package com.google.ads.b;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.AdActivity;
import com.google.ads.aj;
import com.google.ads.ak;
import com.google.ads.bm;
import com.google.ads.bn;
import com.google.ads.util.AdUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class s extends WebViewClient {
    private static final e c = e.f422a.b();

    /* renamed from: a, reason: collision with root package name */
    protected m f438a;
    private final Map<String, bn> d;
    private final boolean e;
    private boolean f;
    private boolean g;
    protected boolean b = false;
    private boolean h = false;
    private boolean i = false;

    public s(m mVar, Map<String, bn> map, boolean z, boolean z2) {
        this.f438a = mVar;
        this.d = map;
        this.e = z;
        this.g = z2;
    }

    public static s a(m mVar, Map<String, bn> map, boolean z, boolean z2) {
        return AdUtil.f480a >= 11 ? new com.google.ads.util.r(mVar, map, z, z2) : new s(mVar, map, z, z2);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Uri parse;
        Uri uri;
        Context a2;
        aj a3;
        try {
            com.google.ads.util.g.a("shouldOverrideUrlLoading(\"" + str + "\")");
            parse = Uri.parse(str);
        } catch (Throwable th) {
            com.google.ads.util.g.d("An unknown error occurred in shouldOverrideUrlLoading.", th);
        }
        if (c.a(parse)) {
            c.a(this.f438a, this.d, parse, webView);
            return true;
        }
        if (this.g) {
            if (AdUtil.a(parse)) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            HashMap hashMap = new HashMap();
            hashMap.put("u", str);
            AdActivity.a(this.f438a, new n("intent", hashMap));
            return true;
        }
        if (this.e) {
            try {
                bm h = this.f438a.h();
                a2 = h.f.a();
                a3 = h.s.a();
            } catch (ak e) {
                com.google.ads.util.g.e("Unable to append parameter to URL: " + str);
            }
            if (a3 != null && a3.a(parse)) {
                uri = a3.a(parse, a2);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("u", uri.toString());
                AdActivity.a(this.f438a, new n("intent", hashMap2));
                return true;
            }
            uri = parse;
            HashMap hashMap22 = new HashMap();
            hashMap22.put("u", uri.toString());
            AdActivity.a(this.f438a, new n("intent", hashMap22));
            return true;
        }
        com.google.ads.util.g.e("URL is not a GMSG and can't handle URL: " + str);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.f = true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f = false;
        if (this.h) {
            g j = this.f438a.j();
            if (j != null) {
                j.b();
            } else {
                com.google.ads.util.g.a("adLoader was null while trying to setFinishedLoadingHtml().");
            }
            this.h = false;
        }
        if (this.i) {
            c.a(webView);
            this.i = false;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f = false;
        g j = this.f438a.j();
        if (j != null) {
            j.a(com.google.ads.e.NETWORK_ERROR);
        }
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void b(boolean z) {
        this.g = z;
    }

    public void c(boolean z) {
        this.h = z;
    }

    public void d(boolean z) {
        this.i = z;
    }

    public boolean a() {
        return this.f;
    }
}

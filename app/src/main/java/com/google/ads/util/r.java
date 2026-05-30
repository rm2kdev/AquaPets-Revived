package com.google.ads.util;

import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.ads.bl;
import com.google.ads.bn;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes.dex */
public class r extends com.google.ads.b.s {
    public r(com.google.ads.b.m mVar, Map<String, bn> map, boolean z, boolean z2) {
        super(mVar, map, z, z2);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            if ("mraid.js".equalsIgnoreCase(new File(str).getName())) {
                com.google.ads.b.g j = this.f438a.j();
                if (j != null) {
                    j.c(true);
                } else {
                    this.f438a.a(true);
                }
                bl a2 = this.f438a.h().d.a().b.a();
                if (!this.f438a.h().b()) {
                    if (this.b) {
                        String a3 = a2.f.a();
                        g.a("shouldInterceptRequest(" + a3 + ")");
                        return a(a3, webView.getContext());
                    }
                    String a4 = a2.e.a();
                    g.a("shouldInterceptRequest(" + a4 + ")");
                    return a(a4, webView.getContext());
                }
                String a5 = a2.g.a();
                g.a("shouldInterceptRequest(" + a5 + ")");
                return a(a5, webView.getContext());
            }
        } catch (IOException e) {
            g.d("IOException fetching MRAID JS.", e);
        } catch (Throwable th) {
            g.d("An unknown error occurred fetching MRAID JS.", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private static WebResourceResponse a(String str, Context context) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        try {
            AdUtil.a(httpURLConnection, context.getApplicationContext());
            httpURLConnection.connect();
            return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(AdUtil.a(new InputStreamReader(httpURLConnection.getInputStream())).getBytes("UTF-8")));
        } finally {
            httpURLConnection.disconnect();
        }
    }
}

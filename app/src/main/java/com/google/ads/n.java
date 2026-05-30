package com.google.ads;

import android.app.Activity;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.google.ads.util.AdUtil;
import java.util.HashMap;

/* loaded from: classes.dex */
public class n implements bn {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.ads.b.e f473a = com.google.ads.b.e.f422a.b();

    protected int a(HashMap<String, String> hashMap, String str, int i, DisplayMetrics displayMetrics) {
        String str2 = hashMap.get(str);
        if (str2 != null) {
            try {
                return (int) TypedValue.applyDimension(1, Integer.parseInt(str2), displayMetrics);
            } catch (NumberFormatException e) {
                com.google.ads.util.g.a("Could not parse \"" + str + "\" in a video gmsg: " + str2);
                return i;
            }
        }
        return i;
    }

    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        String str = hashMap.get("action");
        if (str == null) {
            com.google.ads.util.g.a("No \"action\" parameter in a video gmsg.");
            return;
        }
        if (webView instanceof com.google.ads.b.d) {
            com.google.ads.b.d dVar = (com.google.ads.b.d) webView;
            AdActivity i = dVar.i();
            if (i == null) {
                com.google.ads.util.g.a("Could not get adActivity for a video gmsg.");
                return;
            }
            boolean equals = str.equals("new");
            boolean equals2 = str.equals("position");
            if (equals || equals2) {
                DisplayMetrics a2 = AdUtil.a((Activity) i);
                int a3 = a(hashMap, "x", 0, a2);
                int a4 = a(hashMap, "y", 0, a2);
                int a5 = a(hashMap, "w", -1, a2);
                int a6 = a(hashMap, "h", -1, a2);
                if (equals && i.a() == null) {
                    i.b(a3, a4, a5, a6);
                    return;
                } else {
                    i.a(a3, a4, a5, a6);
                    return;
                }
            }
            com.google.ads.b.b a7 = i.a();
            if (a7 == null) {
                f473a.a(dVar, "onVideoEvent", "{'event': 'error', 'what': 'no_video_view'}");
                return;
            }
            if (str.equals("click")) {
                DisplayMetrics a8 = AdUtil.a((Activity) i);
                int a9 = a(hashMap, "x", 0, a8);
                int a10 = a(hashMap, "y", 0, a8);
                long uptimeMillis = SystemClock.uptimeMillis();
                a7.a(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, a9, a10, 0));
                return;
            }
            if (str.equals("controls")) {
                String str2 = hashMap.get("enabled");
                if (str2 == null) {
                    com.google.ads.util.g.a("No \"enabled\" parameter in a controls video gmsg.");
                    return;
                } else if (str2.equals("true")) {
                    a7.a(true);
                    return;
                } else {
                    a7.a(false);
                    return;
                }
            }
            if (str.equals("currentTime")) {
                String str3 = hashMap.get("time");
                if (str3 == null) {
                    com.google.ads.util.g.a("No \"time\" parameter in a currentTime video gmsg.");
                    return;
                }
                try {
                    a7.a((int) (Float.parseFloat(str3) * 1000.0f));
                    return;
                } catch (NumberFormatException e) {
                    com.google.ads.util.g.a("Could not parse \"time\" parameter: " + str3);
                    return;
                }
            }
            if (str.equals("hide")) {
                a7.setVisibility(4);
                return;
            }
            if (str.equals("load")) {
                a7.b();
                return;
            }
            if (str.equals("pause")) {
                a7.c();
                return;
            }
            if (str.equals("play")) {
                a7.d();
                return;
            }
            if (str.equals("show")) {
                a7.setVisibility(0);
                return;
            } else if (str.equals("src")) {
                a7.a(hashMap.get("src"));
                return;
            } else {
                com.google.ads.util.g.a("Unknown video action: " + str);
                return;
            }
        }
        com.google.ads.util.g.a("Could not get adWebView for a video gmsg.");
    }
}

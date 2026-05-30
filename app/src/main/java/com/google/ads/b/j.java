package com.google.ads.b;

import android.webkit.WebView;

/* loaded from: classes.dex */
class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f430a;
    private final String b;
    private final String c;
    private final WebView d;

    public j(g gVar, WebView webView, String str, String str2) {
        this.f430a = gVar;
        this.d = webView;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        boolean z2;
        boolean z3;
        com.google.ads.util.w<Boolean> wVar = this.f430a.j.c;
        z = this.f430a.p;
        wVar.a(Boolean.valueOf(z));
        d k = this.f430a.j.f458a.a().b.a().k();
        z2 = this.f430a.p;
        k.e(z2);
        if (this.f430a.j.f458a.a().e.a() != null) {
            a a2 = this.f430a.j.f458a.a().e.a();
            z3 = this.f430a.p;
            a2.a(!z3);
        }
        if (this.c != null) {
            this.d.loadDataWithBaseURL(this.b, this.c, "text/html", "utf-8", null);
        } else {
            this.d.loadUrl(this.b);
        }
    }
}

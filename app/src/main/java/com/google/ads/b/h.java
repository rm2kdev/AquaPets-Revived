package com.google.ads.b;

import android.webkit.WebView;

/* loaded from: classes.dex */
class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final m f428a;
    private final WebView b;
    private final o c;
    private final com.google.ads.e d;
    private final boolean e;

    public h(m mVar, WebView webView, o oVar, com.google.ads.e eVar, boolean z) {
        this.f428a = mVar;
        this.b = webView;
        this.c = oVar;
        this.d = eVar;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b != null) {
            this.b.stopLoading();
            this.b.destroy();
        }
        if (this.c != null) {
            this.c.a();
        }
        if (this.e) {
            this.f428a.k().stopLoading();
            if (this.f428a.h().i.a() != null) {
                this.f428a.h().i.a().setVisibility(8);
            }
        }
        this.f428a.a(this.d);
    }
}

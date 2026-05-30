package com.google.ads.b;

import android.webkit.WebView;
import java.util.LinkedList;

/* loaded from: classes.dex */
class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f432a;
    private final m b;
    private final WebView c;
    private final LinkedList<String> d;
    private final int e;
    private final boolean f;
    private final String g;
    private final com.google.ads.g h;

    public l(g gVar, m mVar, WebView webView, LinkedList<String> linkedList, int i, boolean z, String str, com.google.ads.g gVar2) {
        this.f432a = gVar;
        this.b = mVar;
        this.c = webView;
        this.d = linkedList;
        this.e = i;
        this.f = z;
        this.g = str;
        this.h = gVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c != null) {
            this.c.stopLoading();
            this.c.destroy();
        }
        this.b.a(this.d);
        this.b.a(this.e);
        this.b.a(this.f);
        this.b.a(this.g);
        if (this.h != null) {
            this.f432a.j.f458a.a().g.a().b(this.h);
            this.b.k().a(this.h);
        }
        this.b.A();
    }
}

package com.google.ads.b;

import android.content.Context;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f437a = new r(null, true);
    private com.google.ads.g b;
    private boolean c;
    private final boolean d;

    private r(com.google.ads.g gVar, boolean z) {
        this.b = gVar;
        this.d = z;
    }

    public static r a(com.google.ads.g gVar, Context context) {
        return new r(com.google.ads.g.a(gVar, context), false);
    }

    public static r a(com.google.ads.g gVar) {
        return a(gVar, null);
    }

    public boolean a() {
        return this.d;
    }

    public boolean b() {
        return this.c;
    }

    public com.google.ads.g c() {
        return this.b;
    }

    public void b(com.google.ads.g gVar) {
        if (!this.d) {
            this.b = gVar;
        }
    }

    public void a(boolean z) {
        this.c = z;
    }
}

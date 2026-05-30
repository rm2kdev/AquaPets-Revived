package com.google.ads.c;

import android.content.Context;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private com.google.ads.d f464a;
    private boolean b;
    private boolean c;

    public a(com.google.ads.d dVar, Context context, boolean z) {
        this.f464a = dVar;
        this.c = z;
        if (context == null) {
            this.b = true;
        } else {
            this.b = dVar.b(context);
        }
    }
}

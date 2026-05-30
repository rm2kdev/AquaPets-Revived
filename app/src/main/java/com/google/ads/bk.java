package com.google.ads;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public class bk extends com.google.ads.util.t {
    private static final bk d = new bk();

    /* renamed from: a, reason: collision with root package name */
    public final com.google.ads.util.w<String> f459a = new com.google.ads.util.w<>(this, "marketPackages", null);
    public final com.google.ads.util.v<bl> b = new com.google.ads.util.v<>(this, "constants", new bl());
    public final com.google.ads.util.v<Handler> c = new com.google.ads.util.v<>(this, "uiHandler", new Handler(Looper.getMainLooper()));

    public static bk a() {
        return d;
    }

    private bk() {
    }
}

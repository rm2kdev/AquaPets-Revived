package com.google.ads;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class az {

    /* renamed from: a, reason: collision with root package name */
    private ay f415a = null;
    private long b = -1;

    public boolean a() {
        return this.f415a != null && SystemClock.elapsedRealtime() < this.b;
    }

    public void a(ay ayVar, int i) {
        this.f415a = ayVar;
        this.b = TimeUnit.MILLISECONDS.convert(i, TimeUnit.SECONDS) + SystemClock.elapsedRealtime();
    }

    public ay b() {
        return this.f415a;
    }
}

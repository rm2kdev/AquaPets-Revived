package com.flurry.android;

import java.lang.Thread;

/* loaded from: classes.dex */
final class fe implements Thread.UncaughtExceptionHandler {
    private /* synthetic */ ay gN;

    /* synthetic */ fe(ay ayVar) {
        this(ayVar, (byte) 0);
    }

    private fe(ay ayVar, byte b) {
        this.gN = ayVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (this.gN.isEnabled()) {
            ay.a(this.gN, thread, th);
        }
        ay.b(this.gN, thread, th);
    }
}

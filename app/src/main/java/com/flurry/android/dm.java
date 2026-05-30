package com.flurry.android;

import java.lang.Thread;

/* loaded from: classes.dex */
final class dm implements Thread.UncaughtExceptionHandler {
    /* synthetic */ dm() {
        this((byte) 0);
    }

    private dm(byte b) {
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            FlurryAgent.an.a(th);
        } catch (Throwable th2) {
            cy.b("FlurryAgent", "Failed to handle uncaught exception", th2);
        }
    }
}

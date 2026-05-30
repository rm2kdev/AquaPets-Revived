package com.flurry.android;

import java.lang.Thread;

/* loaded from: classes.dex */
final class ay {
    private static ay cZ;
    private boolean dc = true;
    private Thread.UncaughtExceptionHandler db = new dm();
    private final Thread.UncaughtExceptionHandler da = Thread.getDefaultUncaughtExceptionHandler();

    static /* synthetic */ void a(ay ayVar, Thread thread, Throwable th) {
        if (ayVar.db != null) {
            ayVar.db.uncaughtException(thread, th);
        }
    }

    static /* synthetic */ void b(ay ayVar, Thread thread, Throwable th) {
        if (ayVar.da != null) {
            ayVar.da.uncaughtException(thread, th);
        }
    }

    public static synchronized ay Y() {
        ay ayVar;
        synchronized (ay.class) {
            if (cZ == null) {
                cZ = new ay();
            }
            ayVar = cZ;
        }
        return ayVar;
    }

    public final void setEnabled(boolean z) {
        this.dc = z;
    }

    public final boolean isEnabled() {
        return this.dc;
    }

    private ay() {
        Thread.setDefaultUncaughtExceptionHandler(new fe(this));
    }
}

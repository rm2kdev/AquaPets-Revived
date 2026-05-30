package org.anddev.andengine.g;

import android.util.Log;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static String f654a = "AndEngine";
    private static d b = d.VERBOSE;

    public static void a(String str) {
        a(str, null);
    }

    public static void a(String str, Throwable th) {
        boolean a2;
        a2 = b.a(d.DEBUG);
        if (a2) {
            Log.d(f654a, str, th);
        }
    }

    public static void b(String str) {
        b(str, null);
    }

    public static void b(String str, Throwable th) {
        boolean a2;
        a2 = b.a(d.INFO);
        if (a2) {
            Log.i(f654a, str, th);
        }
    }

    public static void c(String str) {
        c(str, null);
    }

    public static void a(Throwable th) {
        c(f654a, th);
    }

    public static void c(String str, Throwable th) {
        boolean a2;
        a2 = b.a(d.ERROR);
        if (a2) {
            if (th == null) {
                Log.e(f654a, str, new Exception());
            } else {
                Log.e(f654a, str, th);
            }
        }
    }
}

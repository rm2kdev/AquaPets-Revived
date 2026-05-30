package com.flurry.android;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes.dex */
final class cy {
    private static int fb = 4000;
    private static boolean fc = false;
    private static int fd = 5;

    cy() {
    }

    static void aD() {
        fc = true;
    }

    static void aE() {
        fc = false;
    }

    static void setLogLevel(int i) {
        fd = i;
    }

    static void a(String str, String str2, Throwable th) {
        b(3, str, str2, th);
    }

    static void c(String str, String str2) {
        a(3, str, str2);
    }

    static void b(String str, String str2, Throwable th) {
        b(6, str, str2, th);
    }

    static void d(String str, String str2) {
        a(6, str, str2);
    }

    static void e(String str, String str2) {
        a(4, str, str2);
    }

    static void f(String str, String str2) {
        a(2, str, str2);
    }

    static void g(String str, String str2) {
        a(5, str, str2);
    }

    static void a(int i, String str, String str2, Throwable th) {
        String str3 = str2 + '\n' + Log.getStackTraceString(th);
    }

    private static void b(int i, String str, String str2, Throwable th) {
        a(i, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    private static void a(int i, String str, String str2) {
        if (!fc && fd <= i) {
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            int i2 = 0;
            while (i2 < length) {
                int i3 = fb > length - i2 ? length : fb + i2;
                if (Log.println(i, str, str2.substring(i2, i3)) <= 0) {
                    return;
                } else {
                    i2 = i3;
                }
            }
        }
    }
}

package com.bionicpanda.aquapets.servercommunication;

import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;

/* loaded from: classes.dex */
public class SessionState {
    private static String d;
    private static boolean h;

    /* renamed from: a, reason: collision with root package name */
    private static String f332a = PlayerData.csf;
    private static String b = PlayerData.csf;
    private static String c = PlayerData.csf;
    private static String e = PlayerData.csf;
    private static long f = 0;
    private static boolean g = false;

    public static String a() {
        return f332a;
    }

    public static void a(String str) {
        f332a = str;
        com.bionicpanda.aquapets.utilities.LogUtil.b("Set Email Link called. Link = " + f332a);
    }

    public static String b() {
        return b;
    }

    public static void b(String str) {
        b = str;
        com.bionicpanda.aquapets.utilities.LogUtil.b("Set Email PW called. Link = " + b);
    }

    public static String c() {
        return c.startsWith("@") ? c.substring(1) : c;
    }

    public static String d() {
        return c;
    }

    public static String e() {
        return e;
    }

    public static void c(String str) {
        c = str;
        com.bionicpanda.aquapets.utilities.LogUtil.b("Set Username called.  Name = " + c);
    }

    public static void d(String str) {
        e = str;
        com.bionicpanda.aquapets.utilities.LogUtil.b("Set User Icon called.  Icon = " + e);
    }

    public static String f() {
        return d;
    }

    public static void e(String str) {
        d = str;
    }

    public static void a(boolean z) {
        g = z;
    }

    public static void b(boolean z) {
        h = z;
    }

    public static boolean g() {
        return h;
    }

    public static int h() {
        if (f332a.length() <= 0) {
            return 0;
        }
        if (BPApplication.p && !h) {
            return 4;
        }
        if ((TextureLoader == null || d.length() <= 0) && g) {
            return 1;
        }
        if (TextureLoader == null || d.length() <= 0) {
            return 2;
        }
        if (c.length() <= 0 || c.startsWith("@")) {
            return 3;
        }
        return -1;
    }

    public static void a(long j) {
        f = j;
    }

    public static boolean b(long j) {
        return true;
    }
}

package com.bionicpanda.aquapets.utilities;

import android.app.Activity;
import com.tinidream.statstracker.StatsTracker;

/* loaded from: classes.dex */
public class TinidreamStatsHelper {

    /* renamed from: a, reason: collision with root package name */
    private static StatsTracker f353a = null;
    private static String b = null;
    private static String c = null;

    public static void a(Activity activity, boolean z) {
        if (f353a == null) {
            f353a = new StatsTracker(activity, z);
        }
        if (b == null) {
            org.OpenUDID.a.a(activity);
            b = org.OpenUDID.a.a();
        }
        if (c == null) {
            c = org.a.a.a.a(activity);
        }
    }

    public static void a() {
        f353a.createUserWithOpenUDID(b, c);
    }

    public static void b() {
        f353a.loginUserWithOpenUDID(b, c);
    }

    public static void a(String str) {
        f353a.purchasInAppWithOpenUDID(b, c, str);
    }
}

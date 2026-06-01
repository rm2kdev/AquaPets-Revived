package org.anddev.andengine.f.c.a_.a_;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f623a = PlayerData.csf;
    private static boolean b;

    public static void a(String str) {
        if (str.endsWith("/") || str.length() == 0) {
            f623a = str;
            return;
        }
        throw new IllegalArgumentException("pAssetBasePath must end with '/' or be lenght zero.");
    }

    public static void a(boolean z) {
        b = z;
    }

    public static void a() {
        a(PlayerData.csf);
        a(false);
    }
}

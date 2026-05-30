package org.anddev.andengine.f.b;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static String f619a = PlayerData.csf;

    public static void a(String str) {
        if (str.endsWith("/") || str.length() == 0) {
            f619a = str;
            return;
        }
        throw new IllegalStateException("pAssetBasePath must end with '/' or be lenght zero.");
    }

    public static void a() {
        a(PlayerData.csf);
    }
}

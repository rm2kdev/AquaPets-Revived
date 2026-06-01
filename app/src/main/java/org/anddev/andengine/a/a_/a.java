package org.anddev.andengine.a.a_;

import com.bionicpanda.aquapets.game.PlayerData;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f589a = PlayerData.csf;

    public static void a(String str) {
        if (str.endsWith("/") || str.length() == 0) {
            f589a = str;
            return;
        }
        throw new IllegalStateException("pAssetBasePath must end with '/' or be lenght zero.");
    }

    public static void a() {
        a(PlayerData.csf);
    }
}

package com.bionicpanda.aquapets.game;

import android.content.Context;

/* loaded from: classes.dex */
public class TextureLoader {

    /* renamed from: a, reason: collision with root package name */
    private static String f285a = PlayerData.csf;
    private static boolean b;

    public static void a(String str) {
        if (str.endsWith("/") || str.length() == 0) {
            f285a = str;
            return;
        }
        throw new IllegalArgumentException("pAssetBasePath must end with '/' or be lenght zero.");
    }

    public static org.anddev.andengine.f.c.d_.b a(TextureAtlas textureAtlasVar, Context context, String str) {
        return a(eVar, new org.anddev.andengine.f.c.a_.a_.a_.a(context, f285a + str));
    }

    public static org.anddev.andengine.f.c.d_.c a(TextureAtlas textureAtlasVar, Context context, String str, int i, int i2) {
        return a(eVar, new org.anddev.andengine.f.c.a_.a_.a_.a(context, f285a + str), i, i2);
    }

    public static org.anddev.andengine.f.c.d_.b a(TextureAtlas textureAtlasVar, org.anddev.andengine.f.c.a_.a_.a_.b playerAchievementCatalogVar) {
        return org.anddev.andengine.f.c.a_.b_.c.a(eVar, bVar, b);
    }

    public static org.anddev.andengine.f.c.d_.c a(TextureAtlas textureAtlasVar, org.anddev.andengine.f.c.a_.a_.a_.b playerAchievementCatalogVar, int i, int i2) {
        return org.anddev.andengine.f.c.a_.b_.c.a(eVar, bVar, i, i2, b);
    }
}

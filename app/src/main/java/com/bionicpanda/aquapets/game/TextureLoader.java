package com.bionicpanda.aquapets.game;

import android.content.Context;

public class TextureLoader {
    private static String assetBasePath = PlayerData.csf;
    private static boolean bleed;

    public static void a(String str) {
        if (str.endsWith("/") || str.length() == 0) {
            assetBasePath = str;
            return;
        }
        throw new IllegalArgumentException("pAssetBasePath must end with '/' or be lenght zero.");
    }

    public static void load(String str) {
        a(str);
    }

    public static org.anddev.andengine.f.c.d_.b load(TextureAtlas textureAtlas, Context context, String str) {
        return a(textureAtlas, context, str);
    }

    public static org.anddev.andengine.f.c.d_.c load(TextureAtlas textureAtlas, Context context, String str, int i, int i2) {
        return a(textureAtlas, context, str, i, i2);
    }

    public static org.anddev.andengine.f.c.d_.b a(TextureAtlas textureAtlas, Context context, String str) {
        return a(textureAtlas, new org.anddev.andengine.f.c.a_.a_.a_.a(context, assetBasePath + str));
    }

    public static org.anddev.andengine.f.c.d_.c a(TextureAtlas textureAtlas, Context context, String str, int i, int i2) {
        return a(textureAtlas, new org.anddev.andengine.f.c.a_.a_.a_.a(context, assetBasePath + str), i, i2);
    }

    public static org.anddev.andengine.f.c.d_.b a(TextureAtlas textureAtlas, org.anddev.andengine.f.c.a_.a_.a_.b source, boolean bleedFlag) {
        return org.anddev.andengine.f.c.a_.b_.c.a(textureAtlas, source, bleedFlag);
    }

    public static org.anddev.andengine.f.c.d_.c a(TextureAtlas textureAtlas, org.anddev.andengine.f.c.a_.a_.a_.b source, int i, int i2, boolean bleedFlag) {
        return org.anddev.andengine.f.c.a_.b_.c.a(textureAtlas, source, i, i2, bleedFlag);
    }

    public static org.anddev.andengine.f.c.d_.b a(TextureAtlas textureAtlas, org.anddev.andengine.f.c.a_.a_.a_.b source) {
        return a(textureAtlas, source, bleed);
    }

    public static org.anddev.andengine.f.c.d_.c a(TextureAtlas textureAtlas, org.anddev.andengine.f.c.a_.a_.a_.b source, int i, int i2) {
        return a(textureAtlas, source, i, i2, bleed);
    }
}

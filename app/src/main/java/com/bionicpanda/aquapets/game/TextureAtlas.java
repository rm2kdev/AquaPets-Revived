package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class TextureAtlas extends org.anddev.andengine.f.c.a.b.a<org.anddev.andengine.f.c.a.a.a.b, c> {
    public e(int i, int i2, org.anddev.andengine.f.c.ScreenshotHelper screenshotHelperVar) {
        this(i, i2, org.anddev.andengine.f.c.b.b.RGBA_8888, fVar, null);
    }

    public e(int i, int i2, org.anddev.andengine.f.c.b.b bVar, org.anddev.andengine.f.c.ScreenshotHelper screenshotHelperVar, org.anddev.andengine.f.c.a.b<org.anddev.andengine.f.c.a.a.a.b> bVar2) {
        super(new FishingMinigame(i, i2, bVar, fVar, bVar2));
    }
}

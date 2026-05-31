package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class TextureAtlas extends org.anddev.andengine.f.c.a.b.a<org.anddev.andengine.f.c.a.a.a.b, FishingMinigame> {
    public TextureAtlas(int i, int i2, org.anddev.andengine.f.c.f fVar) {
        this(i, i2, org.anddev.andengine.f.c.b.b.RGBA_8888, fVar, null);
    }

    public TextureAtlas(int i, int i2, org.anddev.andengine.f.c.b.b bVar, org.anddev.andengine.f.c.f fVar, org.anddev.andengine.f.c.a.b<org.anddev.andengine.f.c.a.a.a.b> bVar2) {
        super(new FishingMinigame(i, i2, bVar, fVar, bVar2));
    }
}

package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class TextureAtlas extends org.anddev.andengine.f.c.a_.b_.a<org.anddev.andengine.f.c.a_.a_.a_.b, FishingMinigame> {
    public TextureAtlas(int i, int i2, org.anddev.andengine.f.c.f fVar) {
        this(i, i2, org.anddev.andengine.f.c.b_.b.RGBA_8888, fVar, null);
    }

    public TextureAtlas(int i, int i2, org.anddev.andengine.f.c.b_.b bVar, org.anddev.andengine.f.c.f fVar, org.anddev.andengine.f.c.a_.b<org.anddev.andengine.f.c.a_.a_.a_.b> bVar2) {
        super(new FishingMinigame(i, i2, bVar, fVar, bVar2));
    }
}

package com.bionicpanda.aquapets.game;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class ParallaxLayer {

    /* renamed from: a, reason: collision with root package name */
    final float f276a;
    final org.anddev.andengine.d.d.c b;

    public ParallaxLayer(float f, org.anddev.andengine.d.d.FishingMinigame fishingMinigameVar) {
        this.f276a = f;
        this.b = cVar;
    }

    public void a(GL10 gl10, float f, org.anddev.andengine.c.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f2, float f3, boolean z) {
        float f4;
        float f5;
        float f6;
        gl10.glPushMatrix();
        float e = aVar.e();
        float h = aVar.h();
        float w = this.b.w();
        if (z) {
            f4 = ((f2 - h) * (this.f276a * f)) % w;
        } else {
            f4 = 0.0f;
        }
        if (f3 < 1.0f) {
            float f7 = e / f3;
            f5 = f4;
            f6 = f7;
        } else {
            float f8 = e * f3;
            f5 = f4;
            f6 = f8;
        }
        while (f5 >= 0.0f) {
            f5 -= w;
        }
        gl10.glTranslatef(f5, 0.0f, 0.0f);
        do {
            this.b.a(gl10, aVar);
            gl10.glTranslatef(w, 0.0f, 0.0f);
            f5 += w;
        } while (f5 < f6);
        gl10.glPopMatrix();
    }

    public void a(float f) {
        this.b.e(f);
    }

    public void b(float f) {
        this.b.f(f);
    }
}

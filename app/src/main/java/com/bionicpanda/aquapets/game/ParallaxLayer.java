package com.bionicpanda.aquapets.game;

import android.util.Log;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class ParallaxLayer {
    private static final String AQUAPETS_TAG = "com.bionicpanda.aquapets";
    private static boolean firstLayerDrawLogged;

    public static void resetDrawDiagnostics() {
        firstLayerDrawLogged = false;
    }

    /* renamed from: a, reason: collision with root package name */
    final float f276a;
    final org.anddev.andengine.d.d.c b;

    public ParallaxLayer(float f, org.anddev.andengine.d.d.c cVar) {
        this.f276a = f;
        this.b = cVar;
    }

    public void a(GL10 gl10, float f, org.anddev.andengine.c.a_.a aVar, float f2, float f3, boolean z) {
        if (!firstLayerDrawLogged) {
            firstLayerDrawLogged = true;
            org.anddev.andengine.f.c.a atlas = this.b instanceof org.anddev.andengine.d.e.c
                    ? ((org.anddev.andengine.d.e.c) this.b).y().f() : null;
            String spriteSize = "unknown";
            if (this.b instanceof org.anddev.andengine.d.d.b) {
                org.anddev.andengine.d.d.b sprite = (org.anddev.andengine.d.d.b) this.b;
                spriteSize = sprite.d_() + "x" + sprite.v();
            }
            Log.i(AQUAPETS_TAG, "ParallaxLayer first draw depth=" + this.f276a
                    + " atlasLoaded=" + (atlas != null && atlas.c())
                    + " spriteSize=" + spriteSize);
        }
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

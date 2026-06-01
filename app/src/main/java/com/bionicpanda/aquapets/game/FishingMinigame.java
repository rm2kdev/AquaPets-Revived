package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class FishingMinigame extends org.anddev.andengine.f.c.a_.c<org.anddev.andengine.f.c.a_.a_.a_.b> {
    private final org.anddev.andengine.f.c.b_.b j;

    public FishingMinigame(int i, int i2, org.anddev.andengine.f.c.b_.b bVar, org.anddev.andengine.f.c.f fVar, org.anddev.andengine.f.c.a_.b<org.anddev.andengine.f.c.a_.a_.a_.b> bVar2) {
        super(i, i2, bVar.b(), fVar, bVar2);
        this.j = bVar;
    }

    @Override // org.anddev.andengine.f.c.c
    protected void a(GL10 gl10) {
        org.anddev.andengine.f.c.d b = this.j.b();
        org.anddev.andengine.f.d.b.b(gl10, this.c);
        for (int i = 0; i < this.i.size(); i++) {
            org.anddev.andengine.f.c.a_.a_.a_.b bVar = this.i.get(i);
            Bitmap a2 = bVar.a(this.j.a());
            org.anddev.andengine.f.d.b.a(gl10, 3553, 0, bVar.c(), bVar.d(), a2, b);
            if (a2 != null) {
                a2.recycle();
            }
        }
    }

    @Override // org.anddev.andengine.f.c.c
    protected void b(GL10 gl10) {
        super.b(gl10);
        org.anddev.andengine.f.c.d b = this.j.b();
        int a2 = b.a();
        gl10.glTexImage2D(3553, 0, a2, this.g, this.h, 0, a2, b.b(), null);
    }
}

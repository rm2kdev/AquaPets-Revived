package com.bionicpanda.aquapets.game;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class FishingMinigame extends org.anddev.andengine.f.c.a.c<org.anddev.andengine.f.c.a.a.a.b> {
    private final org.anddev.andengine.f.c.b.b j;

    public c(int i, int i2, org.anddev.andengine.f.c.b.b bVar, org.anddev.andengine.f.c.ScreenshotHelper screenshotHelperVar, org.anddev.andengine.f.c.a.b<org.anddev.andengine.f.c.a.a.a.b> bVar2) {
        super(i, i2, bVar.b(), fVar, bVar2);
        this.j = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013c A[SYNTHETIC] */
    @Override // org.anddev.andengine.f.c.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void a(javax.microedition.khronos.opengles.GL10 r24) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.game.FishingMinigame.a(javax.microedition.khronos.opengles.GL10):void");
    }

    @Override // org.anddev.andengine.f.c.c
    protected void b(GL10 gl10) {
        super.b(gl10);
        org.anddev.andengine.f.c.d b = this.j.b();
        int a2 = b.a();
        gl10.glTexImage2D(3553, 0, a2, this.g, this.h, 0, a2, b.b(), null);
    }
}

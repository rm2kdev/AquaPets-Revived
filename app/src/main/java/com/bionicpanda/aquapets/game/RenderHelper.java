package com.bionicpanda.aquapets.game;

import android.graphics.Bitmap;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class RenderHelper extends org.anddev.andengine.d.a implements i {

    /* renamed from: a, reason: collision with root package name */
    private final h f287a = new h();
    private com.bionicpanda.aquapets.utilities.g b;

    public void a(com.bionicpanda.aquapets.utilities.RenderHelper renderHelperVar) {
        this.b = gVar;
    }

    @Override // org.anddev.andengine.d.a
    protected void a_(GL10 gl10, org.anddev.andengine.c.a.a aVar) {
        this.f287a.a_(gl10, aVar);
    }

    @Override // org.anddev.andengine.d.a
    protected void a(float f) {
    }

    @Override // com.bionicpanda.aquapets.game.i
    public void a(Bitmap bitmap) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("Screengrab success!", new Object[0]);
        this.b.a(bitmap);
    }

    @Override // com.bionicpanda.aquapets.game.i
    public void a(Exception exc) {
        this.b.a(exc);
    }

    public void a(int i, int i2) {
        a(0, 0, i, i2);
    }

    public void a(int i, int i2, int i3, int i4) {
        this.f287a.a(i, i2, i3, i4, this);
    }
}

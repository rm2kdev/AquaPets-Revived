package org.anddev.andengine.d.e;

import android.util.Log;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

/* loaded from: classes.dex */
public abstract class c extends org.anddev.andengine.d.b_.a {
    private static final String AQUAPETS_TAG = "com.bionicpanda.aquapets";
    private static boolean firstTexturedDrawLogged;
    protected final org.anddev.andengine.f.c.d_.a Z;

    public static void resetDrawDiagnostics() {
        firstTexturedDrawLogged = false;
    }

    public c(float f, float f2, float f3, float f4, org.anddev.andengine.f.c.d_.a aVar) {
        super(f, f2, f3, f4);
        this.Z = aVar;
        a();
    }

    public org.anddev.andengine.f.c.d_.a y() {
        return this.Z;
    }

    public void b(boolean z) {
        this.Z.a(z);
    }

    @Override // org.anddev.andengine.d.d.c
    protected void e(GL10 gl10) {
        super.e(gl10);
        org.anddev.andengine.f.d.b.j(gl10);
        org.anddev.andengine.f.d.b.d(gl10);
    }

    @Override // org.anddev.andengine.d.d.c
    protected void f(GL10 gl10) {
        if (org.anddev.andengine.f.d.b.f639a) {
            GL11 gl11 = (GL11) gl10;
            u().a(gl11);
            org.anddev.andengine.f.d.b.b(gl11);
            org.anddev.andengine.f.d.b.d(gl11);
            this.Z.g().a(gl11);
            org.anddev.andengine.f.d.b.a(gl11);
            return;
        }
        super.f(gl10);
    }

    @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.a
    protected void c(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        if (!firstTexturedDrawLogged) {
            firstTexturedDrawLogged = true;
            org.anddev.andengine.f.c.a atlas = this.Z.f();
            Log.i(AQUAPETS_TAG, "TexturedSprite first draw texLoaded=" + (atlas != null && atlas.c())
                    + " region=" + this.Z.b() + "x" + this.Z.c()
                    + " sprite=" + d_() + "x" + v()
                    + " uv=" + this.Z.h() + "," + this.Z.i() + "-" + this.Z.j() + "," + this.Z.k()
                    + " blend=" + this.X + "," + this.Y);
        }
        this.Z.a(gl10);
        super.c(gl10, aVar);
    }

    @Override // org.anddev.andengine.d.d.c
    protected void finalize() throws Throwable {
        super.finalize();
        org.anddev.andengine.f.c.d_.a_.a g = this.Z.g();
        if (g.a()) {
            g.f();
        }
    }

    private void a() {
        if (this.Z.f().e().n) {
            a(1, 771);
        }
    }
}

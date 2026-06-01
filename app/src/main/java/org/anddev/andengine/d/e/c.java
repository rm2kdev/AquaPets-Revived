package org.anddev.andengine.d.e;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public abstract class c extends org.anddev.andengine.d.b_.a {
    protected final org.anddev.andengine.f.c.d_.a Z;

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

    @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.a
    protected void c(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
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

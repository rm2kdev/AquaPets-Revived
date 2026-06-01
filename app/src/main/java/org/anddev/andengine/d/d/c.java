package org.anddev.andengine.d.d;

import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

/* loaded from: classes.dex */
public abstract class c extends org.anddev.andengine.d.a implements a {
    protected int X;
    protected int Y;

    /* renamed from: a, reason: collision with root package name */
    private boolean f608a;

    protected abstract boolean a(org.anddev.andengine.c.a_.a aVar);

    protected abstract void b(GL10 gl10, org.anddev.andengine.c.a_.a aVar);

    protected abstract void t();

    protected abstract org.anddev.andengine.f.e.c u();

    public c(float f, float f2) {
        super(f, f2);
        this.X = 770;
        this.Y = 771;
        this.f608a = false;
    }

    public void a(int i, int i2) {
        this.X = i;
        this.Y = i2;
    }

    public float w() {
        return d_() * this.O;
    }

    @Override // org.anddev.andengine.d.a
    protected void c(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        e(gl10);
        f(gl10);
        b(gl10, aVar);
    }

    public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
        return false;
    }

    @Override // org.anddev.andengine.d.a
    protected void a_(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        if (!this.f608a || !a(aVar)) {
            super.a_(gl10, aVar);
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        org.anddev.andengine.f.e.c u = u();
        if (u.a()) {
            u.f();
        }
    }

    protected void e(GL10 gl10) {
        org.anddev.andengine.f.d.b.a(gl10, this.F, this.G, this.H, this.I);
        org.anddev.andengine.f.d.b.b(gl10);
        org.anddev.andengine.f.d.b.a(gl10, this.X, this.Y);
    }

    protected void f(GL10 gl10) {
        if (org.anddev.andengine.f.d.b.f639a) {
            GL11 gl11 = (GL11) gl10;
            u().a(gl11);
            org.anddev.andengine.f.d.b.b(gl11);
            return;
        }
        org.anddev.andengine.f.d.b.b(gl10, u().b());
    }

    protected void x() {
        t();
    }
}

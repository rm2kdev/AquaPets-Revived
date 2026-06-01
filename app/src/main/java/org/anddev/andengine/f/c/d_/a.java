package org.anddev.andengine.f.c.d_;

import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected final org.anddev.andengine.f.c.a f634a;
    protected final org.anddev.andengine.f.c.d_.a_.a b = new org.anddev.andengine.f.c.d_.a_.a(this, 35044, true);
    protected int c;
    protected int d;
    protected int e;
    protected int f;

    public abstract float h();

    public abstract float i();

    public abstract float j();

    public abstract float k();

    public a(org.anddev.andengine.f.c.a aVar, int i, int i2, int i3, int i4) {
        this.f634a = aVar;
        this.e = i;
        this.f = i2;
        this.c = i3;
        this.d = i4;
        a();
    }

    protected void a() {
        l();
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public void a(int i, int i2) {
        this.e = i;
        this.f = i2;
        l();
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    public org.anddev.andengine.f.c.a f() {
        return this.f634a;
    }

    public org.anddev.andengine.f.c.d_.a_.a g() {
        return this.b;
    }

    public void a(boolean z) {
        this.b.c(z);
    }

    public void b(boolean z) {
        this.b.a(z);
    }

    protected void l() {
        this.b.g();
    }

    public void a(GL10 gl10) {
        this.f634a.f(gl10);
        if (org.anddev.andengine.f.d.b.f639a) {
            GL11 gl11 = (GL11) gl10;
            this.b.a(gl11);
            org.anddev.andengine.f.d.b.a(gl11);
            return;
        }
        org.anddev.andengine.f.d.b.a(gl10, this.b.b());
    }
}

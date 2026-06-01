package org.anddev.andengine.c.a_;

import javax.microedition.khronos.opengles.GL10;
import org.anddev.andengine.d.b;
import org.anddev.andengine.g.f;

/* loaded from: classes.dex */
public class a implements org.anddev.andengine.c.b_.a {

    /* renamed from: a, reason: collision with root package name */
    protected static final float[] f593a = new float[2];
    protected int d;
    protected int e;
    protected int f;
    protected int g;
    private float h;
    private float i;
    private float j;
    private float k;
    private org.anddev.andengine.c.a_.a_.a n;
    private b o;
    private float l = -1.0f;
    private float m = 1.0f;
    protected float b = 0.0f;
    protected float c = 0.0f;

    public a(float f, float f2, float f3, float f4) {
        this.h = f;
        this.i = f + f3;
        this.j = f2;
        this.k = f2 + f4;
    }

    public float a() {
        return this.h;
    }

    public float b() {
        return this.i;
    }

    public float c() {
        return this.j;
    }

    public float d() {
        return this.k;
    }

    public float e() {
        return this.i - this.h;
    }

    public float f() {
        return this.i - this.h;
    }

    public float g() {
        return this.k - this.j;
    }

    public float h() {
        float f = this.h;
        return f + ((this.i - f) * 0.5f);
    }

    public float i() {
        float f = this.j;
        return f + ((this.k - f) * 0.5f);
    }

    public void a(float f, float f2) {
        float h = f - h();
        float i = f2 - i();
        this.h += h;
        this.i = h + this.i;
        this.j += i;
        this.k += i;
    }

    public org.anddev.andengine.c.a_.a_.a j() {
        return this.n;
    }

    public void a(org.anddev.andengine.c.a_.a_.a aVar) {
        this.n = aVar;
        aVar.a(this);
    }

    public boolean k() {
        return this.n != null;
    }

    public void a(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
    }

    @Override // org.anddev.andengine.c.b_.a
    public void a_(float f) {
        if (this.n != null) {
            this.n.a_(f);
        }
        l();
    }

    public void a(GL10 gl10) {
        if (this.n != null) {
            this.n.a(gl10, this);
        }
    }

    public void l() {
        if (this.o != null) {
            float[] l = this.o.l();
            a(l[0], l[1]);
        }
    }

    public void b(GL10 gl10) {
        org.anddev.andengine.f.d.b.v(gl10);
        gl10.glOrthof(a(), b(), d(), c(), this.l, this.m);
        float f = this.b;
        if (f != 0.0f) {
            a(gl10, h(), i(), f);
        }
    }

    public void c(GL10 gl10) {
        org.anddev.andengine.f.d.b.v(gl10);
        float f = f();
        float g = g();
        gl10.glOrthof(0.0f, f, g, 0.0f, this.l, this.m);
        float f2 = this.b;
        if (f2 != 0.0f) {
            a(gl10, f * 0.5f, g * 0.5f, f2);
        }
    }

    public void d(GL10 gl10) {
        org.anddev.andengine.f.d.b.v(gl10);
        float f = f();
        float g = g();
        gl10.glOrthof(0.0f, f, g, 0.0f, this.l, this.m);
        float f2 = this.c;
        if (f2 != 0.0f) {
            a(gl10, f * 0.5f, g * 0.5f, f2);
        }
    }

    private void a(GL10 gl10, float f, float f2, float f3) {
        gl10.glTranslatef(f, f2, 0.0f);
        gl10.glRotatef(f3, 0.0f, 0.0f, 1.0f);
        gl10.glTranslatef(-f, -f2, 0.0f);
    }

    public void a(org.anddev.andengine.e.a.a aVar) {
        f(aVar);
        c(aVar);
        g(aVar);
    }

    public void b(org.anddev.andengine.e.a.a aVar) {
        h(aVar);
        d(aVar);
        e(aVar);
    }

    protected void c(org.anddev.andengine.e.a.a aVar) {
        aVar.b(-this.h, -this.j);
    }

    protected void d(org.anddev.andengine.e.a.a aVar) {
        aVar.b(this.h, this.j);
    }

    private void e(org.anddev.andengine.e.a.a aVar) {
        float f = -this.b;
        if (f != 0.0f) {
            f593a[0] = aVar.b();
            f593a[1] = aVar.c();
            org.anddev.andengine.g.f.a(f593a, f, h(), i());
            aVar.a(f593a[0], f593a[1]);
        }
    }

    private void f(org.anddev.andengine.e.a.a aVar) {
        float f = this.b;
        if (f != 0.0f) {
            f593a[0] = aVar.b();
            f593a[1] = aVar.c();
            org.anddev.andengine.g.f.b(f593a, f, h(), i());
            aVar.a(f593a[0], f593a[1]);
        }
    }

    private void g(org.anddev.andengine.e.a.a aVar) {
        float f = -this.c;
        if (f != 0.0f) {
            f593a[0] = aVar.b();
            f593a[1] = aVar.c();
            org.anddev.andengine.g.f.a(f593a, f, (this.i - this.h) * 0.5f, (this.k - this.j) * 0.5f);
            aVar.a(f593a[0], f593a[1]);
        }
    }

    private void h(org.anddev.andengine.e.a.a aVar) {
        float f = -this.c;
        if (f != 0.0f) {
            f593a[0] = aVar.b();
            f593a[1] = aVar.c();
            org.anddev.andengine.g.f.b(f593a, f, (this.i - this.h) * 0.5f, (this.k - this.j) * 0.5f);
            aVar.a(f593a[0], f593a[1]);
        }
    }

    public void a(org.anddev.andengine.e.a.a aVar, int i, int i2) {
        float f;
        float f2;
        float f3 = this.b;
        if (f3 == 0.0f) {
            f = aVar.b() / i;
            f2 = aVar.c() / i2;
        } else if (f3 == 180.0f) {
            f = 1.0f - (aVar.b() / i);
            f2 = 1.0f - (aVar.c() / i2);
        } else {
            f593a[0] = aVar.b();
            f593a[1] = aVar.c();
            org.anddev.andengine.g.f.a(f593a, f3, i / 2, i2 / 2);
            f = f593a[0] / i;
            f2 = f593a[1] / i2;
        }
        a(aVar, f, f2);
    }

    private void a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
        float a2 = a();
        float b = b();
        float c = c();
        aVar.a(a2 + ((b - a2) * f), ((d() - c) * f2) + c);
    }
}

package org.anddev.andengine.f.c.d_;

/* loaded from: classes.dex */
public class c extends a {
    private final int g;
    private final int h;
    private int i;
    private int j;
    private final int k;

    public c(org.anddev.andengine.f.c.a aVar, int i, int i2, int i3, int i4, int i5, int i6) {
        super(aVar, i, i2, i3, i4);
        this.g = i5;
        this.h = i6;
        this.k = this.g * this.h;
        this.i = 0;
        this.j = 0;
        a();
    }

    @Override // org.anddev.andengine.f.c.d_.a
    protected void a() {
        if (this.h != 0 && this.g != 0) {
            super.a();
        }
    }

    public int m() {
        return this.k;
    }

    public int n() {
        return super.b() / this.g;
    }

    public int o() {
        return super.c() / this.h;
    }

    public void b(int i, int i2) {
        if (i != this.i || i2 != this.j) {
            this.i = i;
            this.j = i2;
            super.l();
        }
    }

    public void a(int i) {
        if (i < this.k) {
            int i2 = this.g;
            b(i % i2, i / i2);
        }
    }

    public int p() {
        return super.d() + (this.i * n());
    }

    public int q() {
        return super.e() + (this.j * o());
    }

    public c r() {
        c cVar = new c(this.f634a, d(), e(), b(), c(), this.g, this.h);
        cVar.b(this.i, this.j);
        return cVar;
    }

    @Override // org.anddev.andengine.f.c.d_.a
    public float h() {
        return (float) p() / (float) this.f634a.a();
    }

    @Override // org.anddev.andengine.f.c.d_.a
    public float i() {
        return (float) q() / (float) this.f634a.b();
    }

    @Override // org.anddev.andengine.f.c.d_.a
    public float j() {
        return (float) (p() + n()) / (float) this.f634a.a();
    }

    @Override // org.anddev.andengine.f.c.d_.a
    public float k() {
        return (float) (q() + o()) / (float) this.f634a.b();
    }
}

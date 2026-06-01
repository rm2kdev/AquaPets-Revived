package org.anddev.andengine.d.d;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public abstract class b extends c {
    protected float S;
    protected float T;
    protected float U;
    protected float V;
    protected final org.anddev.andengine.f.e.c W;

    public b(float f, float f2, float f3, float f4, org.anddev.andengine.f.e.c cVar) {
        super(f, f2);
        this.S = f3;
        this.T = f4;
        this.U = f3;
        this.V = f4;
        this.W = cVar;
        this.M = f3 * 0.5f;
        this.N = f4 * 0.5f;
        this.Q = this.M;
        this.R = this.N;
    }

    @Override // org.anddev.andengine.d.d.c
    public org.anddev.andengine.f.e.c u() {
        return this.W;
    }

    @Override // org.anddev.andengine.d.d.a
    public float d_() {
        return this.U;
    }

    public float v() {
        return this.V;
    }

    @Override // org.anddev.andengine.d.d.c
    protected boolean a(org.anddev.andengine.c.a_.a aVar) {
        float f = this.J;
        float f2 = this.K;
        return f > aVar.b() || f2 > aVar.d() || f + d_() < aVar.a() || v() + f2 < aVar.c();
    }

    @Override // org.anddev.andengine.d.d.c
    protected void b(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        gl10.glDrawArrays(5, 0, 4);
    }

    @Override // org.anddev.andengine.d.c.e
    public boolean b(float f, float f2) {
        return org.anddev.andengine.b.b.a(this, f, f2);
    }

    @Override // org.anddev.andengine.d.a, org.anddev.andengine.d.b
    public float[] l() {
        return d(this.U * 0.5f, this.V * 0.5f);
    }
}

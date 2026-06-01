package org.anddev.andengine.d;

import javax.microedition.khronos.opengles.GL10;
import org.anddev.andengine.d.a_.c;
import org.anddev.andengine.d.a_.d;
import org.anddev.andengine.g.g;
import org.anddev.andengine.g.h;
import org.anddev.andengine.g.k;

/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private static final float[] f603a = new float[2];
    private static final float[] b = new float[2];
    private static final g<b> c = new g<b>() { // from class: org.anddev.andengine.d.a_.1
        @Override // org.anddev.andengine.g.g
        public void a(b bVar) {
            bVar.a(null);
            bVar.r();
        }
    };
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected int D;
    protected h<b> E;
    protected float F;
    protected float G;
    protected float H;
    protected float I;
    protected float J;
    protected float K;
    protected float L;
    protected float M;
    protected float N;
    protected float O;
    protected float P;
    protected float Q;
    protected float R;
    private b d;
    private c e;
    private org.anddev.andengine.c.b_.b f;
    private final float g;
    private final float h;
    private boolean i;
    private boolean j;
    private final k k;
    private final k l;
    private final k m;
    private final k n;
    protected boolean z;

    public a() {
        this(0.0f, 0.0f);
    }

    public a(float f, float f2) {
        this.z = true;
        this.A = false;
        this.B = true;
        this.C = false;
        this.D = 0;
        this.F = 1.0f;
        this.G = 1.0f;
        this.H = 1.0f;
        this.I = 1.0f;
        this.L = 0.0f;
        this.M = 0.0f;
        this.N = 0.0f;
        this.O = 1.0f;
        this.P = 1.0f;
        this.Q = 0.0f;
        this.R = 0.0f;
        this.i = true;
        this.j = true;
        this.k = new k();
        this.l = new k();
        this.m = new k();
        this.n = new k();
        this.g = f;
        this.h = f2;
        this.J = f;
        this.K = f2;
    }

    @Override // org.anddev.andengine.d.b
    public boolean h() {
        return this.d != null;
    }

    @Override // org.anddev.andengine.d.b
    public void a(b bVar) {
        this.d = bVar;
    }

    @Override // org.anddev.andengine.d.b
    public float i() {
        return this.J;
    }

    @Override // org.anddev.andengine.d.b
    public float j() {
        return this.K;
    }

    @Override // org.anddev.andengine.d.b
    public void a_(float f, float f2) {
        this.J = f;
        this.K = f2;
        this.i = true;
        this.j = true;
    }

    @Override // org.anddev.andengine.d.b
    public void d(float f) {
        this.L = f;
        this.i = true;
        this.j = true;
    }

    public void e(float f) {
        this.O = f;
        this.i = true;
        this.j = true;
    }

    public void f(float f) {
        this.P = f;
        this.i = true;
        this.j = true;
    }

    @Override // org.anddev.andengine.d.b
    public void c(float f, float f2) {
        this.O = f;
        this.P = f2;
        this.i = true;
        this.j = true;
    }

    @Override // org.anddev.andengine.d.b
    public void g(float f) {
        this.I = f;
    }

    public void b(float f, float f2, float f3) {
        this.F = f;
        this.G = f2;
        this.H = f3;
    }

    public void b(b bVar) {
        if (bVar.h()) {
            throw new IllegalStateException("pEntity already has a parent!");
        }
        if (this.E == null) {
            b();
        }
        this.E.add(bVar);
        bVar.a(this);
        bVar.q();
    }

    public boolean c(b bVar) {
        if (this.E == null) {
            return false;
        }
        return this.E.a(bVar, c);
    }

    public void a(org.anddev.andengine.c.b_.a aVar) {
        if (this.f == null) {
            c();
        }
        this.f.add(aVar);
    }

    public void a(d dVar) {
        if (this.e == null) {
            a();
        }
        this.e.add(dVar);
    }

    public void k() {
        if (this.e != null) {
            this.e.clear();
        }
    }

    @Override // org.anddev.andengine.d.b
    public float[] l() {
        return d(0.0f, 0.0f);
    }

    public k m() {
        k kVar = this.k;
        if (this.i) {
            kVar.a();
            float f = this.O;
            float f2 = this.P;
            if (f != 1.0f || f2 != 1.0f) {
                float f3 = this.Q;
                float f4 = this.R;
                kVar.a(-f3, -f4);
                kVar.b(f, f2);
                kVar.a(f3, f4);
            }
            float f5 = this.L;
            if (f5 != 0.0f) {
                float f6 = this.M;
                float f7 = this.N;
                kVar.a(-f6, -f7);
                kVar.a(f5);
                kVar.a(f6, f7);
            }
            kVar.a(this.J, this.K);
            this.i = false;
        }
        return kVar;
    }

    public k n() {
        k kVar = this.l;
        if (this.j) {
            kVar.a();
            kVar.a(-this.J, -this.K);
            float f = this.L;
            if (f != 0.0f) {
                float f2 = this.M;
                float f3 = this.N;
                kVar.a(-f2, -f3);
                kVar.a(-f);
                kVar.a(f2, f3);
            }
            float f4 = this.O;
            float f5 = this.P;
            if (f4 != 1.0f || f5 != 1.0f) {
                float f6 = this.Q;
                float f7 = this.R;
                kVar.a(-f6, -f7);
                kVar.b(1.0f / f4, 1.0f / f5);
                kVar.a(f6, f7);
            }
            this.j = false;
        }
        return kVar;
    }

    @Override // org.anddev.andengine.d.b
    public k o() {
        k kVar = this.m;
        kVar.a(m());
        b bVar = this.d;
        if (bVar != null) {
            kVar.b(bVar.o());
        }
        return kVar;
    }

    @Override // org.anddev.andengine.d.b
    public k p() {
        k kVar = this.n;
        kVar.a(n());
        b bVar = this.d;
        if (bVar != null) {
            kVar.b(bVar.p());
        }
        return kVar;
    }

    public float[] d(float f, float f2) {
        return a(f, f2, b);
    }

    public float[] a(float f, float f2, float[] fArr) {
        fArr[0] = f;
        fArr[1] = f2;
        o().a(fArr);
        return fArr;
    }

    public float[] e(float f, float f2) {
        return b(f, f2, f603a);
    }

    public float[] b(float f, float f2, float[] fArr) {
        fArr[0] = f;
        fArr[1] = f2;
        p().a(fArr);
        return fArr;
    }

    @Override // org.anddev.andengine.d.b
    public void q() {
    }

    @Override // org.anddev.andengine.d.b
    public void r() {
    }

    @Override // org.anddev.andengine.f.a
    public final void a(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        if (this.z) {
            a_(gl10, aVar);
        }
    }

    @Override // org.anddev.andengine.c.b_.a
    public final void a_(float f) {
        if (!this.A) {
            a(f);
        }
    }

    protected void c(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
    }

    private void a() {
        this.e = new c(this, 4);
    }

    private void b() {
        this.E = new h<>(4);
    }

    private void c() {
        this.f = new org.anddev.andengine.c.b_.b(4);
    }

    protected void b(GL10 gl10) {
        c(gl10);
        a(gl10);
        d(gl10);
    }

    protected void c(GL10 gl10) {
        gl10.glTranslatef(this.J, this.K, 0.0f);
    }

    protected void a(GL10 gl10) {
        float f = this.L;
        if (f != 0.0f) {
            float f2 = this.M;
            float f3 = this.N;
            gl10.glTranslatef(f2, f3, 0.0f);
            gl10.glRotatef(f, 0.0f, 0.0f, 1.0f);
            gl10.glTranslatef(-f2, -f3, 0.0f);
        }
    }

    protected void d(GL10 gl10) {
        float f = this.O;
        float f2 = this.P;
        if (f != 1.0f || f2 != 1.0f) {
            float f3 = this.Q;
            float f4 = this.R;
            gl10.glTranslatef(f3, f4, 0.0f);
            gl10.glScalef(f, f2, 1.0f);
            gl10.glTranslatef(-f3, -f4, 0.0f);
        }
    }

    protected void a_(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        gl10.glPushMatrix();
        b(gl10);
        c(gl10, aVar);
        d(gl10, aVar);
        gl10.glPopMatrix();
    }

    protected void d(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        if (this.E != null && this.B) {
            e(gl10, aVar);
        }
    }

    public void e(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        h<b> hVar = this.E;
        int size = hVar.size();
        for (int i = 0; i < size; i++) {
            hVar.get(i).a(gl10, aVar);
        }
    }

    protected void a(float f) {
        if (this.e != null) {
            this.e.a_(f);
        }
        if (this.f != null) {
            this.f.a_(f);
        }
        if (this.E != null && !this.C) {
            h<b> hVar = this.E;
            int size = hVar.size();
            for (int i = 0; i < size; i++) {
                hVar.get(i).a_(f);
            }
        }
    }
}

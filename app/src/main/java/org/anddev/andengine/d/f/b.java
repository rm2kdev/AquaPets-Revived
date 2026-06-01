package org.anddev.andengine.d.f;

import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL11;
import org.anddev.andengine.g.e;
import org.anddev.andengine.g.j;

/* loaded from: classes.dex */
public class b extends org.anddev.andengine.d.d.b {

    /* renamed from: a, reason: collision with root package name */
    protected final int f610a;
    protected final int b;
    private final org.anddev.andengine.f.c.c_.a c;
    private String d;
    private String[] e;
    private int[] f;
    private final org.anddev.andengine.f.b.a g;
    private int h;

    protected b(float f, float f2, org.anddev.andengine.f.b.a aVar, String str, e eVar, int i) {
        super(f, f2, 0.0f, 0.0f, new org.anddev.andengine.f.e.b(i, eVar, 35044, true));
        this.f610a = i;
        this.b = this.f610a * 6;
        this.c = new org.anddev.andengine.f.c.c_.a(this.b * 2, 35044, true);
        this.g = aVar;
        b(str);
        b();
    }

    protected void b(String str) {
        int i = 0;
        this.d = str;
        org.anddev.andengine.f.b.a aVar = this.g;
        this.e = j.a(this.d, '\n', this.e);
        String[] strArr = this.e;
        int length = strArr.length;
        if (!(this.f != null && this.f.length == length)) {
            this.f = new int[length];
        }
        int[] iArr = this.f;
        for (int i2 = length - 1; i2 >= 0; i2--) {
            iArr[i2] = aVar.b(strArr[i2]);
            i = Math.max(i, iArr[i2]);
        }
        this.h = i;
        this.U = this.h;
        float f = this.U;
        this.S = f;
        this.V = (aVar.b() * length) + ((length - 1) * aVar.a());
        float f2 = this.V;
        this.T = f2;
        this.M = f * 0.5f;
        this.N = f2 * 0.5f;
        this.Q = this.M;
        this.R = this.N;
        this.c.a(aVar, strArr);
        x();
    }

    @Override // org.anddev.andengine.d.d.b, org.anddev.andengine.d.d.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public org.anddev.andengine.f.e.b u() {
        return (org.anddev.andengine.f.e.b) this.W;
    }

    @Override // org.anddev.andengine.d.d.c
    protected void e(GL10 gl10) {
        super.e(gl10);
        org.anddev.andengine.f.d.b.j(gl10);
        org.anddev.andengine.f.d.b.d(gl10);
    }

    @Override // org.anddev.andengine.d.d.b, org.anddev.andengine.d.d.c
    protected void b(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        gl10.glDrawArrays(4, 0, this.b);
    }

    @Override // org.anddev.andengine.d.d.c
    protected void t() {
        org.anddev.andengine.f.b.a aVar = this.g;
        if (aVar != null) {
            u().a(aVar, this.h, this.f, this.e);
        }
    }

    @Override // org.anddev.andengine.d.a
    protected void b(GL10 gl10) {
        super.b(gl10);
        g(gl10);
    }

    @Override // org.anddev.andengine.d.d.c
    protected void finalize() throws Throwable {
        super.finalize();
        if (this.c.a()) {
            this.c.f();
        }
    }

    private void b() {
        if (this.g.c().e().n) {
            a(1, 771);
        }
    }

    private void g(GL10 gl10) {
        if (org.anddev.andengine.f.d.b.f639a) {
            GL11 gl11 = (GL11) gl10;
            this.c.a(gl11);
            this.g.c().f(gl10);
            org.anddev.andengine.f.d.b.a(gl11);
            return;
        }
        this.g.c().f(gl10);
        org.anddev.andengine.f.d.b.a(gl10, this.c.b());
    }
}

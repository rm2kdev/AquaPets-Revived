package org.anddev.andengine.f.c;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public abstract class c implements a {
    private static final int[] g = new int[1];

    /* renamed from: a, reason: collision with root package name */
    protected final d f632a;
    protected final f b;
    protected boolean d;
    protected final b f;
    protected int c = -1;
    protected boolean e = false;

    protected abstract void a(GL10 gl10);

    public c(d dVar, f fVar, b bVar) {
        this.f632a = dVar;
        this.b = fVar;
        this.f = bVar;
    }

    @Override // org.anddev.andengine.f.c.a
    public boolean c() {
        return this.d;
    }

    @Override // org.anddev.andengine.f.c.a
    public void a(boolean z) {
        this.d = z;
    }

    @Override // org.anddev.andengine.f.c.a
    public boolean d() {
        return this.e;
    }

    @Override // org.anddev.andengine.f.c.a
    public void b(boolean z) {
        this.e = z;
    }

    @Override // org.anddev.andengine.f.c.a
    public f e() {
        return this.b;
    }

    public b f() {
        return this.f;
    }

    @Override // org.anddev.andengine.f.c.a
    public void c(GL10 gl10) {
        org.anddev.andengine.f.d.b.j(gl10);
        i(gl10);
        b(gl10);
        g(gl10);
        a(gl10);
        this.e = false;
        this.d = true;
        if (this.f != null) {
            this.f.a(this);
        }
    }

    @Override // org.anddev.andengine.f.c.a
    public void d(GL10 gl10) {
        org.anddev.andengine.f.d.b.j(gl10);
        h(gl10);
        this.c = -1;
        this.d = false;
        if (this.f != null) {
            this.f.b(this);
        }
    }

    @Override // org.anddev.andengine.f.c.a
    public void e(GL10 gl10) {
        d(gl10);
        c(gl10);
    }

    @Override // org.anddev.andengine.f.c.a
    public void f(GL10 gl10) {
        org.anddev.andengine.f.d.b.a(gl10, this.c);
    }

    protected void g(GL10 gl10) {
        this.b.a(gl10);
    }

    protected void b(GL10 gl10) {
        org.anddev.andengine.f.d.b.b(gl10, this.c);
    }

    protected void h(GL10 gl10) {
        org.anddev.andengine.f.d.b.c(gl10, this.c);
    }

    protected void i(GL10 gl10) {
        gl10.glGenTextures(1, g, 0);
        this.c = g[0];
    }
}

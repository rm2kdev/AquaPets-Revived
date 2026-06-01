package org.anddev.andengine.f.a_;

import javax.microedition.khronos.opengles.GL11;

/* loaded from: classes.dex */
public abstract class a {
    private static final int[] c = new int[1];

    /* renamed from: a, reason: collision with root package name */
    protected final int[] f616a;
    protected final org.anddev.andengine.f.d.a b;
    private final int d;
    private boolean f;
    private boolean h;
    private int e = -1;
    private boolean g = true;

    public a(int i, int i2, boolean z) {
        this.d = i2;
        this.h = z;
        this.f616a = new int[i];
        this.b = new org.anddev.andengine.f.d.a(i);
        if (z) {
            e();
        }
    }

    public boolean a() {
        return this.h;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public org.anddev.andengine.f.d.a b() {
        return this.b;
    }

    public boolean c() {
        return this.f;
    }

    void b(boolean z) {
        this.f = z;
    }

    public void d() {
        this.g = true;
    }

    public void a(GL11 gl11) {
        int i = this.e;
        if (i != -1) {
            org.anddev.andengine.f.d.b.a(gl11, i);
            if (this.g) {
                this.g = false;
                synchronized (this) {
                    org.anddev.andengine.f.d.b.a(gl11, this.b.f638a, this.d);
                }
            }
        }
    }

    public void e() {
        org.anddev.andengine.f.a_.b.a().a(this);
    }

    public void f() {
        org.anddev.andengine.f.a_.b.a().b(this);
    }

    public void b(GL11 gl11) {
        this.e = e(gl11);
        this.f = true;
    }

    public void c(GL11 gl11) {
        d(gl11);
        this.e = -1;
        this.f = false;
    }

    private void d(GL11 gl11) {
        org.anddev.andengine.f.d.b.b(gl11, this.e);
    }

    private int e(GL11 gl11) {
        gl11.glGenBuffers(1, c, 0);
        return c[0];
    }
}

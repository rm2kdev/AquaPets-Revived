package org.anddev.andengine.e.a;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public class a {
    private static final b f = new b(null);

    /* renamed from: a, reason: collision with root package name */
    protected int f611a;
    protected float b;
    protected float c;
    protected int d;
    protected MotionEvent e;

    public static a a(float f2, float f3, int i, int i2, MotionEvent motionEvent) {
        a d = f.d();
        d.b(f2, f3, i, i2, motionEvent);
        return d;
    }

    private void b(float f2, float f3, int i, int i2, MotionEvent motionEvent) {
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.f611a = i2;
        this.e = motionEvent;
    }

    public void a() {
        f.c(this);
    }

    public float b() {
        return this.b;
    }

    public float c() {
        return this.c;
    }

    public void a(float f2, float f3) {
        this.b = f2;
        this.c = f3;
    }

    public void b(float f2, float f3) {
        this.b += f2;
        this.c += f3;
    }

    public int d() {
        return this.f611a;
    }

    public int e() {
        return this.d;
    }

    public boolean f() {
        return this.d == 0;
    }

    public MotionEvent g() {
        return this.e;
    }
}

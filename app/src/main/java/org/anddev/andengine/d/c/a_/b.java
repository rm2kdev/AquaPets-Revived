package org.anddev.andengine.d.c.a_;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a, reason: collision with root package name */
    private float f606a;
    private float b;
    private float c;
    private float d;
    private boolean e;

    protected b() {
        this.f606a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 1.0f;
        this.e = true;
    }

    public b(float f, float f2, float f3) {
        this.f606a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 1.0f;
        this.e = true;
        this.f606a = f;
        this.b = f2;
        this.c = f3;
    }

    public void a(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        if (this.e) {
            gl10.glClearColor(this.f606a, this.b, this.c, this.d);
            gl10.glClear(16384);
        }
    }
}

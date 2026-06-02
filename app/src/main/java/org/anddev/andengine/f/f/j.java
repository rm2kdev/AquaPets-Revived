package org.anddev.andengine.f.f;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class j implements g {

    /* renamed from: a, reason: collision with root package name */
    final org.anddev.andengine.c.a f645a;

    public j(org.anddev.andengine.c.a aVar) {
        this.f645a = aVar;
    }

    @Override // org.anddev.andengine.f.f.g
    public void a(GL10 gl10, int i, int i2) {
        org.anddev.andengine.g.c.a("onSurfaceChanged: pWidth=" + i + "  pHeight=" + i2);
        this.f645a.a(i, i2);
        gl10.glViewport(0, 0, i, i2);
        gl10.glLoadIdentity();
    }

    @Override // org.anddev.andengine.f.f.g
    public void a(GL10 gl10, EGLConfig eGLConfig) {
        org.anddev.andengine.g.c.a("onSurfaceCreated");
        org.anddev.andengine.f.d.b.a(gl10);
        org.anddev.andengine.f.d.b.y(gl10);
        org.anddev.andengine.f.d.b.x(gl10);
        org.anddev.andengine.f.d.b.m(gl10);
        org.anddev.andengine.f.d.b.o(gl10);
        org.anddev.andengine.f.d.b.q(gl10);
        org.anddev.andengine.f.d.b.s(gl10);
        org.anddev.andengine.f.d.b.f(gl10);
        org.anddev.andengine.f.d.b.j(gl10);
        org.anddev.andengine.f.d.b.d(gl10);
        org.anddev.andengine.f.d.b.b(gl10);
        org.anddev.andengine.f.d.b.h(gl10);
        gl10.glFrontFace(2305);
        gl10.glCullFace(1029);
        org.anddev.andengine.f.d.b.a(gl10, this.f645a.c().b());
        org.anddev.andengine.f.d.b.f639a = false;
    }

    @Override // org.anddev.andengine.f.f.g
    public void a(GL10 gl10) {
        try {
            this.f645a.a(gl10);
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                org.anddev.andengine.g.c.c("GLThread interrupted!", e);
            } else {
                throw new RuntimeException(e);
            }
        }
    }
}

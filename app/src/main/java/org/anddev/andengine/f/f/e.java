package org.anddev.andengine.f.f;

import android.view.SurfaceHolder;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    EGL10 f642a;
    EGLDisplay b;
    EGLSurface c;
    EGLConfig d;
    EGLContext e;
    final /* synthetic */ d f;

    public e(d dVar) {
        this.f = dVar;
    }

    public void a() {
        c cVar;
        this.f642a = (EGL10) EGLContext.getEGL();
        this.b = this.f642a.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f642a.eglInitialize(this.b, new int[2]);
        cVar = this.f.c;
        this.d = cVar.a(this.f642a, this.b);
        this.e = this.f642a.eglCreateContext(this.b, this.d, EGL10.EGL_NO_CONTEXT, null);
        this.c = null;
    }

    public GL a(SurfaceHolder surfaceHolder) {
        h hVar;
        h hVar2;
        if (this.c != null) {
            this.f642a.eglMakeCurrent(this.b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            this.f642a.eglDestroySurface(this.b, this.c);
        }
        this.c = this.f642a.eglCreateWindowSurface(this.b, this.d, surfaceHolder, null);
        this.f642a.eglMakeCurrent(this.b, this.c, this.c, this.e);
        GL gl = this.e.getGL();
        hVar = this.f.d;
        if (hVar != null) {
            hVar2 = this.f.d;
            return hVar2.a(gl);
        }
        return gl;
    }

    public boolean b() {
        this.f642a.eglSwapBuffers(this.b, this.c);
        return this.f642a.eglGetError() != 12302;
    }

    public void c() {
        if (this.c != null) {
            this.f642a.eglMakeCurrent(this.b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
            this.f642a.eglDestroySurface(this.b, this.c);
            this.c = null;
        }
        if (this.e != null) {
            this.f642a.eglDestroyContext(this.b, this.e);
            this.e = null;
        }
        if (this.b != null) {
            this.f642a.eglTerminate(this.b);
            this.b = null;
        }
    }
}

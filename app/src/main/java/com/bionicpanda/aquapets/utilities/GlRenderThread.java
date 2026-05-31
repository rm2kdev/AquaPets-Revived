package com.bionicpanda.aquapets.utilities;

import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class GlRenderThread extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public SurfaceHolder f363a;
    private GlRenderThread e;
    private final GLSurfaceView.EGLConfigChooser f;
    private final GLSurfaceView.EGLContextFactory g;
    private final GLSurfaceView.EGLWindowSurfaceFactory h;
    private final GLSurfaceView.GLWrapper i;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean r;
    private final org.anddev.andengine.f.f.g s;
    private EglHelper u;
    private final GlRenderThreadGuard d = new GlRenderThreadGuard(this);
    private boolean j = true;
    public boolean c = true;
    private final ArrayList<Runnable> t = new ArrayList<>();
    public boolean b = false;
    private int n = 0;
    private int o = 0;
    private boolean q = true;
    private int p = 1;

    public GlRenderThread(org.anddev.andengine.f.f.g gVar, GLSurfaceView.EGLConfigChooser eGLConfigChooser, GLSurfaceView.EGLContextFactory eGLContextFactory, GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory, GLSurfaceView.GLWrapper gLWrapper) {
        this.s = gVar;
        this.f = eGLConfigChooser;
        this.g = eGLContextFactory;
        this.h = eGLWindowSurfaceFactory;
        this.i = gLWrapper;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("GLThread " + getId());
        try {
            e();
        } catch (InterruptedException e) {
        } finally {
            this.d.a(this);
        }
    }

    private void d() {
        if (this.m) {
            this.m = false;
            this.u.c();
            this.u.d();
            this.d.c(this);
        }
    }

    private void e() throws InterruptedException {
        this.u = new EglHelper(this.f, this.g, this.h, this.i);
        try {
            GL10 gl10 = null;
            boolean tellRendererSurfaceCreated = true;
            boolean tellRendererSurfaceChanged = true;
            while (!f()) {
                int width = 0;
                int height = 0;
                boolean sizeChanged = false;
                boolean needStart = false;
                boolean eventsWaiting = false;
                synchronized (this.d) {
                    while (true) {
                        if (this.r) {
                            d();
                        }
                        if (!this.k) {
                            if (!this.l) {
                                d();
                                this.l = true;
                                this.d.notifyAll();
                            }
                        } else if (!this.m && this.d.b(this)) {
                            this.m = true;
                            this.u.a();
                            this.c = true;
                            needStart = true;
                        }
                        if (f()) {
                            return;
                        }
                        if (this.q) {
                            eventsWaiting = true;
                            this.q = false;
                            break;
                        }
                        if (!this.r && this.k && this.m && this.n > 0 && this.o > 0 && (this.c || this.p == 1)) {
                            sizeChanged = this.j;
                            width = this.n;
                            height = this.o;
                            this.j = false;
                            this.c = false;
                            if (this.k && this.l) {
                                sizeChanged = true;
                                this.l = false;
                                this.d.notifyAll();
                            }
                            break;
                        }
                        this.d.wait();
                    }
                }
                if (eventsWaiting) {
                    Runnable event = g();
                    while (event != null) {
                        event.run();
                        if (f()) {
                            return;
                        }
                        event = g();
                    }
                    continue;
                }
                if (needStart) {
                    tellRendererSurfaceCreated = true;
                    sizeChanged = true;
                }
                if (sizeChanged) {
                    gl10 = (GL10) this.u.a(this.f363a);
                    tellRendererSurfaceChanged = true;
                }
                if (tellRendererSurfaceCreated) {
                    this.s.a(gl10, this.u.f362a);
                    tellRendererSurfaceCreated = false;
                }
                if (tellRendererSurfaceChanged) {
                    this.s.a(gl10, width, height);
                    tellRendererSurfaceChanged = false;
                }
                if (width > 0 && height > 0) {
                    this.s.a(gl10);
                    this.u.b();
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                    }
                }
            }
        } finally {
            synchronized (this.d) {
                d();
                this.u.d();
            }
        }
    }

    private boolean f() {
        boolean z;
        synchronized (this.d) {
            z = this.b;
        }
        return z;
    }

    public void a(int i) {
        if (i < 0 || i > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        synchronized (this.d) {
            this.p = i;
            if (i == 1) {
                this.d.notifyAll();
            }
        }
    }

    public void a(SurfaceHolder surfaceHolder) {
        this.f363a = surfaceHolder;
        synchronized (this.d) {
            this.k = true;
            this.d.notifyAll();
        }
    }

    public void a() {
        synchronized (this.d) {
            this.k = false;
            this.d.notifyAll();
            while (!this.l && isAlive() && !this.b) {
                try {
                    this.d.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void b() {
        synchronized (this.d) {
            this.r = true;
            this.d.notifyAll();
        }
    }

    public void c() {
        synchronized (this.d) {
            this.r = false;
            this.c = true;
            this.d.notifyAll();
        }
    }

    public void a(int i, int i2) {
        synchronized (this.d) {
            this.n = i;
            this.o = i2;
            this.j = true;
            this.d.notifyAll();
        }
    }

    private Runnable g() {
        synchronized (this) {
            if (this.t.size() > 0) {
                return this.t.remove(0);
            }
            return null;
        }
    }
}

package net.rbgrn.opengl;

import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;
import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
class g extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public SurfaceHolder f582a;
    g d;
    private final GLSurfaceView.EGLConfigChooser e;
    private final GLSurfaceView.EGLContextFactory f;
    private final GLSurfaceView.EGLWindowSurfaceFactory g;
    private final GLSurfaceView.GLWrapper h;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean r;
    private final org.anddev.andengine.f.f.g s;
    private f u;
    private final h c = new h(this, null);
    private boolean i = true;
    private final ArrayList<Runnable> t = new ArrayList<>();
    public boolean b = false;
    private int n = 0;
    private int o = 0;
    private boolean q = true;
    private int p = 1;

    g(org.anddev.andengine.f.f.g gVar, GLSurfaceView.EGLConfigChooser eGLConfigChooser, GLSurfaceView.EGLContextFactory eGLContextFactory, GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory, GLSurfaceView.GLWrapper gLWrapper) {
        this.s = gVar;
        this.e = eGLConfigChooser;
        this.f = eGLContextFactory;
        this.g = eGLWindowSurfaceFactory;
        this.h = gLWrapper;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("GLThread " + getId());
        try {
            e();
        } catch (Exception e) {
        } finally {
            this.c.a(this);
        }
    }

    private void d() {
        if (this.m) {
            this.m = false;
            this.u.c();
            this.u.d();
            this.c.c(this);
        }
    }

    private void e() throws InterruptedException {
        this.u = new f(this.e, this.f, this.g, this.h);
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
                synchronized (this.c) {
                    while (true) {
                        if (this.r) {
                            d();
                        }
                        if (!this.k) {
                            if (!this.l) {
                                d();
                                this.l = true;
                                this.c.notifyAll();
                            }
                        } else if (!this.m && this.c.b(this)) {
                            this.m = true;
                            this.u.a();
                            this.i = true;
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
                        if (!this.r && this.k && this.m && this.n > 0 && this.o > 0 && (this.i || this.p == 1)) {
                            sizeChanged = this.j;
                            width = this.n;
                            height = this.o;
                            this.j = false;
                            this.i = false;
                            if (this.k && this.l) {
                                sizeChanged = true;
                                this.l = false;
                                this.c.notifyAll();
                            }
                            break;
                        }
                        this.c.wait();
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
                    gl10 = (GL10) this.u.a(this.f582a);
                    tellRendererSurfaceChanged = true;
                }
                if (tellRendererSurfaceCreated) {
                    this.s.a(gl10, this.u.f581a);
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
            synchronized (this.c) {
                d();
                this.u.d();
            }
        }
    }

    private boolean f() {
        boolean z;
        synchronized (this.c) {
            z = this.b;
        }
        return z;
    }

    public void a(int i) {
        if (i < 0 || i > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        synchronized (this.c) {
            this.p = i;
            if (i == 1) {
                this.c.notifyAll();
            }
        }
    }

    public void a(SurfaceHolder surfaceHolder) {
        this.f582a = surfaceHolder;
        synchronized (this.c) {
            this.k = true;
            this.c.notifyAll();
        }
    }

    public void a() {
        synchronized (this.c) {
            this.k = false;
            this.c.notifyAll();
            while (!this.l && isAlive() && !this.b) {
                try {
                    this.c.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void b() {
        synchronized (this.c) {
            this.r = true;
            this.c.notifyAll();
        }
    }

    public void c() {
        synchronized (this.c) {
            this.r = false;
            this.i = true;
            this.c.notifyAll();
        }
    }

    public void a(int i, int i2) {
        synchronized (this.c) {
            this.n = i;
            this.o = i2;
            this.j = true;
            this.c.notifyAll();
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

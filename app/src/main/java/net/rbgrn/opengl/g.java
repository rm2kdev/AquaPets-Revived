package net.rbgrn.opengl;

import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;
import java.util.ArrayList;

/* loaded from: classes.dex */
class g extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public SurfaceHolder f582a;
    private g d;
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
        } catch (InterruptedException e) {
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

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0015, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006b A[Catch: all -> 0x00d8, TryCatch #1 {, blocks: (B:9:0x0027, B:11:0x002b, B:12:0x002e, B:14:0x0032, B:16:0x0036, B:17:0x0042, B:91:0x0046, B:19:0x006b, B:89:0x006f, B:41:0x0076, B:21:0x0093, B:23:0x0097, B:25:0x009b, B:27:0x009f, B:29:0x00a3, B:31:0x00a7, B:33:0x00ab, B:36:0x00af, B:38:0x00bf, B:40:0x00c3, B:81:0x00d0, B:105:0x0052, B:107:0x0056, B:109:0x005e), top: B:8:0x0027, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0046 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.rbgrn.opengl.g.e():void");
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
            this.j = true;
            this.c.notifyAll();
        }
    }

    public void c() {
        synchronized (this.c) {
            this.j = false;
            this.q = true;
            this.c.notifyAll();
        }
    }

    public void a(int i, int i2) {
        synchronized (this.c) {
            this.n = i;
            this.o = i2;
            this.i = true;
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

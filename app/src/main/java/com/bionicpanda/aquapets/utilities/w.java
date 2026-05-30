package com.bionicpanda.aquapets.utilities;

import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class w extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public SurfaceHolder f363a;
    private w e;
    private final GLSurfaceView.EGLConfigChooser f;
    private final GLSurfaceView.EGLContextFactory g;
    private final GLSurfaceView.EGLWindowSurfaceFactory h;
    private final GLSurfaceView.GLWrapper i;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean r;
    private final org.anddev.andengine.f.f.g s;
    private s u;
    private final x d = new x(this);
    private boolean j = true;
    public boolean c = true;
    private final ArrayList<Runnable> t = new ArrayList<>();
    public boolean b = false;
    private int n = 0;
    private int o = 0;
    private boolean q = true;
    private int p = 1;

    public w(org.anddev.andengine.f.f.g gVar, GLSurfaceView.EGLConfigChooser eGLConfigChooser, GLSurfaceView.EGLContextFactory eGLContextFactory, GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory, GLSurfaceView.GLWrapper gLWrapper) {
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

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        r0 = r11.j;
        r5 = r11.n;
        r3 = r11.o;
        r11.j = false;
        r11.q = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        if (r11.k == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r11.l == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        r11.l = false;
        r11.d.notifyAll();
        r0 = true;
        r6 = r5;
        r5 = r3;
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006f, code lost:
    
        if (r3 == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        if (r7 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00de, code lost:
    
        r0 = true;
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e0, code lost:
    
        if (r0 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e2, code lost:
    
        r3 = (javax.microedition.khronos.opengles.GL10) r11.u.a(r11.f363a);
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ee, code lost:
    
        if (r2 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f0, code lost:
    
        r11.s.a(r3, r11.u.f362a);
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fa, code lost:
    
        if (r0 == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fc, code lost:
    
        r11.s.a(r3, r6, r5);
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0102, code lost:
    
        if (r6 <= 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
    
        if (r5 <= 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0106, code lost:
    
        r11.s.a(r3);
        r11.u.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0110, code lost:
    
        r8 = r0;
        r9 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0123, code lost:
    
        r0 = r8;
        r3 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0071, code lost:
    
        r0 = g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0075, code lost:
    
        if (r0 == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0077, code lost:
    
        r0.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x007e, code lost:
    
        if (f() == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0080, code lost:
    
        r1 = r11.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0082, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0083, code lost:
    
        d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0086, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0015, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0126, code lost:
    
        r6 = r5;
        r5 = r3;
        r3 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #2 {, blocks: (B:9:0x001f, B:11:0x0023, B:12:0x0026, B:14:0x002a, B:16:0x002e, B:17:0x003a, B:91:0x003e, B:19:0x0063, B:89:0x0067, B:41:0x006e, B:21:0x008b, B:23:0x008f, B:25:0x0093, B:27:0x0097, B:29:0x009b, B:31:0x009f, B:33:0x00a3, B:36:0x00a7, B:38:0x00b7, B:40:0x00bb, B:81:0x00c8, B:104:0x0047, B:106:0x004b, B:108:0x0053), top: B:8:0x001f, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x003e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.utilities.w.e():void");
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
            this.c = true;
            this.d.notifyAll();
        }
    }

    public void c() {
        synchronized (this.d) {
            this.c = false;
            this.q = true;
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

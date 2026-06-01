package org.anddev.andengine.f.f;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
class f extends Thread {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f643a;
    private boolean c;
    private boolean d;
    private final g i;
    private e k;
    private final ArrayList<Runnable> j = new ArrayList<>();
    private boolean b = false;
    private int e = 0;
    private int f = 0;
    private boolean h = true;
    private int g = 1;
    private boolean l = true;

    f(d dVar, g gVar) {
        this.f643a = dVar;
        this.i = gVar;
        setName("GLThread");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Semaphore semaphore;
        Semaphore semaphore2;
        try {
            try {
                semaphore2 = org.anddev.andengine.f.f.d.f641a;
                semaphore2.acquire();
                try {
                    f();
                } catch (InterruptedException e) {
                }
            } catch (InterruptedException e2) {
            }
        } finally {
            semaphore = org.anddev.andengine.f.f.d.f641a;
            semaphore.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r5 == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        r11.k.a();
        r2 = true;
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r2 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r3 = (javax.microedition.khronos.opengles.GL10) r11.k.a(r11.f643a.getHolder());
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r4 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        r11.i.a(r3, r11.k.d);
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (r0 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        r11.i.a(r3, r7, r8);
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        if (r7 <= 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (r8 <= 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        r11.i.a(r3);
        r11.k.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        r4 = r2;
        r2 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void f() {
        /*
            r11 = this;
            r6 = 0
            r1 = 1
            org.anddev.andengine.f.f.e r0 = new org.anddev.andengine.f.f.e
            org.anddev.andengine.f.f.d r2 = r11.f643a
            r0.<init>(r2)
            r11.k = r0
            org.anddev.andengine.f.f.e r0 = r11.k
            r0.a()
            r0 = 0
            r2 = r1
            r3 = r0
            r0 = r1
        L14:
            boolean r4 = r11.b
            if (r4 == 0) goto L1e
        L18:
            org.anddev.andengine.f.f.e r0 = r11.k
            r0.c()
            return
        L1e:
            monitor-enter(r11)
        L1f:
            java.lang.Runnable r4 = r11.h()     // Catch: java.lang.Throwable -> L3b
            if (r4 != 0) goto L3e
            boolean r4 = r11.c     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L95
            org.anddev.andengine.f.f.e r4 = r11.k     // Catch: java.lang.Throwable -> L3b
            r4.c()     // Catch: java.lang.Throwable -> L3b
            r5 = r1
        L2f:
            boolean r4 = r11.g()     // Catch: java.lang.Throwable -> L3b
            if (r4 != 0) goto L42
            boolean r4 = r11.b     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L46
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3b
            goto L18
        L3b:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3b
            throw r0
        L3e:
            r4.run()     // Catch: java.lang.Throwable -> L3b
            goto L1f
        L42:
            r11.wait()     // Catch: java.lang.Throwable -> L3b
            goto L2f
        L46:
            boolean r4 = r11.l     // Catch: java.lang.Throwable -> L3b
            int r7 = r11.e     // Catch: java.lang.Throwable -> L3b
            int r8 = r11.f     // Catch: java.lang.Throwable -> L3b
            r9 = 0
            r11.l = r9     // Catch: java.lang.Throwable -> L3b
            r9 = 0
            r11.h = r9     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3b
            if (r5 == 0) goto L91
            org.anddev.andengine.f.f.e r2 = r11.k
            r2.a()
            r2 = r1
            r4 = r1
        L5c:
            if (r2 == 0) goto L6e
            org.anddev.andengine.f.f.e r0 = r11.k
            org.anddev.andengine.f.f.d r2 = r11.f643a
            android.view.SurfaceHolder r2 = r2.getHolder()
            javax.microedition.khronos.opengles.GL r0 = r0.a(r2)
            javax.microedition.khronos.opengles.GL10 r0 = (javax.microedition.khronos.opengles.GL10) r0
            r3 = r0
            r0 = r1
        L6e:
            if (r4 == 0) goto L97
            org.anddev.andengine.f.f.g r2 = r11.i
            org.anddev.andengine.f.f.e r4 = r11.k
            javax.microedition.khronos.egl.EGLConfig r4 = r4.d
            r2.a(r3, r4)
            r2 = r6
        L7a:
            if (r0 == 0) goto L82
            org.anddev.andengine.f.f.g r0 = r11.i
            r0.a(r3, r7, r8)
            r0 = r6
        L82:
            if (r7 <= 0) goto L14
            if (r8 <= 0) goto L14
            org.anddev.andengine.f.f.g r4 = r11.i
            r4.a(r3)
            org.anddev.andengine.f.f.e r4 = r11.k
            r4.b()
            goto L14
        L91:
            r10 = r4
            r4 = r2
            r2 = r10
            goto L5c
        L95:
            r5 = r6
            goto L2f
        L97:
            r2 = r4
            goto L7a
        */
        throw new UnsupportedOperationException("Method not decompiled: org.anddev.andengine.f.f.f.f():void");
    }

    private boolean g() {
        if (this.b) {
            return false;
        }
        if (this.c || !this.d) {
            return true;
        }
        return this.e <= 0 || this.f <= 0 || !(this.h || this.g == 1);
    }

    public void a(int i) {
        if (i < 0 || i > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        synchronized (this) {
            this.g = i;
            if (i == 1) {
                notify();
            }
        }
    }

    public void a() {
        synchronized (this) {
            this.d = true;
            notify();
        }
    }

    public void b() {
        synchronized (this) {
            this.d = false;
            notify();
        }
    }

    public void c() {
        synchronized (this) {
            this.c = true;
        }
    }

    public void d() {
        synchronized (this) {
            this.c = false;
            notify();
        }
    }

    public void a(int i, int i2) {
        synchronized (this) {
            this.e = i;
            this.f = i2;
            this.l = true;
            notify();
        }
    }

    public void e() {
        synchronized (this) {
            this.b = true;
            notify();
        }
        try {
            join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private Runnable h() {
        synchronized (this) {
            if (this.j.size() > 0) {
                return this.j.remove(0);
            }
            return null;
        }
    }
}

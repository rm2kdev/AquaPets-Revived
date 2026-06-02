package org.anddev.andengine.f.f;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
class f extends Thread {
    private static final String TAG = "AndEngineGLThread";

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
                } catch (Exception e) {
                    Log.e(TAG, "GL render loop failed", e);
                }
            } catch (Exception e2) {
                Log.e(TAG, "GL thread setup failed", e2);
            }
        } finally {
            semaphore = org.anddev.andengine.f.f.d.f641a;
            semaphore.release();
        }
    }

    /**
     * Main EGL/GL render loop (restored from JADX smali — was throwing
     * UnsupportedOperationException and silently swallowing, causing black screen).
     */
    private void f() {
        this.k = new e(this.f643a);
        this.k.a();
        GL10 gl10 = null;
        boolean needEglContext = true;
        boolean needSurfaceCreate = true;
        boolean needSurfaceChanged = true;

        while (!this.b) {
            boolean lostEglContext = false;
            int width;
            int height;

            synchronized (this) {
                Runnable runnable;
                while ((runnable = h()) != null) {
                    runnable.run();
                }

                if (this.c) {
                    this.k.c();
                    lostEglContext = true;
                }

                while (g()) {
                    if (this.b) {
                        break;
                    }
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
                if (this.b) {
                    break;
                }

                boolean sizeChanged = this.l;
                width = this.e;
                height = this.f;
                this.l = false;
                this.h = false;

                if (!lostEglContext) {
                    boolean tmp = needEglContext;
                    needEglContext = sizeChanged;
                    needSurfaceCreate = tmp;
                }
            }

            if (this.b) {
                break;
            }

            if (lostEglContext) {
                this.k.a();
                needEglContext = true;
                needSurfaceCreate = true;
            }

            if (needEglContext) {
                gl10 = (GL10) this.k.a(this.f643a.getHolder());
                needSurfaceChanged = true;
            }

            if (needSurfaceCreate) {
                this.i.a(gl10, this.k.d);
                needEglContext = false;
            }

            if (needSurfaceChanged) {
                this.i.a(gl10, width, height);
                needSurfaceChanged = false;
            }

            if (width > 0 && height > 0) {
                this.i.a(gl10);
                this.k.b();
            }
        }

        this.k.c();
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

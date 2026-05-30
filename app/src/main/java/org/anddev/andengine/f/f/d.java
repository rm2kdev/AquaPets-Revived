package org.anddev.andengine.f.f;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public class d extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    private static final Semaphore f641a = new Semaphore(1);
    private f b;
    private c c;
    private h d;
    private int e;
    private g f;
    private int g;
    private int h;
    private boolean i;

    public d(Context context) {
        super(context);
        d();
    }

    private void d() {
        SurfaceHolder holder = getHolder();
        holder.addCallback(this);
        holder.setType(2);
        this.e = 1;
    }

    public void a(g gVar) {
        if (this.f != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.f = gVar;
    }

    public void a(c cVar) {
        if (this.f != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
        this.c = cVar;
    }

    public void a(boolean z) {
        a(new k(z));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (this.b != null) {
            this.b.a();
        }
        this.i = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        if (this.b != null) {
            this.b.b();
        }
        this.i = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.b != null) {
            this.b.a(i2, i3);
        }
        this.g = i2;
        this.h = i3;
    }

    public void a() {
        this.b.c();
        this.b.e();
        this.b = null;
    }

    public void b() {
        if (this.c == null) {
            this.c = new k(true);
        }
        this.b = new f(this, this.f);
        this.b.start();
        this.b.a(this.e);
        if (this.i) {
            this.b.a();
        }
        if (this.g > 0 && this.h > 0) {
            this.b.a(this.g, this.h);
        }
        this.b.d();
    }
}

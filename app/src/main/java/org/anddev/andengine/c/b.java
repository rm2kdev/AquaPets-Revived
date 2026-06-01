package org.anddev.andengine.c;

/* loaded from: classes.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    boolean f594a;

    private b() {
        this.f594a = false;
    }

    /* synthetic */ b(b bVar) {
        this();
    }

    public synchronized void a() {
        this.f594a = true;
        notifyAll();
    }

    public synchronized void b() {
        this.f594a = false;
        notifyAll();
    }

    public synchronized void c() {
        while (!this.f594a) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public synchronized void d() {
        while (this.f594a) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

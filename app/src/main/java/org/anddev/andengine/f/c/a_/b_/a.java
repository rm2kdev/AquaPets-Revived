package org.anddev.andengine.f.c.a_.b_;

import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;
import org.anddev.andengine.f.c.f;

/* loaded from: classes.dex */
public class a<T extends org.anddev.andengine.f.c.e_.b, A extends org.anddev.andengine.f.c.a_.a<T>> implements org.anddev.andengine.f.c.a_.a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final A f624a;
    private final ArrayList<org.anddev.andengine.f.c.a_.b_.b<T>> b = new ArrayList<>();

    public a(A a2) {
        this.f624a = a2;
    }

    @Override // org.anddev.andengine.f.c.a
    public int a() {
        return this.f624a.a();
    }

    @Override // org.anddev.andengine.f.c.a
    public int b() {
        return this.f624a.b();
    }

    @Override // org.anddev.andengine.f.c.a
    public boolean c() {
        return this.f624a.c();
    }

    @Override // org.anddev.andengine.f.c.a
    public void a(boolean z) {
        this.f624a.a(z);
    }

    @Override // org.anddev.andengine.f.c.a
    public boolean d() {
        return this.f624a.d();
    }

    @Override // org.anddev.andengine.f.c.a
    public void b(boolean z) {
        this.f624a.b(z);
    }

    @Override // org.anddev.andengine.f.c.a
    public void c(GL10 gl10) {
        this.f624a.c(gl10);
    }

    @Override // org.anddev.andengine.f.c.a
    public void d(GL10 gl10) {
        this.f624a.d(gl10);
    }

    @Override // org.anddev.andengine.f.c.a
    public void e(GL10 gl10) {
        this.f624a.e(gl10);
    }

    @Override // org.anddev.andengine.f.c.a
    public void f(GL10 gl10) {
        this.f624a.f(gl10);
    }

    @Override // org.anddev.andengine.f.c.a
    public f e() {
        return this.f624a.e();
    }

    @Override // org.anddev.andengine.f.c.a_.a
    @Deprecated
    public void a(T t, int i, int i2) {
        this.f624a.a(t, i, i2);
    }

    @Override // org.anddev.andengine.f.c.a_.a
    public void g() {
        this.f624a.g();
        this.b.clear();
    }

    public void a(T t, org.anddev.andengine.g.b<T> bVar) {
        this.b.add(new org.anddev.andengine.f.c.a_.b_.b<>(t, bVar));
    }

    public void a(org.anddev.andengine.f.c.a_.b_.a_.d<T, A> dVar) {
        try {
            dVar.a(this.f624a, this.b);
        } catch (org.anddev.andengine.f.c.a_.b_.a_.e e) {
            throw new RuntimeException(e);
        }
        this.b.clear();
        this.f624a.b(true);
    }

    public int pendingSourceCount() {
        return this.b.size();
    }

    public int packedSourceCount() {
        if (this.f624a instanceof org.anddev.andengine.f.c.a_.c) {
            return ((org.anddev.andengine.f.c.a_.c<?>) this.f624a).packedSourceCount();
        }
        return 0;
    }

    public void clearPackedSources() {
        if (this.f624a instanceof org.anddev.andengine.f.c.a_.c) {
            ((org.anddev.andengine.f.c.a_.c<?>) this.f624a).clearPackedSources();
        }
    }
}

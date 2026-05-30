package org.anddev.andengine.f.c.a.b;

import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;
import org.anddev.andengine.f.c.a.a;
import org.anddev.andengine.f.c.a.b.a.d;
import org.anddev.andengine.f.c.e.b;
import org.anddev.andengine.f.c.f;

/* loaded from: classes.dex */
public class a<T extends org.anddev.andengine.f.c.e.b, A extends org.anddev.andengine.f.c.a.a<T>> implements org.anddev.andengine.f.c.a.a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final A f624a;
    private final ArrayList<b<T>> b = new ArrayList<>();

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

    @Override // org.anddev.andengine.f.c.a.a
    @Deprecated
    public void a(T t, int i, int i2) {
        this.f624a.a(t, i, i2);
    }

    @Override // org.anddev.andengine.f.c.a.a
    public void g() {
        this.f624a.g();
        this.b.clear();
    }

    public void a(T t, org.anddev.andengine.g.b<T> bVar) {
        this.b.add(new b<>(t, bVar));
    }

    public void a(d<T, A> dVar) {
        dVar.a(this.f624a, this.b);
        this.b.clear();
        this.f624a.b(true);
    }
}

package org.anddev.andengine.f.c.e;

/* loaded from: classes.dex */
public abstract class a implements b {

    /* renamed from: a, reason: collision with root package name */
    protected int f636a;
    protected int b;

    public a(int i, int i2) {
        this.f636a = i;
        this.b = i2;
    }

    @Override // org.anddev.andengine.f.c.e.b
    public int c() {
        return this.f636a;
    }

    @Override // org.anddev.andengine.f.c.e.b
    public int d() {
        return this.b;
    }

    @Override // org.anddev.andengine.f.c.e.b
    public void a(int i) {
        this.f636a = i;
    }

    @Override // org.anddev.andengine.f.c.e.b
    public void b(int i) {
        this.b = i;
    }

    public String toString() {
        return String.valueOf(getClass().getSimpleName()) + "( " + a() + "x" + b() + " @ " + this.f636a + "/" + this.b + " )";
    }
}

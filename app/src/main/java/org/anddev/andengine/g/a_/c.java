package org.anddev.andengine.g.a_;

/* loaded from: classes.dex */
public abstract class c<T> implements e<T> {
    protected boolean b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f648a = true;
    private final org.anddev.andengine.g.h<f<T>> c = new org.anddev.andengine.g.h<>(2);

    public c(f<T> fVar) {
        a(fVar);
    }

    @Override // org.anddev.andengine.g.a_.e
    public boolean c() {
        return this.b;
    }

    @Override // org.anddev.andengine.g.a_.e
    public final boolean d() {
        return this.f648a;
    }

    @Override // org.anddev.andengine.g.a_.e
    public void a(f<T> fVar) {
        if (fVar != null) {
            this.c.add(fVar);
        }
    }

    protected void b(T t) {
        org.anddev.andengine.g.h<f<T>> hVar = this.c;
        for (int size = hVar.size() - 1; size >= 0; size--) {
            hVar.get(size).b(this, t);
        }
    }

    protected void c(T t) {
        org.anddev.andengine.g.h<f<T>> hVar = this.c;
        for (int size = hVar.size() - 1; size >= 0; size--) {
            hVar.get(size).a(this, t);
        }
    }
}

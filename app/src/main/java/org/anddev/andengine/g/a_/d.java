package org.anddev.andengine.g.a_;

/* loaded from: classes.dex */
public abstract class d<T> extends b<T> {
    protected final org.anddev.andengine.g.a_.a_.f c;
    private final float e;
    private final float f;

    protected abstract void a(T t, float f);

    protected abstract void a(T t, float f, float f2);

    public d(float f, float f2, float f3, f<T> fVar, org.anddev.andengine.g.a_.a_.f fVar2) {
        super(f, fVar);
        this.e = f2;
        this.f = f3 - f2;
        this.c = fVar2;
    }

    @Override // org.anddev.andengine.g.a_.b
    protected void a(T t) {
        a((d<T>) t, this.e);
    }

    @Override // org.anddev.andengine.g.a_.b
    protected void a(float f, T t) {
        float a2 = this.c.a(a(), this.f647a);
        a(t, a2, this.e + (this.f * a2));
    }
}

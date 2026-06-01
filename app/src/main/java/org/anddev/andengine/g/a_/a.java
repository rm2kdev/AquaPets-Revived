package org.anddev.andengine.g.a_;

/* loaded from: classes.dex */
public abstract class a<T> extends d<T> {
    private final float e;
    private final float f;

    protected abstract void a(T t, float f, float f2, float f3);

    protected abstract void b(T t, float f, float f2);

    public a(float f, float f2, float f3, float f4, float f5, f<T> fVar, org.anddev.andengine.g.a_.a_.f fVar2) {
        super(f, f2, f3, fVar, fVar2);
        this.e = f4;
        this.f = f5 - f4;
    }

    @Override // org.anddev.andengine.g.a_.d
    protected void a(T t, float f) {
        b(t, f, this.e);
    }

    @Override // org.anddev.andengine.g.a_.d
    protected void a(T t, float f, float f2) {
        a(t, f, f2, this.e + (this.f * f));
    }
}

package org.anddev.andengine.g.a_;

/* loaded from: classes.dex */
public abstract class b<T> extends c<T> {

    /* renamed from: a, reason: collision with root package name */
    protected final float f647a;
    private float c;

    protected abstract void a(float f, T t);

    protected abstract void a(T t);

    public b(float f, f<T> fVar) {
        super(fVar);
        this.f647a = f;
    }

    public float a() {
        return this.c;
    }

    @Override // org.anddev.andengine.g.a_.e
    public float b() {
        return this.f647a;
    }

    @Override // org.anddev.andengine.g.a_.e
    public final float b(float f, T t) {
        if (this.b) {
            return 0.0f;
        }
        if (this.c == 0.0f) {
            a((b<T>) t);
            b(t);
        }
        if (this.c + f >= this.f647a) {
            f = this.f647a - this.c;
        }
        this.c += f;
        a(f, t);
        if (this.f647a != -1.0f && this.c >= this.f647a) {
            this.c = this.f647a;
            this.b = true;
            c(t);
            return f;
        }
        return f;
    }
}

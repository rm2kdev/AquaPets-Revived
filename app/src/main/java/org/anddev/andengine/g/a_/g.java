package org.anddev.andengine.g.a_;

/* loaded from: classes.dex */
public class g<T> extends org.anddev.andengine.g.h<e<T>> implements org.anddev.andengine.c.b_.a {

    /* renamed from: a, reason: collision with root package name */
    private final T f649a;

    public g(T t, int i) {
        super(i);
        this.f649a = t;
    }

    @Override // org.anddev.andengine.c.b_.a
    public void a_(float f) {
        int size = size();
        if (size > 0) {
            for (int i = size - 1; i >= 0; i--) {
                e<T> eVar = get(i);
                eVar.b(f, this.f649a);
                if (eVar.c() && eVar.d()) {
                    remove(i);
                }
            }
        }
    }
}

package org.anddev.andengine.f.c.a_.b_;

/* loaded from: classes.dex */
public class c {
    public static <T extends org.anddev.andengine.f.c.e_.b, A extends org.anddev.andengine.f.c.a_.a<T>> org.anddev.andengine.f.c.d_.b a(a<T, A> aVar, T t, boolean z) {
        final org.anddev.andengine.f.c.d_.b bVar = new org.anddev.andengine.f.c.d_.b(aVar, 0, 0, t.a(), t.b());
        aVar.a(t, new org.anddev.andengine.g.b<T>() {
            @Override
            public void a(T bVar2) {
                bVar.a(bVar2.c(), bVar2.d());
            }
        });
        bVar.b(z);
        return bVar;
    }

    public static <T extends org.anddev.andengine.f.c.e_.b, A extends org.anddev.andengine.f.c.a_.a<T>> org.anddev.andengine.f.c.d_.c a(a<T, A> aVar, T t, int i, int i2, boolean z) {
        final org.anddev.andengine.f.c.d_.c cVar = new org.anddev.andengine.f.c.d_.c(aVar, 0, 0, t.a(), t.b(), i, i2);
        aVar.a(t, new org.anddev.andengine.g.b<T>() {
            @Override
            public void a(T bVar) {
                cVar.a(bVar.c(), bVar.d());
            }
        });
        cVar.b(z);
        return cVar;
    }
}

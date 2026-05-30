package org.anddev.andengine.f.c.a.b;

/* loaded from: classes.dex */
public class c {
    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends org.anddev.andengine.f.c.e.b, A extends org.anddev.andengine.f.c.a.a<T>> org.anddev.andengine.f.c.d.b a(a<T, A> aVar, T t, boolean z) {
        final org.anddev.andengine.f.c.d.b bVar = new org.anddev.andengine.f.c.d.b(aVar, 0, 0, t.a(), t.b());
        aVar.a(t, new org.anddev.andengine.g.b<T>() { // from class: org.anddev.andengine.f.c.a.b.c.1
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // org.anddev.andengine.g.b
            public void a(org.anddev.andengine.f.c.e.b bVar2) {
                org.anddev.andengine.f.c.d.b.this.a(bVar2.c(), bVar2.d());
            }
        });
        bVar.b(z);
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends org.anddev.andengine.f.c.e.b, A extends org.anddev.andengine.f.c.a.a<T>> org.anddev.andengine.f.c.d.c a(a<T, A> aVar, T t, int i, int i2, boolean z) {
        final org.anddev.andengine.f.c.d.c cVar = new org.anddev.andengine.f.c.d.c(aVar, 0, 0, t.a(), t.b(), i, i2);
        aVar.a(t, new org.anddev.andengine.g.b<T>() { // from class: org.anddev.andengine.f.c.a.b.c.2
            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            @Override // org.anddev.andengine.g.b
            public void a(org.anddev.andengine.f.c.e.b bVar) {
                org.anddev.andengine.f.c.d.c.this.a(bVar.c(), bVar.d());
            }
        });
        cVar.b(z);
        return cVar;
    }
}

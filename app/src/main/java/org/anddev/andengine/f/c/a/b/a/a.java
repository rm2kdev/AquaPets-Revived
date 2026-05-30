package org.anddev.andengine.f.c.a.b.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.anddev.andengine.f.c.a.a;
import org.anddev.andengine.f.c.e.b;

/* loaded from: classes.dex */
public class a<T extends org.anddev.andengine.f.c.e.b, A extends org.anddev.andengine.f.c.a.a<T>> implements d<T, A> {

    /* renamed from: a, reason: collision with root package name */
    private static final Comparator<org.anddev.andengine.f.c.a.b.b<?>> f625a = new Comparator<org.anddev.andengine.f.c.a.b.b<?>>() { // from class: org.anddev.andengine.f.c.a.b.a.a.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(org.anddev.andengine.f.c.a.b.b<?> bVar, org.anddev.andengine.f.c.a.b.b<?> bVar2) {
            int a2 = bVar2.b().a() - bVar.b().a();
            return a2 != 0 ? a2 : bVar2.b().b() - bVar.b().b();
        }
    };
    private final int b;

    public a(int i) {
        this.b = i;
    }

    @Override // org.anddev.andengine.f.c.a.b.a.d
    public void a(A a2, ArrayList<org.anddev.andengine.f.c.a.b.b<T>> arrayList) {
        c cVar;
        int i;
        c cVar2;
        int i2;
        Collections.sort(arrayList, f625a);
        b bVar = new b(new c(0, 0, a2.a(), a2.b()));
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            org.anddev.andengine.f.c.a.b.b<T> bVar2 = arrayList.get(i3);
            T b = bVar2.b();
            b a3 = bVar.a(b, a2.a(), a2.b(), this.b);
            if (a3 == null) {
                throw new e("Could not pack: " + b.toString());
            }
            cVar = a3.c;
            i = cVar.f627a;
            cVar2 = a3.c;
            i2 = cVar2.b;
            a2.a(b, i, i2);
            bVar2.a().a(b);
        }
    }
}

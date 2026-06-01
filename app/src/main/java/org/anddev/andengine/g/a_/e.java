package org.anddev.andengine.g.a_;

import java.util.Comparator;

/* loaded from: classes.dex */
public interface e<T> {
    public static final Comparator<e<?>> d = new Comparator<e<?>>() { // from class: org.anddev.andengine.g.a_.e.1
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e<?> eVar, e<?> eVar2) {
            float b = eVar.b();
            float b2 = eVar2.b();
            if (b < b2) {
                return 1;
            }
            if (b > b2) {
                return -1;
            }
            return 0;
        }
    };

    void a(f<T> fVar);

    float b();

    float b(float f, T t);

    boolean c();

    boolean d();
}

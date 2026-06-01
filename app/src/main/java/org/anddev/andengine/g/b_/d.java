package org.anddev.andengine.g.b_;

import java.util.ArrayList;
import org.anddev.andengine.g.b_.c;

/* loaded from: classes.dex */
public abstract class d<T extends c> implements org.anddev.andengine.c.b_.a {
    private final ArrayList<T> b = new ArrayList<>();

    /* renamed from: a, reason: collision with root package name */
    private final b<T> f652a = (b<T>) new b<T>() { // from class: org.anddev.andengine.g.b_.d.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.anddev.andengine.g.b_.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b() {
            return (T) d.this.c();
        }
    };

    protected abstract void a(T t);

    protected abstract T c();

    @Override // org.anddev.andengine.c.b_.a
    public void a_(float f) {
        ArrayList<T> arrayList = this.b;
        synchronized (arrayList) {
            int size = arrayList.size();
            if (size > 0) {
                b<T> bVar = this.f652a;
                for (int i = 0; i < size; i++) {
                    T t = arrayList.get(i);
                    a(t);
                    bVar.c((b<T>) t);
                }
                arrayList.clear();
            }
        }
    }

    public T d() {
        return (T) this.f652a.d();
    }

    public void b(T t) {
        synchronized (this.b) {
            if (t == null) {
                throw new IllegalArgumentException("PoolItem already recycled!");
            }
            if (!this.f652a.d(t)) {
                throw new IllegalArgumentException("PoolItem from another pool!");
            }
            this.b.add(t);
        }
    }
}

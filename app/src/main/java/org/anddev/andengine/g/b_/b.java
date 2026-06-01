package org.anddev.andengine.g.b_;

import org.anddev.andengine.g.b_.c;

/* loaded from: classes.dex */
public abstract class b<T extends c> extends a<T> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.anddev.andengine.g.b_.a
    public synchronized /* bridge */ /* synthetic */ void c(Object obj) {
        c((b<T>) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.anddev.andengine.g.b_.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T c() {
        T t = (T) super.c();
        t.b = this;
        return t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.anddev.andengine.g.b_.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(T t) {
        t.c = false;
        t.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.anddev.andengine.g.b_.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(T t) {
        t.a();
        t.c = true;
    }

    public synchronized void c(T t) {
        if (t.b == null) {
            throw new IllegalArgumentException("PoolItem not assigned to a pool!");
        }
        if (!t.a(this)) {
            throw new IllegalArgumentException("PoolItem from another pool!");
        }
        if (t.b()) {
            throw new IllegalArgumentException("PoolItem already recycled!");
        }
        super.c((b<T>) t);
    }

    public synchronized boolean d(T t) {
        return t.b == this;
    }
}

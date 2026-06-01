package org.anddev.andengine.g.b_;

import java.util.Stack;

/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Stack<T> f651a;
    private int b;
    private final int c;

    protected abstract T b();

    public a() {
        this(0);
    }

    public a(int i) {
        this(i, 1);
    }

    public a(int i, int i2) {
        this.f651a = new Stack<>();
        if (i2 < 0) {
            throw new IllegalArgumentException("pGrowth must be at least 0!");
        }
        this.c = i2;
        if (i > 0) {
            a(i);
        }
    }

    protected void a(T t) {
    }

    protected T c() {
        return b();
    }

    protected void b(T t) {
    }

    public synchronized void a(int i) {
        Stack<T> stack = this.f651a;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            stack.push(c());
        }
    }

    public synchronized T d() {
        T pop;
        if (this.f651a.size() > 0) {
            pop = this.f651a.pop();
        } else {
            if (this.c == 1) {
                pop = c();
            } else {
                a(this.c);
                pop = this.f651a.pop();
            }
            org.anddev.andengine.g.c.b(String.valueOf(getClass().getName()) + "<" + pop.getClass().getSimpleName() + "> was exhausted, with " + this.b + " item not yet recycled. Allocated " + this.c + " more.");
        }
        b(pop);
        this.b++;
        return pop;
    }

    public synchronized void c(T t) {
        if (t == null) {
            throw new IllegalArgumentException("Cannot recycle null item!");
        }
        a((a<T>) t);
        this.f651a.push(t);
        this.b--;
        if (this.b < 0) {
            org.anddev.andengine.g.c.c("More items recycled than obtained!");
        }
    }
}

package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class co {

    /* renamed from: a, reason: collision with root package name */
    protected final Type f544a;
    protected final Class<?> b;

    co(Type type) {
        this.f544a = type;
        this.b = ct.b(type);
    }

    public final Type a() {
        return this.f544a;
    }

    public final Class<?> b() {
        return this.b;
    }

    public final boolean c() {
        return ct.a((Type) this.b);
    }

    public final boolean d() {
        return ch.a(ch.b(this.b));
    }
}

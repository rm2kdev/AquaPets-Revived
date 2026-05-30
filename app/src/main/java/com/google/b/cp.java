package com.google.b;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class cp extends co {
    private final Class<?> c;
    private final Type d;

    cp(Type type) {
        super(type);
        Class<?> cls = this.b;
        while (cls.isArray()) {
            cls = cls.getComponentType();
        }
        this.c = cls;
        this.d = a(this.f544a, this.b);
    }

    private static Type a(Type type, Class<?> cls) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : cls.getComponentType();
    }

    public Type e() {
        return this.d;
    }

    public Class<?> f() {
        return this.c;
    }
}

package com.google.b;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class ap implements GenericArrayType {

    /* renamed from: a, reason: collision with root package name */
    private final Type f506a;

    public ap(Type type) {
        this.f506a = type;
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f506a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GenericArrayType)) {
            return false;
        }
        Type genericComponentType = ((GenericArrayType) obj).getGenericComponentType();
        return this.f506a == null ? genericComponentType == null : this.f506a.equals(genericComponentType);
    }

    public int hashCode() {
        if (this.f506a == null) {
            return 0;
        }
        return this.f506a.hashCode();
    }
}

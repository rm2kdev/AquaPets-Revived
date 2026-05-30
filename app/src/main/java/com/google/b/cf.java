package com.google.b;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* loaded from: classes.dex */
final class cf implements ParameterizedType {

    /* renamed from: a, reason: collision with root package name */
    private final Type f537a;
    private final Type[] b;
    private final Type c;

    public cf(Type type, Type[] typeArr, Type type2) {
        this.f537a = type;
        this.b = typeArr;
        this.c = type2;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f537a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        if (this == parameterizedType) {
            return true;
        }
        Type ownerType = parameterizedType.getOwnerType();
        Type rawType = parameterizedType.getRawType();
        if (this.c != null ? this.c.equals(ownerType) : ownerType == null) {
            if (this.f537a != null ? this.f537a.equals(rawType) : rawType == null) {
                if (Arrays.equals(this.b, parameterizedType.getActualTypeArguments())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.c == null ? 0 : this.c.hashCode()) ^ Arrays.hashCode(this.b)) ^ (this.f537a != null ? this.f537a.hashCode() : 0);
    }
}

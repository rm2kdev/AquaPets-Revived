package com.google.b;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* loaded from: classes.dex */
final class ct {
    static boolean a(Type type) {
        if (type instanceof Class) {
            return ((Class) type).isArray();
        }
        if (type instanceof GenericArrayType) {
            return true;
        }
        return false;
    }

    static Class<?> b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return b(((ParameterizedType) type).getRawType());
        }
        if (type instanceof GenericArrayType) {
            return a(b(((GenericArrayType) type).getGenericComponentType()));
        }
        if (type instanceof WildcardType) {
            return b(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Type '" + type + "' is not a Class, ParameterizedType, or GenericArrayType. Can't extract class.");
    }

    static Class<?> a(Class<?> cls) {
        return Array.newInstance(cls, 0).getClass();
    }
}

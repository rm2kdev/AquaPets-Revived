package com.google.b;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* loaded from: classes.dex */
final class cr {
    public static cp a(Type type) {
        cg.a(ct.a(type));
        return new cp(type);
    }

    public static co a(Field field, Type type) {
        return new co(a(field.getGenericType(), type, ct.b(type)));
    }

    private static Type a(Type type, Type type2, Class<?> cls) {
        Type a2;
        if (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                return new cf(parameterizedType.getRawType(), a(parameterizedType.getActualTypeArguments(), type2, cls), parameterizedType.getOwnerType());
            }
            if (type instanceof GenericArrayType) {
                GenericArrayType genericArrayType = (GenericArrayType) type;
                Type genericComponentType = genericArrayType.getGenericComponentType();
                Type a3 = a(genericComponentType, type2, cls);
                if (!genericComponentType.equals(a3)) {
                    return a3 instanceof Class ? ct.a(ct.b(a3)) : new ap(a3);
                }
                return genericArrayType;
            }
            if (type instanceof TypeVariable) {
                if (type2 instanceof ParameterizedType) {
                    return ((ParameterizedType) type2).getActualTypeArguments()[a(cls.getTypeParameters(), (TypeVariable<?>) type)];
                }
                if (type instanceof TypeVariable) {
                    do {
                        a2 = a(type2, (TypeVariable<?>) type);
                        if (a2 == null) {
                            break;
                        }
                    } while (a2 instanceof TypeVariable);
                    if (a2 != null) {
                        return a2;
                    }
                }
                throw new UnsupportedOperationException("Expecting parameterized type, got " + type2 + ".\n Are you missing the use of TypeToken idiom?\n See http://sites.google.com/site/gson/gson-user-guide#TOC-Serializing-and-Deserializing-Gener");
            }
            if (type instanceof WildcardType) {
                return a(((WildcardType) type).getUpperBounds()[0], type2, cls);
            }
            throw new IllegalArgumentException("Type '" + type + "' is not a Class, ParameterizedType, GenericArrayType or TypeVariable. Can't extract type.");
        }
        return type;
    }

    private static Type a(Type type, TypeVariable<?> typeVariable) {
        Class cls;
        Type[] actualTypeArguments;
        if (type instanceof Class) {
            cls = (Class) type;
        } else {
            if (!(type instanceof ParameterizedType)) {
                return null;
            }
            cls = (Class) ((ParameterizedType) type).getRawType();
        }
        Type genericSuperclass = cls.getGenericSuperclass();
        if ((genericSuperclass instanceof ParameterizedType) && ((ParameterizedType) genericSuperclass).getRawType() == typeVariable.getGenericDeclaration()) {
            int a2 = a((TypeVariable<?>[]) ((Class) ((ParameterizedType) genericSuperclass).getRawType()).getTypeParameters(), typeVariable);
            if (type instanceof Class) {
                actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            } else {
                if (!(type instanceof ParameterizedType)) {
                    return null;
                }
                actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            }
            return actualTypeArguments[a2];
        }
        return genericSuperclass != null ? a(genericSuperclass, typeVariable) : null;
    }

    private static Type[] a(Type[] typeArr, Type type, Class<?> cls) {
        cg.a(typeArr);
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            typeArr2[i] = a(typeArr[i], type, cls);
        }
        return typeArr2;
    }

    private static int a(TypeVariable<?>[] typeVariableArr, TypeVariable<?> typeVariable) {
        for (int i = 0; i < typeVariableArr.length; i++) {
            if (typeVariable.equals(typeVariableArr[i])) {
                return i;
            }
        }
        throw new IllegalStateException("How can the type variable not be present in the class declaration!");
    }
}

package com.google.b;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes.dex */
final class cs {

    /* renamed from: a, reason: collision with root package name */
    private final Type f546a;
    private final Type b;

    public cs(Type type) {
        if ((type instanceof Class) && Properties.class.isAssignableFrom((Class) type)) {
            this.f546a = String.class;
            this.b = String.class;
        } else {
            if (type instanceof ParameterizedType) {
                cg.a(Map.class.isAssignableFrom(new co(type).b()));
                ParameterizedType parameterizedType = (ParameterizedType) type;
                this.f546a = parameterizedType.getActualTypeArguments()[0];
                this.b = parameterizedType.getActualTypeArguments()[1];
                return;
            }
            throw new IllegalArgumentException("Map objects need to be parameterized unless you use a custom serializer. Use the com.google.gson.reflect.TypeToken to extract the ParameterizedType.");
        }
    }

    public Type a() {
        return this.f546a;
    }

    public Type b() {
        return this.b;
    }
}

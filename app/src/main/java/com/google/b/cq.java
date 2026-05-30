package com.google.b;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;

/* loaded from: classes.dex */
final class cq {

    /* renamed from: a, reason: collision with root package name */
    private final ParameterizedType f545a;

    public cq(Type type) {
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalArgumentException("Collection objects need to be parameterized unless you use a custom serializer. Use the com.google.gson.reflect.TypeToken to extract the ParameterizedType.");
        }
        cg.a(Collection.class.isAssignableFrom(new co(type).b()));
        this.f545a = (ParameterizedType) type;
    }

    public Type a() {
        return this.f545a.getActualTypeArguments()[0];
    }
}

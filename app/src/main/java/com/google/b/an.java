package com.google.b;

import com.flurry.org.codehaus.jackson.util.BufferRecycler;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class an {

    /* renamed from: a, reason: collision with root package name */
    private static final b<cd<Class<?>, String>, Collection<Annotation>> f505a = new bt(f());
    private final Class<?> b;
    private final Field c;
    private final Class<?> d;
    private final boolean e;
    private final int f;
    private final String g;
    private Type h;
    private Collection<Annotation> i;

    an(Class<?> cls, Field field) {
        cg.a(cls);
        this.b = cls;
        this.g = field.getName();
        this.d = field.getType();
        this.e = field.isSynthetic();
        this.f = field.getModifiers();
        this.c = field;
    }

    private static int f() {
        try {
            return Integer.parseInt(System.getProperty("com.google.gson.annotation_cache_size_hint", String.valueOf(BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN)));
        } catch (NumberFormatException e) {
            return BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN;
        }
    }

    public String a() {
        return this.g;
    }

    public Type b() {
        if (this.h == null) {
            this.h = this.c.getGenericType();
        }
        return this.h;
    }

    public Class<?> c() {
        return this.d;
    }

    public <T extends Annotation> T a(Class<T> cls) {
        return (T) a(d(), (Class) cls);
    }

    public Collection<Annotation> d() {
        if (this.i == null) {
            cd<Class<?>, String> cdVar = new cd<>(this.b, this.g);
            this.i = f505a.a(cdVar);
            if (this.i == null) {
                this.i = Collections.unmodifiableCollection(Arrays.asList(this.c.getAnnotations()));
                f505a.a(cdVar, this.i);
            }
        }
        return this.i;
    }

    public boolean a(int i) {
        return (this.f & i) != 0;
    }

    void a(Object obj, Object obj2) {
        this.c.set(obj, obj2);
    }

    Object a(Object obj) {
        return this.c.get(obj);
    }

    boolean e() {
        return this.e;
    }

    private static <T extends Annotation> T a(Collection<Annotation> collection, Class<T> cls) {
        Iterator<Annotation> it = collection.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (t.annotationType() == cls) {
                return t;
            }
        }
        return null;
    }
}

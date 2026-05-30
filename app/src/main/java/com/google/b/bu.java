package com.google.b;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.logging.Logger;

/* loaded from: classes.dex */
final class bu implements by {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f528a = Logger.getLogger(bu.class.getName());
    private final ce<at<?>> b;

    public bu(ce<at<?>> ceVar) {
        this.b = ceVar;
    }

    @Override // com.google.b.by
    public <T> T a(Type type) {
        at<?> a2 = this.b.a(type);
        return a2 != null ? (T) a2.b(type) : (T) b(type);
    }

    @Override // com.google.b.by
    public Object a(Type type, int i) {
        return Array.newInstance(ct.b(type), i);
    }

    private <T> T b(Type type) {
        try {
            Constructor<T> c = c(type);
            if (c == null) {
                throw new RuntimeException("No-args constructor for " + type + " does not exist. Register an InstanceCreator with Gson for this type to fix this problem.");
            }
            return c.newInstance(new Object[0]);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Register an InstanceCreator with Gson for this type may fix this problem.", e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Register an InstanceCreator with Gson for this type may fix this problem.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Register an InstanceCreator with Gson for this type may fix this problem.", e3);
        }
    }

    private <T> Constructor<T> c(Type type) {
        Constructor[] declaredConstructors = new co(type).b().getDeclaredConstructors();
        AccessibleObject.setAccessible(declaredConstructors, true);
        for (Constructor<T> constructor : declaredConstructors) {
            if (constructor.getParameterTypes().length == 0) {
                return constructor;
            }
        }
        return null;
    }

    public String toString() {
        return this.b.toString();
    }
}

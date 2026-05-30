package com.google.b;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
final class ce<T> {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f536a = Logger.getLogger(ce.class.getName());
    private final Map<Type, T> b = new HashMap();
    private final List<cd<Class<?>, T>> c = new ArrayList();
    private boolean d = true;

    ce() {
    }

    public synchronized void a(Class<?> cls, T t) {
        a(new cd<>(cls, t));
    }

    public synchronized void a(cd<Class<?>, T> cdVar) {
        if (!this.d) {
            throw new IllegalStateException("Attempted to modify an unmodifiable map.");
        }
        int c = c(cdVar.f535a);
        if (c >= 0) {
            f536a.log(Level.WARNING, "Overriding the existing type handler for {0}", cdVar.f535a);
            this.c.remove(c);
        }
        int a2 = a(cdVar.f535a);
        if (a2 >= 0) {
            throw new IllegalArgumentException("The specified type handler for type " + cdVar.f535a + " hides the previously registered type hierarchy handler for " + this.c.get(a2).f535a + ". Gson does not allow this.");
        }
        this.c.add(0, cdVar);
    }

    private int a(Class<?> cls) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            if (cls.isAssignableFrom(this.c.get(size).f535a)) {
                return size;
            }
        }
        return -1;
    }

    public synchronized void a(Type type, T t) {
        if (!this.d) {
            throw new IllegalStateException("Attempted to modify an unmodifiable map.");
        }
        if (b(type)) {
            f536a.log(Level.WARNING, "Overriding the existing type handler for {0}", type);
        }
        this.b.put(type, t);
    }

    public synchronized void a(ce<T> ceVar) {
        if (!this.d) {
            throw new IllegalStateException("Attempted to modify an unmodifiable map.");
        }
        for (Map.Entry<Type, T> entry : ceVar.b.entrySet()) {
            if (!this.b.containsKey(entry.getKey())) {
                a(entry.getKey(), (Type) entry.getValue());
            }
        }
        for (int size = ceVar.c.size() - 1; size >= 0; size--) {
            cd<Class<?>, T> cdVar = ceVar.c.get(size);
            if (c(cdVar.f535a) < 0) {
                a(cdVar);
            }
        }
    }

    public synchronized void b(Type type, T t) {
        if (!this.d) {
            throw new IllegalStateException("Attempted to modify an unmodifiable map.");
        }
        if (!this.b.containsKey(type)) {
            a(type, (Type) t);
        }
    }

    public synchronized void a() {
        this.d = false;
    }

    public synchronized T a(Type type) {
        T t;
        t = this.b.get(type);
        if (t == null) {
            Class<?> b = ct.b(type);
            if (b != type) {
                t = a((Type) b);
            }
            if (t == null) {
                t = b(b);
            }
        }
        return t;
    }

    private T b(Class<?> cls) {
        for (cd<Class<?>, T> cdVar : this.c) {
            if (cdVar.f535a.isAssignableFrom(cls)) {
                return cdVar.b;
            }
        }
        return null;
    }

    public synchronized boolean b(Type type) {
        return this.b.containsKey(type);
    }

    private synchronized int c(Class<?> cls) {
        int i;
        int size = this.c.size() - 1;
        while (true) {
            if (size >= 0) {
                if (cls.equals(this.c.get(size).f535a)) {
                    i = size;
                    break;
                }
                size--;
            } else {
                i = -1;
                break;
            }
        }
        return i;
    }

    public synchronized ce<T> b() {
        ce<T> ceVar;
        ceVar = new ce<>();
        for (Map.Entry<Type, T> entry : this.b.entrySet()) {
            ceVar.a(entry.getKey(), (Type) entry.getValue());
        }
        Iterator<cd<Class<?>, T>> it = this.c.iterator();
        while (it.hasNext()) {
            ceVar.a(it.next());
        }
        return ceVar;
    }

    public String toString() {
        boolean z;
        boolean z2 = true;
        StringBuilder sb = new StringBuilder("{mapForTypeHierarchy:{");
        boolean z3 = true;
        for (cd<Class<?>, T> cdVar : this.c) {
            if (z3) {
                z = false;
            } else {
                sb.append(',');
                z = z3;
            }
            sb.append(c((Type) cdVar.f535a)).append(':');
            sb.append(cdVar.b);
            z3 = z;
        }
        sb.append("},map:{");
        for (Map.Entry<Type, T> entry : this.b.entrySet()) {
            if (z2) {
                z2 = false;
            } else {
                sb.append(',');
            }
            sb.append(c(entry.getKey())).append(':');
            sb.append(entry.getValue());
        }
        sb.append("}");
        return sb.toString();
    }

    private String c(Type type) {
        return ct.b(type).getSimpleName();
    }
}

package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class cc {

    /* renamed from: a, reason: collision with root package name */
    final Type f534a;
    private Object b;
    private final boolean c;

    cc(Object obj, Type type, boolean z) {
        this.b = obj;
        this.f534a = type;
        this.c = z;
    }

    Object a() {
        return this.b;
    }

    void a(Object obj) {
        this.b = obj;
    }

    Type b() {
        return this.f534a;
    }

    public String toString() {
        return String.format("preserveType: %b, type: %s, obj: %s", Boolean.valueOf(this.c), this.f534a, this.b);
    }

    <HANDLER> cd<HANDLER, cc> a(ce<HANDLER> ceVar) {
        if (!this.c && this.b != null) {
            cc c = c();
            HANDLER a2 = ceVar.a(c.f534a);
            if (a2 != null) {
                return new cd<>(a2, c);
            }
        }
        HANDLER a3 = ceVar.a(this.f534a);
        if (a3 == null) {
            return null;
        }
        return new cd<>(a3, this);
    }

    cc c() {
        Type a2;
        return (this.c || this.b == null || (a2 = a(this.f534a, this.b.getClass())) == this.f534a) ? this : new cc(this.b, a2, this.c);
    }

    static Type a(Type type, Class<?> cls) {
        if (type instanceof Class) {
            if (((Class) type).isAssignableFrom(cls)) {
                type = cls;
            }
            return type == Object.class ? cls : type;
        }
        return type;
    }

    public int hashCode() {
        if (this.b == null) {
            return 31;
        }
        return this.b.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        cc ccVar = (cc) obj;
        if (this.b == null) {
            if (ccVar.b != null) {
                return false;
            }
        } else if (this.b != ccVar.b) {
            return false;
        }
        if (this.f534a == null) {
            if (ccVar.f534a != null) {
                return false;
            }
        } else if (!this.f534a.equals(ccVar.f534a)) {
            return false;
        }
        return this.c == ccVar.c;
    }
}

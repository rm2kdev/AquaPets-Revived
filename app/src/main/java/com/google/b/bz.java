package com.google.b;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class bz {

    /* renamed from: a, reason: collision with root package name */
    private final ak f531a;
    private final cc b;

    bz(cc ccVar, ak akVar) {
        cg.a(akVar);
        this.b = ccVar;
        this.f531a = akVar;
    }

    public void a(ca caVar) {
        co coVar = new co(this.b.f534a);
        if (!this.f531a.a(coVar.b()) && !caVar.c(this.b)) {
            Object a2 = this.b.a();
            Object b = a2 == null ? caVar.b() : a2;
            if (b != null) {
                this.b.a(b);
                caVar.a(this.b);
                try {
                    if (coVar.c()) {
                        caVar.a(b, this.b.f534a);
                    } else if (coVar.a() == Object.class && a(b)) {
                        caVar.b(b);
                        caVar.b();
                    } else {
                        caVar.a(b);
                        for (Class<?> b2 = new co(this.b.c().f534a).b(); b2 != null && !b2.equals(Object.class); b2 = b2.getSuperclass()) {
                            if (!b2.isSynthetic()) {
                                a(b, b2, caVar);
                            }
                        }
                    }
                } finally {
                    caVar.b(this.b);
                }
            }
        }
    }

    private boolean a(Object obj) {
        Class<?> cls = obj.getClass();
        return cls == Object.class || cls == String.class || ch.c(cls).isPrimitive();
    }

    private void a(Object obj, Class<?> cls, ca caVar) {
        Field[] declaredFields = cls.getDeclaredFields();
        AccessibleObject.setAccessible(declaredFields, true);
        for (Field field : declaredFields) {
            an anVar = new an(cls, field);
            if (!this.f531a.a(anVar) && !this.f531a.a(anVar.c())) {
                co a2 = cr.a(field, this.b.f534a);
                Type a3 = a2.a();
                if (!caVar.c(anVar, a3, obj)) {
                    if (a2.c()) {
                        caVar.a(anVar, a3, obj);
                    } else {
                        caVar.b(anVar, a3, obj);
                    }
                }
            }
        }
    }
}

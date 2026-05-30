package com.google.b;

import java.lang.reflect.Array;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class aw<T> extends az<T> {
    aw(av avVar, Type type, cb cbVar, by byVar, ce<ba<?>> ceVar, ax axVar) {
        super(avVar, type, cbVar, byVar, ceVar, axVar);
    }

    @Override // com.google.b.az
    protected T a() {
        co coVar = new co(this.f);
        if (!this.e.o()) {
            throw new bi("Expecting array found: " + this.e);
        }
        av t = this.e.t();
        if (!coVar.c()) {
            return (T) this.b.a(coVar.b());
        }
        return (T) this.b.a(cr.a(this.f).e(), t.a());
    }

    @Override // com.google.b.ca
    public void a(Object obj, Type type) {
        Object obj2;
        if (!this.e.o()) {
            throw new bi("Expecting array found: " + this.e);
        }
        av t = this.e.t();
        cp a2 = cr.a(type);
        for (int i = 0; i < t.a(); i++) {
            bc a3 = t.a(i);
            if (a3 == null || a3.r()) {
                obj2 = null;
            } else if (a3 instanceof bg) {
                obj2 = a(a2.f(), a3);
            } else if (a3 instanceof av) {
                obj2 = a(a2.e(), a3.t());
            } else if (a3 instanceof bj) {
                obj2 = a(a2.f(), a3.u());
            } else {
                throw new IllegalStateException();
            }
            Array.set(obj, i, obj2);
        }
    }

    @Override // com.google.b.ca
    public void a(Object obj) {
        throw new bi("Expecting array but found object: " + obj);
    }

    @Override // com.google.b.ca
    public void a(an anVar, Type type, Object obj) {
        throw new bi("Expecting array but found array field " + anVar.a() + ": " + obj);
    }

    @Override // com.google.b.ca
    public void b(an anVar, Type type, Object obj) {
        throw new bi("Expecting array but found object field " + anVar.a() + ": " + obj);
    }

    @Override // com.google.b.ca
    public boolean c(an anVar, Type type, Object obj) {
        throw new bi("Expecting array but found field " + anVar.a() + ": " + obj);
    }

    @Override // com.google.b.ca
    public void b(Object obj) {
        throw new bi("Type information is unavailable, and the target is not a primitive: " + this.e);
    }
}

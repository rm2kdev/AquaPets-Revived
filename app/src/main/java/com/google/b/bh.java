package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class bh<T> extends az<T> {
    bh(bc bcVar, Type type, cb cbVar, by byVar, ce<ba<?>> ceVar, ax axVar) {
        super(bcVar, type, cbVar, byVar, ceVar, axVar);
    }

    @Override // com.google.b.az
    protected T a() {
        return (T) this.b.a(this.f);
    }

    @Override // com.google.b.ca
    public void a(Object obj) {
    }

    @Override // com.google.b.ca
    public void a(Object obj, Type type) {
        throw new bi("Expecting object but found array: " + obj);
    }

    @Override // com.google.b.ca
    public void b(an anVar, Type type, Object obj) {
        try {
            if (!this.e.p()) {
                throw new bi("Expecting object found: " + this.e);
            }
            bc a2 = this.e.s().a(a(anVar));
            if (a2 != null) {
                anVar.a(obj, a(type, a2));
            } else {
                anVar.a(obj, (Object) null);
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.google.b.ca
    public void a(an anVar, Type type, Object obj) {
        try {
            if (!this.e.p()) {
                throw new bi("Expecting object found: " + this.e);
            }
            av avVar = (av) this.e.s().a(a(anVar));
            if (avVar != null) {
                anVar.a(obj, a(type, avVar));
            } else {
                anVar.a(obj, (Object) null);
            }
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    private String a(an anVar) {
        return this.f511a.a().a(anVar);
    }

    @Override // com.google.b.ca
    public boolean c(an anVar, Type type, Object obj) {
        try {
            String a2 = a(anVar);
            if (!this.e.p()) {
                throw new bi("Expecting object found: " + this.e);
            }
            bc a3 = this.e.s().a(a2);
            co coVar = new co(type);
            if (a3 == null) {
                return true;
            }
            if (a3.r()) {
                if (coVar.d()) {
                    return true;
                }
                anVar.a(obj, (Object) null);
                return true;
            }
            cd<ba<?>, cc> a4 = new cc(null, type, false).a((ce) this.c);
            if (a4 == null) {
                return false;
            }
            Object a5 = a(a3, a4);
            if (a5 == null && coVar.d()) {
                return true;
            }
            anVar.a(obj, a5);
            return true;
        } catch (IllegalAccessException e) {
            throw new RuntimeException();
        }
    }

    @Override // com.google.b.ca
    public void b(Object obj) {
        if (!this.e.q()) {
            throw new bi("Type information is unavailable, and the target object is not a primitive: " + this.e);
        }
        this.d = (T) this.e.u().n();
    }
}

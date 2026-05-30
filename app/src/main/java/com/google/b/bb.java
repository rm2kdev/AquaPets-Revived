package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class bb<T> implements ba<T> {

    /* renamed from: a, reason: collision with root package name */
    private final ba<T> f518a;

    bb(ba<T> baVar) {
        cg.a(baVar);
        this.f518a = baVar;
    }

    @Override // com.google.b.ba
    public T b(bc bcVar, Type type, ax axVar) {
        try {
            return this.f518a.b(bcVar, type, axVar);
        } catch (bi e) {
            throw e;
        } catch (Exception e2) {
            throw new bi("The JsonDeserializer " + this.f518a + " failed to deserialized json object " + bcVar + " given the type " + type, e2);
        }
    }

    public String toString() {
        return this.f518a.toString();
    }
}

package com.google.b;

import java.lang.Enum;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
class q<T extends Enum<T>> implements ba<T>, bn<T> {
    private q() {
    }

    @Override // com.google.b.bn
    public bc a(T t, Type type, bk bkVar) {
        return new bj(t.name());
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T b(bc bcVar, Type type, ax axVar) {
        return (T) Enum.valueOf((Class) type, bcVar.c());
    }

    public String toString() {
        return q.class.getSimpleName();
    }
}

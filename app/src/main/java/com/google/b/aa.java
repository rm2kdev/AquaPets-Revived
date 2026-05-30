package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class aa implements ba<Number>, bn<Number> {
    private aa() {
    }

    @Override // com.google.b.bn
    public bc a(Number number, Type type, bk bkVar) {
        return new bj(number);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Number b(bc bcVar, Type type, ax axVar) {
        return bcVar.b();
    }

    public String toString() {
        return aa.class.getSimpleName();
    }
}

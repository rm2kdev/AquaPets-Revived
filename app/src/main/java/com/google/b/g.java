package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class g implements ba<Boolean>, bn<Boolean> {
    private g() {
    }

    @Override // com.google.b.bn
    public bc a(Boolean bool, Type type, bk bkVar) {
        return new bj(bool);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean b(bc bcVar, Type type, ax axVar) {
        return Boolean.valueOf(bcVar.m());
    }

    public String toString() {
        return g.class.getSimpleName();
    }
}

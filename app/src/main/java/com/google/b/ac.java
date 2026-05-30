package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class ac implements ba<Short>, bn<Short> {
    private ac() {
    }

    @Override // com.google.b.bn
    public bc a(Short sh, Type type, bk bkVar) {
        return new bj((Number) sh);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Short b(bc bcVar, Type type, ax axVar) {
        return Short.valueOf(bcVar.l());
    }

    public String toString() {
        return ac.class.getSimpleName();
    }
}

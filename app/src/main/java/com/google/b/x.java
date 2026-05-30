package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class x implements ba<Long> {
    private x() {
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long b(bc bcVar, Type type, ax axVar) {
        return Long.valueOf(bcVar.h());
    }

    public String toString() {
        return x.class.getSimpleName();
    }
}

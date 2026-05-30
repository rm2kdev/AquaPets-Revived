package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class v implements ba<Integer>, bn<Integer> {
    private v() {
    }

    @Override // com.google.b.bn
    public bc a(Integer num, Type type, bk bkVar) {
        return new bj((Number) num);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer b(bc bcVar, Type type, ax axVar) {
        return Integer.valueOf(bcVar.i());
    }

    public String toString() {
        return v.class.getSimpleName();
    }
}

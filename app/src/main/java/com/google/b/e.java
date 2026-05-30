package com.google.b;

import java.lang.reflect.Type;
import java.math.BigDecimal;

/* loaded from: classes.dex */
class e implements ba<BigDecimal>, bn<BigDecimal> {
    private e() {
    }

    @Override // com.google.b.bn
    public bc a(BigDecimal bigDecimal, Type type, bk bkVar) {
        return new bj((Number) bigDecimal);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BigDecimal b(bc bcVar, Type type, ax axVar) {
        return bcVar.e();
    }

    public String toString() {
        return e.class.getSimpleName();
    }
}

package com.google.b;

import java.lang.reflect.Type;
import java.math.BigInteger;

/* loaded from: classes.dex */
class f implements ba<BigInteger>, bn<BigInteger> {
    private f() {
    }

    @Override // com.google.b.bn
    public bc a(BigInteger bigInteger, Type type, bk bkVar) {
        return new bj((Number) bigInteger);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BigInteger b(bc bcVar, Type type, ax axVar) {
        return bcVar.f();
    }

    public String toString() {
        return f.class.getSimpleName();
    }
}

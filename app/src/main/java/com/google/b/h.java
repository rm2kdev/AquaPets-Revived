package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class h implements ba<Byte>, bn<Byte> {
    private h() {
    }

    @Override // com.google.b.bn
    public bc a(Byte b, Type type, bk bkVar) {
        return new bj((Number) b);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Byte b(bc bcVar, Type type, ax axVar) {
        return Byte.valueOf(bcVar.j());
    }

    public String toString() {
        return h.class.getSimpleName();
    }
}

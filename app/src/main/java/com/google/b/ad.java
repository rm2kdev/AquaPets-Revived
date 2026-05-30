package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class ad implements ba<String>, bn<String> {
    private ad() {
    }

    @Override // com.google.b.bn
    public bc a(String str, Type type, bk bkVar) {
        return new bj(str);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String b(bc bcVar, Type type, ax axVar) {
        return bcVar.c();
    }

    public String toString() {
        return ad.class.getSimpleName();
    }
}

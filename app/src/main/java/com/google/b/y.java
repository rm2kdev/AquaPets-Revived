package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class y implements bn<Long> {

    /* renamed from: a, reason: collision with root package name */
    private final bp f554a;

    private y(bp bpVar) {
        this.f554a = bpVar;
    }

    @Override // com.google.b.bn
    public bc a(Long l, Type type, bk bkVar) {
        return this.f554a.a(l);
    }

    public String toString() {
        return y.class.getSimpleName();
    }
}

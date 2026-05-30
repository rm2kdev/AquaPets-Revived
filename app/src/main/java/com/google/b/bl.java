package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class bl implements bk {

    /* renamed from: a, reason: collision with root package name */
    private final cb f524a;
    private final ce<bn<?>> b;
    private final boolean c;
    private final bv d = new bv();

    bl(cb cbVar, boolean z, ce<bn<?>> ceVar) {
        this.f524a = cbVar;
        this.c = z;
        this.b = ceVar;
    }

    @Override // com.google.b.bk
    public bc a(Object obj, Type type) {
        return a(obj, type, true);
    }

    public bc a(Object obj, Type type, boolean z) {
        bz a2 = this.f524a.a(new cc(obj, type, z));
        bm bmVar = new bm(this.f524a, this.c, this.b, this, this.d);
        a2.a((ca) bmVar);
        return bmVar.a();
    }
}

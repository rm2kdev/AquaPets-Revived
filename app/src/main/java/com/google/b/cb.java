package com.google.b;

/* loaded from: classes.dex */
final class cb {

    /* renamed from: a, reason: collision with root package name */
    private final ak f533a;
    private final ao b;

    public cb(ak akVar, ao aoVar) {
        cg.a(aoVar);
        this.f533a = akVar == null ? new bx() : akVar;
        this.b = aoVar;
    }

    public bz a(cc ccVar) {
        return new bz(ccVar, this.f533a);
    }

    ao a() {
        return this.b;
    }
}

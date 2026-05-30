package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class ay implements ax {

    /* renamed from: a, reason: collision with root package name */
    private final cb f510a;
    private final ce<ba<?>> b;
    private final bu c;

    ay(cb cbVar, ce<ba<?>> ceVar, bu buVar) {
        this.f510a = cbVar;
        this.b = ceVar;
        this.c = buVar;
    }

    by a() {
        return this.c;
    }

    @Override // com.google.b.ax
    public <T> T a(bc bcVar, Type type) {
        if (bcVar == null || bcVar.r()) {
            return null;
        }
        if (bcVar.o()) {
            return (T) a(type, bcVar.t(), this);
        }
        if (bcVar.p()) {
            return (T) a(type, bcVar.s(), this);
        }
        if (bcVar.q()) {
            return (T) a(type, bcVar.u(), this);
        }
        throw new bi("Failed parsing JSON source: " + bcVar + " to Json");
    }

    private <T> T a(Type type, av avVar, ax axVar) {
        aw awVar = new aw(avVar, type, this.f510a, this.c, this.b, axVar);
        this.f510a.a(new cc(null, type, true)).a((ca) awVar);
        return awVar.b();
    }

    private <T> T a(Type type, bg bgVar, ax axVar) {
        bh bhVar = new bh(bgVar, type, this.f510a, this.c, this.b, axVar);
        this.f510a.a(new cc(null, type, true)).a((ca) bhVar);
        return bhVar.b();
    }

    private <T> T a(Type type, bj bjVar, ax axVar) {
        bh bhVar = new bh(bjVar, type, this.f510a, this.c, this.b, axVar);
        this.f510a.a(new cc(bjVar.n(), type, true)).a((ca) bhVar);
        return bhVar.b();
    }
}

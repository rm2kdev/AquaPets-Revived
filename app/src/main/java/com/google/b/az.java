package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
abstract class az<T> implements ca {

    /* renamed from: a, reason: collision with root package name */
    protected final cb f511a;
    protected final by b;
    protected final ce<ba<?>> c;
    protected T d;
    protected final bc e;
    protected final Type f;
    protected final ax g;
    protected boolean h;

    protected abstract T a();

    public az(bc bcVar, Type type, cb cbVar, by byVar, ce<ba<?>> ceVar, ax axVar) {
        cg.a(bcVar);
        this.f = type;
        this.f511a = cbVar;
        this.b = byVar;
        this.c = ceVar;
        this.e = bcVar;
        this.g = axVar;
        this.h = false;
    }

    @Override // com.google.b.ca
    public T b() {
        if (!this.h) {
            this.d = a();
            this.h = true;
        }
        return this.d;
    }

    @Override // com.google.b.ca
    public void a(cc ccVar) {
    }

    @Override // com.google.b.ca
    public void b(cc ccVar) {
    }

    @Override // com.google.b.ca
    public final boolean c(cc ccVar) {
        cd<ba<?>, cc> a2 = ccVar.a((ce) this.c);
        if (a2 == null) {
            return false;
        }
        this.d = (T) a(this.e, a2);
        this.h = true;
        return true;
    }

    protected Object a(bc bcVar, cd<ba<?>, cc> cdVar) {
        if (bcVar == null || bcVar.r()) {
            return null;
        }
        return cdVar.f535a.b(bcVar, cdVar.b.f534a, this.g);
    }

    final Object a(Type type, bc bcVar) {
        return a(type, new bh(bcVar, type, this.f511a, this.b, this.c, this.g));
    }

    final Object a(Type type, av avVar) {
        return a(type, new aw(avVar.t(), type, this.f511a, this.b, this.c, this.g));
    }

    private Object a(Type type, az<?> azVar) {
        this.f511a.a(new cc(null, type, false)).a((ca) azVar);
        return azVar.b();
    }
}

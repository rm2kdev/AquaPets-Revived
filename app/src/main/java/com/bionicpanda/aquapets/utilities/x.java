package com.bionicpanda.aquapets.utilities;

/* loaded from: classes.dex */
class x {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f364a;

    private x(w wVar) {
        this.f364a = wVar;
    }

    public synchronized void a(w wVar) {
        w wVar2;
        wVar.b = true;
        wVar2 = this.f364a.e;
        if (wVar2 == wVar) {
            this.f364a.e = null;
        }
        notifyAll();
    }

    public synchronized boolean b(w wVar) {
        w wVar2;
        boolean z;
        w wVar3;
        wVar2 = this.f364a.e;
        if (wVar2 != wVar) {
            wVar3 = this.f364a.e;
            z = wVar3 == null;
        }
        this.f364a.e = wVar;
        notifyAll();
        return z;
    }

    public synchronized void c(w wVar) {
        w wVar2;
        wVar2 = this.f364a.e;
        if (wVar2 == wVar) {
            this.f364a.e = null;
        }
        notifyAll();
    }
}

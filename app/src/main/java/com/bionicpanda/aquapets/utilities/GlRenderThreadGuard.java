package com.bionicpanda.aquapets.utilities;

/* loaded from: classes.dex */
class GlRenderThreadGuard {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GlRenderThread f364a;

    private GlRenderThreadGuard(GlRenderThread wVar) {
        this.f364a = wVar;
    }

    public synchronized void a(GlRenderThread wVar) {
        GlRenderThread wVar2;
        wVar.b = true;
        wVar2 = this.f364a.e;
        if (wVar2 == wVar) {
            this.f364a.e = null;
        }
        notifyAll();
    }

    public synchronized boolean b(GlRenderThread wVar) {
        GlRenderThread wVar2;
        boolean z;
        GlRenderThread wVar3;
        wVar2 = this.f364a.e;
        if (wVar2 != wVar) {
            wVar3 = this.f364a.e;
            z = wVar3 == null;
        }
        this.f364a.e = wVar;
        notifyAll();
        return z;
    }

    public synchronized void c(GlRenderThread wVar) {
        GlRenderThread wVar2;
        wVar2 = this.f364a.e;
        if (wVar2 == wVar) {
            this.f364a.e = null;
        }
        notifyAll();
    }
}

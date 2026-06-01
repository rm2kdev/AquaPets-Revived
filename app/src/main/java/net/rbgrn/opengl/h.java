package net.rbgrn.opengl;

/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f583a;

    private h(g gVar) {
        this.f583a = gVar;
    }

    /* synthetic */ h(g gVar, h hVar) {
        this(gVar);
    }

    public synchronized void a(g gVar) {
        g gVar2;
        gVar.b = true;
        gVar2 = this.f583a.d;
        if (gVar2 == gVar) {
            this.f583a.d = null;
        }
        notifyAll();
    }

    public synchronized boolean b(g gVar) {
        g gVar2;
        boolean z;
        g gVar3;
        gVar2 = this.f583a.d;
        if (gVar2 != gVar) {
            gVar3 = this.f583a.d;
            z = gVar3 == null;
        } else {
            z = true;
        }
        this.f583a.d = gVar;
        notifyAll();
        return z;
    }

    public synchronized void c(g gVar) {
        g gVar2;
        gVar2 = this.f583a.d;
        if (gVar2 == gVar) {
            this.f583a.d = null;
        }
        notifyAll();
    }
}

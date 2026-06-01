package org.anddev.andengine.e.a.a_;

/* loaded from: classes.dex */
class b extends org.anddev.andengine.g.b_.e {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f614a;
    private org.anddev.andengine.e.a.a d;

    b(a aVar) {
        this.f614a = aVar;
    }

    public void a(org.anddev.andengine.e.a.a aVar) {
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar;
        dVar = this.f614a.f612a;
        dVar.a(this.d);
    }

    @Override // org.anddev.andengine.g.b_.c
    protected void a() {
        super.a();
        org.anddev.andengine.e.a.a aVar = this.d;
        aVar.g().recycle();
        aVar.a();
    }
}

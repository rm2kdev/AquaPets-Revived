package com.tinidream.ngage;

/* loaded from: classes.dex */
final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f565a;
    private final /* synthetic */ String b;
    private final /* synthetic */ long c;
    private final /* synthetic */ boolean d;

    j(g gVar, String str, long j, boolean z) {
        this.f565a = gVar;
        this.b = str;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f565a.a(this.b, this.c, this.d);
    }
}

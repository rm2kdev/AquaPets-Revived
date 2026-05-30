package com.flurry.android;

/* loaded from: classes.dex */
final class ak implements Runnable {
    private /* synthetic */ v cC;

    ak(v vVar) {
        this.cC = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        if (v.a(this.cC)) {
            v vVar = this.cC;
            runnable = this.cC.aj;
            vVar.post(runnable);
        }
    }
}

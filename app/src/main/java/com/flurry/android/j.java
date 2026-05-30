package com.flurry.android;

/* loaded from: classes.dex */
final class j implements Runnable {
    private /* synthetic */ cf B;
    private /* synthetic */ h C;

    j(h hVar, cf cfVar) {
        this.C = hVar;
        this.B = cfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.B.canGoBack()) {
            this.B.goBack();
        } else {
            this.C.u.finish();
        }
    }
}

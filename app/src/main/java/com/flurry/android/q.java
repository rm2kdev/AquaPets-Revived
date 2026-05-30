package com.flurry.android;

import java.util.List;

/* loaded from: classes.dex */
final class q implements Runnable {
    private /* synthetic */ String V;
    private /* synthetic */ List W;
    private /* synthetic */ FlurryDataSenderIndex X;

    q(FlurryDataSenderIndex flurryDataSenderIndex, String str, List list) {
        this.X = flurryDataSenderIndex;
        this.V = str;
        this.W = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.X.b(this.V, this.W);
    }
}

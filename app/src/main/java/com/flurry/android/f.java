package com.flurry.android;

/* loaded from: classes.dex */
final class f extends fp {
    private /* synthetic */ boolean t;

    f(boolean z) {
        this.t = z;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        FlurryAgent.an.s().onNetworkStateChanged(this.t);
    }
}

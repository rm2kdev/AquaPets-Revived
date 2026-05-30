package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
final class b extends fp {
    private /* synthetic */ Context j;
    private /* synthetic */ boolean k;
    private /* synthetic */ FlurryAgent l;

    b(FlurryAgent flurryAgent, Context context, boolean z) {
        this.l = flurryAgent;
        this.j = context;
        this.k = z;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        boolean z;
        z = this.l.ax;
        if (!z) {
            this.l.d(this.j);
        }
        FlurryAgent.a(this.l, this.j, this.k);
    }
}

package com.flurry.android;

import android.content.Context;

/* loaded from: classes.dex */
final class d extends fp {
    private /* synthetic */ FlurryAgent l;
    private /* synthetic */ Context n;
    private /* synthetic */ String o;

    d(FlurryAgent flurryAgent, Context context, String str) {
        this.l = flurryAgent;
        this.n = context;
        this.o = str;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        this.l.bg = new ce(this.n, this.o, "150");
    }
}

package com.flurry.android;

/* loaded from: classes.dex */
final class af extends fp {
    private /* synthetic */ c bV;

    af(c cVar) {
        this.bV = cVar;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        FlurryAgent.b(this.bV.l, this.bV.j);
    }
}

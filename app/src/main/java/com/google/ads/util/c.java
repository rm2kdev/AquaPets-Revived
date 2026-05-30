package com.google.ads.util;

import com.google.ads.bm;

/* loaded from: classes.dex */
public class c extends com.google.ads.b.d {
    public c(bm bmVar, com.google.ads.g gVar) {
        super(bmVar, gVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f419a.e.a() != null) {
            return !this.f419a.e.a().b();
        }
        return super.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.f419a.e.a() != null) {
            return !this.f419a.e.a().b();
        }
        return super.canScrollVertically(i);
    }
}

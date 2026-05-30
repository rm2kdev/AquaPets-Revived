package com.flurry.android;

import android.content.Context;
import android.os.Handler;
import java.util.List;

/* loaded from: classes.dex */
final class c extends fp {
    final /* synthetic */ Context j;
    final /* synthetic */ FlurryAgent l;
    private /* synthetic */ boolean m;

    c(FlurryAgent flurryAgent, boolean z, Context context) {
        this.l = flurryAgent;
        this.m = z;
        this.j = context;
    }

    @Override // com.flurry.android.fp
    public final void c() {
        am t;
        List list;
        Handler handler;
        long j;
        t = this.l.t();
        list = this.l.aK;
        list.add(t);
        this.l.w();
        if (!this.m) {
            handler = this.l.ar;
            af afVar = new af(this);
            j = FlurryAgent.ao;
            handler.postDelayed(afVar, j);
        }
        if (FlurryAgent.r()) {
            cy.c("FlurryAgent", "Attempting to persist AdLogs");
            this.l.be.savePersistentAdLogData();
            cy.c("FlurryAgent", "Attempting to persist FreqCap");
            this.l.be.savePersistentFreqCapData();
        }
    }
}

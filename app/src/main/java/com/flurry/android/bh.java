package com.flurry.android;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes.dex */
final class bh implements DialogInterface.OnClickListener {
    private /* synthetic */ gt dn;

    /* renamed from: do, reason: not valid java name */
    private /* synthetic */ int f0do;
    private /* synthetic */ ft dp;

    bh(ft ftVar, gt gtVar, int i) {
        this.dp = ftVar;
        this.dn = gtVar;
        this.f0do = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        gk gkVar;
        gk gkVar2;
        HashMap hashMap = new HashMap();
        hashMap.put("sourceEvent", this.dn.jf);
        this.dp.a("userCanceled", hashMap, this.dp.T, this.dp.S, this.dp.U, this.f0do + 1);
        dialogInterface.dismiss();
        gkVar = this.dp.hN;
        if (gkVar != null && this.dp.bw() == 3) {
            gkVar2 = this.dp.hN;
            gkVar2.start();
        }
    }
}

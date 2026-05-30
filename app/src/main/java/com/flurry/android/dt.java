package com.flurry.android;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes.dex */
final class dt implements DialogInterface.OnShowListener {
    private /* synthetic */ co fC;

    dt(co coVar) {
        this.fC = coVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        dialog = this.fC.dp.hT;
        if (dialog != null) {
            dialog2 = this.fC.dp.hT;
            dialog2.hide();
        }
    }
}

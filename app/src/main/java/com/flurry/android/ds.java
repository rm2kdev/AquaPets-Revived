package com.flurry.android;

import android.content.DialogInterface;
import android.view.View;
import android.webkit.WebChromeClient;

/* loaded from: classes.dex */
final class ds implements DialogInterface.OnDismissListener {
    private /* synthetic */ co fC;

    ds(co coVar) {
        this.fC = coVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        View view;
        WebChromeClient webChromeClient;
        WebChromeClient webChromeClient2;
        view = this.fC.dp.cJ;
        if (view != null) {
            webChromeClient = this.fC.dp.es;
            if (webChromeClient != null) {
                webChromeClient2 = this.fC.dp.es;
                webChromeClient2.onHideCustomView();
            }
        }
    }
}

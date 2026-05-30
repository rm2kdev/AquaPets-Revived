package com.google.ads.util;

import android.view.View;
import android.webkit.WebChromeClient;
import com.google.ads.bm;

/* loaded from: classes.dex */
public class d extends q {
    public d(bm bmVar) {
        super(bmVar);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        customViewCallback.onCustomViewHidden();
    }
}

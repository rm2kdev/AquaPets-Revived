package com.flurry.android;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
final class aq {
    private View cJ;
    private int cK;
    private BasicWebView$BasicWebViewFullScreenTransitionHandler$BasicWebViewFullScreenTransitionCallback cL;
    private FrameLayout cM;
    final /* synthetic */ FlurryFullscreenTakeoverActivity u;

    /* synthetic */ aq(FlurryFullscreenTakeoverActivity flurryFullscreenTakeoverActivity) {
        this(flurryFullscreenTakeoverActivity, (byte) 0);
    }

    private aq(FlurryFullscreenTakeoverActivity flurryFullscreenTakeoverActivity, byte b) {
        this.u = flurryFullscreenTakeoverActivity;
    }

    public final void a(cf cfVar, View view, int i, BasicWebView$BasicWebViewFullScreenTransitionHandler$BasicWebViewFullScreenTransitionCallback basicWebView$BasicWebViewFullScreenTransitionHandler$BasicWebViewFullScreenTransitionCallback) {
        if (this.cJ != null) {
            U();
        }
        this.cJ = view;
        this.cK = this.u.getRequestedOrientation();
        this.cL = basicWebView$BasicWebViewFullScreenTransitionHandler$BasicWebViewFullScreenTransitionCallback;
        this.cM = new FrameLayout(this.u);
        this.cM.setBackgroundColor(-16777216);
        this.cM.addView(this.cJ, new FrameLayout.LayoutParams(-1, -1, 17));
        ((ViewGroup) this.u.getWindow().getDecorView()).addView(this.cM, -1, -1);
        this.u.setRequestedOrientation(i);
    }

    public final void U() {
        if (this.cJ != null) {
            ((ViewGroup) this.u.getWindow().getDecorView()).removeView(this.cM);
            this.cM.removeView(this.cJ);
            if (this.cL != null) {
                this.cL.onBasicWebViewTransitionFromFullScreenFinished();
            }
            this.u.setRequestedOrientation(this.cK);
            this.cL = null;
            this.cM = null;
            this.cJ = null;
        }
    }
}

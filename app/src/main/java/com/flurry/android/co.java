package com.flurry.android;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import com.facebook.widget.PlacePickerFragment;

/* loaded from: classes.dex */
final class co extends WebChromeClient {
    final /* synthetic */ ft dp;

    /* synthetic */ co(ft ftVar) {
        this(ftVar, (byte) 0);
    }

    private co(ft ftVar, byte b) {
        this.dp = ftVar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity;
        Activity activity2;
        activity = this.dp.id;
        if (activity != null) {
            activity2 = this.dp.id;
            onShowCustomView(view, activity2.getRequestedOrientation(), customViewCallback);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        Activity activity;
        View view2;
        Activity activity2;
        Context context;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        View view3;
        Activity activity3;
        FrameLayout frameLayout3;
        Dialog dialog;
        Activity activity4;
        Context context2;
        Context context3;
        Dialog dialog2;
        Dialog dialog3;
        Dialog dialog4;
        Dialog dialog5;
        Dialog dialog6;
        WebChromeClient webChromeClient;
        WebChromeClient webChromeClient2;
        activity = this.dp.id;
        if (activity != null) {
            view2 = this.dp.cJ;
            if (view2 != null) {
                webChromeClient = this.dp.es;
                if (webChromeClient != null) {
                    webChromeClient2 = this.dp.es;
                    webChromeClient2.onHideCustomView();
                    return;
                }
            }
            this.dp.cJ = view;
            ft ftVar = this.dp;
            activity2 = this.dp.id;
            ftVar.cK = activity2.getRequestedOrientation();
            this.dp.hQ = customViewCallback;
            ft ftVar2 = this.dp;
            context = this.dp.Q;
            ftVar2.cM = new FrameLayout(context);
            frameLayout = this.dp.cM;
            frameLayout.setBackgroundColor(-16777216);
            frameLayout2 = this.dp.cM;
            view3 = this.dp.cJ;
            frameLayout2.addView(view3, new FrameLayout.LayoutParams(-1, -1, 17));
            activity3 = this.dp.id;
            ViewGroup viewGroup = (ViewGroup) activity3.getWindow().getDecorView();
            frameLayout3 = this.dp.cM;
            viewGroup.addView(frameLayout3, -1, -1);
            dialog = this.dp.hR;
            if (dialog == null) {
                ft ftVar3 = this.dp;
                context3 = this.dp.Q;
                ftVar3.hR = new dv(this, context3, R.style.Theme.Translucent.NoTitleBar.Fullscreen);
                dialog2 = this.dp.hR;
                dialog2.getWindow().setType(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
                dialog3 = this.dp.hR;
                dialog3.setOnShowListener(new dt(this));
                dialog4 = this.dp.hR;
                dialog4.setOnDismissListener(new ds(this));
                dialog5 = this.dp.hR;
                dialog5.setCancelable(true);
                dialog6 = this.dp.hR;
                dialog6.show();
            }
            activity4 = this.dp.id;
            fd.a(activity4, i, true);
            FlurryAds flurryAds = this.dp.R;
            context2 = this.dp.Q;
            flurryAds.onOpenFullScreen(context2, this.dp.T.getAdSpace().toString());
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        Activity activity;
        View view;
        Dialog dialog;
        Activity activity2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        View view2;
        Dialog dialog2;
        Activity activity3;
        int i;
        WebChromeClient.CustomViewCallback customViewCallback;
        Context context;
        Dialog dialog3;
        Dialog dialog4;
        Dialog dialog5;
        Dialog dialog6;
        Dialog dialog7;
        activity = this.dp.id;
        if (activity != null) {
            view = this.dp.cJ;
            if (view != null) {
                dialog = this.dp.hT;
                if (dialog != null) {
                    dialog7 = this.dp.hT;
                    dialog7.show();
                }
                activity2 = this.dp.id;
                ViewGroup viewGroup = (ViewGroup) activity2.getWindow().getDecorView();
                frameLayout = this.dp.cM;
                viewGroup.removeView(frameLayout);
                frameLayout2 = this.dp.cM;
                view2 = this.dp.cJ;
                frameLayout2.removeView(view2);
                dialog2 = this.dp.hR;
                if (dialog2 != null) {
                    dialog3 = this.dp.hR;
                    if (dialog3.isShowing()) {
                        dialog4 = this.dp.hR;
                        dialog4.hide();
                        dialog5 = this.dp.hR;
                        dialog5.setOnDismissListener(null);
                        dialog6 = this.dp.hR;
                        dialog6.dismiss();
                    }
                }
                this.dp.hR = null;
                activity3 = this.dp.id;
                i = this.dp.cK;
                fd.a(activity3, i);
                customViewCallback = this.dp.hQ;
                customViewCallback.onCustomViewHidden();
                this.dp.hQ = null;
                this.dp.cM = null;
                this.dp.cJ = null;
                FlurryAds flurryAds = this.dp.R;
                context = this.dp.Q;
                flurryAds.onCloseFullScreen(context, this.dp.T.getAdSpace().toString());
            }
        }
    }
}

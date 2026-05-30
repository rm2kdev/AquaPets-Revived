package com.flurry.android;

import android.widget.VideoView;

/* loaded from: classes.dex */
final class h {
    final /* synthetic */ FlurryFullscreenTakeoverActivity u;

    /* synthetic */ h(FlurryFullscreenTakeoverActivity flurryFullscreenTakeoverActivity) {
        this(flurryFullscreenTakeoverActivity, (byte) 0);
    }

    private h(FlurryFullscreenTakeoverActivity flurryFullscreenTakeoverActivity, byte b) {
        this.u = flurryFullscreenTakeoverActivity;
    }

    public final boolean a(cf cfVar, String str, boolean z) {
        boolean t;
        String str2;
        VideoView videoView;
        VideoView videoView2;
        t = FlurryFullscreenTakeoverActivity.t(str);
        if (t) {
            this.u.fv = new VideoView(this.u);
            videoView = this.u.fv;
            videoView.setFocusable(true);
            videoView2 = this.u.fv;
            videoView2.setFocusableInTouchMode(true);
            this.u.fw = z;
            this.u.u(str);
        } else {
            if (!FlurryFullscreenTakeoverActivity.b(this.u, str)) {
                return false;
            }
            if (!z) {
                z = FlurryFullscreenTakeoverActivity.a(this.u, str, cfVar.getUrl());
            }
            FlurryAds flurryAds = FlurryAds.getInstance();
            FlurryFullscreenTakeoverActivity flurryFullscreenTakeoverActivity = this.u;
            str2 = this.u.dq;
            flurryAds.d(flurryFullscreenTakeoverActivity, str, str2);
            if (z) {
                cfVar.post(new j(this, cfVar));
            }
        }
        return true;
    }
}

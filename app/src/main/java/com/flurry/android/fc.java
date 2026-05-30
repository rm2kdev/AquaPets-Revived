package com.flurry.android;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.widget.LinearLayout;
import com.mobclix.android.sdk.MobclixIABRectangleMAdView;
import com.mobclix.android.sdk.MobclixMMABannerXLAdView;

/* loaded from: classes.dex */
class fc extends AdNetworkView {
    private static final String p = fc.class.getSimpleName();

    fc(Context context, FlurryAds flurryAds, cw cwVar, AdCreative adCreative) {
        super(context, flurryAds, cwVar, adCreative);
        setFocusable(true);
    }

    @Override // com.flurry.android.p
    public void initLayout(Context context) {
        MobclixMMABannerXLAdView mobclixMMABannerXLAdView;
        int i;
        int i2 = 320;
        int height = getAdCreative().getHeight();
        int width = getAdCreative().getWidth();
        if (width >= 320 && height >= 50) {
            Log.d(p, "Determined Mobclix AdSize as BANNER");
            mobclixMMABannerXLAdView = new MobclixMMABannerXLAdView((Activity) context);
        } else if (width < 300 || height < 250) {
            Log.d(p, "Could not find Mobclix AdSize that matches size");
            mobclixMMABannerXLAdView = null;
        } else {
            Log.d(p, "Determined Mobclix AdSize as IAB_RECT");
            mobclixMMABannerXLAdView = new MobclixIABRectangleMAdView((Activity) context);
        }
        mobclixMMABannerXLAdView.addMobclixAdViewListener(new as(this));
        if (mobclixMMABannerXLAdView instanceof MobclixMMABannerXLAdView) {
        }
        if (mobclixMMABannerXLAdView instanceof MobclixIABRectangleMAdView) {
            i = 250;
        } else {
            i2 = 300;
            i = 50;
        }
        float f = getResources().getDisplayMetrics().density;
        mobclixMMABannerXLAdView.setLayoutParams(new LinearLayout.LayoutParams((int) ((i2 * f) + 0.5f), (int) ((i * f) + 0.5f)));
        setGravity(17);
        addView(mobclixMMABannerXLAdView);
        mobclixMMABannerXLAdView.setRefreshTime(-1L);
    }
}

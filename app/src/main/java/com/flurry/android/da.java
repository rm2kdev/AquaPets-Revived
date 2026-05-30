package com.flurry.android;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class da extends ff {
    da() {
    }

    @Override // com.flurry.android.ff
    protected final String O() {
        return "InMobi";
    }

    @Override // com.flurry.android.ff
    protected final List<cs> P() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cs("InMobiAndroidSDK", "3.5.0", "com.inmobi.androidsdk.IMAdInterstitial"));
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<ActivityInfo> Q() {
        ArrayList arrayList = new ArrayList();
        ActivityInfo activityInfo = new ActivityInfo();
        activityInfo.name = "com.inmobi.androidsdk.IMBrowserActivity";
        activityInfo.configChanges = 3248;
        arrayList.add(activityInfo);
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<cs> R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cs("InMobiAndroidSDK", "3.5.0", "com.inmobi.androidsdk.IMAdView"));
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<String> S() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.flurry.inmobi.MY_APP_ID");
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<String> T() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final ae a(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit, Bundle bundle) {
        if (context == null || flurryAds == null || cwVar == null || adUnit == null || bundle == null) {
            return null;
        }
        return new dy(context, flurryAds, cwVar, adUnit, bundle);
    }

    @Override // com.flurry.android.ff
    protected final p a(Context context, FlurryAds flurryAds, cw cwVar, AdCreative adCreative, Bundle bundle) {
        if (context == null || flurryAds == null || cwVar == null || adCreative == null || bundle == null) {
            return null;
        }
        return new ad(context, flurryAds, cwVar, adCreative, bundle);
    }
}

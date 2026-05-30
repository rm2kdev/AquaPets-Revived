package com.flurry.android;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class gu extends ff {
    gu() {
    }

    @Override // com.flurry.android.ff
    protected final String O() {
        return "Admob";
    }

    @Override // com.flurry.android.ff
    protected final List<cs> P() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cs("GoogleAdMobAdsSdk", "6.2.1", "com.google.ads.InterstitialAd"));
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<ActivityInfo> Q() {
        ArrayList arrayList = new ArrayList();
        ActivityInfo activityInfo = new ActivityInfo();
        activityInfo.name = "com.google.ads.AdActivity";
        activityInfo.configChanges = 4016;
        arrayList.add(activityInfo);
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<cs> R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cs("GoogleAdMobAdsSdk", "6.2.1", "com.google.ads.AdView"));
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<String> S() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("com.flurry.admob.MY_AD_UNIT_ID");
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final List<String> T() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.INTERNET");
        arrayList.add("android.permission.ACCESS_NETWORK_STATE");
        return arrayList;
    }

    @Override // com.flurry.android.ff
    protected final ae a(Context context, FlurryAds flurryAds, cw cwVar, AdUnit adUnit, Bundle bundle) {
        if (context == null || flurryAds == null || cwVar == null || adUnit == null || bundle == null) {
            return null;
        }
        return new eo(context, flurryAds, cwVar, adUnit, bundle);
    }

    @Override // com.flurry.android.ff
    protected final p a(Context context, FlurryAds flurryAds, cw cwVar, AdCreative adCreative, Bundle bundle) {
        if (context == null || flurryAds == null || cwVar == null || adCreative == null || bundle == null) {
            return null;
        }
        return new em(context, flurryAds, cwVar, adCreative, bundle);
    }
}

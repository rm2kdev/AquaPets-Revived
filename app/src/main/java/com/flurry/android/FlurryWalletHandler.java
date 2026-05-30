package com.flurry.android;

import com.flurry.android.responses.AppCloudError;

/* loaded from: classes.dex */
public interface FlurryWalletHandler {
    void onError(AppCloudError appCloudError);

    void onValueUpdated(FlurryWalletInfo flurryWalletInfo);
}

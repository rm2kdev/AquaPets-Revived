package com.flurry.android;

import com.flurry.android.responses.AppCloudError;

/* loaded from: classes.dex */
public interface AppCloudValueUpdateHandler {
    void onError(AppCloudError appCloudError);

    void onValueUpdated(String str);
}

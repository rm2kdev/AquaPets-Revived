package com.flurry.android;

import android.util.Log;
import com.flurry.android.responses.AppCloudError;
import com.flurry.android.responses.AppCloudGetUserByIDResponseHandler;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class dj implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudGetUserByIDResponseHandler fk;

    dj(AppCloudGetUserByIDResponseHandler appCloudGetUserByIDResponseHandler) {
        this.fk = appCloudGetUserByIDResponseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null && this.fk != null) {
            if (appCloudResponse.isSuccessful()) {
                this.fk.onOperationSucceed(new AppCloudUser(appCloudResponse.getResponse().getJSONArray("set").getJSONObject(0)));
                return;
            } else {
                this.fk.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
                return;
            }
        }
        this.fk.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
        Log.e("AppCloudUser", "getUserById: response = null");
    }
}

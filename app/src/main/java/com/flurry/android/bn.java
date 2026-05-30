package com.flurry.android;

import android.util.Log;
import com.flurry.android.responses.AppCloudError;
import com.flurry.android.responses.AppCloudGetObjectByIDResponseHandler;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class bn implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudGetObjectByIDResponseHandler dH;

    bn(AppCloudGetObjectByIDResponseHandler appCloudGetObjectByIDResponseHandler) {
        this.dH = appCloudGetObjectByIDResponseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null && this.dH != null) {
            if (appCloudResponse.isSuccessful()) {
                this.dH.onOperationSucceed(new AppCloudObject(appCloudResponse.getResponse().getJSONArray("set").getJSONObject(0)));
                return;
            } else {
                this.dH.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
                return;
            }
        }
        this.dH.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
        Log.e("AppCloudObject", "getObjectById: response = null");
    }
}

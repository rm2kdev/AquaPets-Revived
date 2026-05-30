package com.flurry.android;

import android.util.Log;
import com.flurry.android.responses.AppCloudCommonOperationResponseHandler;
import com.flurry.android.responses.AppCloudError;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class di implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudCommonOperationResponseHandler dK;

    di(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        this.dK = appCloudCommonOperationResponseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null) {
            if (appCloudResponse.isSuccessful()) {
                Log.d("Trestle", "Reset password succeeded");
                this.dK.onOperationSucceed();
                return;
            } else {
                this.dK.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
                Log.d("Trestle", "Reset password Failed:: " + appCloudResponse.getResponseMessage().toString());
                return;
            }
        }
        this.dK.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
    }
}

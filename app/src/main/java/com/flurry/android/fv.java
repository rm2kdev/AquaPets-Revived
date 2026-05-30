package com.flurry.android;

import com.flurry.android.responses.AppCloudCommonOperationResponseHandler;
import com.flurry.android.responses.AppCloudError;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class fv implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudCommonOperationResponseHandler dK;
    private /* synthetic */ cx ig;

    fv(cx cxVar, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        this.ig = cxVar;
        this.dK = appCloudCommonOperationResponseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null) {
            if (appCloudResponse.isSuccessful()) {
                this.ig.getObjectOrUser(null);
                this.dK.onOperationSucceed();
                return;
            } else {
                this.dK.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
                return;
            }
        }
        this.dK.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
    }
}

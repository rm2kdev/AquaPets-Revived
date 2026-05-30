package com.flurry.android;

import com.flurry.android.responses.AppCloudApplyOperationResonseHandler;
import com.flurry.android.responses.AppCloudError;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class fz implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudApplyOperationResonseHandler fi;

    fz(AppCloudApplyOperationResonseHandler appCloudApplyOperationResonseHandler) {
        this.fi = appCloudApplyOperationResonseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null) {
            if (appCloudResponse.isSuccessful()) {
                this.fi.onOperationSucceed(false, appCloudResponse.getResponseMessage());
                return;
            } else {
                this.fi.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
                return;
            }
        }
        this.fi.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
    }
}

package com.flurry.android;

import com.flurry.android.responses.AppCloudApplyOperationResonseHandler;
import com.flurry.android.responses.AppCloudError;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class gd implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudApplyOperationResonseHandler fi;
    private /* synthetic */ cx ig;

    gd(cx cxVar, AppCloudApplyOperationResonseHandler appCloudApplyOperationResonseHandler) {
        this.ig = cxVar;
        this.fi = appCloudApplyOperationResonseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null) {
            if (appCloudResponse.isSuccessful()) {
                this.ig.createObject(appCloudResponse.getResponse());
                this.fi.onOperationSucceed(true, appCloudResponse.getResponseMessage());
                return;
            } else {
                this.fi.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
                return;
            }
        }
        this.fi.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
    }
}

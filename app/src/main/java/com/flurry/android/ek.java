package com.flurry.android;

import java.util.HashMap;

/* loaded from: classes.dex */
final class ek implements AppCloudResponseRequestManagerHandler {
    ek() {
    }

    @Override // com.flurry.android.AppCloudResponseRequestManagerHandler
    public final void handleResponse(AppCloudResponse appCloudResponse, AppCloudResponseHandler appCloudResponseHandler, gq gqVar, HashMap<String, Object> hashMap) {
        FlurryAppCloudRequestManager.a(appCloudResponse, appCloudResponseHandler, gqVar, hashMap);
    }
}

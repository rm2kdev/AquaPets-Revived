package com.flurry.android;

import java.util.HashMap;

/* loaded from: classes.dex */
final class ei implements AppCloudResponseRequestManagerHandler {
    ei() {
    }

    @Override // com.flurry.android.AppCloudResponseRequestManagerHandler
    public final void handleResponse(AppCloudResponse appCloudResponse, AppCloudResponseHandler appCloudResponseHandler, gq gqVar, HashMap<String, Object> hashMap) {
        FlurryAppCloudRequestManager.a(appCloudResponse, appCloudResponseHandler, gqVar, hashMap);
    }
}

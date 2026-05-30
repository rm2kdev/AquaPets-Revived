package com.flurry.android;

import com.flurry.android.caching.ObjectOperationData;

/* loaded from: classes.dex */
final class gb implements AppCloudResponseHandler {
    private /* synthetic */ cx ig;
    private /* synthetic */ AppCloudResponseHandler in;
    private /* synthetic */ boolean io;

    gb(cx cxVar, boolean z, AppCloudResponseHandler appCloudResponseHandler) {
        this.ig = cxVar;
        this.io = z;
        this.in = appCloudResponseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        ObjectOperationData objectOperationData;
        if (appCloudResponse == null) {
            if (this.io) {
                objectOperationData = new ObjectOperationData(this.ig.mId);
            } else {
                objectOperationData = new ObjectOperationData(this.ig.mId, this.ig.mCollectionName);
            }
            FlurryAppCloud.C().deleteOperation(objectOperationData, this.in);
            return;
        }
        this.in.handleResponse(appCloudResponse);
    }
}

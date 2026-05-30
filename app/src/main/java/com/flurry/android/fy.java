package com.flurry.android;

import com.flurry.android.caching.ObjectOperationData;

/* loaded from: classes.dex */
final class fy implements AppCloudResponseHandler {
    final /* synthetic */ cx ig;
    final /* synthetic */ AppCloudResponseHandler in;
    final /* synthetic */ boolean io;

    fy(cx cxVar, AppCloudResponseHandler appCloudResponseHandler, boolean z) {
        this.ig = cxVar;
        this.in = appCloudResponseHandler;
        this.io = z;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        ObjectOperationData objectOperationData;
        if (appCloudResponse != null && this.in != null) {
            this.in.handleResponse(appCloudResponse);
            return;
        }
        if (this.io) {
            objectOperationData = new ObjectOperationData(this.ig.mId);
        } else {
            objectOperationData = new ObjectOperationData(this.ig.mId, this.ig.mCollectionName);
        }
        FlurryAppCloud.C().getOperation(objectOperationData, new fh(this));
    }
}

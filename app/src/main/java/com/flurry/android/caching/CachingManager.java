package com.flurry.android.caching;

import android.content.Context;
import com.flurry.android.AppCloudResponseHandler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class CachingManager {
    private l gt;
    private n gs = new n();
    private ExecutorService eD = Executors.newSingleThreadExecutor();

    public CachingManager(Context context) {
        this.gt = new l(context);
    }

    public void saveOrCreateOperation(ObjectOperationData objectOperationData, AppCloudResponseHandler appCloudResponseHandler) {
        objectOperationData.setOperationType(1);
        this.gs.j(objectOperationData);
        this.eD.submit(new a(this, appCloudResponseHandler));
    }

    public void getOperation(ObjectOperationData objectOperationData, AppCloudResponseHandler appCloudResponseHandler) {
        objectOperationData.setOperationType(2);
        this.gs.j(objectOperationData);
        this.eD.submit(new a(this, appCloudResponseHandler));
    }

    public void deleteOperation(ObjectOperationData objectOperationData, AppCloudResponseHandler appCloudResponseHandler) {
        objectOperationData.setOperationType(4);
        this.gs.j(objectOperationData);
        this.eD.submit(new a(this, appCloudResponseHandler));
    }

    public void searchOperation(ObjectOperationData objectOperationData, AppCloudResponseHandler appCloudResponseHandler) {
        objectOperationData.setOperationType(8);
        this.gs.j(objectOperationData);
        this.eD.submit(new a(this, appCloudResponseHandler));
    }

    public void incrementOperation(ObjectOperationData objectOperationData, AppCloudResponseHandler appCloudResponseHandler) {
        objectOperationData.setOperationType(16);
        this.gs.j(objectOperationData);
        this.eD.submit(new a(this, appCloudResponseHandler));
    }

    public void decrementOperation(ObjectOperationData objectOperationData, AppCloudResponseHandler appCloudResponseHandler) {
        objectOperationData.setOperationType(32);
        this.gs.j(objectOperationData);
        this.eD.submit(new a(this, appCloudResponseHandler));
    }
}

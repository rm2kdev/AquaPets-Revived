package com.flurry.android;

import com.flurry.android.caching.ObjectData;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
final class fk {
    private ExecutorService eD;

    public fk() {
        this.eD = null;
        this.eD = Executors.newSingleThreadExecutor();
    }

    public final void a(ObjectData objectData, AppCloudResponseHandler appCloudResponseHandler) {
        this.eD.execute(new gi(objectData, appCloudResponseHandler));
    }

    public final void b(ObjectData objectData, AppCloudResponseHandler appCloudResponseHandler) {
        this.eD.execute(new er(objectData, appCloudResponseHandler));
    }

    public final void c(ObjectData objectData, AppCloudResponseHandler appCloudResponseHandler) {
        this.eD.execute(new go(objectData, appCloudResponseHandler));
    }

    public final void d(ObjectData objectData, AppCloudResponseHandler appCloudResponseHandler) {
        this.eD.execute(new ev(objectData, appCloudResponseHandler));
    }

    public final void e(String str, String str2, String str3) {
        this.eD.execute(new eg(str, str2, str3, null));
    }
}

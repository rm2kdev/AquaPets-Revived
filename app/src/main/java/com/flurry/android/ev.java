package com.flurry.android;

import com.flurry.android.caching.ObjectData;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class ev implements Runnable {
    private AppCloudResponseHandler cP;
    private ObjectData gr;

    public ev(ObjectData objectData, AppCloudResponseHandler appCloudResponseHandler) {
        this.gr = null;
        this.cP = null;
        this.gr = objectData;
        this.cP = appCloudResponseHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (FlurryAppCloud.D().getPendingData().x(this.gr.getId())) {
            FlurryAppCloud.D().getPendingData().getObjectById(this.gr.getId());
        } else if (FlurryAppCloud.D().getServerData().x(this.gr.getId())) {
            FlurryAppCloud.D().getServerData().getObjectById(this.gr.getId());
        }
        if (FlurryAppCloud.D().checkIfDeleted(this.gr.getId())) {
            try {
                try {
                    this.cP.handleResponse(new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Object is already deleted, new one has to be created.\"}")));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return;
            } catch (JSONException e2) {
                e2.printStackTrace();
                return;
            }
        }
        try {
            this.cP.handleResponse(null);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}

package com.flurry.android.caching;

import android.util.Log;
import com.flurry.android.AppCloudResponse;
import com.flurry.android.AppCloudResponseHandler;
import org.json.JSONException;

/* loaded from: classes.dex */
final class k implements AppCloudResponseHandler {
    private /* synthetic */ b fo;

    k(b bVar) {
        this.fo = bVar;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        m mVar;
        m mVar2;
        m mVar3;
        Object obj;
        Object obj2;
        if (appCloudResponse != null) {
            try {
                if (appCloudResponse.isSuccessful()) {
                    this.fo.dl = appCloudResponse.getResponse().getString("_id");
                    Log.d("Trestle", "Created object" + appCloudResponse.getResponse().getString("_id"));
                    mVar3 = this.fo.dk;
                    mVar3.it = 701;
                } else {
                    Log.d("Trestle", "Created object Fail: " + appCloudResponse.getResponseMessage());
                    mVar = this.fo.dk;
                    mVar.it = 731;
                }
                mVar2 = this.fo.dk;
                mVar2.iu = appCloudResponse;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        obj = this.fo.dm;
        synchronized (obj) {
            obj2 = this.fo.dm;
            obj2.notifyAll();
        }
    }
}

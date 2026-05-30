package com.flurry.android.caching;

import android.util.Log;
import com.flurry.android.AppCloudResponse;
import com.flurry.android.AppCloudResponseHandler;

/* loaded from: classes.dex */
final class i implements AppCloudResponseHandler {
    private /* synthetic */ b fo;

    i(b bVar) {
        this.fo = bVar;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        Object obj;
        Object obj2;
        m mVar;
        m mVar2;
        m mVar3;
        if (appCloudResponse != null) {
            if (appCloudResponse.isSuccessful()) {
                Log.d("Trestle", "increment object" + appCloudResponse.toString());
                mVar3 = this.fo.dk;
                mVar3.it = 701;
            } else {
                Log.d("Trestle", "increment object Fail: " + appCloudResponse.getResponseMessage().toString());
                mVar = this.fo.dk;
                mVar.it = 731;
            }
            mVar2 = this.fo.dk;
            mVar2.iu = appCloudResponse;
        }
        obj = this.fo.dm;
        synchronized (obj) {
            obj2 = this.fo.dm;
            obj2.notifyAll();
        }
    }
}

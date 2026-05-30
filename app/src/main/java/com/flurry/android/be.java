package com.flurry.android;

import android.util.Log;
import com.flurry.android.caching.ObjectData;
import java.util.HashMap;
import java.util.Vector;
import org.apache.http.NameValuePair;

/* loaded from: classes.dex */
final class be implements AppCloudResponseHandler {
    private /* synthetic */ String de;
    private /* synthetic */ CacheSyncManager df;
    private /* synthetic */ Vector dj;

    be(CacheSyncManager cacheSyncManager, String str, Vector vector) {
        this.df = cacheSyncManager;
        this.de = str;
        this.dj = vector;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        at atVar;
        at atVar2;
        at atVar3;
        at atVar4;
        az azVar;
        dc dcVar;
        HashMap hashMap;
        HashMap hashMap2;
        if (appCloudResponse.isSuccessful()) {
            atVar = this.df.g;
            if (atVar.getObjectById(this.de).getKeyValues().equals(this.dj)) {
                atVar4 = this.df.g;
                ObjectData w = atVar4.w(this.de);
                azVar = this.df.f;
                azVar.b(w);
                dcVar = this.df.h;
                dcVar.s(this.de);
                hashMap = CacheSyncManager.i;
                AppCloudResponseHandler appCloudResponseHandler = (AppCloudResponseHandler) hashMap.get(this.de);
                if (appCloudResponseHandler != null) {
                    appCloudResponseHandler.handleResponse(appCloudResponse);
                }
                hashMap2 = CacheSyncManager.i;
                hashMap2.remove(this.de);
                return;
            }
            Log.e("CacheSyncManager", "Data was changed during request to server");
            atVar2 = this.df.g;
            Vector<NameValuePair> keyValues = atVar2.getObjectById(this.de).getKeyValues();
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < this.dj.size()) {
                    if (keyValues.contains(this.dj.get(i2))) {
                        atVar3 = this.df.g;
                        atVar3.c(((NameValuePair) this.dj.get(i2)).getName(), ((NameValuePair) this.dj.get(i2)).getValue(), this.de);
                    }
                    i = i2 + 1;
                } else {
                    this.df.synchronize();
                    return;
                }
            }
        } else {
            Log.e("CacheSyncManager", "MODIFY didn't proceed");
        }
    }
}

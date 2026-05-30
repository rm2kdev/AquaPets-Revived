package com.flurry.android;

import android.util.Log;
import com.flurry.android.caching.ObjectData;
import java.util.HashMap;

/* loaded from: classes.dex */
final class bc implements AppCloudResponseHandler {
    private /* synthetic */ String de;
    private /* synthetic */ CacheSyncManager df;

    bc(CacheSyncManager cacheSyncManager, String str, boolean z) {
        this.df = cacheSyncManager;
        this.de = str;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        at atVar;
        dc dcVar;
        HashMap hashMap;
        HashMap hashMap2;
        at atVar2;
        az azVar;
        dc dcVar2;
        HashMap hashMap3;
        HashMap hashMap4;
        if (appCloudResponse.isSuccessful()) {
            atVar2 = this.df.g;
            ObjectData w = atVar2.w(this.de);
            w.setId(appCloudResponse.getResponse().getString("_id"));
            azVar = this.df.f;
            String str = this.de;
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= w.getKeyValues().size()) {
                    break;
                }
                String name = w.getKeyValues().get(i2).getName();
                String value = w.getKeyValues().get(i2).getValue();
                String id = w.getId();
                if (w.isUser()) {
                    azVar.a(name, value, id, str, null);
                } else {
                    azVar.a(name, value, id, str, w.getCollectionName());
                }
                i = i2 + 1;
            }
            dcVar2 = this.df.h;
            dcVar2.s(this.de);
            hashMap3 = CacheSyncManager.i;
            AppCloudResponseHandler appCloudResponseHandler = (AppCloudResponseHandler) hashMap3.get(this.de);
            if (appCloudResponseHandler != null) {
                appCloudResponseHandler.handleResponse(appCloudResponse);
            }
            hashMap4 = CacheSyncManager.i;
            hashMap4.remove(this.de);
            return;
        }
        if (appCloudResponse.getResponseMessage().equals("account already exists for email")) {
            atVar = this.df.g;
            atVar.w(this.de);
            dcVar = this.df.h;
            dcVar.s(this.de);
            hashMap = CacheSyncManager.i;
            AppCloudResponseHandler appCloudResponseHandler2 = (AppCloudResponseHandler) hashMap.get(this.de);
            if (appCloudResponseHandler2 != null) {
                appCloudResponseHandler2.handleResponse(appCloudResponse);
            }
            hashMap2 = CacheSyncManager.i;
            hashMap2.remove(this.de);
        }
        Log.e("CacheSyncManager", "CREATE didn't proceed");
    }
}

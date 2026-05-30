package com.flurry.android;

import android.util.Log;
import java.util.HashMap;

/* loaded from: classes.dex */
final class bg implements AppCloudResponseHandler {
    private /* synthetic */ String de;
    private /* synthetic */ CacheSyncManager df;

    bg(CacheSyncManager cacheSyncManager, String str) {
        this.df = cacheSyncManager;
        this.de = str;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        at atVar;
        az azVar;
        dc dcVar;
        HashMap hashMap;
        HashMap hashMap2;
        if (appCloudResponse.isSuccessful()) {
            atVar = this.df.g;
            atVar.w(this.de);
            azVar = this.df.f;
            azVar.w(this.de);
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
        Log.e("CacheSyncManager", "DELETE didn't proceed");
    }
}

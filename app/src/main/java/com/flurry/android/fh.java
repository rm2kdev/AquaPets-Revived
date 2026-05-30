package com.flurry.android;

import org.apache.http.NameValuePair;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class fh implements AppCloudResponseHandler {
    private /* synthetic */ fy gO;

    fh(fy fyVar) {
        this.gO = fyVar;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        int i = 0;
        if (appCloudResponse != null && appCloudResponse.isSuccessful()) {
            JSONObject jSONObject = appCloudResponse.getResponse().getJSONArray("set").getJSONObject(0);
            if (this.gO.io) {
                AppCloudUser appCloudUser = new AppCloudUser(jSONObject);
                while (true) {
                    int i2 = i;
                    if (i2 >= appCloudUser.getKeyValues().size()) {
                        break;
                    }
                    String name = ((NameValuePair) appCloudUser.getKeyValues().get(i2)).getName();
                    String value = ((NameValuePair) appCloudUser.getKeyValues().get(i2)).getValue();
                    this.gO.ig.paramMap.put(name, value);
                    FlurryAppCloud.E().e(name, value, this.gO.ig.mId);
                    i = i2 + 1;
                }
            } else {
                AppCloudObject appCloudObject = new AppCloudObject(jSONObject);
                appCloudResponse.setObject(appCloudObject);
                appCloudObject.saveToCache();
                while (true) {
                    int i3 = i;
                    if (i3 >= appCloudObject.getKeyValues().size()) {
                        break;
                    }
                    this.gO.ig.paramMap.put(((NameValuePair) appCloudObject.getKeyValues().get(i3)).getName(), ((NameValuePair) appCloudObject.getKeyValues().get(i3)).getValue());
                    i = i3 + 1;
                }
            }
        }
        if (this.gO.in != null) {
            this.gO.in.handleResponse(appCloudResponse);
        }
    }
}

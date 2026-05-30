package com.flurry.android;

import android.util.Log;
import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.android.responses.AppCloudCommonOperationResponseHandler;
import com.flurry.android.responses.AppCloudError;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
final class de implements AppCloudResponseHandler {
    private /* synthetic */ AppCloudCommonOperationResponseHandler dK;

    de(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        this.dK = appCloudCommonOperationResponseHandler;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        if (appCloudResponse != null) {
            if (appCloudResponse.isSuccessful()) {
                Log.d("Trestle", "Logout succeeded");
                AppCloudUser.setCurrentUser(null);
                FlurryAppCloudRequestManager.UserSession = PlayerData.csf;
                et.be();
                this.dK.onOperationSucceed();
                return;
            }
            this.dK.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
            Log.d("Trestle", "Logout Failed: " + appCloudResponse.getResponseMessage().toString());
            return;
        }
        this.dK.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Bad response"));
    }
}

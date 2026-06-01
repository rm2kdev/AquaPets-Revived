package com.bionicpanda.aquapets.activity;

import com.facebook.Request;
import com.facebook.Response;

/* loaded from: classes.dex */
public class BragPostFacebookCallback implements Request.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GameMainMenuActivity f244a;

    public BragPostFacebookCallback(GameMainMenuActivity gameMainMenuActivity) {
        this.f244a = gameMainMenuActivity;
    }

    @Override // com.facebook.Request.Callback
    public void onCompleted(Response response) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("Facebook Upload complete" + response, new Object[0]);
        try {
            if (response.getGraphObject().getInnerJSONObject().isNull("error")) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a(" FB SUCCESS! ", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                this.f244a.ar.post(this.f244a.ad);
            } else {
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a(" FB ERROR ", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                this.f244a.ar.post(this.f244a.ai);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("JSON Error in response", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error: " + e.getMessage(), new Object[0]);
            this.f244a.ar.post(this.f244a.ah);
        }
    }
}

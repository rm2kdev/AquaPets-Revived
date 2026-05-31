package com.bionicpanda.aquapets.activity;

import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.Request;
import com.facebook.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BragAlbumFacebookCallback implements Request.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GameMainMenuActivity f241a;

    public BragAlbumFacebookCallback(GameMainMenuActivity gameMainMenuActivity) {
        this.f241a = gameMainMenuActivity;
    }

    @Override // com.facebook.Request.Callback
    public void onCompleted(Response response) {
        PlayerData playerData;
        PlayerData playerData2;
        com.bionicpanda.aquapets.utilities.LogUtil.a("Facebook Upload complete" + response, new Object[0]);
        try {
            JSONObject innerJSONObject = response.getGraphObject().getInnerJSONObject();
            if (innerJSONObject.isNull("error") && innerJSONObject.has("id")) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a(" FB SUCCESS! ", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a("Saving album id: " + innerJSONObject.getString("id"), new Object[0]);
                playerData = GameMainMenuActivity.playerData;
                playerData.bragAlbumID = innerJSONObject.getString("id");
                BPApplication bPApplication = (BPApplication) this.f241a.getApplication();
                playerData2 = GameMainMenuActivity.playerData;
                bPApplication.b(playerData2);
                this.f241a.aK();
            } else {
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a(" FB ERROR ", new Object[0]);
                com.bionicpanda.aquapets.utilities.LogUtil.a("****************", new Object[0]);
                this.f241a.ar.post(this.f241a.ai);
            }
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("JSON Error in response", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error: " + e.getMessage(), new Object[0]);
            this.f241a.ar.post(this.f241a.ah);
        }
    }
}

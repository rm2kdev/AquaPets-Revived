package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.bionicpanda.aquapets.activity.GameMainMenuActivity;
import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.HttpMethod;
import com.facebook.Request;
import com.facebook.Session;
import com.tapjoy.TapjoyConstants;

/* loaded from: classes.dex */
public class o extends FacebookLoginHelper {
    private GameMainMenuActivity d;

    public o(GameMainMenuActivity gameMainMenuActivity) {
        super(gameMainMenuActivity);
        this.d = gameMainMenuActivity;
    }

    @Override // com.bionicpanda.aquapets.utilities.FacebookLoginHelper
    public void a(Bundle bundle) {
        c.a("COMPLETED FACEBOOK THING WHAT IS FLOW?", new Object[0]);
        this.d.k();
    }

    public String a(String str, Request.Callback callback) {
        if (!c()) {
            a();
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(TapjoyConstants.TJC_EVENT_IAP_NAME, str);
            new Request(Session.getActiveSession(), "me/albums", bundle, HttpMethod.POST, callback).executeAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return PlayerData.csf;
    }

    public String a(String str, byte[] bArr, String str2, Request.Callback callback) {
        if (!c()) {
            a();
        }
        try {
            Bundle bundle = new Bundle();
            if (str != null && !at.a(str)) {
                bundle.putString(com.bionicpanda.aquapets.servercommunication.ApiRequestTask.JSON_MESSAGE_TAG, str);
            }
            if (bArr != null) {
                bundle.putByteArray("picture", bArr);
            }
            new Request(Session.getActiveSession(), str2 + "/photos", bundle, HttpMethod.POST, callback).executeAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return PlayerData.csf;
    }
}

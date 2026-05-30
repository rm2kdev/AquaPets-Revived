package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;
import org.json.JSONException;
import org.json.JSONObject;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
public class AppCloudResponse {
    private AppCloudObject bW;
    AppCloudUser bX;
    JSONObject bY;

    public AppCloudResponse(JSONObject jSONObject) {
        this.bY = jSONObject;
    }

    public boolean isSuccessful() {
        try {
            if (this.bY == null) {
                return false;
            }
            if (this.bY.getInt(com.bionicpanda.aquapets.servercommunication.i.JSON_CODE_TAG) != 200) {
                if (this.bY.getInt(com.bionicpanda.aquapets.servercommunication.i.JSON_CODE_TAG) != 201) {
                    return false;
                }
            }
            return true;
        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String getResponseMessage() {
        try {
            if (this.bY != null) {
                return this.bY.get("note").toString();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return PlayerData.csf;
    }

    public AppCloudObject getObject() {
        return this.bW;
    }

    public void setObject(AppCloudObject appCloudObject) {
        this.bW = appCloudObject;
    }

    public void setUser(AppCloudUser appCloudUser) {
        this.bX = appCloudUser;
    }

    public AppCloudUser getUser() {
        return this.bX;
    }

    public JSONObject getResponse() {
        return this.bY;
    }

    public int getHTTPResponseCode() {
        try {
            if (this.bY != null) {
                return this.bY.getInt(com.bionicpanda.aquapets.servercommunication.i.JSON_CODE_TAG);
            }
            return HttpResponseCode.BAD_REQUEST;
        } catch (JSONException e) {
            e.printStackTrace();
            return 0;
        }
    }
}

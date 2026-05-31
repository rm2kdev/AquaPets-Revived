package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.tapjoy.TapjoyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MessageEvent extends ServerEvent {
    Long e;
    String f;
    String g;
    String h;

    public MessageEvent() {
        this.b = 600;
        this.d = 1006;
        a(true);
    }

    public void a(JSONObject jSONObject) {
        try {
            this.f331a = jSONObject.getString("uuid");
            this.e = Long.valueOf(Long.parseLong(jSONObject.getString(TapjoyConstants.TJC_TIMESTAMP)) * 1000);
            this.f = jSONObject.getString("commenter");
            this.g = jSONObject.getString(i.JSON_BODY_TAG);
            this.h = jSONObject.getString("icon");
            this.d = 1006;
            this.b = 600;
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error parsing json object, incorrect object supplied", new Object[0]);
        }
    }

    public void a(String[] strArr) {
        if (strArr.length < 6) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Malformed message Event being parsed!", new Object[0]);
        } else {
            this.b = 600;
            this.f331a = strArr[1];
            this.e = Long.valueOf(Long.parseLong(strArr[2]));
            this.f = strArr[3];
            this.g = strArr[4];
            this.h = strArr[5];
            this.d = 1006;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Message Event from String[]: %s", this));
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public String toString() {
        return this.b + "|" + this.f331a + "|" + this.e + "|" + this.f + "|" + this.g + "|" + this.h;
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public void a(Context context) {
        PlayerData b = BPApplication.b();
        ((BPApplication) context).a(this.f331a);
        b.addClaimableToRegistry(this);
        ((BPApplication) context).c();
        ((BPApplication) context).b(b);
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public void b(Context context) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("em " + c);
        c.a(this);
    }
}

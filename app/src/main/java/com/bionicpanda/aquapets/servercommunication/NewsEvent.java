package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class NewsEvent extends ServerEvent {
    public String e;
    public String f;
    public String g;

    public NewsEvent() {
        this.b = 700;
        this.d = 1007;
        a(true);
    }

    public void a(JSONObject jSONObject) {
        try {
            this.e = jSONObject.getString("title");
            this.f = jSONObject.getString("content");
            this.f331a = jSONObject.getString("pub_ident");
            this.g = jSONObject.getString("action");
            this.d = 1007;
            this.b = 700;
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error parsing json object, incorrect object supplied", new Object[0]);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c("NEWS EVENT SET: " + this.e + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f331a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.g);
    }

    public void a(String[] strArr) {
        if (strArr.length != 5) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Malformed News Event being parsed!", new Object[0]);
            return;
        }
        this.b = 700;
        this.f331a = strArr[1];
        this.e = strArr[2];
        this.f = strArr[3];
        this.g = strArr[4];
        this.d = 1007;
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public String toString() {
        return this.b + "|" + this.f331a + "|" + this.e + "|" + this.f + "|" + this.g;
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

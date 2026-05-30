package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.ad;
import com.bionicpanda.aquapets.utilities.BPApplication;
import org.json.JSONObject;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
public class c extends a {
    public ad e;
    public boolean f = false;

    public c() {
        this.b = HttpResponseCode.BAD_REQUEST;
        this.d = 1004;
        a(true);
    }

    public void a(JSONObject jSONObject) {
        try {
            this.f331a = jSONObject.getString("uuid");
            this.e = new ad();
            this.e.a(jSONObject.getString("username"));
            this.e.b(jSONObject.getString("level"));
            this.e.c(jSONObject.getString("icon"));
            this.f = false;
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.a(String.format("Error parsing FriendRequest from JSON: %s", jSONObject), new Object[0]);
            com.bionicpanda.aquapets.utilities.c.b(e);
        }
    }

    public void a(String[] strArr) {
        if (strArr.length != 6) {
            com.bionicpanda.aquapets.utilities.c.c("Failed attempt to parse FriendRequestEvent with malformed String Array!");
            return;
        }
        com.bionicpanda.aquapets.utilities.c.c("======= PARSING FRIEND REQUEST FROM STRING ARRAY =======");
        for (int i = 0; i < strArr.length; i++) {
            com.bionicpanda.aquapets.utilities.c.c(String.format("Friend Request Data (%d): '%s'", Integer.valueOf(i), strArr[i]));
        }
        com.bionicpanda.aquapets.utilities.c.c("========================================================");
        this.d = 1004;
        this.b = Integer.parseInt(strArr[0]);
        this.f331a = strArr[1];
        this.e = new ad();
        this.e.a(strArr[2]);
        this.e.b(strArr[3]);
        this.e.c(strArr[4]);
        this.f = Boolean.valueOf(strArr[5]).booleanValue();
    }

    @Override // com.bionicpanda.aquapets.servercommunication.a
    public void a(Context context) {
        PlayerData b = BPApplication.b();
        ((BPApplication) context).a(this.f331a);
        b.addClaimableToRegistry(this);
        ((BPApplication) context).c();
        ((BPApplication) context).b(b);
    }

    @Override // com.bionicpanda.aquapets.servercommunication.a
    public void b(Context context) {
        c.a(this);
    }

    @Override // com.bionicpanda.aquapets.servercommunication.a
    public String toString() {
        return String.format("%s|%s|%s|%s|%s|%s", Integer.valueOf(this.b), this.f331a, this.e.a(), this.e.b(), this.e.c(), String.valueOf(this.f));
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.b == ((c) obj).b && this.e.equals(((c) obj).e);
        }
        return false;
    }
}

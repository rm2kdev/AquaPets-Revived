package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FriendProfile;
import com.bionicpanda.aquapets.utilities.BPApplication;
import org.json.JSONObject;
import com.bionicpanda.aquapets.utilities.HttpResponseCode;

/* loaded from: classes.dex */
public class FriendRequestEvent extends ServerEvent {
    public FriendProfile e;
    public boolean f = false;

    public FriendRequestEvent() {
        this.b = HttpResponseCode.BAD_REQUEST;
        this.d = 1004;
        a(true);
    }

    public void a(JSONObject jSONObject) {
        try {
            this.f331a = jSONObject.getString("uuid");
            this.e = new FriendProfile();
            this.e.a(jSONObject.getString("username"));
            this.e.b(jSONObject.getString("level"));
            this.e.c(jSONObject.getString("icon"));
            this.f = false;
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("Error parsing FriendRequest from JSON: %s", jSONObject), new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
        }
    }

    public void a(String[] strArr) {
        if (strArr.length != 6) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("Failed attempt to parse FriendRequestEvent with malformed String Array!");
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c("======= PARSING FRIEND REQUEST FROM STRING ARRAY =======");
        for (int i = 0; i < strArr.length; i++) {
            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Friend Request Data (%d): '%s'", Integer.valueOf(i), strArr[i]));
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c("========================================================");
        this.d = 1004;
        this.b = Integer.parseInt(strArr[0]);
        this.f331a = strArr[1];
        this.e = new FriendProfile();
        this.e.a(strArr[2]);
        this.e.b(strArr[3]);
        this.e.c(strArr[4]);
        this.f = Boolean.valueOf(strArr[5]).booleanValue();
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
        c.a(this);
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public String toString() {
        return String.format("%s|%s|%s|%s|%s|%s", Integer.valueOf(this.b), this.f331a, this.e.a(), this.e.b(), this.e.c(), String.valueOf(this.f));
    }

    public boolean equals(Object obj) {
        if (obj instanceof FriendRequestEvent) {
            return this.b == ((FriendRequestEvent) obj).b && this.e.equals(((FriendRequestEvent) obj).e);
        }
        return false;
    }
}

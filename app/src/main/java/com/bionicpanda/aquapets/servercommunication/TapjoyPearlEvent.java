package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TapjoyPearlEvent extends ServerEvent {
    public String e;
    public int f;

    public TapjoyPearlEvent() {
        this(true);
    }

    public TapjoyPearlEvent(boolean z) {
        this(PlayerData.csf, 0, z);
    }

    public TapjoyPearlEvent(String str, int i, boolean z) {
        this.e = str;
        this.f = i;
        this.b = 100;
        this.d = 1001;
        if (z) {
            this.f331a = UUID.randomUUID().toString();
        }
        a(true);
    }

    public void a(JSONObject jSONObject) {
        try {
            this.e = jSONObject.getString("txn_id");
            this.f = Integer.parseInt(jSONObject.getString("currency"));
            this.d = 1001;
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error parsing json object, incorrect object supplied", new Object[0]);
        }
    }

    public void a(String[] strArr) {
        if (strArr.length != 4) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Malformed TapjoyEvent being parsed!", new Object[0]);
            return;
        }
        this.b = 100;
        this.f331a = strArr[1];
        this.e = strArr[2];
        this.f = Integer.parseInt(strArr[3]);
        this.d = 1001;
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public String toString() {
        return this.b + "|" + this.f331a + "|" + this.e + "|" + this.f;
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public void a(Context context) {
        if (this.f > 0) {
            PlayerData b = BPApplication.b();
            ((BPApplication) context).a(this.e);
            b.addClaimableToRegistry(this);
            ((BPApplication) context).c();
            ((BPApplication) context).b(b);
        }
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public void b(Context context) {
        if (this.f > 0) {
            BPApplication.b().pearls += this.f;
            c.a(this);
        }
    }
}

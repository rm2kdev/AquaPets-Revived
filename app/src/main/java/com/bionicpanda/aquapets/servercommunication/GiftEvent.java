package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.facebook.widget.PlacePickerFragment;
import com.tapjoy.TapjoyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GiftEvent extends ServerEvent {
    public String e;
    public boolean f;
    public String g;
    public int h;

    public GiftEvent() {
        this.b = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
        this.d = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
        a(true);
    }

    public void a(JSONObject jSONObject) {
        try {
            this.e = jSONObject.getString("from");
            this.f = jSONObject.getBoolean("is_refund");
            this.g = jSONObject.getString("entity");
            this.h = jSONObject.getInt(TapjoyConstants.TJC_EVENT_IAP_QUANTITY);
            this.f331a = jSONObject.getString("uuid");
            this.d = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
            this.b = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error parsing json object, incorrect object supplied", new Object[0]);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Refund/Gift Event from JSON: %s", this));
    }

    public void a(String[] strArr) {
        if (strArr.length < 6) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Malformed Gift/Refund Event being parsed!", new Object[0]);
        } else {
            this.b = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
            this.f331a = strArr[1];
            this.e = strArr[2];
            this.f = Boolean.parseBoolean(strArr[3]);
            this.g = strArr[4];
            this.h = Integer.parseInt(strArr[5]);
            this.d = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Refund/Gift Event from String[]: %s", this));
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public String toString() {
        return this.b + "|" + this.f331a + "|" + this.e + "|" + new Boolean(this.f).toString() + "|" + this.g + "|" + this.h;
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

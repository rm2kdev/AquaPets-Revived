package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.HttpResponseCode;

/* loaded from: classes.dex */
public class ServerErrorEvent extends ServerEvent {
    public ServerErrorEvent() {
        this.b = HttpResponseCode.INTERNAL_SERVER_ERROR;
        this.d = 1005;
        this.f331a = "0000";
        a(true);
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
        return String.format("%d|%s", Integer.valueOf(this.b), this.f331a);
    }
}

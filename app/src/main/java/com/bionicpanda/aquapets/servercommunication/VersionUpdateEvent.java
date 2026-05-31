package com.bionicpanda.aquapets.servercommunication;

import android.content.Context;

/* loaded from: classes.dex */
public class VersionUpdateEvent extends ServerEvent {
    public VersionUpdateEvent() {
        this.b = 900;
        this.d = 1002;
        this.f331a = "0001";
        a(false);
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public void a(Context context) {
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public void b(Context context) {
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEvent
    public String toString() {
        return null;
    }
}

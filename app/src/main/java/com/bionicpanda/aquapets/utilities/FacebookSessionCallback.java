package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.facebook.Session;
import com.facebook.SessionState;

/* loaded from: classes.dex */
public class FacebookSessionCallback implements Session.StatusCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ FacebookLoginHelper f359a;

    public FacebookSessionCallback(FacebookLoginHelper dVar) {
        this.f359a = dVar;
    }

    @Override // com.facebook.Session.StatusCallback
    public void call(Session session, SessionState sessionState, Exception exc) {
        if (sessionState == SessionState.OPENED) {
            this.f359a.a((Bundle) null);
        }
    }
}

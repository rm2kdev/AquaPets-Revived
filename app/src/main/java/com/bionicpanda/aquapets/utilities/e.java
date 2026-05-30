package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;
import com.facebook.Session;
import com.facebook.SessionState;

/* loaded from: classes.dex */
class e implements Session.StatusCallback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f359a;

    private e(d dVar) {
        this.f359a = dVar;
    }

    @Override // com.facebook.Session.StatusCallback
    public void call(Session session, SessionState sessionState, Exception exc) {
        if (sessionState == SessionState.OPENED) {
            this.f359a.a((Bundle) null);
        }
    }
}

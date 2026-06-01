package com.bionicpanda.aquapets.utilities;

import android.os.Bundle;

/** No-op; Facebook session callbacks disabled in this build. */
public class FacebookSessionCallback {

    final FacebookLoginHelper f359a;

    public FacebookSessionCallback(FacebookLoginHelper helper) {
        this.f359a = helper;
    }

    public void call(Object session, Object sessionState, Exception exc) {
        if (this.f359a != null) {
            this.f359a.a((Bundle) null);
        }
    }
}

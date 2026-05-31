package com.bionicpanda.aquapets.activity;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes.dex */
class SettingsMessengerHandler extends Handler {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SettingsActivity f253a;

    SettingsMessengerHandler(SettingsActivity settingsActivity) {
        this.f253a = settingsActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        com.bionicpanda.aquapets.utilities.LogUtil.b("SETTINGS MENU, MESSAGE RECEIVED " + message, new Object[0]);
    }
}

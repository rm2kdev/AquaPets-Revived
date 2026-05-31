package com.bionicpanda.aquapets.utilities;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public class NotificationReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        LogUtil.b("RECEIVED NOTIFICATION FROM ALARM MANAGER", new Object[0]);
        if (NotificationService.b()) {
            NotificationService.a(context);
        }
    }
}

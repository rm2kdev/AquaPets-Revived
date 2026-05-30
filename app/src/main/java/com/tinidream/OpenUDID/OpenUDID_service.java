package com.tinidream.OpenUDID;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public class OpenUDID_service extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new c(this);
    }
}

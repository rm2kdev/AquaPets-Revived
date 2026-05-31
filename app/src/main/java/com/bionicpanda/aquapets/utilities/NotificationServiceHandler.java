package com.bionicpanda.aquapets.utilities;

import android.app.AlarmManager;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes.dex */
class NotificationServiceHandler extends Handler {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ NotificationService f348a;

    NotificationServiceHandler(NotificationService notificationService) {
        this.f348a = notificationService;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        LogUtil.b("HANDLING MESSAGE: " + message.toString(), new Object[0]);
        switch (message.what) {
            case 1:
                NotificationService.b = message.replyTo;
                return;
            case 2:
                NotificationService.b = null;
                return;
            case 3:
                NotificationService.a((BPApplication) this.f348a.getApplication(), this.f348a.getApplicationContext());
                return;
            case 4:
                NotificationService.b(message.getData().getString("remove"));
                break;
            case 5:
                break;
            case 99:
                return;
            default:
                super.handleMessage(message);
                return;
        }
        LogUtil.a("CHANGING TIMING OF SERVICE", new Object[0]);
        AlarmManager alarmManager = (AlarmManager) this.f348a.getSystemService("alarm");
        alarmManager.cancel(this.f348a.d);
        this.f348a.j();
        alarmManager.setInexactRepeating(3, SystemClock.elapsedRealtime(), this.f348a.e, this.f348a.d);
    }
}

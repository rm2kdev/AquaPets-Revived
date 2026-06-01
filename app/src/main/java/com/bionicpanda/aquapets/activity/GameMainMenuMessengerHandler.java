package com.bionicpanda.aquapets.activity;

import android.os.Handler;
import android.os.Message;
import com.bionicpanda.aquapets.utilities.NotificationService;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
class GameMainMenuMessengerHandler extends Handler {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ GameMainMenuActivity f242a;

    GameMainMenuMessengerHandler(GameMainMenuActivity gameMainMenuActivity) {
        this.f242a = gameMainMenuActivity;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        com.bionicpanda.aquapets.utilities.LogUtil.b("MAIN MENU, MESSAGE RECEIVED " + message, new Object[0]);
        switch (message.what) {
            case 1:
                com.bionicpanda.aquapets.utilities.LogUtil.b("FOOD AVAILABLE", new Object[0]);
                this.f242a.setFoodNotificationPending(true);
                this.f242a.ay();
                break;
            case 2:
                com.bionicpanda.aquapets.utilities.LogUtil.b("EVENT AVAILABLE", new Object[0]);
                this.f242a.a((ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent>) NotificationService.a());
                break;
            default:
                super.handleMessage(message);
                break;
        }
    }
}

package com.bionicpanda.aquapets.utilities;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.activity.BPLauncher;
import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConnect;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class NotificationService extends Service {
    static Messenger b;
    protected static PlayerData c;
    static NotificationManager g;
    static Notification i;
    static ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> j;
    static List<String> m;
    static NotificationApiCallback n;
    static boolean o;
    static WeakReference<BPApplication> p;
    static boolean q;
    static boolean r;
    static boolean s;
    static boolean t;
    PendingIntent d;
    long e;
    static boolean h = false;
    static int k = 0;
    static String l = "Aqua Pets Activity!";

    /* renamed from: a, reason: collision with root package name */
    final Messenger f339a = new Messenger(new NotificationServiceHandler(this));
    long f = 10000;

    static /* synthetic */ int c() {
        int i2 = k;
        k = i2 - 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (c.notifyScheduleTimeMinutes == 30) {
            this.e = 1800000L;
            return;
        }
        if (c.notifyScheduleTimeMinutes == 15) {
            this.e = TapjoyConstants.PAID_APP_TIME;
            return;
        }
        if (c.notifyScheduleTimeMinutes == 12) {
            this.e = 43200000L;
        } else if (c.notifyScheduleTimeMinutes == 24) {
            this.e = 86400000L;
        } else {
            this.e = 3600000L;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LogUtil.b("BINDING SERVICE", new Object[0]);
        return this.f339a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        c = BPApplication.b();
        p = new WeakReference<>((BPApplication) getApplication());
        if (c.getUUID() == null || c.getUUID().equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
            c.setUUID(UUID.randomUUID().toString());
            ((BPApplication) getApplication()).b(c);
        }
        if (getApplicationContext().getResources().getBoolean(R.bool.tapjoy) && BPApplication.n != null) {
            TapjoyConnect.requestTapjoyConnect(getApplicationContext(), "86803a3f-2295-4c97-bb15-9a1a458ed8fd", "E4UWqnoW[paSVrY$~PaGc*m.=N,$5!y>");
            TapjoyConnect.getTapjoyConnectInstance().setUserID(c.getUUID());
        }
        j();
        this.d = PendingIntent.getBroadcast(getApplicationContext(), 121314867, new Intent(getApplicationContext(), (Class<?>) NotificationReceiver.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        ((AlarmManager) getSystemService("alarm")).setInexactRepeating(3, SystemClock.elapsedRealtime(), this.e, this.d);
        h = true;
        LogUtil.b("****************", new Object[0]);
        LogUtil.b("SERVICE CREATED!!!!!! " + SystemClock.elapsedRealtime() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.e, new Object[0]);
        LogUtil.b("****************", new Object[0]);
        j = new ConcurrentHashMap<>();
        o = com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1;
    }

    public static void a(String str, com.bionicpanda.aquapets.servercommunication.ServerEvent aVar) {
        LogUtil.c(String.format("Registering Event: %s (%s)", str, aVar.toString()));
        j.put(str, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        j.remove(str);
    }

    public static ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> a() {
        return j;
    }

    public static void a(Context context) {
        a(p.get(), context);
    }

    public static void a(BPApplication bPApplication, Context context) {
        boolean z = true;
        LogUtil.b("CHECKING NOTIFICATIONS B", new Object[0]);
        m = new ArrayList();
        k = 0;
        q = false;
        r = false;
        s = false;
        t = false;
        n = new NotificationApiCallback();
        n.a(context);
        try {
            LogUtil.b("CHECKING NOTIFICATIONS A", new Object[0]);
            if (b == null) {
                if (!o) {
                    com.bionicpanda.aquapets.servercommunication.ApiClient.a(bPApplication, n, c);
                } else {
                    if (c.notifyFriendRequests) {
                        k++;
                        LogUtil.b("Sending get friend requests", new Object[0]);
                        com.bionicpanda.aquapets.servercommunication.ApiClient.d(bPApplication, n);
                    }
                    if (c.notifyRequestsAccepted) {
                        k++;
                        LogUtil.b("Sending get accepted friend requests", new Object[0]);
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a(bPApplication, n);
                    }
                    if (c.notifyGiftsReceived) {
                        k++;
                        LogUtil.b("Sending get gift notifications", new Object[0]);
                        com.bionicpanda.aquapets.servercommunication.ApiClient.f(bPApplication, n);
                    }
                    if (c.notifyMessageReceived) {
                        k++;
                        LogUtil.b("Sending get messages notifications", new Object[0]);
                        com.bionicpanda.aquapets.servercommunication.ApiClient.k(bPApplication, n, com.bionicpanda.aquapets.servercommunication.SessionState.d());
                    }
                }
            }
            Date date = new Date(System.currentTimeMillis());
            Date date2 = new Date(c.lastFeedCheckTime);
            if (c.lastFeedCheckTime == 0 || ((date.getDate() <= date2.getDate() || date.getMonth() < date2.getMonth() || date.getYear() < date2.getYear()) && ((date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) && date.getYear() <= date2.getYear()))) {
                z = false;
            }
            if ((PlatformUtil.IS_HONEYCOMB_OR_NEWER && c.getFoodCurrentFed().size() > 0) || c.getGlowingFish().size() > 0) {
                if (c.notifyHappyFish) {
                    LogUtil.b("ADDING HAPPY FISH", new Object[0]);
                    m.add("happy fish");
                }
                b(context);
                return;
            }
            a("AP food check", R.string.service_notification);
        } catch (Throwable th) {
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        super.onStart(intent, i2);
    }

    public static boolean b() {
        return h;
    }

    public static void a(Context context, int i2, String str, String str2) {
        LogUtil.b("ATTEMPTINGZ TO SEND MAIN", new Object[0]);
        if (b != null) {
            LogUtil.b("SEND TO MAIN", new Object[0]);
            try {
                Bundle bundle = new Bundle();
                bundle.putString("content", str);
                Message obtain = Message.obtain((Handler) null, i2);
                obtain.setData(bundle);
                b.send(obtain);
                LogUtil.b("SENT TO MAIN", new Object[0]);
                return;
            } catch (RemoteException e) {
                b = null;
                return;
            }
        }
        LogUtil.b("SEND NOTIFICATION TO STATUS BAR", new Object[0]);
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) BPLauncher.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        LogUtil.b("APPENDING NOTIFICATION " + str, new Object[0]);
        Notification.Builder builder = new Notification.Builder(context)
                .setSmallIcon(R.drawable.status_bar_icon)
                .setContentTitle(l)
                .setContentText(str)
                .setContentIntent(activity)
                .setWhen(System.currentTimeMillis());
        i = builder.build();
        g = (NotificationManager) context.getSystemService("notification");
        g.notify(str2, R.string.service_notification, i);
        c.showNotificationsAtStartup = true;
    }

    public static void a(String str, int i2) {
        g.cancel(str, i2);
    }

    public static void b(Context context) {
        LogUtil.b("ATTEMPTINGZ TO SEND ACCUMULATED " + k + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + m.size(), new Object[0]);
        if (k <= 0 && m.size() > 0) {
            a(context, 3, "You have " + a(m), "AP general check");
            if (c.showNotificationsAtStartup) {
                n = null;
            }
        }
    }

    public static String a(List<String> list) {
        StringBuffer stringBuffer = new StringBuffer(PlayerData.csf);
        for (int i2 = 0; list != null && i2 < list.size(); i2++) {
            stringBuffer.append(list.get(i2));
            if (i2 < list.size() - 1) {
                stringBuffer.append(", ");
            } else {
                stringBuffer.append("!");
            }
        }
        return stringBuffer.toString();
    }
}

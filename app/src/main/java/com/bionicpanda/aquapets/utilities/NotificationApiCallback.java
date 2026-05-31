package com.bionicpanda.aquapets.utilities;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
class NotificationApiCallback implements ApiResponseCallback {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<Context> f349a;

    private NotificationApiCallback() {
    }

    public void a(Context context) {
        this.f349a = new WeakReference<>(context);
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        List list;
        ConcurrentHashMap concurrentHashMap2;
        boolean z2;
        List list2;
        ConcurrentHashMap concurrentHashMap3;
        boolean z3;
        List list3;
        ConcurrentHashMap concurrentHashMap4;
        boolean z4;
        List list4;
        LogUtil.b("SUCCESFULLY GOT NOTIFICATIONS " + str, new Object[0]);
        NotificationService.c();
        if (str.equalsIgnoreCase("bpapi_success_get_token")) {
            boolean unused = NotificationService.o = true;
        } else if (str.equalsIgnoreCase("bpapi_success_get_notifications")) {
            LogUtil.b("SUCCESFULLY GOT NOTIFICATIONS " + NotificationService.a().size(), new Object[0]);
            boolean unused2 = NotificationService.q = false;
            concurrentHashMap4 = NotificationService.j;
            Iterator it = concurrentHashMap4.entrySet().iterator();
            while (it.hasNext()) {
                if (((com.bionicpanda.aquapets.servercommunication.ServerEvent) ((Map.Entry) it.next()).getValue()).b == 401) {
                    z4 = NotificationService.q;
                    if (!z4) {
                        LogUtil.b("ADDING NEW FRIENDS TO NOTIFICATION", new Object[0]);
                        boolean unused3 = NotificationService.q = true;
                        list4 = NotificationService.m;
                        list4.add("new friends");
                    }
                }
            }
        } else if (str.equalsIgnoreCase("bpapi_success_get_friend_req")) {
            LogUtil.b("SUCCESSFULLY GOT FRIEND REQUESTS " + NotificationService.a().size(), new Object[0]);
            boolean unused4 = NotificationService.r = false;
            concurrentHashMap3 = NotificationService.j;
            Iterator it2 = concurrentHashMap3.entrySet().iterator();
            while (it2.hasNext()) {
                if (((com.bionicpanda.aquapets.servercommunication.ServerEvent) ((Map.Entry) it2.next()).getValue()).b == 400) {
                    z3 = NotificationService.r;
                    if (!z3) {
                        LogUtil.b("ADDING FRIEND REQUEST TO NOTIFICATION", new Object[0]);
                        boolean unused5 = NotificationService.r = true;
                        list3 = NotificationService.m;
                        list3.add("new friend requests");
                    }
                }
            }
        } else if (str.equalsIgnoreCase("bpapi_success_get_refundgifts")) {
            LogUtil.b(String.format("Successfully got gifts " + NotificationService.a().size(), new Object[0]), new Object[0]);
            boolean unused6 = NotificationService.s = false;
            concurrentHashMap2 = NotificationService.j;
            Iterator it3 = concurrentHashMap2.entrySet().iterator();
            while (it3.hasNext()) {
                if (((com.bionicpanda.aquapets.servercommunication.ServerEvent) ((Map.Entry) it3.next()).getValue()).b == 1000) {
                    z2 = NotificationService.s;
                    if (!z2) {
                        LogUtil.b("ADDING GIFT/REFUNDS TO NOTIFICATION", new Object[0]);
                        boolean unused7 = NotificationService.s = true;
                        list2 = NotificationService.m;
                        list2.add("new gifts/refunds");
                    }
                }
            }
        } else if (str.equalsIgnoreCase("bpapi_success_get_wall")) {
            LogUtil.b(String.format("Successfully got messages " + NotificationService.a().size(), new Object[0]), new Object[0]);
            boolean unused8 = NotificationService.t = false;
            concurrentHashMap = NotificationService.j;
            Iterator it4 = concurrentHashMap.entrySet().iterator();
            while (it4.hasNext()) {
                com.bionicpanda.aquapets.servercommunication.ServerEvent aVar = (com.bionicpanda.aquapets.servercommunication.ServerEvent) ((Map.Entry) it4.next()).getValue();
                if (aVar.b == 600) {
                    z = NotificationService.t;
                    if (!z) {
                        LogUtil.b("ADDING MESSAGES TO NOTIFICATION", new Object[0]);
                        boolean unused9 = NotificationService.t = true;
                        list = NotificationService.m;
                        list.add("new messages");
                    }
                }
            }
        }
        NotificationService.b(this.f349a.get());
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject, String str2) {
        LogUtil.c("FAILED TO GET STUFF " + str);
        NotificationService.c();
        NotificationService.b(this.f349a.get());
    }
}

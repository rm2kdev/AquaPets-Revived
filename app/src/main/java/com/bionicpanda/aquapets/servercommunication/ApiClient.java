package com.bionicpanda.aquapets.servercommunication;

import android.content.ContentResolver;
import android.content.Context;
import org.apache.http.impl.client.DefaultHttpClient;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.view.Display;
import android.view.WindowManager;
import com.bionicpanda.aquapets.game.FriendList;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FriendList;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.StringUtil;
import com.bionicpanda.aquapets.utilities.Sha1HashUtil;
import com.bionicpanda.aquapets.servercommunication.HttpMethod;
import com.bionicpanda.aquapets.servercommunication.SessionState;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class ApiClient {
    private static ApiRequestTask A;
    private static ApiRequestTask B;
    private static ApiRequestTask C;
    private static ApiRequestTask D;
    private static ApiRequestTask E;

    /* renamed from: a, reason: collision with root package name */
    private static ApiRequestTask f336a;
    private static ApiRequestTask b;
    private static ApiRequestTask c;
    private static ApiRequestTask d;
    private static ApiRequestTask e;
    private static ApiRequestTask f;
    private static ApiRequestTask g;
    private static ApiRequestTask h;
    private static ApiRequestTask i;
    private static ApiRequestTask j;
    private static ApiRequestTask k;
    private static ApiRequestTask l;
    private static ApiRequestTask m;
    private static ApiRequestTask n;
    private static ApiRequestTask o;
    private static ApiRequestTask p;
    private static ApiRequestTask q;
    private static ApiRequestTask r;
    private static ApiRequestTask s;
    private static ApiRequestTask t;
    private static ApiRequestTask u;
    private static ApiRequestTask v;
    private static ApiRequestTask w;
    private static ApiRequestTask x;
    private static ApiRequestTask y;
    private static ApiRequestTask z;

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, PlayerData playerData) {
        f336a = new ApiRequestTask();
        com.bionicpanda.aquapets.utilities.LogUtil.c("TOKEN URL = https://bpgapiv2.heroku.com/client/sessions.json");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[password]", SessionState.b()));
        f336a.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/sessions.json", arrayList);
        f336a.setMessage(SessionState.g() ? "bpapi_success_get_token" : "bpapi_success_get_token_unconfirmed_email");
        f336a.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        f = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        com.bionicpanda.aquapets.utilities.LogUtil.a("EMAIL = " + str, new Object[0]);
        arrayList.add(new BasicNameValuePair("user[email]", str));
        f.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/recovery/start.json", arrayList);
        f.setMessage("bpapi_success_set_recover");
        f.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2, int i2, String str3, String str4) {
        long currentTimeMillis = System.currentTimeMillis();
        String a2 = Sha1HashUtil.a(new Object[]{str, Long.valueOf(currentTimeMillis)}, "!^J`|n8;&A&7bK3 n.q.Vg''b!Rx0UX|!l`=E,;zxy>ky#<?`%s0RVM`(B=($?_%?EU2]B55u6@y2Obu-2*v(>|]WduN8j}5LchRj|%:EH>h])bM&4ZlD)$#'1^[wbt#");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", str2));
        arrayList.add(new BasicNameValuePair("aquapets[game_data]", str));
        arrayList.add(new BasicNameValuePair("aquapets[level]", String.valueOf(i2 + 1)));
        arrayList.add(new BasicNameValuePair("aquapets[icon]", str3));
        arrayList.add(new BasicNameValuePair("security[timestamp]", String.valueOf(currentTimeMillis)));
        arrayList.add(new BasicNameValuePair("security[signature]", a2));
        arrayList.add(new BasicNameValuePair("aquapets[tank_data]", str4));
        String obj = arrayList.toString();
        int length = obj.length() / 100;
        for (int i3 = 0; i3 < length; i3++) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("save parameters: " + obj.substring(i3 * 100, (i3 + 1) * 100));
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c("save parameters: " + obj.substring(length * 100));
        b = new ApiRequestTask();
        b.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/aquapets/save.json", arrayList);
        b.setMessage("bpapi_success_save_game");
        if (SessionState.f() == null) {
            a(b, bPApplication, fVar, str2);
        } else {
            b.addParameter(new BasicNameValuePair("user[token]", SessionState.f()));
            b.execute(new Object[0]);
        }
    }

    public static void a(ApiRequestTask iVar, BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", str));
        arrayList.add(new BasicNameValuePair("user[password]", SessionState.b()));
        com.bionicpanda.aquapets.utilities.LogUtil.c("password = " + SessionState.b());
        f336a = new ApiRequestTask();
        f336a.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/sessions.json", arrayList, iVar);
        f336a.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("news[timestamp]", String.valueOf(BPApplication.b().lastNotificationCheckTime / 1000)));
        i = new ApiRequestTask();
        i.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/system/news.json", arrayList);
        i.setMessage("bpapi_success_get_notifications");
        i.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2, int i2, String str3, String str4, boolean z2) {
        if (!z2) {
            b(bPApplication, fVar, str, str2, i2, str3, str4, z2);
            return;
        }
        String a2 = StringUtil.a(32);
        d = new ApiRequestTask() { // from class: com.bionicpanda.aquapets.servercommunication.ApiClient.1
            @Override // com.bionicpanda.aquapets.servercommunication.ApiRequestTask
            protected void a() {
                for (NameValuePair nameValuePair : this.l) {
                    if (((BasicNameValuePair) nameValuePair).getName().equalsIgnoreCase("user[email]")) {
                        SessionState.a(((BasicNameValuePair) nameValuePair).getValue());
                        com.bionicpanda.aquapets.utilities.LogUtil.c("SETTING USER EMAIL ON SUCCESSFUL RESPONSE: " + ((BasicNameValuePair) nameValuePair).getValue());
                    }
                    if (((BasicNameValuePair) nameValuePair).getName().equalsIgnoreCase("user[password]")) {
                        SessionState.b(((BasicNameValuePair) nameValuePair).getValue());
                        com.bionicpanda.aquapets.utilities.LogUtil.c("SETTING USER PASSWORD ON SUCCESSFUL RESPONSE: " + ((BasicNameValuePair) nameValuePair).getValue());
                    }
                }
            }

            @Override // com.bionicpanda.aquapets.servercommunication.ApiRequestTask
            protected void a(int i3) {
                switch (i3) {
                    case 60000:
                        for (NameValuePair nameValuePair : this.l) {
                            if (((BasicNameValuePair) nameValuePair).getName().equalsIgnoreCase("user[email]")) {
                                SessionState.a(((BasicNameValuePair) nameValuePair).getValue());
                                com.bionicpanda.aquapets.utilities.LogUtil.c("SETTING USER EMAIL ON SUCCESSFUL RESPONSE: " + ((BasicNameValuePair) nameValuePair).getValue());
                            }
                            if (((BasicNameValuePair) nameValuePair).getName().equalsIgnoreCase("user[password]")) {
                                SessionState.b(((BasicNameValuePair) nameValuePair).getValue());
                                com.bionicpanda.aquapets.utilities.LogUtil.c("SETTING USER PASSWORD ON SUCCESSFUL RESPONSE: " + ((BasicNameValuePair) nameValuePair).getValue());
                            }
                        }
                        break;
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[name]", str.split("@")[0]));
        arrayList.add(new BasicNameValuePair("user[email]", str));
        arrayList.add(new BasicNameValuePair("user[password]", a2));
        arrayList.add(new BasicNameValuePair("user[password_confirmation]", a2));
        arrayList.add(new BasicNameValuePair("user[android_id]", Settings.Secure.getString(bPApplication.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID)));
        arrayList.add(new BasicNameValuePair("user[carrier_id]", BPApplication.n));
        arrayList.add(new BasicNameValuePair("user[tapjoy_snuid]", BPApplication.b().getUUID()));
        arrayList.add(new BasicNameValuePair("confirmed_email", String.valueOf(z2)));
        if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
            arrayList.add(new BasicNameValuePair("user[serial]", Build.SERIAL));
        }
        long currentTimeMillis = System.currentTimeMillis();
        String a3 = Sha1HashUtil.a(new Object[]{str2, Long.valueOf(currentTimeMillis)}, "!^J`|n8;&A&7bK3 n.q.Vg''b!Rx0UX|!l`=E,;zxy>ky#<?`%s0RVM`(B=($?_%?EU2]B55u6@y2Obu-2*v(>|]WduN8j}5LchRj|%:EH>h])bM&4ZlD)$#'1^[wbt#");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new BasicNameValuePair("user[email]", str));
        arrayList2.add(new BasicNameValuePair("aquapets[game_data]", str2));
        arrayList2.add(new BasicNameValuePair("security[timestamp]", String.valueOf(currentTimeMillis)));
        arrayList2.add(new BasicNameValuePair("security[signature]", a3));
        arrayList2.add(new BasicNameValuePair("aquapets[level]", String.valueOf(i2 + 1)));
        arrayList2.add(new BasicNameValuePair("aquapets[icon]", str3));
        arrayList2.add(new BasicNameValuePair("aquapets[tank_data]", str4));
        b = new ApiRequestTask();
        b.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/aquapets/save.json", arrayList2);
        b.setMessage("bpapi_success_registration");
        f336a = new ApiRequestTask();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new BasicNameValuePair("user[email]", str));
        arrayList3.add(new BasicNameValuePair("user[password]", a2));
        com.bionicpanda.aquapets.utilities.LogUtil.c("password = " + SessionState.b());
        f336a.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/sessions.json", arrayList3, b);
        d.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/users.json", arrayList, f336a);
        d.execute(new Object[0]);
    }

    public static void b(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2, int i2, String str3, String str4, boolean z2) {
        e = new ApiRequestTask();
        String a2 = StringUtil.a(32);
        SessionState.b(a2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[name]", str.split("@")[0]));
        arrayList.add(new BasicNameValuePair("user[email]", str));
        arrayList.add(new BasicNameValuePair("user[password]", a2));
        arrayList.add(new BasicNameValuePair("user[password_confirmation]", a2));
        arrayList.add(new BasicNameValuePair("user[android_id]", Settings.Secure.getString(bPApplication.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID)));
        arrayList.add(new BasicNameValuePair("user[carrier_id]", BPApplication.n));
        arrayList.add(new BasicNameValuePair("user[tapjoy_snuid]", BPApplication.b().getUUID()));
        arrayList.add(new BasicNameValuePair("confirmed_email", String.valueOf(z2)));
        if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
            arrayList.add(new BasicNameValuePair("user[serial]", Build.SERIAL));
        }
        e.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/users.json", arrayList);
        e.setMessage("bpapi_success_send_unconfirmed_email");
        e.execute(new Object[0]);
    }

    public static void b(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", str));
        c = new ApiRequestTask();
        c.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/aquapets/load.json", arrayList);
        c.setMessage("bpapi_success_load_game");
        if (SessionState.f() == null) {
            a(c, bPApplication, fVar, str);
        } else {
            c.addParameter(new BasicNameValuePair("user[token]", SessionState.f()));
            c.execute(new Object[0]);
        }
    }

    public static void b(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        new ArrayList();
        l = new ApiRequestTask();
        l.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/system/version.json?product=aqua_pets", null);
        l.setMessage("bpapi_success_getversion");
        l.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("recovery[pin]", str3));
        arrayList.add(new BasicNameValuePair("user[name]", str.split("@")[0]));
        arrayList.add(new BasicNameValuePair("user[email]", str));
        arrayList.add(new BasicNameValuePair("user[password]", str2));
        arrayList.add(new BasicNameValuePair("user[password_confirmation]", str2));
        arrayList.add(new BasicNameValuePair("user[android_id]", Settings.Secure.getString(bPApplication.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID)));
        arrayList.add(new BasicNameValuePair("user[carrier_id]", BPApplication.n));
        arrayList.add(new BasicNameValuePair("user[tapjoy_snuid]", BPApplication.b().getUUID()));
        if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
            arrayList.add(new BasicNameValuePair("user[serial]", Build.SERIAL));
        }
        g = new ApiRequestTask();
        g.setMessage("bpapi_success_recovering_account");
        com.bionicpanda.aquapets.utilities.LogUtil.c("DISPATCHING LOAD GAME, FIRST TELLING SERVER OF LOAD ATTEMPT, THEN GET TOKEN, THEN LOAD GAME");
        g.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/recovery/attempt.json", arrayList, null);
        g.execute(new Object[0]);
    }

    public static void b(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("recovery[pin]", str3));
        arrayList.add(new BasicNameValuePair("user[name]", str.split("@")[0]));
        arrayList.add(new BasicNameValuePair("user[email]", str));
        arrayList.add(new BasicNameValuePair("user[password]", str2));
        arrayList.add(new BasicNameValuePair("user[password_confirmation]", str2));
        arrayList.add(new BasicNameValuePair("user[android_id]", Settings.Secure.getString(bPApplication.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID)));
        arrayList.add(new BasicNameValuePair("user[carrier_id]", BPApplication.n));
        arrayList.add(new BasicNameValuePair("user[tapjoy_snuid]", BPApplication.b().getUUID()));
        if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
            arrayList.add(new BasicNameValuePair("user[serial]", Build.SERIAL));
        }
        D = new ApiRequestTask();
        D.setMessage("bpapi_success_check_secret_code");
        D.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/recovery/attempt.json", arrayList);
        D.execute(new Object[0]);
    }

    public static void c(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        h = new ApiRequestTask();
        h.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/time/now.json", null);
        h.setMessage(str);
        h.execute(new Object[0]);
    }

    public static void d(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        m = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[username]", str));
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        m.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/set_username.json", arrayList, null);
        m.setMessage("bpapi_success_set_nickname");
        m.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, ArrayList<String> arrayList) {
        n = new ApiRequestTask();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList2.add(new BasicNameValuePair("user[token]", SessionState.f()));
        arrayList2.add(new BasicNameValuePair("invite[type]", str));
        arrayList2.add(new BasicNameValuePair("invite[value]", StringUtil.a(arrayList, ",")));
        n.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/invites.json", arrayList2);
        n.setMessage("bpapi_success_send_friend_req");
        n.execute(new Object[0]);
    }

    public static void e(final BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, final String str) {
        o = new ApiRequestTask() { // from class: com.bionicpanda.aquapets.servercommunication.ApiClient.2
            @Override // com.bionicpanda.aquapets.servercommunication.ApiRequestTask
            protected void a() {
                PlayerData b2 = BPApplication.b();
                String str2 = b2.getClaimableEventRegistry().get(str);
                if (!StringUtil.a(str2)) {
                    FriendRequestEvent cVar = new FriendRequestEvent();
                    cVar.a(str2.split("\\|"));
                    FriendList.a(cVar.e);
                    b2.removeClaimableFromRegistry(str);
                    ((BPApplication) bPApplication.getApplicationContext()).b(b2);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Friends", FriendList.b());
                }
            }

            @Override // com.bionicpanda.aquapets.servercommunication.ApiRequestTask
            protected void a(int i2) {
                PlayerData b2 = BPApplication.b();
                String str2 = b2.getClaimableEventRegistry().get(str);
                if (!StringUtil.a(str2)) {
                    FriendRequestEvent cVar = new FriendRequestEvent();
                    cVar.a(str2.split("\\|"));
                    cVar.f = false;
                    b2.addClaimableToRegistry(cVar);
                    ((BPApplication) bPApplication.getApplicationContext()).b(b2);
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        arrayList.add(new BasicNameValuePair("invite[uuid]", str));
        o.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/invites/claim.json", arrayList);
        o.setMessage("bpapi_success_accept_friend_req");
        o.execute(new Object[0]);
    }

    public static void c(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        p = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        p.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/client/friendlist.json", arrayList);
        p.setMessage("bpapi_success_get_friend_list");
        p.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, ArrayList<String> arrayList) {
        q = new ApiRequestTask();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList2.add(new BasicNameValuePair("user[token]", SessionState.f()));
        arrayList2.add(new BasicNameValuePair("friend_fbids", new JSONArray((Collection) arrayList).toString()));
        q.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/profile.json", arrayList2);
        q.execute(new Object[0]);
    }

    public static void f(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        r = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("username", str));
        com.bionicpanda.aquapets.utilities.LogUtil.c("get friend URL = https://bpgapiv2.heroku.com/aquapets/tank.json");
        com.bionicpanda.aquapets.utilities.LogUtil.c("get friend params = " + arrayList);
        r.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/aquapets/tank.json", arrayList);
        r.setMessage("bpapi_success_get_friend_tank");
        r.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            if ("fbid".equalsIgnoreCase(str)) {
                arrayList.add(new BasicNameValuePair("profile[fbid]", map.get(str)));
            }
        }
        if (arrayList.size() != 0) {
            arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
            arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
            s = new ApiRequestTask();
            s.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/profile.json", arrayList);
            s.setMessage("bpapi_success_set_profile_data");
            s.execute(new Object[0]);
        }
    }

    public static void a(Context context, String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        final ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = context.getContentResolver();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String string = Settings.Secure.getString(contentResolver, TapjoyConstants.TJC_ANDROID_ID);
        String str7 = PlayerData.csf;
        try {
            String deviceId = telephonyManager.getDeviceId();
            String subscriberId = deviceId == null ? telephonyManager.getSubscriberId() : deviceId;
            if (subscriberId != null) {
                str7 = subscriberId;
            }
        } catch (SecurityException unused) {
        }
        str5 = PlayerData.csf;
        if (Integer.parseInt(Build.VERSION.SDK) >= 9) {
            try {
                str5 = Build.SERIAL;
            } catch (SecurityException unused2) {
            }
        }
        try {
            str6 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e2) {
            str6 = null;
        }
        String macAddress = ((WifiManager) context.getSystemService(TapjoyConstants.TJC_CONNECTION_TYPE_WIFI)).getConnectionInfo().getMacAddress();
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr = new String[16];
        strArr[0] = string;
        strArr[1] = str7;
        strArr[2] = Locale.getDefault().getCountry();
        strArr[3] = Build.MANUFACTURER;
        strArr[4] = Build.MODEL;
        strArr[5] = "aquapets";
        strArr[6] = str6;
        strArr[7] = macAddress;
        strArr[8] = PlayerData.csf + Build.VERSION.SDK_INT;
        strArr[9] = String.format("%dx%d", Integer.valueOf(defaultDisplay.getWidth()), Integer.valueOf(defaultDisplay.getHeight()));
        strArr[10] = str5;
        if (StringUtil.a(str4)) {
            str4 = "Unknown";
        }
        strArr[11] = str4;
        if (StringUtil.a(str)) {
            str = "Unknown";
        }
        strArr[12] = str;
        if (StringUtil.a(str3)) {
            str3 = "Unknown";
        }
        strArr[13] = str3;
        if (StringUtil.a(str2)) {
            str2 = "Unknown";
        }
        strArr[14] = str2;
        strArr[15] = String.valueOf(currentTimeMillis);
        final String a2 = Sha1HashUtil.a(strArr, "[B_91([etH!v^DVWkv2bFZ{e+vMi?=csICO4v/1.~$=;39vG1TEaPY')\u007f4x9It~0?KR/G)1(rSK[E:7:@PXGnx3{M9c$oi]sm3(m9ms.b<i}0B?jpVKbu]k6Q?k-O3 ;");
        arrayList.add(new BasicNameValuePair(TapjoyConstants.TJC_TIMESTAMP, String.valueOf(currentTimeMillis)));
        arrayList.add(new BasicNameValuePair("digest", a2));
        arrayList.add(new BasicNameValuePair(TapjoyConstants.TJC_ANDROID_ID, strArr[0]));
        arrayList.add(new BasicNameValuePair("carrier_id", strArr[1]));
        arrayList.add(new BasicNameValuePair(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, strArr[2]));
        arrayList.add(new BasicNameValuePair("device_make", strArr[3]));
        arrayList.add(new BasicNameValuePair("device_model", strArr[4]));
        arrayList.add(new BasicNameValuePair("game_name", strArr[5]));
        arrayList.add(new BasicNameValuePair("game_version", strArr[6]));
        arrayList.add(new BasicNameValuePair(TapjoyConstants.TJC_DEVICE_MAC_ADDRESS, strArr[7]));
        arrayList.add(new BasicNameValuePair(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, strArr[8]));
        arrayList.add(new BasicNameValuePair("resolution", strArr[9]));
        arrayList.add(new BasicNameValuePair(TapjoyConstants.TJC_DEVICE_SERIAL_ID, strArr[10]));
        arrayList.add(new BasicNameValuePair("utm_campaign", strArr[11]));
        arrayList.add(new BasicNameValuePair("utm_content", strArr[12]));
        arrayList.add(new BasicNameValuePair("utm_medium", strArr[13]));
        arrayList.add(new BasicNameValuePair("utm_source", strArr[14]));
        new Thread(new Runnable() { // from class: com.bionicpanda.aquapets.servercommunication.ApiClient.3
            @Override // java.lang.Runnable
            public void run() {
                DefaultHttpClient newInstance = new DefaultHttpClient();
                try {
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("URLConnections - Running INSTALL REFER: %s", a2));
                    HttpPost httpPost = new HttpPost("https://bionicpandagamesapi.heroku.com/api/v1/track/install/aquapets.json");
                    httpPost.setEntity(new UrlEncodedFormEntity(arrayList));
                    com.bionicpanda.aquapets.utilities.LogUtil.c("RESPONSE = " + StringUtil.a(newInstance.execute(httpPost).getEntity().getContent()));
                } catch (Exception e3) {
                    com.bionicpanda.aquapets.utilities.LogUtil.c("SERVER NOT AVAILABLE EXCEPTION " + e3);
                    com.bionicpanda.aquapets.utilities.LogUtil.a(e3);
                } finally {
                    newInstance.getConnectionManager().shutdown();
                }
            }
        }).start();
    }

    public static void d(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        t = new ApiRequestTask();
        t.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/client/invites.json", arrayList);
        t.setMessage("bpapi_success_get_friend_req");
        t.execute(new Object[0]);
    }

    public static void e(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        u = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        com.bionicpanda.aquapets.utilities.LogUtil.c("get friend URL = https://bpgapiv2.heroku.com/aquapets/random.json");
        com.bionicpanda.aquapets.utilities.LogUtil.c("get friend params = " + arrayList);
        u.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/aquapets/random.json", arrayList);
        u.setMessage("bpapi_success_get_random_tank");
        u.execute(new Object[0]);
    }

    public static void g(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        k = new ApiRequestTask();
        k.setup(bPApplication, HttpMethod.GET, fVar, "https://bionicpandagamesapi.heroku.com/client/tapjoy/retrieve?identity=" + str, null);
        k.setMessage("bpapi_success_get_notifications");
        j = new ApiRequestTask();
        j.setup(bPApplication, HttpMethod.GET, fVar, "https://bionicpandagamesapi.heroku.com/client/tapjoy/check?identity=" + str, null, k);
        j.execute(new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.b("GETTING TAPJOY PEARLS", new Object[0]);
    }

    public static void h(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        c(bPApplication, fVar, str, null, null);
    }

    public static void c(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2, String str3) {
        v = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        arrayList.add(new BasicNameValuePair("gift[entity]", str));
        arrayList.add(new BasicNameValuePair("gift[quantity]", "1"));
        if (!StringUtil.a(str2) && !StringUtil.a(str3)) {
            arrayList.add(new BasicNameValuePair("gift[to]", str3));
            arrayList.add(new BasicNameValuePair("gift[type]", str2));
        }
        v.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/client/gifts.json", arrayList);
        v.setMessage("bpapi_success_send_gift");
        v.execute(new Object[0]);
    }

    public static void i(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        w = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        arrayList.add(new BasicNameValuePair("uuid", str));
        w.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/client/gifts.json", arrayList);
        w.setMessage("bpapi_success_accept_gift");
        w.execute(new Object[0]);
    }

    public static void f(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        x = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        x.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/client/gifts.json", arrayList);
        x.setMessage("bpapi_success_get_refundgifts");
        x.execute(new Object[0]);
    }

    public static void j(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        y = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("longUrl", str));
        arrayList.add(new BasicNameValuePair("key", "AIzaSyDzWI6k83-67EqmJ5XPHxNtr5Rpvkgr3NE"));
        y.setup(bPApplication, HttpMethod.JSON_POST, fVar, "https://www.googleapis.com/urlshortener/v1/url", arrayList);
        y.setMessage("bpapi_success_shorten_url");
        y.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, boolean z2) {
        z = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("uuid", str));
        if (z2) {
            arrayList.add(new BasicNameValuePair("delete_all", String.valueOf(true)));
        }
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        z.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/aquapets/messages/delete.json", arrayList);
        z.setMessage("bpapi_success_send_removed_comments");
        z.execute(new Object[0]);
    }

    public static void k(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str) {
        B = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        if (str != null && !StringUtil.a(str)) {
            arrayList.add(new BasicNameValuePair("username", str));
        }
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        B.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/aquapets/messages.json", arrayList);
        B.setMessage("bpapi_success_get_wall");
        B.execute(new Object[0]);
    }

    public static void a(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, String str2) {
        C = new ApiRequestTask();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("username", str));
        arrayList.add(new BasicNameValuePair(ApiRequestTask.JSON_BODY_TAG, str2));
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        C.setup(bPApplication, HttpMethod.POST, fVar, "https://bpgapiv2.heroku.com/aquapets/messages/new.json", arrayList);
        C.setMessage("bpapi_success_send_new_comment");
        C.execute(new Object[0]);
    }

    public static void b(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, boolean z2) {
        A = new ApiRequestTask();
        String str2 = z2 ? "https://bpgapiv2.heroku.com/client/mute.json" : "https://bpgapiv2.heroku.com/client/unmute.json";
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("user[email]", SessionState.a()));
        arrayList.add(new BasicNameValuePair("user[token]", SessionState.f()));
        arrayList.add(new BasicNameValuePair("username", str));
        A.setup(bPApplication, HttpMethod.POST, fVar, str2, arrayList);
        A.setMessage(z2 ? "bpapi_success_send_muted_user" : "bpapi_success_send_unmuted_user");
        A.execute(new Object[0]);
    }

    public static void g(BPApplication bPApplication, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar) {
        E = new ApiRequestTask();
        E.setup(bPApplication, HttpMethod.GET, fVar, "https://bpgapiv2.heroku.com/sales.json", null);
        E.setMessage("bpapi_sales_success");
        E.execute(new Object[0]);
    }
}

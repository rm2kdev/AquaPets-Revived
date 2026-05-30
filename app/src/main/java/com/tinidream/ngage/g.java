package com.tinidream.ngage;

import android.annotation.SuppressLint;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import android.util.Log;
import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.internal.ServerProtocol;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.util.InetAddressUtils;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    nGage f562a;
    String c;
    int d;
    int e;
    int f;
    String g;
    int h;
    b[] o;
    o[] p;
    String t;
    String u;
    String v;
    String w;
    String[] b = {"Bronze", "Silver", "Gold", "Platinum"};
    int i = 1;
    int j = 0;
    int k = 1;
    int l = 0;
    final int m = 0;
    final int n = 1;
    int q = 4;
    int r = 3;
    String s = "No data available.";
    String x = PlayerData.csf;

    public g(nGage ngage) {
        this.t = PlayerData.csf;
        this.u = PlayerData.csf;
        this.v = PlayerData.csf;
        this.w = PlayerData.csf;
        this.f562a = ngage;
        if (ngage.b) {
            this.c = "http://engage-1.pxladdicts.com";
        } else {
            this.c = "http://engage.pxladdicts.com";
        }
        try {
            this.t = Build.VERSION.RELEASE.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_");
            this.u = Build.DEVICE.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_");
            this.v = Build.MODEL.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_");
            this.w = Build.PRODUCT.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "_");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String a(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(str.getBytes("iso-8859-1"), 0, str.length());
        byte[] digest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            int i = (b >>> 4) & 15;
            int i2 = 0;
            while (true) {
                sb.append((i < 0 || i > 9) ? (char) ((i - 10) + 97) : (char) (i + 48));
                int i3 = b & 15;
                int i4 = i2 + 1;
                if (i2 > 0) {
                    break;
                }
                i2 = i4;
                i = i3;
            }
        }
        return sb.toString();
    }

    private static String a(boolean z) {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        InetAddressUtils.isIPv4Address(inetAddress.getHostAddress().toUpperCase(Locale.ENGLISH));
                        return Formatter.formatIpAddress(inetAddress.hashCode());
                    }
                }
            }
        } catch (Exception e) {
        }
        return PlayerData.csf;
    }

    @SuppressLint({"NewApi"})
    private static String b(String str) {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (str == null || networkInterface.getName().equalsIgnoreCase(str)) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return PlayerData.csf;
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception e) {
        }
        return PlayerData.csf;
    }

    private boolean b(JSONObject jSONObject) {
        try {
            if (jSONObject.has("prompt")) {
                if (jSONObject.getInt("prompt") == 404) {
                    this.s = "App/API key not found.";
                } else if (jSONObject.getInt("prompt") == 400) {
                    this.s = "App found, but no campaign Actions are setup.";
                } else if (jSONObject.getInt("prompt") == 401) {
                    this.s = "Campaign is setup, but not on a testing device (testing devices can be specified in the dashboard).";
                } else if (jSONObject.getInt("prompt") == 405) {
                    this.s = "Publishing for your app is paused.";
                } else if (jSONObject.getInt("prompt") == 406) {
                    this.s = "No apps available to show. Try again later.";
                } else {
                    this.s = "Unspecified error code " + jSONObject.getInt("prompt") + ". Please upgrade your SDK version to get the latest server messages.";
                }
                Log.e(nGage.g, this.s);
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private static String d() {
        try {
            StringBuffer stringBuffer = new StringBuffer(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/sys/class/net/eth0/address"));
            char[] cArr = new char[1024];
            while (true) {
                int read = bufferedReader.read(cArr);
                if (read == -1) {
                    bufferedReader.close();
                    return stringBuffer.toString().toUpperCase(Locale.ENGLISH).substring(0, 17);
                }
                stringBuffer.append(String.valueOf(cArr, 0, read));
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    final String a() {
        String str;
        String d;
        String str2 = PlayerData.csf;
        try {
            String string = Settings.Secure.getString(this.f562a.d.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
            if (string != null && !string.equals(PlayerData.csf)) {
                str2 = String.valueOf(PlayerData.csf) + "/android_id/" + string;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            String deviceId = ((TelephonyManager) this.f562a.d.getSystemService("phone")).getDeviceId();
            if (deviceId != null && deviceId != PlayerData.csf) {
                str2 = String.valueOf(str2) + "/imei/" + deviceId;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            if (Build.VERSION.SDK_INT >= 9) {
                d = b("wlan0");
                if (d == null || d.equals(PlayerData.csf)) {
                    d = b("eth0");
                }
            } else {
                d = d();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            if (d != null && !d.equals(PlayerData.csf)) {
                str = String.valueOf(str2) + "/mac_address/" + d;
                String a2 = a(true);
                return (a2 == null || a2.equals(PlayerData.csf)) ? str : String.valueOf(str) + "/ip_address/" + a2;
            }
            String a22 = a(true);
            if (a22 == null) {
                return str;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            return str;
        }
        str = str2;
    }

    final String a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        try {
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
            String str3 = String.valueOf(this.c) + "/engage/" + str + "/api_key/" + this.f562a.i + "/identifier/" + this.f562a.h + "/version/" + this.f562a.c + "/osversion/" + this.t + "/devicetype/" + this.u + "/devicemodel/" + this.v + "/deviceproduct/" + this.w + "/bundle_id/" + this.x + str2;
            nGage.log(str3);
            HttpResponse execute = defaultHttpClient.execute(new HttpGet(str3));
            int statusCode = execute.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(execute.getEntity().getContent()));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                }
                nGage.log(sb.toString());
            } else if (statusCode == 500) {
                StringBuilder sb2 = new StringBuilder();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(execute.getEntity().getContent()));
                while (true) {
                    String readLine2 = bufferedReader2.readLine();
                    if (readLine2 == null) {
                        break;
                    }
                    sb2.append(readLine2);
                }
                nGage.log(sb2.toString());
            } else {
                nGage.log("Failed to sent data. statusCode=" + statusCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    final void a(int i, int i2, int i3, int i4, int i5) {
        new Thread(new i(this, i, i2, i3, i4, i5)).start();
    }

    final void a(String str, long j, boolean z) {
        try {
            String str2 = String.valueOf(a()) + "/action_name/" + str;
            if (z) {
                str2 = String.valueOf(str2) + "/value/" + j;
            }
            new JSONObject(a("completeaction", str2)).getJSONObject("result");
            this.f562a.s = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    final void a(JSONObject jSONObject) {
        try {
            if (!b(jSONObject)) {
                this.d = jSONObject.getInt("testing");
                this.e = jSONObject.getInt("total_seconds");
                this.f = jSONObject.getInt("seconds_left");
                this.g = jSONObject.getString("info");
                this.h = jSONObject.getInt("ring_creator_app_id");
                this.i = jSONObject.getInt("show_highlight");
                this.j = jSONObject.getInt("show_action_dialog");
                this.k = jSONObject.getInt("show_arrow");
                this.l = jSONObject.getInt("arrow_type");
                if (this.f562a.f570a) {
                    this.d = 1;
                }
                JSONArray jSONArray = jSONObject.getJSONArray("apps");
                this.q = jSONArray.length();
                this.o = new b[this.q];
                for (int i = 0; i < this.q; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i).getJSONObject("info");
                    JSONArray jSONArray2 = jSONArray.getJSONObject(i).getJSONArray("actions");
                    this.o[i] = new b(jSONArray2.length());
                    this.o[i].f560a = jSONObject2.getInt("id");
                    this.o[i].b = jSONObject2.getInt("account_id");
                    this.o[i].c = jSONObject2.getString(TapjoyConstants.TJC_EVENT_IAP_NAME);
                    this.o[i].d = jSONObject2.getString("bundle_id");
                    this.o[i].f = jSONObject2.getString("app_url");
                    this.o[i].i = jSONObject2.getString("app_icon_url");
                    this.o[i].g = jSONObject2.getString(TapjoyConstants.TJC_PLATFORM);
                    this.o[i].j = jSONObject2.getString("app_open_url");
                    this.o[i].e = jSONObject2.getString("prestitial");
                    this.o[i].k = jSONObject2.getString("currency_name");
                    this.o[i].h = jSONObject2.getString("interstitial_image_url");
                    this.o[i].l = jSONObject2.getInt("campaign_id");
                    this.o[i].m = new a[jSONArray2.length()];
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                        this.o[i].m[i2] = new a();
                        this.o[i].m[i2].c = jSONObject3.getInt(ServerProtocol.DIALOG_PARAM_TYPE);
                        this.o[i].m[i2].d = jSONObject3.getString("custom_action_name");
                        this.o[i].m[i2].e = jSONObject3.getString("description");
                        this.o[i].m[i2].h = jSONObject3.getString("icon_image");
                        this.o[i].m[i2].f559a = jSONObject3.getInt("id");
                        this.o[i].m[i2].i = jSONObject3.getInt("superset_id");
                        this.o[i].m[i2].j = jSONObject3.getInt("achievement_set_action_id");
                        this.o[i].m[i2].k = jSONObject3.getInt("action_type_id");
                        this.o[i].m[i2].l = jSONObject3.getInt("advertiser_app_id");
                        this.o[i].m[i2].b = jSONObject3.getInt("tier_id");
                        this.o[i].m[i2].g = jSONObject3.getInt("count_required");
                        this.o[i].m[i2].f = jSONObject3.getInt("count_current");
                        this.o[i].m[i2].m = jSONObject3.getInt("completed");
                        this.o[i].m[i2].n = jSONObject3.getString("usd_amount");
                        this.o[i].m[i2].o = jSONObject3.getInt("campaign_id");
                    }
                }
                this.p = new o[this.o[0].m.length];
                for (int i3 = 0; i3 < this.p.length; i3++) {
                    JSONObject jSONObject4 = jSONObject.getJSONObject("rewards").getJSONObject(this.b[i3 + 1].toLowerCase());
                    this.p[i3] = new o();
                    this.p[i3].f577a = this.b[i3];
                    this.p[i3].b = jSONObject4.getInt("id");
                    this.p[i3].c = jSONObject4.getInt("superset_id");
                    this.p[i3].d = jSONObject4.getInt("tier_id");
                    this.p[i3].e = jSONObject4.getString("image_url");
                    this.p[i3].g = jSONObject4.getInt("ready_to_claim");
                    this.p[i3].h = jSONObject4.getInt("claimed");
                    this.p[i3].f = jSONObject4.getString("usd_amount");
                    this.p[i3].i = jSONObject4.getInt("currency_amount");
                    this.p[i3].j = jSONObject4.getInt("show_currency_icon");
                }
                this.s = null;
            }
            this.f562a.s = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    final int b() {
        try {
            JSONObject jSONObject = new JSONObject(a("getpendingrewards", a())).getJSONObject("result");
            if (b(jSONObject)) {
                return 0;
            }
            return jSONObject.getInt("currency_amount");
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    final void b(String str, long j, boolean z) {
        new Thread(new j(this, str, j, z)).start();
    }

    final void c() {
        try {
            a(new JSONObject(a("getachievements", a())).getJSONObject("result"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

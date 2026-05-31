package com.bionicpanda.aquapets.utilities;

import android.content.Context;
import com.flurry.android.FlurryAgent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FlurryAnalytics {

    /* renamed from: a, reason: collision with root package name */
    private static com.b.a.a.FacebookLoginHelper f340a;
    private static JSONObject b;
    private static Map<String, String> c;

    public static void a(Context context, String str) {
        if (f340a == null) {
            f340a = new com.b.a.a.d(context, str);
            b = new JSONObject();
            c = new HashMap();
        }
    }

    public static void a(String str, int i) {
        try {
            b.put(str, i);
            c.put(str, Integer.toString(i));
        } catch (JSONException e) {
            LogUtil.c(String.format("WARNING: Unable to set super property %s => %d", str, Integer.valueOf(i)), new Object[0]);
            LogUtil.c(e);
        }
    }

    public static void a(String str, String str2) {
        try {
            b.put(str, str2);
            c.put(str, str2);
        } catch (JSONException e) {
            LogUtil.c(String.format("WARNING: Unable to set super property %s => %s", str, str2), new Object[0]);
            LogUtil.c(e);
        }
    }

    public static void a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            b(str, jSONObject);
        } catch (Exception e) {
            LogUtil.c("Error trying to track event %s", str);
            LogUtil.c(e);
        }
    }

    private static void b(String str, JSONObject jSONObject) {
        try {
            HashMap hashMap = new HashMap(c);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            FlurryAgent.logEvent(str, hashMap);
        } catch (JSONException e) {
            LogUtil.c("Error trying to track event %s", str);
            LogUtil.c(e);
        }
    }

    public static void a() {
        if (f340a == null) {
            LogUtil.c("WARNING: Call to 'push' with null tracker! Make sure 'initialize' has been called!", new Object[0]);
        } else {
            f340a.a();
        }
    }

    public static void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Channel", str);
            a("Friend Request", jSONObject);
        } catch (JSONException e) {
            LogUtil.c("ERROR: Unable to track event: %s", "Friend Request");
            LogUtil.c(e);
        }
    }

    public static void b(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Channel", str);
            jSONObject.put("Gift", str2);
            a("Send Gift", jSONObject);
        } catch (JSONException e) {
            LogUtil.c("ERROR: Unable to track event: %s", "Send Gift");
            LogUtil.c(e);
        }
    }

    public static void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Channel", str);
            a("Message Sent", jSONObject);
        } catch (JSONException e) {
            LogUtil.c("ERROR: Unable to track event: %s", "Message Sent");
            LogUtil.c(e);
        }
    }

    public static void c(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Channel", str);
            a("Tank Share", jSONObject);
        } catch (JSONException e) {
            LogUtil.c("ERROR: Unable to track event: %s", "Tank Share");
            LogUtil.c(e);
        }
    }

    public static void a(String str, String str2, String str3, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!StringUtil.a(str2)) {
                jSONObject.put("ID", str2 + "_" + i + "_" + str3);
            }
            jSONObject.put("Currency", str3);
            jSONObject.put("Cost", Integer.toString(i));
            a(str, jSONObject);
            if (str3.equalsIgnoreCase("pearls")) {
                a("Pearls", jSONObject);
            }
        } catch (JSONException e) {
            LogUtil.c("ERROR: Unable to track event: %s", str);
            LogUtil.c(e);
        }
    }

    public static void a(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Source", str);
            jSONObject.put("Purchase", str2);
            jSONObject.put("Price", str3);
            a("Currency Purchase", jSONObject);
        } catch (Exception e) {
            LogUtil.c("ERROR: Unable to track event: %s", "Currency Purchase");
            LogUtil.c(e);
        }
    }
}

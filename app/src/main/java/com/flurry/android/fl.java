package com.flurry.android;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bionicpanda.aquapets.game.PlayerData;
import java.io.Closeable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;

/* loaded from: classes.dex */
final class fl {
    fl() {
    }

    static String sanitize(String str) {
        return str == null ? PlayerData.csf : str.length() > 255 ? str.substring(0, 255) : str;
    }

    static String D(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            cy.g("FlurryAgent", "Cannot encode '" + str + "'");
            return PlayerData.csf;
        }
    }

    private static String E(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            cy.g("FlurryAgent", "Cannot decode '" + str + "'");
            return PlayerData.csf;
        }
    }

    static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
            }
        }
    }

    static byte[] F(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(str.getBytes(), 0, str.length());
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            cy.d("FlurryAgent", "Unsupported SHA1: " + e.getMessage());
            return null;
        }
    }

    static String d(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length << 1);
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        for (byte b : bArr) {
            sb.append(cArr[(byte) ((b & 240) >> 4)]);
            sb.append(cArr[(byte) (b & 15)]);
        }
        return sb.toString();
    }

    static boolean g(long j) {
        if (System.currentTimeMillis() > j) {
            return false;
        }
        return true;
    }

    static boolean a(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    static HttpResponse a(String str, int i, int i2, boolean z) {
        try {
            HttpGet httpGet = new HttpGet(str);
            BasicHttpParams basicHttpParams = new BasicHttpParams();
            HttpConnectionParams.setConnectionTimeout(basicHttpParams, 10000);
            HttpConnectionParams.setSoTimeout(basicHttpParams, 15000);
            basicHttpParams.setParameter("http.protocol.handle-redirects", Boolean.valueOf(z));
            return ch.a(basicHttpParams).execute(httpGet);
        } catch (UnknownHostException e) {
            cy.c("FlurryAgent", "Unknown host: " + e.getMessage());
            return null;
        } catch (Exception e2) {
            cy.a("FlurryAgent", "Failed to hit URL: " + str, e2);
            return null;
        }
    }

    static int a(Context context, int i) {
        return Math.round(i / context.getResources().getDisplayMetrics().density);
    }

    static int b(Context context, int i) {
        return Math.round(context.getResources().getDisplayMetrics().density * i);
    }

    static int q(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    static int r(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    static int s(Context context) {
        return a(context, q(context));
    }

    static int t(Context context) {
        return a(context, r(context));
    }

    static int u(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    static String G(String str) {
        return str.replace("'", "\\'").replace("\\n", PlayerData.csf).replace("\\r", PlayerData.csf).replace("\\t", PlayerData.csf);
    }

    static Map<String, String> H(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split("&")) {
                String[] split = str2.split("=");
                if (!split[0].equals("event")) {
                    hashMap.put(E(split[0]), E(split[1]));
                }
            }
        }
        return hashMap;
    }
}

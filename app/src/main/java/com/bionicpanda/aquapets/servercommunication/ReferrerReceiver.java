package com.bionicpanda.aquapets.servercommunication;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes.dex */
public class ReferrerReceiver extends BroadcastReceiver {
    private static String a(String str, String str2) {
        String[] split = str.split("&");
        for (int i = 0; i < split.length; i++) {
            String[] split2 = split[i].split("=");
            if (split2.length == 2) {
                try {
                    if (URLDecoder.decode(split2[0], "UTF-8").equalsIgnoreCase(str2)) {
                        return URLDecoder.decode(split2[1], "UTF-8");
                    }
                } catch (UnsupportedEncodingException e) {
                    com.bionicpanda.aquapets.utilities.LogUtil.b(e);
                }
            }
        }
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                extras.containsKey(null);
            }
        } catch (Exception e) {
            return;
        }
        if (intent == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            return;
        }
        String stringExtra = intent.getStringExtra("referrer");
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        try {
            if (!stringExtra.contains("=")) {
                stringExtra = URLDecoder.decode(stringExtra, "UTF-8");
            }
        } catch (UnsupportedEncodingException e2) {
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("Referrer received: " + stringExtra, new Object[0]);
        String a2 = a(stringExtra, "utm_source");
        String a3 = a(stringExtra, "utm_medium");
        String a4 = a(stringExtra, "utm_campaign");
        String a5 = a(stringExtra, "utm_content");
        String a6 = a(stringExtra, "utm_term");
        if (a2 == null) {
            a2 = "unknown";
        }
        if (a3 == null) {
            a3 = "unknown";
        }
        if (a4 == null) {
            a4 = "unknown";
        }
        if (a5 == null) {
            a5 = "unknown";
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("aqua_pets_PREFS", 0).edit();
        edit.putString("utm_source", a2);
        edit.putString("utm_medium", a3);
        edit.putString("utm_campaign", a4);
        edit.putString("utm_content", a5);
        if (a6 != null) {
            edit.putString("utm_term", a6);
        }
        edit.commit();
        PlayerData b = BPApplication.b();
        if (b != null) {
            b.referrerSource = a2;
            b.referrerMedium = a3;
            b.referrerCampaign = a4;
            b.referrerId = stringExtra;
            ((BPApplication) context.getApplicationContext()).b(b);
        }
        ApiClient.a(context, a5, a2, a3, a4);
    }
}

package com.google.ads;

import android.content.Context;
import com.google.ads.util.AdUtil;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Context f474a;
    private final String b;

    public o(String str, Context context) {
        this.b = str;
        this.f474a = context;
    }

    protected HttpURLConnection a(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.google.ads.util.g.a("Pinging URL: " + this.b);
            HttpURLConnection a2 = a(new URL(this.b));
            try {
                AdUtil.a(a2, this.f474a);
                a2.setInstanceFollowRedirects(true);
                a2.connect();
                int responseCode = a2.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    com.google.ads.util.g.e("Did not receive 2XX (got " + responseCode + ") from pinging URL: " + this.b);
                }
            } finally {
                a2.disconnect();
            }
        } catch (Throwable th) {
            com.google.ads.util.g.d("Unable to ping the URL: " + this.b, th);
        }
    }
}

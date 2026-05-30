package com.google.ads.b;

import android.content.Context;
import com.flurry.org.apache.http.entity.mime.MIME;
import com.google.ads.bk;
import com.google.ads.util.AdUtil;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private String f439a;
    private Context b;

    public t(String str, Context context) {
        this.f439a = str;
        this.b = context;
    }

    protected HttpURLConnection a(URL url) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(true);
        AdUtil.a(httpURLConnection, this.b);
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty(MIME.CONTENT_TYPE, "application/json");
        return httpURLConnection;
    }

    protected BufferedOutputStream a(HttpURLConnection httpURLConnection) {
        return new BufferedOutputStream(httpURLConnection.getOutputStream());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HttpURLConnection a2 = a(new URL(bk.a().b.a().h.a()));
            byte[] bytes = new u(this.f439a).a().toString().getBytes();
            a2.setFixedLengthStreamingMode(bytes.length);
            try {
                BufferedOutputStream a3 = a(a2);
                a3.write(bytes);
                a3.close();
                if (a2.getResponseCode() != 200) {
                    com.google.ads.util.g.b("Got error response from BadAd backend: " + a2.getResponseMessage());
                }
            } finally {
                a2.disconnect();
            }
        } catch (IOException e) {
            com.google.ads.util.g.b("Error reporting bad ad.", e);
        }
    }
}

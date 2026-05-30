package com.b.a.a;

import android.util.Log;
import com.bionicpanda.aquapets.servercommunication.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import org.apache.http.HttpEntity;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes.dex */
class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f51a;

    private e(d dVar) {
        this.f51a = dVar;
    }

    /* synthetic */ e(d dVar, e eVar) {
        this(dVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar;
        b bVar2;
        bVar = this.f51a.h;
        String a2 = bVar.a();
        if (a2 != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(a2, ":");
            long parseLong = Long.parseLong(stringTokenizer.nextToken());
            String nextToken = stringTokenizer.nextToken();
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
            HttpPost httpPost = new HttpPost("http://api.mixpanel.com/track");
            try {
                try {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(new BasicNameValuePair(i.JSON_DATA_TAG, nextToken));
                    httpPost.setEntity(new UrlEncodedFormEntity(arrayList));
                    HttpEntity entity = defaultHttpClient.execute(httpPost).getEntity();
                    if (entity != null) {
                        try {
                            String a3 = com.b.a.b.b.a(entity.getContent());
                            if (a.f47a) {
                                Log.d("TrackTask", "HttpResponse result: " + a3);
                            }
                            bVar2 = this.f51a.h;
                            bVar2.a(parseLong);
                        } catch (IOException e) {
                            Log.e("TrackTask", "TrackTask", e);
                        } catch (OutOfMemoryError e2) {
                            Log.e("TrackTask", "TrackTask", e2);
                        }
                    }
                } catch (IOException e3) {
                    Log.e("TrackTask", "TrackTask", e3);
                }
            } catch (ClientProtocolException e4) {
                Log.e("TrackTask", "TrackTask", e4);
            }
        }
    }
}

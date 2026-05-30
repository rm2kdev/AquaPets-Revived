package com.tinidream.ngage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference f561a;
    private String b;
    private String c;
    private boolean d;

    public d(WeakReference weakReference, String str, String str2, boolean z) {
        this.f561a = weakReference;
        this.b = str2;
        this.c = str;
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int round;
        HttpURLConnection httpURLConnection = null;
        httpURLConnection = null;
        String str = String.valueOf(this.c) + this.b;
        try {
            try {
                nGage.log(str);
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection2.setUseCaches(true);
                    e eVar = new e(httpURLConnection2.getInputStream());
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    e.a(eVar, byteArrayOutputStream);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    Object obj = this.f561a.get();
                    httpURLConnection = obj;
                    if (obj != 0) {
                        int i = ((m) this.f561a.get()).c.x;
                        int i2 = ((m) this.f561a.get()).c.y;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                        int i3 = options.outHeight;
                        int i4 = options.outWidth;
                        if (i3 > i2 || i4 > i) {
                            round = Math.round(i3 / i2);
                            int round2 = Math.round(i4 / i);
                            if (round >= round2) {
                                round = round2;
                            }
                        } else {
                            round = 1;
                        }
                        options.inSampleSize = round;
                        options.inJustDecodeBounds = false;
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(BitmapFactory.decodeStream(byteArrayInputStream2, null, options), i, i2, true);
                        m mVar = (m) this.f561a.get();
                        mVar.b();
                        httpURLConnection = mVar;
                        if (createScaledBitmap != null) {
                            mVar.f568a = createScaledBitmap;
                            mVar.f = n.enLoaded;
                            httpURLConnection = mVar;
                        }
                    }
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                } catch (Exception e) {
                    httpURLConnection = httpURLConnection2;
                    e = e;
                    e.printStackTrace();
                    nGage.log("Error while downloading bitmap from " + str);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    httpURLConnection = httpURLConnection2;
                    th = th;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

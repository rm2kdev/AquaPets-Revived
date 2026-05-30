package com.b.a.a;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import com.tapjoy.TapjoyConstants;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private Context f49a;
    private String b;
    private b h;
    private Timer i;
    private final ExecutorService j = Executors.newFixedThreadPool(1);
    private String c = b();
    private String d = c();
    private String e = d();
    private String f = e();
    private JSONObject g = new JSONObject();

    public d(Context context, String str) {
        this.f49a = context;
        this.b = str;
        this.h = new b(this.f49a);
        this.h.a(System.currentTimeMillis() - 43200000);
        this.i = new Timer();
        this.i.schedule(new TimerTask() { // from class: com.b.a.a.d.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                d.this.a();
            }
        }, 0L, 60000L);
    }

    public void a() {
        if (a.f47a) {
            Log.d("MPMetrics", "flush");
        }
        this.j.submit(new e(this, null));
    }

    private String b() {
        return Build.BRAND;
    }

    private String c() {
        return Build.MODEL;
    }

    private String d() {
        return Build.VERSION.RELEASE;
    }

    private String e() {
        String str = Build.PRODUCT;
        String string = Settings.Secure.getString(this.f49a.getContentResolver(), TapjoyConstants.TJC_ANDROID_ID);
        if (str == null || string == null) {
            return null;
        }
        return String.valueOf(str) + "_" + string;
    }
}

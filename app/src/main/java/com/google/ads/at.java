package com.google.ads;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.bionicpanda.aquapets.game.PlayerData;
import java.lang.ref.WeakReference;
import java.util.Date;

/* loaded from: classes.dex */
class at implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final WeakReference<Activity> f410a;
    private final SharedPreferences.Editor b;

    public at(Activity activity) {
        this(activity, null);
    }

    at(Activity activity, SharedPreferences.Editor editor) {
        this.f410a = new WeakReference<>(activity);
        this.b = editor;
    }

    private SharedPreferences.Editor a(Context context) {
        return this.b == null ? PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext()).edit() : this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            Activity activity = this.f410a.get();
            if (activity == null) {
                com.google.ads.util.g.a("Activity was null while making a doritos cookie request.");
                return;
            }
            Cursor query = activity.getContentResolver().query(ar.f407a, ar.b, null, null, null);
            if (query != null && query.moveToFirst() && query.getColumnNames().length > 0) {
                str = query.getString(query.getColumnIndex(query.getColumnName(0)));
            } else {
                com.google.ads.util.g.a("Google+ app not installed, not storing doritos cookie");
                str = null;
            }
            SharedPreferences.Editor a2 = a(activity);
            if (!TextUtils.isEmpty(str)) {
                a2.putString("drt", str);
                a2.putLong("drt_ts", new Date().getTime());
            } else {
                a2.putString("drt", PlayerData.csf);
                a2.putLong("drt_ts", 0L);
            }
            a2.commit();
        } catch (Throwable th) {
            com.google.ads.util.g.d("An unknown error occurred while sending a doritos request.", th);
        }
    }
}

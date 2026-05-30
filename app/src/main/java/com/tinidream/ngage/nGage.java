package com.tinidream.ngage;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import android.widget.RelativeLayout;
import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.widget.PlacePickerFragment;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class nGage {
    static boolean f = true;
    static String g = "nGage";
    static nGage q;
    Activity d;
    Activity e;
    String h;
    String i;
    long m;
    Engagement o;
    nGageListener p;
    RelativeLayout r;

    /* renamed from: a, reason: collision with root package name */
    boolean f570a = false;
    boolean b = false;
    String c = "103";
    String j = PlayerData.csf;
    final String k = "DT_api_key";
    String l = PlayerData.csf;
    boolean s = false;
    boolean t = false;
    g n = new g(this);

    public static nGage getInstance() {
        if (q == null) {
            q = new nGage();
        }
        return q;
    }

    static void log(String str) {
        if (f) {
            String str2 = g;
        }
    }

    public void completeAction(String str) {
        this.n.b(str, 0L, false);
    }

    public void completeAction(String str, long j) {
        this.n.b(str, j, true);
    }

    public void getPendingRewards() {
        getPendingRewards(1, 0);
    }

    public void getPendingRewards(final int i, final int i2) {
        if (this.p == null) {
            log("Callback is null. call setTrackerListener(TrackerListener callback)");
        } else {
            new Thread(new Runnable() { // from class: com.tinidream.ngage.nGage.3
                @Override // java.lang.Runnable
                public void run() {
                    int i3 = i - 1;
                    int b = nGage.this.n.b();
                    nGage.this.m = System.currentTimeMillis();
                    while (System.currentTimeMillis() - nGage.this.m > i2 * PlacePickerFragment.DEFAULT_RADIUS_IN_METERS && b == 0 && i3 > 0) {
                        b = nGage.this.n.b();
                        i3--;
                        nGage.this.m = System.currentTimeMillis();
                        Thread.yield();
                    }
                    nGage.this.p.nGageReward(b);
                }
            }).start();
        }
    }

    void logAdDataMissing() {
        String str = g;
    }

    void loginUserWithOpenUDID() {
        try {
            this.n.a(new JSONObject(this.n.a("login", this.n.a())).getJSONObject("result"));
            if (this.n.o[0].m[0].m == 0) {
                this.n.a("launch", 0L, false);
                this.n.c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onCreate(Activity activity, String str) {
        if (this.e != null) {
            log("Instance AlreadyCreated. Call ignored.");
            return;
        }
        this.e = activity;
        this.d = this.e;
        this.i = str;
        this.n.x = this.e.getPackageName();
        com.tinidream.OpenUDID.a.a(this.e);
        new Thread(new Runnable() { // from class: com.tinidream.ngage.nGage.1
            @Override // java.lang.Runnable
            public void run() {
                do {
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } while (!com.tinidream.OpenUDID.a.b());
                nGage.this.h = com.tinidream.OpenUDID.a.a();
                if (nGage.this.e.getPreferences(0).getString("DT_api_key", PlayerData.csf).equals("usercreated")) {
                    nGage.this.loginUserWithOpenUDID();
                } else {
                    g gVar = nGage.this.n;
                    try {
                        JSONObject jSONObject = new JSONObject(gVar.a("create", gVar.a())).getJSONObject("result");
                        if (jSONObject.getInt(com.bionicpanda.aquapets.servercommunication.i.JSON_OLD_SUCCESS_TAG) == 1) {
                            SharedPreferences.Editor edit = gVar.f562a.e.getPreferences(0).edit();
                            gVar.f562a.getClass();
                            edit.putString("DT_api_key", "usercreated");
                            edit.commit();
                        }
                        gVar.a(jSONObject);
                        if (gVar.o[0].m[0].m == 0) {
                            gVar.a("launch", 0L, false);
                            gVar.c();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                nGage.this.t = true;
            }
        }).start();
    }

    public void onDestroy() {
        System.exit(0);
    }

    void openLink(String str) {
        this.d.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)));
    }

    public void setCustomID(String str) {
        this.j = str;
    }

    public void setRewardListener(nGageListener ngagelistener) {
        this.p = ngagelistener;
    }

    public void showAchievements() {
        new Thread(new Runnable() { // from class: com.tinidream.ngage.nGage.2
            @Override // java.lang.Runnable
            public void run() {
                if (!nGage.this.t) {
                    while (!nGage.this.t) {
                        Thread.yield();
                    }
                }
                if (nGage.this.n.s != null) {
                    Log.e(nGage.g, nGage.this.n.s);
                    return;
                }
                if (nGage.this.s || (nGage.this.o != null && nGage.this.n.f - nGage.this.o.U < 0)) {
                    nGage.log("showAchievements ->refreshData=" + nGage.this.s);
                    nGage.this.n.c();
                }
                nGage.this.e.startActivity(new Intent(nGage.this.e, (Class<?>) nGageActivity.class));
            }
        }).start();
    }

    public void showDebugLog(boolean z) {
        f = z;
    }
}

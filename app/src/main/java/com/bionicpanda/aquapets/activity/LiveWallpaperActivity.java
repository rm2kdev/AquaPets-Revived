package com.bionicpanda.aquapets.activity;

import android.content.res.Configuration;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.service.wallpaper.WallpaperService;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.as;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.tapjoy.TapjoyConstants;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LiveWallpaperActivity extends BaseLiveWallpaperService implements SensorEventListener, com.bionicpanda.aquapets.utilities.ab, com.bionicpanda.aquapets.utilities.f, com.bionicpanda.aquapets.utilities.FinishListener, com.bionicpanda.aquapets.utilities.TankEventListener {
    private static final Random b = new Random();
    private static PlayerData c;
    private SensorManager d;
    private com.bionicpanda.aquapets.game.TankSceneController tankController;
    private as f;

    @Override // org.anddev.andengine.ui.a
    public org.anddev.andengine.c.a b_() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return this.tankController.createEngine(displayMetrics);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.tankController.a(configuration);
        this.f615a.b(b());
        this.f615a.a();
        super.onConfigurationChanged(configuration);
    }

    @Override // org.anddev.andengine.ui.a
    public void a() {
        this.tankController.loadFishTexturesFromEngine(this.f615a.h());
        this.tankController.loadTankBackground(this.f.a(c.getDefaultTankBackground()));
        this.tankController.loadFishIntoTank(c.getDefaultTank());
        this.tankController.a(this.f615a.h(), this.f615a.i());
    }

    @Override // org.anddev.andengine.d.c.d
    public boolean a(org.anddev.andengine.d.c.b bVar, org.anddev.andengine.e.a.a aVar) {
        this.tankController.onTouchFeed(aVar.b(), aVar.c());
        return true;
    }

    @Override // org.anddev.andengine.ui.a
    public org.anddev.andengine.d.c.b b() {
        return this.tankController.createScene(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e() {
        /*
            r9 = this;
            r2 = 0
            r1 = 1
            super.e()
            com.bionicpanda.aquapets.game.PlayerData r0 = com.bionicpanda.aquapets.utilities.BPApplication.b()
            com.bionicpanda.aquapets.activity.LiveWallpaperActivity.c = r0
            long r3 = java.lang.System.currentTimeMillis()
            java.util.Date r5 = new java.util.Date
            r5.<init>(r3)
            java.util.Date r6 = new java.util.Date
            com.bionicpanda.aquapets.game.PlayerData r0 = com.bionicpanda.aquapets.activity.LiveWallpaperActivity.c
            long r7 = r0.lastLocalFeedCheckTime
            r6.<init>(r7)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = "CHECKING LOCAL, today = "
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r7 = ", previous = "
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.bionicpanda.aquapets.utilities.LogUtil.c(r0)
            android.app.Application r0 = r9.getApplication()
            com.bionicpanda.aquapets.utilities.BPApplication r0 = (com.bionicpanda.aquapets.utilities.BPApplication) r0
            long r7 = r0.q
            long r3 = r3 - r7
            r7 = 3600000(0x36ee80, double:1.7786363E-317)
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 <= 0) goto Ld9
            int r0 = r5.getDate()
            int r3 = r6.getDate()
            if (r0 <= r3) goto Lb7
            int r0 = r5.getMonth()
            int r3 = r6.getMonth()
            if (r0 < r3) goto Lb7
            int r0 = r5.getYear()
            int r3 = r6.getYear()
            if (r0 < r3) goto Lb7
            r0 = r1
        L6c:
            if (r0 == 0) goto L79
            android.app.Application r0 = r9.getApplication()
            com.bionicpanda.aquapets.utilities.BPApplication r0 = (com.bionicpanda.aquapets.utilities.BPApplication) r0
            java.lang.String r3 = "bpapi_success_get_time_check"
            com.bionicpanda.aquapets.servercommunication.ApiClient.c(r0, r9, r3)
        L79:
            com.bionicpanda.aquapets.game.PlayerData r0 = com.bionicpanda.aquapets.activity.LiveWallpaperActivity.c
            boolean r0 = r0.wallpaperChanged
            if (r0 == 0) goto L98
            java.lang.String r0 = "FULL RELOAD!!!!!!!"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.bionicpanda.aquapets.utilities.LogUtil.a(r0, r2)
            java.lang.System.gc()
            r9.a()
            org.anddev.andengine.d.c.b r0 = r9.b()
            org.anddev.andengine.c.a r2 = r9.f615a
            r2.b(r0)
            r9.c()
        L98:
            java.lang.String r0 = "sensor"
            java.lang.Object r0 = r9.getSystemService(r0)
            android.hardware.SensorManager r0 = (android.hardware.SensorManager) r0
            r9.d = r0
            android.hardware.SensorManager r0 = r9.d
            android.hardware.SensorManager r2 = r9.d
            r3 = 2
            android.hardware.Sensor r2 = r2.getDefaultSensor(r3)
            boolean r0 = r0.registerListener(r9, r2, r1)
            if (r0 != 0) goto Lb6
            android.hardware.SensorManager r0 = r9.d
            r0.unregisterListener(r9)
        Lb6:
            return
        Lb7:
            int r0 = r5.getMonth()
            int r3 = r6.getMonth()
            if (r0 <= r3) goto Lcd
            int r0 = r5.getYear()
            int r3 = r6.getYear()
            if (r0 != r3) goto Lcd
            r0 = r1
            goto L6c
        Lcd:
            int r0 = r5.getYear()
            int r3 = r6.getYear()
            if (r0 <= r3) goto Ld9
            r0 = r1
            goto L6c
        Ld9:
            r0 = r2
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.LiveWallpaperActivity.e():void");
    }

    @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService
    public void f() {
        if (this.d != null) {
            this.d.unregisterListener(this);
            this.d = null;
        }
        super.f();
        this.f615a.l();
    }

    @Override // org.anddev.andengine.ui.a
    public void c() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("On Loadcomplete", new Object[0]);
        c.wallpaperChanged = false;
        ((BPApplication) getApplication()).b(c);
    }

    @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService, net.rbgrn.opengl.GLWallpaperService, android.service.wallpaper.WallpaperService, android.app.Service
    public void onCreate() {
        c = BPApplication.b();
        this.f = new as(getResources());
        this.tankController = new com.bionicpanda.aquapets.game.TankSceneController(getApplicationContext(), (BPApplication) getApplication(), c);
        this.tankController.setFinishListener((com.bionicpanda.aquapets.utilities.FinishListener) this);
        this.tankController.setTankEventListener((com.bionicpanda.aquapets.utilities.TankEventListener) this);
        this.f615a = b_();
        a(this.f615a.c());
        a();
        this.f615a.b(b());
        c();
        this.f615a.a();
    }

    @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService, net.rbgrn.opengl.GLWallpaperService, android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        return new v(this, this);
    }

    @Override // com.bionicpanda.aquapets.utilities.ab
    public void a(float f, float f2, float f3, float f4, int i, int i2) {
        this.tankController.setCameraScrollRatio(f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.tankController.onAccelerometerShake(sensorEvent);
    }

    @Override // com.bionicpanda.aquapets.utilities.f
    public void a(int i, String str, JSONObject jSONObject) {
        long j;
        switch (i) {
            case 20000:
                ((BPApplication) getApplication()).q = System.currentTimeMillis();
                if (str.equals("bpapi_success_get_time_check")) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        j = ((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000;
                    } catch (JSONException e) {
                        j = 0;
                    }
                    Date date = new Date(j);
                    Date date2 = new Date(c.lastFeedCheckTime);
                    boolean z = false;
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Got Timestamp, today = " + date + ", previous = " + date2, new Object[0]);
                    if (c.lastFeedCheckTime != 0) {
                        if (date.getDate() > date2.getDate() && date.getMonth() >= date2.getMonth() && date.getYear() >= date2.getYear()) {
                            z = true;
                        } else if (date.getMonth() > date2.getMonth() && date.getYear() == date2.getYear()) {
                            z = true;
                        } else if (date.getYear() > date2.getYear()) {
                            z = true;
                        }
                    }
                    if (!z) {
                        if (currentTimeMillis - j <= 1800000) {
                            if (c.lastLocalFeedCheckTime == 0) {
                                c.lastLocalFeedCheckTime = c.lastFeedCheckTime;
                                break;
                            }
                        } else {
                            com.bionicpanda.aquapets.utilities.LogUtil.c("CAUGHT CHEATING, UPDATING LOCAL TIME SO WE DON'T CHECK SERVERS");
                            c.lastLocalFeedCheckTime = currentTimeMillis;
                            break;
                        }
                    } else {
                        c.lastFeedCheckTime = j;
                        c.lastLocalFeedCheckTime = j;
                        if (c.getFoodCurrentFed().size() > 0) {
                            c.setLastFed();
                            c.clearCurrentFood();
                            c.markDefaultGlowingFish();
                            com.bionicpanda.aquapets.utilities.LogUtil.a("GLOWING FISHIES MARKED! SIZE = " + c.getGlowingFish().size(), new Object[0]);
                            com.bionicpanda.aquapets.game.FishFoodCatalog u = ((BPApplication) getApplication()).u();
                            if (u == null) {
                                u = new com.bionicpanda.aquapets.game.FishFoodCatalog(getApplicationContext().getResources());
                            }
                            HashMap hashMap = new HashMap(u.a());
                            int i2 = 0;
                            int i3 = -1;
                            int i4 = -1;
                            while (true) {
                                int i5 = i2;
                                if (i5 < c.getFoodLastFed().size()) {
                                    com.bionicpanda.aquapets.game.FishFoodItem foodItem = (com.bionicpanda.aquapets.game.FishFoodItem) hashMap.get(c.getFoodLastFed().get(i5));
                                    if (foodItem.c > i3) {
                                        i3 = foodItem.c;
                                        i4 = i5;
                                    }
                                    i2 = i5 + 1;
                                } else {
                                    if (i4 > -1) {
                                        if (b.nextFloat() < ((com.bionicpanda.aquapets.game.FishFoodItem) hashMap.get(c.getFoodLastFed().get(i4))).n) {
                                            c.dailyPearlClaim = true;
                                        } else {
                                            c.dailyPearlClaim = false;
                                        }
                                    }
                                    c.wallpaperChanged = true;
                                    c.tankChanged = true;
                                    com.bionicpanda.aquapets.utilities.LogUtil.a("********************************************************************", new Object[0]);
                                    com.bionicpanda.aquapets.utilities.LogUtil.a("******* RESUMING AGAIN, PRESUMABLY WITH GLOWING FISH in LWP ********", new Object[0]);
                                    com.bionicpanda.aquapets.utilities.LogUtil.a("********************************************************************", new Object[0]);
                                    e();
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.f
    public void a(int i, String str, JSONObject jSONObject, String str2) {
    }

    @Override // com.bionicpanda.aquapets.utilities.FinishListener
    public void h() {
    }

    @Override // com.bionicpanda.aquapets.utilities.TankEventListener
    public void a(int i) {
    }

    @Override // com.bionicpanda.aquapets.utilities.TankEventListener
    public Map<String, Integer> c_() {
        return c.getGlowingFish();
    }
}

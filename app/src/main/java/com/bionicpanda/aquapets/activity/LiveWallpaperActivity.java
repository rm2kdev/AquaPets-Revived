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
import com.bionicpanda.aquapets.game.TankBackgroundCatalog;
import com.bionicpanda.aquapets.game.TankSceneController;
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
public class LiveWallpaperActivity extends BaseLiveWallpaperService implements SensorEventListener, com.bionicpanda.aquapets.utilities.FoodDropListener, com.bionicpanda.aquapets.utilities.ApiResponseCallback, com.bionicpanda.aquapets.utilities.FinishListener, com.bionicpanda.aquapets.utilities.TankEventListener {

    private static boolean isFeedCheckDue(Date today, Date previous) {
        if (today.getDate() > previous.getDate()) {
            if (today.getMonth() >= previous.getMonth() && today.getYear() >= previous.getYear()) {
                return true;
            }
        }
        if (today.getMonth() > previous.getMonth()) {
            if (today.getYear() == previous.getYear()) {
                return true;
            }
        }
        return today.getYear() > previous.getYear();
    }

    private static final Random b = new Random();
    private static PlayerData c;
    private SensorManager d;
    private com.bionicpanda.aquapets.game.TankSceneController tankController;
    private TankBackgroundCatalog f;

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
        this.tankController.loadTankBackground(
                TankSceneController.resolveTankBackground(this.f, c.getDefaultTankBackground()));
        this.tankController.loadFishIntoTank(c.getDefaultTank());
        this.tankController.a(this.f615a.h(), this.f615a.i());
    }

    @Override // org.anddev.andengine.d.c.d
    public boolean a(org.anddev.andengine.d.c.b bVar, org.anddev.andengine.e.a.a aVar) {
        this.tankController.onTouchFeed(aVar.b(), aVar.c(), System.currentTimeMillis());
        return true;
    }

    @Override // org.anddev.andengine.ui.a
    public org.anddev.andengine.d.c.b b() {
        return this.tankController.createScene(0);
    }

    public void e() {
        super.e();
        c = BPApplication.b();
        long now = System.currentTimeMillis();
        Date today = new Date(now);
        Date previous = new Date(c.lastLocalFeedCheckTime);
        com.bionicpanda.aquapets.utilities.LogUtil.c("CHECKING LOCAL, today = " + today + ", previous = " + previous);
        if (now - ((BPApplication) getApplication()).q > 3600000L && isFeedCheckDue(today, previous)) {
            com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, "bpapi_success_get_time_check");
        }
        if (c.wallpaperChanged) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FULL RELOAD!!!!!!!", new Object[0]);
            System.gc();
            a();
            this.f615a.b(b());
            c();
        }
        this.d = (android.hardware.SensorManager) getSystemService("sensor");
        if (!this.d.registerListener(this, this.d.getDefaultSensor(2), 1)) {
            this.d.unregisterListener(this);
        }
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
        this.f = new TankBackgroundCatalog(getResources());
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
        return new LiveWallpaperGlEngine();
    }

    @Override // com.bionicpanda.aquapets.utilities.FoodDropListener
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

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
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
                            HashMap hashMap = new HashMap(u.getAllFood());
                            int i2 = 0;
                            int i3 = -1;
                            int i4 = -1;
                            while (true) {
                                int i5 = i2;
                                if (i5 < c.getFoodLastFed().size()) {
                                    com.bionicpanda.aquapets.game.FishFoodItem foodItem = (com.bionicpanda.aquapets.game.FishFoodItem) hashMap.get(c.getFoodLastFed().get(i5));
                                    if (foodItem.coinCost > i3) {
                                        i3 = foodItem.coinCost;
                                        i4 = i5;
                                    }
                                    i2 = i5 + 1;
                                } else {
                                    if (i4 > -1) {
                                        if (b.nextFloat() < ((com.bionicpanda.aquapets.game.FishFoodItem) hashMap.get(c.getFoodLastFed().get(i4))).dailyPearlChance) {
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

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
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

    private class LiveWallpaperGlEngine extends org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService.a {

        LiveWallpaperGlEngine() {
            super();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onOffsetsChanged(float f, float f2, float f3, float f4, int i, int i2) {
            super.onOffsetsChanged(f, f2, f3, f4, i, i2);
            LiveWallpaperActivity.this.a(f, f2, f3, f4, i, i2);
        }

        @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService.a, net.rbgrn.opengl.GLWallpaperService.i
        public void b() {
            super.b();
            com.bionicpanda.aquapets.utilities.LogUtil.a("LIVE WALLPAPER RESUME", new Object[0]);
        }

        @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService.a, net.rbgrn.opengl.GLWallpaperService.i
        public void a() {
            super.a();
            com.bionicpanda.aquapets.utilities.LogUtil.a("LIVE WALLPAPER PAUSE", new Object[0]);
        }

        @Override // org.anddev.andengine.extension.ui.livewallpaper.BaseLiveWallpaperService.a, net.rbgrn.opengl.GLWallpaperService.i, android.service.wallpaper.WallpaperService.Engine
        public void onDestroy() {
            super.onDestroy();
            com.bionicpanda.aquapets.utilities.LogUtil.a("LIVE WALLPAPER DESTROY", new Object[0]);
        }
    }
}

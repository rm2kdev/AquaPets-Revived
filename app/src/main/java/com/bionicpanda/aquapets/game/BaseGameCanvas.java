package com.bionicpanda.aquapets.game;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Debug;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.OrientationEventListener;
import android.widget.TextView;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.android.FlurryAgent;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Map;
import org.anddev.andengine.ui.activity.BaseGameActivity;

/* loaded from: classes.dex */
public class BaseGameCanvas extends BaseGameActivity implements SensorEventListener, com.bionicpanda.aquapets.utilities.au, com.bionicpanda.aquapets.utilities.m, com.bionicpanda.aquapets.utilities.n {

    /* renamed from: a, reason: collision with root package name */
    protected static f f255a;
    protected static com.bionicpanda.aquapets.utilities.ar b;
    protected static PlayerData c;
    protected BPApplication d;
    protected boolean e = false;
    protected SensorManager f;
    protected OrientationEventListener g;
    protected TankSceneController tankSceneController;

    @Override // org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.d = (BPApplication) getApplication();
        c = BPApplication.b();
        ((WifiManager) getSystemService(TapjoyConstants.TJC_CONNECTION_TYPE_WIFI)).getConnectionInfo();
        b = this.d.j;
        this.tankSceneController = new TankSceneController(getApplicationContext(), this.d, c);
        this.tankSceneController.setTankEventListener((com.bionicpanda.aquapets.utilities.n) this);
        this.tankSceneController.setFinishListener((com.bionicpanda.aquapets.utilities.m) this);
        this.tankSceneController.setCoinListener((com.bionicpanda.aquapets.utilities.au) this);
        this.g = new OrientationEventListener(getApplicationContext(), 3) { // from class: com.bionicpanda.aquapets.game.BaseGameCanvas.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                BaseGameCanvas.this.setRequestedOrientation(4);
            }
        };
        super.onCreate(bundle);
    }

    @Override // org.anddev.andengine.ui.a
    public org.anddev.andengine.c.a b_() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return this.tankSceneController.createEngine(displayMetrics);
    }

    public void a() {
        this.tankSceneController.setSceneActive(false);
        this.tankSceneController.loadFishTexturesFromEngine(this.i.h());
        this.tankSceneController.buildGameFont();
    }

    @Override // org.anddev.andengine.d.c.d
    public boolean a(org.anddev.andengine.d.c.b bVar, org.anddev.andengine.e.a.a aVar) {
        float b2 = aVar.b();
        float c2 = aVar.c();
        if (aVar.e() == 0) {
            this.tankSceneController.onTouchFeed(b2, c2, aVar.g().getX());
        } else if (aVar.e() == 2) {
            this.tankSceneController.onTouchScroll(aVar.g().getX());
        } else if (aVar.e() == 1) {
            this.tankSceneController.onTouchFeedFish(b2, c2, c.getFoodLastFed());
        }
        return true;
    }

    public org.anddev.andengine.d.c.b b() {
        return null;
    }

    @Override // org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.bionicpanda.aquapets.utilities.c.a("RESUME CANVAS", new Object[0]);
        this.d = (BPApplication) getApplication();
        c = BPApplication.b();
        if (this.e) {
            this.tankSceneController.updateHudCounters(c.level, c.coins, c.pearls);
        }
        if (this.d != null) {
            f255a = this.d.k;
            f255a.a(getApplicationContext(), R.raw.aquapets_tank_v2);
            f255a.a(0.8f, 0.8f);
            f255a.a(true);
            if (c.musicOn && hasWindowFocus()) {
                f255a.a();
            }
        }
        this.f = (SensorManager) getSystemService("sensor");
        boolean registerListener = this.f.registerListener(this, this.f.getDefaultSensor(2), 1);
        this.g.enable();
        if (!registerListener) {
            this.f.unregisterListener(this, this.f.getDefaultSensor(2));
        }
        if (((BPApplication) getApplication()).u() == null) {
            ((BPApplication) getApplication()).a(new ac(getResources()));
        }
    }

    @Override // org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        c = BPApplication.b();
        if (z && c.musicOn) {
            f255a.a();
        }
    }

    @Override // org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    public void onPause() {
        com.bionicpanda.aquapets.utilities.c.a("PAUSE", new Object[0]);
        if (this.f != null) {
            this.f.unregisterListener(this);
            this.f = null;
        }
        this.g.disable();
        super.onPause();
        if (f255a != null) {
            f255a.d();
        }
        com.bionicpanda.aquapets.utilities.c.a("PAUSE 3", new Object[0]);
        this.i.l();
        this.e = true;
        com.bionicpanda.aquapets.utilities.c.a("CANVAS ACTIVITY PAUSED", new Object[0]);
        com.bionicpanda.aquapets.utilities.c.a(String.format("canvas pause - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    @Override // org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bionicpanda.aquapets.utilities.c.a(String.format("canvas destroy - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
        System.gc();
        System.runFinalization();
        System.gc();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.g.disable();
        ((BPApplication) getApplication()).b(c);
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        finish();
        return true;
    }

    public void c() {
        this.tankSceneController.setSceneActive(true);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.tankSceneController.onAccelerometerShake(sensorEvent);
    }

    protected void c(String str) {
        Toast toast = new Toast(getApplicationContext());
        TextView textView = new TextView(getApplicationContext());
        textView.setText(str);
        textView.setBackgroundColor(-9653792);
        textView.setPadding(10, 15, 10, 15);
        textView.setTextSize(18.0f);
        textView.setTextColor(-1);
        textView.setTypeface(BPApplication.a());
        toast.setView(textView);
        toast.setGravity(17, 0, 0);
        toast.setDuration(1);
        toast.show();
    }

    @Override // com.bionicpanda.aquapets.utilities.m
    public void h() {
        finish();
    }

    @Override // com.bionicpanda.aquapets.utilities.au
    public void c(int i) {
        if (b != null) {
            b.a(i);
        }
    }

    public void a(int i) {
        c.coins += i;
    }

    public Map<String, Integer> c_() {
        return new HashMap();
    }
}

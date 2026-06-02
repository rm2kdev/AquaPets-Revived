package org.anddev.andengine.ui.activity;

import android.os.Bundle;
import android.os.PowerManager;
import android.util.Log;
import android.widget.FrameLayout;
import org.anddev.andengine.c.c_.b;
import org.anddev.andengine.c.c_.e;
import org.anddev.andengine.f.f.i;
import org.anddev.andengine.g.c;
import org.anddev.andengine.ui.a;

/* loaded from: classes.dex */
public abstract class BaseGameActivity extends BaseActivity implements a {
    private static final String TAG = "BaseGameActivity";
    private static /* synthetic */ int[] d;

    /* renamed from: a, reason: collision with root package name */
    private PowerManager.WakeLock f663a;
    private boolean b;
    private boolean c;
    protected org.anddev.andengine.c.a i;
    protected i j;
    protected boolean k;

    static /* synthetic */ int[] p() {
        int[] iArr = d;
        if (iArr == null) {
            iArr = new int[org.anddev.andengine.c.c_.b.valuesCustom().length];
            try {
                iArr[org.anddev.andengine.c.c_.b.LANDSCAPE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[org.anddev.andengine.c.c_.b.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            d = iArr;
        }
        return iArr;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b = true;
        this.i = b_();
        a(this.i.c());
        n();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.b && this.k) {
            e();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (this.b) {
                e();
            }
            this.k = true;
        } else {
            if (!this.b) {
                f();
            }
            this.k = false;
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (!this.b) {
            f();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.i.j();
        i();
    }

    public void i() {
        if (this.i.c().i()) {
            k().a();
        }
        if (this.i.c().h()) {
            j().a();
        }
    }

    public org.anddev.andengine.a.b_.b j() {
        return this.i.f();
    }

    public org.anddev.andengine.a.a_.b k() {
        return this.i.g();
    }

    public void l() {
    }

    public void m() {
    }

    private void e() {
        Log.i("com.bionicpanda.aquapets", "startEngine loadComplete=" + this.c
                + " sceneNull=" + (this.i.getScene() == null));
        if (!this.c) {
            a();
            Log.i("com.bionicpanda.aquapets", "startEngine onLoadResources done, calling createScene");
            Log.i(TAG, "createScene calling activity hook");
            org.anddev.andengine.d.c.b scene = b();
            Log.i("com.bionicpanda.aquapets", "startEngine createScene done sceneNull=" + (scene == null));
            Log.i(TAG, "createScene returned sceneNull=" + (scene == null));
            this.i.b(scene);
            c();
            this.c = true;
        } else if (this.i.getScene() == null) {
            Log.w("com.bionicpanda.aquapets", "startEngine loadComplete=true but scene null — rebuilding scene");
            org.anddev.andengine.d.c.b scene = b();
            Log.i("com.bionicpanda.aquapets", "startEngine scene rebuild done sceneNull=" + (scene == null));
            this.i.b(scene);
        }
        this.b = false;
        a(this.i.c().j());
        this.i.k();
        l();
        this.j.b();
        this.i.a();
        Log.i(TAG, "startEngine done");
    }

    private void f() {
        this.b = true;
        g();
        this.i.l();
        this.i.b();
        this.j.a();
        m();
    }

    protected void n() {
        this.j = new i(this);
        this.j.a(false);
        this.j.a(this.i);
        setContentView(this.j, o());
    }

    private void a(e eVar) {
        if (eVar == e.SCREEN_ON) {
            org.anddev.andengine.g.a.b(this);
            return;
        }
        this.f663a = ((PowerManager) getSystemService("power")).newWakeLock(eVar.a() | 536870912, "AndEngine");
        try {
            this.f663a.acquire();
        } catch (SecurityException e) {
            org.anddev.andengine.g.c.c("You have to add\n\t<uses-permission android:name=\"android.permission.WAKE_LOCK\"/>\nto your AndroidManifest.xml !", e);
        }
    }

    private void g() {
        if (this.f663a != null && this.f663a.isHeld()) {
            this.f663a.release();
        }
    }

    private void a(org.anddev.andengine.c.c_.a aVar) {
        if (aVar.c()) {
            org.anddev.andengine.g.a.a(this);
        }
        if (aVar.i() || aVar.h()) {
            setVolumeControlStream(3);
        }
        switch (p()[aVar.d().ordinal()]) {
            case 1:
                setRequestedOrientation(0);
                break;
            case 2:
                setRequestedOrientation(1);
                break;
        }
    }

    protected FrameLayout.LayoutParams o() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        return layoutParams;
    }
}

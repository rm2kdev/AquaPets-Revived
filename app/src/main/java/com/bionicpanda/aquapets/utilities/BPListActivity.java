package com.bionicpanda.aquapets.utilities;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.app.ListActivity;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.android.FlurryAgent;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BPListActivity extends ListActivity implements MediaPlayer.OnErrorListener, ApiResponseCallback {
    protected static PlayerData j;
    protected static String l;
    protected com.bionicpanda.aquapets.game.ScreenshotHelper h;
    protected SoundEffectPlayer i;
    protected Resources k;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j = BPApplication.b();
        l = j.getDeviceInfo();
        this.i = ((BPApplication) getApplication()).j;
        this.k = getApplicationContext().getResources();
        FlurryAnalytics.a(getApplicationContext(), "5d548df04a8be1ca360dce8aa3abc19d");
    }

    protected void a(int i) {
        LogUtil.a(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + isFinishing(), new Object[0]);
        if (!isFinishing()) {
            showDialog(i);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        j = BPApplication.b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (j == null) {
            j = BPApplication.b();
        }
        if (hasFocus && j.musicOn) {
            this.h.a();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ((BPApplication) getApplication()).b(j);
        if (this.h != null) {
            this.h.d();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return true;
    }

    public void a(int i, String str, JSONObject jSONObject) {
    }

    public void a(int i, String str, JSONObject jSONObject, String str2) {
    }
}

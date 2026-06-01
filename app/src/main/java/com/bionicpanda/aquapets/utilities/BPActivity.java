package com.bionicpanda.aquapets.utilities;

import android.app.Activity;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.flurry.android.FlurryAgent;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BPActivity extends Activity implements MediaPlayer.OnErrorListener, ApiResponseCallback {
    protected static PlayerData playerData;
    protected static String an;
    protected com.bionicpanda.aquapets.game.ScreenshotHelper aj;
    protected SoundEffectPlayer ar;
    protected Resources am;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LogUtil.a("ON CREATE BPACTIVITY", new Object[0]);
        playerData = BPApplication.b();
        an = playerData.getDeviceInfo();
        this.ar = ((BPApplication) getApplication()).j;
        this.am = getApplicationContext().getResources();
        ax();
        FlurryAnalytics.a(getApplicationContext(), "5d548df04a8be1ca360dce8aa3abc19d");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(int i) {
        LogUtil.a(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + isFinishing(), new Object[0]);
        if (!isFinishing()) {
            showDialog(i);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        playerData = BPApplication.b();
        ax();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (playerData == null) {
            playerData = BPApplication.b();
        }
        if (hasFocus && playerData.musicOn) {
            this.aj.a();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ((BPApplication) getApplication()).b(playerData);
        if (this.aj != null) {
            this.aj.d();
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

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        FlurryAnalytics.a();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return true;
    }

    public void a(int i, String str, JSONObject jSONObject) {
    }

    public void a(int i, String str, JSONObject jSONObject, String str2) {
    }

    protected void ax() {
        LogUtil.a("CALLING CHECK DICTIONARIES!", new Object[0]);
        if (!((BPApplication) getApplication()).r) {
            LogUtil.a("*************************************", new Object[0]);
            LogUtil.a("*************************************", new Object[0]);
            LogUtil.a("DICTIONARIES NOT LOADED! LOADING THEM", new Object[0]);
            LogUtil.a("*************************************", new Object[0]);
            LogUtil.a("*************************************", new Object[0]);
            ((BPApplication) getApplication()).getAchievementCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).m().loadFromResources(getResources());
            ((BPApplication) getApplication()).p().a(getResources());
            ((BPApplication) getApplication()).q().a(getResources());
            ((BPApplication) getApplication()).getRodLootTableRegistry().loadRodTableIds(getResources());
            ((BPApplication) getApplication()).s().a(getResources());
            ((BPApplication) getApplication()).getDailyTipCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).u().loadFromResources(getResources());
            ((BPApplication) getApplication()).v().a((BPApplication) getApplication(), getResources());
            ((BPApplication) getApplication()).r = true;
        }
        if (!playerData.fishOfTypePresent()) {
            playerData.initializeFishMetaData(((BPApplication) getApplication()).m());
        }
    }
}

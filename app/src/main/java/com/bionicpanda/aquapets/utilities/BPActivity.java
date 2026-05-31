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
public class BPActivity extends Activity implements MediaPlayer.OnErrorListener, f {
    protected static PlayerData al;
    protected static String an;
    protected com.bionicpanda.aquapets.game.ScreenshotHelper aj;
    protected ar ak;
    protected Resources am;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c.a("ON CREATE BPACTIVITY", new Object[0]);
        al = BPApplication.b();
        an = al.getDeviceInfo();
        this.ak = ((BPApplication) getApplication()).j;
        this.am = getApplicationContext().getResources();
        ax();
        a.a(getApplicationContext(), "5d548df04a8be1ca360dce8aa3abc19d");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(int i) {
        c.a(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + isFinishing(), new Object[0]);
        if (!isFinishing()) {
            showDialog(i);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        al = BPApplication.b();
        ax();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (al == null) {
            al = BPApplication.b();
        }
        if (z && al.musicOn) {
            this.aj.a();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ((BPApplication) getApplication()).b(al);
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
        a.a();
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
        c.a("CALLING CHECK DICTIONARIES!", new Object[0]);
        if (!((BPApplication) getApplication()).r) {
            c.a("*************************************", new Object[0]);
            c.a("*************************************", new Object[0]);
            c.a("DICTIONARIES NOT LOADED! LOADING THEM", new Object[0]);
            c.a("*************************************", new Object[0]);
            c.a("*************************************", new Object[0]);
            ((BPApplication) getApplication()).getAchievementCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).m().a(getResources());
            ((BPApplication) getApplication()).p().a(getResources());
            ((BPApplication) getApplication()).q().a(getResources());
            ((BPApplication) getApplication()).getRodLootTableRegistry().loadRodTableIds(getResources());
            ((BPApplication) getApplication()).s().a(getResources());
            ((BPApplication) getApplication()).getDailyTipCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).u().a(getResources());
            ((BPApplication) getApplication()).v().a((BPApplication) getApplication(), getResources());
            ((BPApplication) getApplication()).r = true;
        }
        if (!al.fishOfTypePresent()) {
            al.initializeFishMetaData(((BPApplication) getApplication()).m());
        }
    }
}

package com.bionicpanda.aquapets.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.stubs.SocialUnavailableHelper;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.android.FlurryAgent;

public class PrepareTwitterOAuthActivity extends Activity {

    public static String f162a = "fromActivity";
    public static String b = "fromMainMenu";
    public static String c = "fromTankShare";
    public static String d = "fromSocialActivity";
    static PlayerData g;
    String h;

    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SocialUnavailableHelper.showSocialUnavailable(this);
        this.h = PlayerData.csf;
        if (getIntent() != null && getIntent().hasExtra(f162a)) {
            this.h = getIntent().getStringExtra(f162a);
        }
        finish();
    }

    @Override
    protected void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override
    protected void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        SocialUnavailableHelper.showSocialUnavailable(this);
        finish();
    }
}

package com.bionicpanda.aquapets.activity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TwitterOAuthRequestTask;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.android.FlurryAgent;

/* loaded from: classes.dex */
public class PrepareTwitterOAuthActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public static String f162a = "fromActivity";
    public static String b = "fromMainMenu";
    public static String c = "fromTankShare";
    public static String d = "fromSocialActivity";
    private static PlayerData g;
    private PlayerAchievementDefinition.a.a.a e;
    private PlayerAchievementDefinition.a.a.b f;
    private String h;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.e = new a.a.a.a("SkHu6LESTetaqdVv7MoZ9w", "ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao");
            this.f = new a.a.a.b("https://api.twitter.com/oauth/request_token", "https://api.twitter.com/oauth/access_token", "https://api.twitter.com/oauth/authorize");
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Error creating consumer / provider in PrepareRequestTokenActivity", new Object[0]);
        }
        this.h = PlayerData.csf;
        if (getIntent().hasExtra(f162a)) {
            this.h = getIntent().getStringExtra(f162a);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("Starting task to retrieve request token.", new Object[0]);
        new TwitterOAuthRequestTask(this, this.e, this.f).execute(new Void[0]);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        g = BPApplication.b();
        Uri data = intent.getData();
        if (data != null && data.getScheme().equals("aquapets")) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Callback received : " + data, new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Retrieving Access Token", new Object[0]);
            new TwitterOAuthVerifierTask(this).execute(data.getQueryParameter("oauth_verifier"));
        }
    }
}

package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.ap;
import java.io.ByteArrayInputStream;
import java.util.Date;
import twitter4j.TwitterFactory;
import twitter4j.conf.Configuration;
import twitter4j.conf.ConfigurationBuilder;
import twitter4j.media.ImageUpload;
import twitter4j.media.ImageUploadFactory;
import twitter4j.media.MediaProvider;

/* loaded from: classes.dex */
public class TankShareActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, Animation.AnimationListener {
    private static boolean S;
    private static String T;
    private static ap U;
    private static com.bionicpanda.aquapets.game.PlayerAchievementDefinition V = null;
    private static boolean W = false;

    /* renamed from: a, reason: collision with root package name */
    public static boolean f186a;
    public static boolean b;
    public static boolean c;
    private TextView A;
    private ImageView B;
    private TextView C;
    private ProgressBar D;
    private TextView E;
    private RelativeLayout F;
    private boolean G;
    private byte[] R;
    private int X;
    private int Y;
    Handler g;
    AlphaAnimation k;
    AlphaAnimation l;
    AlphaAnimation m;
    AlphaAnimation n;
    AlphaAnimation o;
    AlphaAnimation p;
    private RelativeLayout q;
    private ImageView r;
    private ImageView s;
    private TextView t;
    private TextView u;
    private TextView v;
    private TextView w;
    private ImageView x;
    private TextView y;
    private ImageView z;
    private final int H = 0;
    private final int I = 1;
    private final int J = 2;
    private final int K = 3;
    private final int L = 4;
    private final int M = 5;
    private final int N = 6;
    private final int O = 7;
    private final int P = 8;
    private final int Q = 99;
    final Runnable d = new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.9
        @Override // java.lang.Runnable
        public void run() {
            TankShareActivity.this.g();
            TankShareActivity.this.f(4);
        }
    };
    final Runnable e = new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.10
        @Override // java.lang.Runnable
        public void run() {
            TankShareActivity.this.g();
            TankShareActivity.this.f(5);
        }
    };
    final Runnable f = new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.11
        @Override // java.lang.Runnable
        public void run() {
            TankShareActivity.this.g();
            TankShareActivity.this.f(6);
        }
    };
    final Runnable h = new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.2
        @Override // java.lang.Runnable
        public void run() {
            TankShareActivity.this.g();
            TankShareActivity.this.f(0);
        }
    };
    final Runnable i = new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.3
        @Override // java.lang.Runnable
        public void run() {
            TankShareActivity.this.g();
            TankShareActivity.this.f(1);
        }
    };
    final Runnable j = new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.4
        @Override // java.lang.Runnable
        public void run() {
            TankShareActivity.this.g();
            TankShareActivity.this.f(3);
        }
    };

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tankshare);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING TANK SHARING ACTIVITY", new Object[0]);
        this.q = (RelativeLayout) findViewById(R.id.tankshareContent);
        this.t = (TextView) findViewById(R.id.cointext);
        this.t.setTypeface(BPApplication.a());
        this.F = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.F.setOnClickListener(this);
        this.u = (TextView) findViewById(R.id.pearltext);
        this.u.setTypeface(BPApplication.a());
        this.v = (TextView) findViewById(R.id.tankshareshoptitle);
        this.v.setTypeface(BPApplication.a());
        this.v.setTextColor(-1);
        this.w = (TextView) findViewById(R.id.leveltext);
        this.w.setTypeface(BPApplication.a());
        this.r = (ImageView) findViewById(R.id.tankshareBack);
        this.r.setOnClickListener(this);
        this.s = (ImageView) findViewById(R.id.helpButton);
        this.s.setOnClickListener(this);
        this.x = (ImageView) findViewById(R.id.fbIcon);
        this.x.setOnClickListener(this);
        this.y = (TextView) findViewById(R.id.fbText);
        this.y.setTypeface(BPApplication.a());
        this.y.setOnClickListener(this);
        this.z = (ImageView) findViewById(R.id.twitpicIcon);
        this.z.setOnClickListener(this);
        this.A = (TextView) findViewById(R.id.twitpicText);
        this.A.setTypeface(BPApplication.a());
        this.A.setOnClickListener(this);
        this.B = (ImageView) findViewById(R.id.otherIcon);
        this.B.setOnClickListener(this);
        this.C = (TextView) findViewById(R.id.otherText);
        this.C.setTypeface(BPApplication.a());
        this.C.setOnClickListener(this);
        this.D = (ProgressBar) findViewById(R.id.uploadProgress);
        this.D.setVisibility(4);
        this.E = (TextView) findViewById(R.id.uploadMsg);
        this.E.setTypeface(BPApplication.a());
        this.E.setVisibility(4);
        this.G = true;
        U = new ap(this);
        S = false;
        f186a = false;
        b = false;
        T = PlayerData.csf;
        this.g = new Handler();
        this.k = new AlphaAnimation(0.0f, 1.0f);
        this.k.setDuration(700L);
        this.k.setFillAfter(true);
        this.l = new AlphaAnimation(1.0f, 0.0f);
        this.l.setDuration(700L);
        this.l.setFillAfter(true);
        this.m = new AlphaAnimation(0.0f, 1.0f);
        this.m.setDuration(700L);
        this.m.setFillAfter(true);
        this.n = new AlphaAnimation(1.0f, 0.0f);
        this.n.setDuration(700L);
        this.n.setFillAfter(true);
        this.o = new AlphaAnimation(0.0f, 1.0f);
        this.o.setDuration(700L);
        this.o.setFillAfter(true);
        this.o.setRepeatMode(2);
        this.o.setRepeatCount(1);
        this.p = new AlphaAnimation(0.0f, 1.0f);
        this.p.setDuration(700L);
        this.p.setFillAfter(true);
        this.p.setRepeatMode(2);
        this.p.setRepeatCount(1);
        this.k.setAnimationListener(this);
        this.l.setAnimationListener(this);
        this.m.setAnimationListener(this);
        this.n.setAnimationListener(this);
        this.o.setAnimationListener(this);
        this.p.setAnimationListener(this);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING TANK SHARE STORE ACTIVITY DONE", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        al = BPApplication.b();
        Intent intent = getIntent();
        com.bionicpanda.aquapets.utilities.LogUtil.a("Tank Share intent not null = " + (intent != null), new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Tank Share intent screengrab not null = " + (intent.getByteArrayExtra("screengrab") != null), new Object[0]);
        if (intent != null && intent.getByteArrayExtra("screengrab") != null) {
            this.R = intent.getByteArrayExtra("screengrab");
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("Tank Share screengrab not null = " + (this.R != null), new Object[0]);
        if (f186a) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Twitter Success = " + b, new Object[0]);
            if (b) {
                d();
            }
            if (c) {
                new Thread() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        TankShareActivity.this.a(TankShareActivity.this.f);
                    }
                }.run();
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("RESUME TANK SHARE ACTIVITY", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("share resume - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))));
        a();
        f186a = false;
        S = false;
        b = false;
        c = false;
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (al.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(al);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("share stop - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))), new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("tank share stop", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (T.length() > 0) {
            getContentResolver().delete(Uri.parse(T), null, null);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("share destroy - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))), new Object[0]);
        a(this.q);
        System.gc();
        System.runFinalization();
        System.gc();
        com.bionicpanda.aquapets.utilities.LogUtil.a("tank share destroy", new Object[0]);
    }

    private void a(View view) {
        if (view.getBackground() != null) {
            view.getBackground().setCallback(null);
        }
        if ((view instanceof ImageView) && ((ImageView) view).getDrawable() != null) {
            ((ImageView) view).getDrawable().setCallback(null);
        }
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 < ((ViewGroup) view).getChildCount()) {
                    a(((ViewGroup) view).getChildAt(i2));
                    i = i2 + 1;
                } else {
                    ((ViewGroup) view).removeAllViews();
                    return;
                }
            }
        }
    }

    public void a() {
        this.u.setText(PlayerData.csf + al.pearls);
        this.t.setText(PlayerData.csf + al.coins);
        this.w.setText(PlayerData.csf + (al.level + 1));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.r) {
            this.ak.a(6);
            this.R = null;
            finish();
            System.gc();
            return;
        }
        if (view == this.s) {
            this.ak.a(5);
            TutorialTipState.a(11);
            f(99);
            return;
        }
        if (view == this.x || view == this.y) {
            S = true;
            f186a = false;
            if (U.c()) {
                e();
                return;
            } else {
                U.a();
                return;
            }
        }
        if (view == this.z || view == this.A) {
            h();
            return;
        }
        if (view == this.B || view == this.C) {
            b();
        } else if (view == this.F) {
            startActivity(new Intent(this, (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
    }

    public void b() {
        if (T.length() > 0) {
            getContentResolver().delete(Uri.parse(T), null, null);
        }
        a(new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.6
            @Override // java.lang.Runnable
            public void run() {
                TankShareActivity.this.f();
            }
        });
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("sms_body", String.format(this.am.getString(R.string.tankshare_general_message), "http://bit.ly/IonIz9"));
        T = MediaStore.Images.Media.insertImage(getContentResolver(), BitmapFactory.decodeByteArray(this.R, 0, this.R.length), "title", (String) null);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Saving happened", new Object[0]);
        if (T.length() > 0) {
            intent.putExtra("android.intent.extra.STREAM", Uri.parse(T));
            intent.putExtra("android.intent.extra.TEXT", String.format(this.am.getString(R.string.tankshare_mms_body), "http://bit.ly/IonIz9"));
            intent.setType("image/png");
            startActivityForResult(intent.addFlags(65536), 2);
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.c("Email/SMS");
            return;
        }
        Toast.makeText(getApplicationContext(), this.am.getString(R.string.tankshare_sdcard_error), 1).show();
    }

    public void c() {
        a(new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.7
            @Override // java.lang.Runnable
            public void run() {
                TankShareActivity.this.g();
            }
        });
    }

    public void d() {
        new Thread() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.8
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                boolean z = true;
                TankShareActivity.this.a(new Runnable() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TankShareActivity.this.f();
                    }
                });
                ConfigurationBuilder configurationBuilder = new ConfigurationBuilder();
                configurationBuilder.setOAuthConsumerKey("SkHu6LESTetaqdVv7MoZ9w").setOAuthConsumerSecret("ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao").setOAuthAccessToken(TankShareActivity.al.getTwitterToken()).setOAuthAccessTokenSecret(TankShareActivity.al.getTwitterTokenSecret()).setMediaProvider(MediaProvider.TWITPIC.name()).setMediaProviderAPIKey("cb5cc197d749c6d25d14b729ac9d4fed");
                Configuration build = configurationBuilder.build();
                ImageUpload imageUploadFactory = new ImageUploadFactory(build).getInstance(MediaProvider.TWITPIC);
                try {
                    new TwitterFactory(build).getInstance().updateStatus(String.format(TankShareActivity.this.am.getString(R.string.tankshare_twitter_update), imageUploadFactory.upload("lala", new ByteArrayInputStream(TankShareActivity.this.R), String.format(TankShareActivity.this.am.getString(R.string.tankshare_general_message), "http://bit.ly/Ho7VN3")), "http://bit.ly/Ho7VN3"));
                    Date date = new Date(System.currentTimeMillis());
                    Date date2 = new Date(TankShareActivity.al.facebookLastPost);
                    if ((date.getDate() <= date2.getDate() || date.getMonth() < date2.getMonth() || date.getYear() < date2.getYear()) && ((date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) && date.getYear() <= date2.getYear())) {
                        z = false;
                    }
                    if (z) {
                        TankShareActivity.al.facebookLastPost = System.currentTimeMillis();
                        TankShareActivity.al.facebookNumPosts++;
                    }
                    TankShareActivity.this.a(TankShareActivity.this.d);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.c("Twitter");
                } catch (Exception e) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Verification Return from Twitter (with saved access token) FAIL: " + e.toString(), new Object[0]);
                    TankShareActivity.this.a(TankShareActivity.this.e);
                }
            }
        }.start();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (S) {
            U.a(i, i2, intent);
        }
        if (i == 2) {
            c();
        }
    }

    private void s() {
        com.bionicpanda.aquapets.game.PlayerAchievementDefinition checkForPlayerAchievements = al.checkForPlayerAchievements(((BPApplication) getApplication()).getAchievementCatalog(), ((BPApplication) getApplication()).m());
        V = checkForPlayerAchievements;
        if (checkForPlayerAchievements != null) {
            if (V.f.equalsIgnoreCase("pearls")) {
                al.pearls += V.e;
                b(V.e);
            } else if (V.f.equalsIgnoreCase("coins")) {
                al.coins += V.e;
                a(V.e);
            }
            f(2);
            return;
        }
        if (W) {
            f(99);
            W = false;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        s();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        s();
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 0:
                cVar.b(this.am.getString(R.string.tankshare_facebook_success_title)).a(this.am.getString(R.string.tankshare_facebook_success_text));
                a2 = cVar.a();
                break;
            case 1:
                cVar.b(this.am.getString(R.string.tankshare_facebook_fail_title)).a(this.am.getString(R.string.tankshare_facebook_fail_text));
                a2 = cVar.a();
                break;
            case 2:
                cVar.b(this.am.getString(R.string.achievement_goal_title)).a(String.format(this.am.getString(R.string.achievement_goal_text), V.c, Integer.valueOf(V.e), V.f)).a(this.am.getDrawable(this.am.getIdentifier(V.b, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 3:
                cVar.b(this.am.getString(R.string.tankshare_facebook_error_title)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a(this.am.getString(R.string.tankshare_facebook_error_text));
                a2 = cVar.a();
                break;
            case 4:
                cVar.b(this.am.getString(R.string.tankshare_twitter_success_title)).a(this.am.getString(R.string.tankshare_twitter_success_text));
                a2 = cVar.a();
                break;
            case 5:
                cVar.b(this.am.getString(R.string.tankshare_twitter_fail_title)).a(this.am.getString(R.string.tankshare_twitter_fail_text));
                a2 = cVar.a();
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                cVar.b(this.am.getString(R.string.tankshare_twitter_error_title)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a(this.am.getString(R.string.tankshare_twitter_error_text));
                a2 = cVar.a();
                break;
            case 7:
                cVar.b(this.am.getString(R.string.tankshare_other_success_title)).a(this.am.getString(R.string.tankshare_other_success_text));
                a2 = cVar.a();
                break;
            case 8:
                cVar.b(this.am.getString(R.string.tankshare_other_fail_title)).a(this.am.getString(R.string.tankshare_other_fail_text));
                a2 = cVar.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.13
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.d();
                        boolean unused = TankShareActivity.W = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.12
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.e();
                        boolean unused = TankShareActivity.W = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                    }
                });
                a2 = cVar.a();
                break;
            default:
                a2 = null;
                break;
        }
        if (a2 != null) {
            a2.setCancelable(true);
            a2.setCanceledOnTouchOutside(true);
            a2.setOnDismissListener(this);
            a2.setOnCancelListener(this);
        }
        return a2;
    }

    @Override // android.app.Activity
    protected void onPrepareDialog(int i, Dialog dialog) {
        switch (i) {
            case 0:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.tankshare_facebook_success_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.tankshare_facebook_success_text));
                this.ak.a(4);
                break;
            case 1:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.tankshare_facebook_fail_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.tankshare_facebook_fail_text));
                break;
            case 2:
                this.ak.a(4);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.achievement_goal_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.achievement_goal_text), V.c, Integer.valueOf(V.e), V.f));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(V.b, "drawable", getPackageName())));
                break;
            case 5:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.tankshare_twitter_fail_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.tankshare_twitter_fail_text));
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.tankshare_twitter_error_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.tankshare_twitter_error_text));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(TutorialTipState.a());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(TutorialTipState.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
                break;
            default:
                dialog = null;
                break;
        }
        if (dialog != null) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.G) {
            this.R = null;
            super.onBackPressed();
            System.gc();
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("Back pressed, but disabled", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    public void e() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("FACEBOOK ON COMPLETE", new Object[0]);
        f();
        U.a(String.format(this.am.getString(R.string.tankshare_facebook_post), "http://bit.ly/ICWv9q"), BitmapFactory.decodeByteArray(this.R, 0, this.R.length), new ad(this));
    }

    public void f() {
        this.D.setVisibility(0);
        this.E.setVisibility(0);
        this.r.setClickable(false);
        this.x.setClickable(false);
        this.y.setClickable(false);
        this.z.setClickable(false);
        this.A.setClickable(false);
        this.B.setClickable(false);
        this.C.setClickable(false);
        this.G = false;
    }

    public void g() {
        this.D.setVisibility(4);
        this.E.setVisibility(4);
        this.r.setClickable(true);
        this.x.setClickable(true);
        this.y.setClickable(true);
        this.z.setClickable(true);
        this.A.setClickable(true);
        this.B.setClickable(true);
        this.C.setClickable(true);
        this.G = true;
    }

    public void h() {
        new Thread() { // from class: com.bionicpanda.aquapets.activity.TankShareActivity.5
            /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r6 = this;
                    r1 = 1
                    r2 = 0
                    com.bionicpanda.aquapets.activity.TankShareActivity r0 = com.bionicpanda.aquapets.activity.TankShareActivity.this
                    com.bionicpanda.aquapets.activity.TankShareActivity$5$1 r3 = new com.bionicpanda.aquapets.activity.TankShareActivity$5$1
                    r3.<init>()
                    r0.a(r3)
                    com.bionicpanda.aquapets.game.PlayerData r0 = com.bionicpanda.aquapets.activity.TankShareActivity.n()
                    java.lang.String r0 = r0.getTwitterToken()
                    com.bionicpanda.aquapets.game.PlayerData r3 = com.bionicpanda.aquapets.activity.TankShareActivity.o()
                    java.lang.String r3 = r3.getTwitterTokenSecret()
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    java.lang.String r5 = "TOKEN, SECRET: "
                    java.lang.StringBuilder r4 = r4.append(r5)
                    java.lang.StringBuilder r4 = r4.append(r0)
                    java.lang.String r5 = ","
                    java.lang.StringBuilder r4 = r4.append(r5)
                    java.lang.StringBuilder r4 = r4.append(r3)
                    java.lang.String r4 = r4.toString()
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    com.bionicpanda.aquapets.utilities.LogUtil.a(r4, r5)
                    if (r0 == 0) goto L8d
                    if (r3 == 0) goto L8d
                    java.lang.String r4 = "null"
                    boolean r4 = r0.equals(r4)
                    if (r4 != 0) goto L8d
                    java.lang.String r4 = "null"
                    boolean r4 = r3.equals(r4)
                    if (r4 != 0) goto L8d
                    twitter4j.auth.AccessToken r4 = new twitter4j.auth.AccessToken
                    r4.<init>(r0, r3)
                    twitter4j.TwitterFactory r0 = new twitter4j.TwitterFactory
                    r0.<init>()
                    twitter4j.Twitter r0 = r0.getInstance()
                    java.lang.String r3 = "SkHu6LESTetaqdVv7MoZ9w"
                    java.lang.String r5 = "ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao"
                    r0.setOAuthConsumer(r3, r5)
                    r0.setOAuthAccessToken(r4)
                    r0.getAccountSettings()     // Catch: twitter4j.TwitterException -> L76
                    r0 = r1
                L6e:
                    if (r0 == 0) goto L8f
                    com.bionicpanda.aquapets.activity.TankShareActivity r0 = com.bionicpanda.aquapets.activity.TankShareActivity.this
                    r0.d()
                L75:
                    return
                L76:
                    r0 = move-exception
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    r3.<init>()
                    java.lang.String r4 = "TWITTER ERROR: "
                    java.lang.StringBuilder r3 = r3.append(r4)
                    java.lang.StringBuilder r0 = r3.append(r0)
                    java.lang.String r0 = r0.toString()
                    com.bionicpanda.aquapets.utilities.LogUtil.c(r0)
                L8d:
                    r0 = r2
                    goto L6e
                L8f:
                    com.bionicpanda.aquapets.activity.TankShareActivity.b(r2)
                    com.bionicpanda.aquapets.activity.TankShareActivity.f186a = r1
                    android.content.Intent r0 = new android.content.Intent
                    com.bionicpanda.aquapets.activity.TankShareActivity r1 = com.bionicpanda.aquapets.activity.TankShareActivity.this
                    android.content.Context r1 = r1.getApplicationContext()
                    java.lang.Class<com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity> r2 = com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity.class
                    r0.<init>(r1, r2)
                    java.lang.String r1 = "screengrab"
                    com.bionicpanda.aquapets.activity.TankShareActivity r2 = com.bionicpanda.aquapets.activity.TankShareActivity.this
                    byte[] r2 = com.bionicpanda.aquapets.activity.TankShareActivity.a(r2)
                    r0.putExtra(r1, r2)
                    java.lang.String r1 = com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity.f162a
                    java.lang.String r2 = com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity.c
                    r0.putExtra(r1, r2)
                    com.bionicpanda.aquapets.activity.TankShareActivity r1 = com.bionicpanda.aquapets.activity.TankShareActivity.this
                    r2 = 65536(0x10000, float:9.18355E-41)
                    android.content.Intent r0 = r0.addFlags(r2)
                    r1.startActivity(r0)
                    goto L75
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.TankShareActivity.AnonymousClass5.run():void");
            }
        }.start();
    }

    public void a(Runnable runnable) {
        if (this.g != null) {
            this.g.post(runnable);
        } else {
            this.g = new Handler();
            this.g.post(runnable);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        finish();
        System.gc();
        return true;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation.equals(this.l)) {
            this.t.clearAnimation();
            this.o.reset();
            this.t.setText((this.X > 0 ? "+" : PlayerData.csf) + this.X);
            this.t.startAnimation(this.o);
        }
        if (animation.equals(this.n)) {
            this.u.clearAnimation();
            this.p.reset();
            this.u.setText((this.Y > 0 ? "+" : PlayerData.csf) + this.Y);
            this.u.startAnimation(this.p);
        }
        if (animation.equals(this.o)) {
            this.t.clearAnimation();
            this.k.reset();
            this.t.setText(PlayerData.csf + al.coins);
            this.t.startAnimation(this.k);
        }
        if (animation.equals(this.p)) {
            this.u.clearAnimation();
            this.m.reset();
            this.u.setText(PlayerData.csf + al.pearls);
            this.u.startAnimation(this.m);
        }
    }

    private void a(int i) {
        this.X = i;
        this.l.reset();
        this.t.clearAnimation();
        this.t.startAnimation(this.l);
    }

    private void b(int i) {
        this.Y = i;
        this.n.reset();
        this.u.clearAnimation();
        this.u.startAnimation(this.n);
    }
}

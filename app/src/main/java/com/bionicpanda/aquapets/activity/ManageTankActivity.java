package com.bionicpanda.aquapets.activity;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.app.Dialog;
import android.app.ListActivity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Debug;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.SoundEffectPlayer;
import com.flurry.android.FlurryAgent;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class ManageTankActivity extends ListActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, Animation.AnimationListener {
    private ImageView F;
    private ArrayList<com.bionicpanda.aquapets.game.FishDefinition> H;
    private ManageTankFishAdapter I;
    private com.bionicpanda.aquapets.game.FishDefinition J;
    private com.bionicpanda.aquapets.widgets.TankManageFishRowWidget K;
    private int N;
    private int O;
    AlphaAnimation e;
    AlphaAnimation f;
    AlphaAnimation g;
    AlphaAnimation h;
    AlphaAnimation i;
    AlphaAnimation j;
    private RelativeLayout k;
    private RelativeLayout l;
    private ImageView m;
    private ImageView n;
    private com.bionicpanda.aquapets.game.ScreenshotHelper o;
    private SoundEffectPlayer p;
    private TextView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private Button u;
    private Button v;
    private TextView w;
    private PlayerData x;
    private Resources y;
    private ProgressBar z;
    private final int A = 2;
    private final int B = 3;
    private final int C = 4;
    private final int D = 5;
    private final int E = 99;

    /* renamed from: a, reason: collision with root package name */
    public final int f155a = 0;
    public final int b = 1;
    public final int c = 2;
    public final int d = 3;
    private int G = 0;
    private com.bionicpanda.aquapets.game.PlayerAchievementDefinition L = null;
    private boolean M = false;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bionicpanda.aquapets.utilities.LogUtil.a("CREATE TANK 1", new Object[0]);
        setContentView(R.layout.tankmanagement);
        this.l = (RelativeLayout) findViewById(R.id.tankMenu);
        this.x = BPApplication.b();
        d();
        this.p = ((BPApplication) getApplication()).j;
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING MANAGE TANK STORE ACTIVITY", new Object[0]);
        this.y = getApplicationContext().getResources();
        this.z = (ProgressBar) findViewById(R.id.TankContents);
        com.bionicpanda.aquapets.utilities.LogUtil.a("TANK BAR " + this.x.getTankContentsSize() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.x.getMaxTank(), new Object[0]);
        this.z.setMax(this.x.getMaxTank());
        this.z.setProgress(0);
        this.z.setProgress(this.x.getTankContentsSize());
        this.q = (TextView) findViewById(R.id.cointext);
        this.q.setTypeface(BPApplication.a());
        this.r = (TextView) findViewById(R.id.pearltext);
        this.r.setTypeface(BPApplication.a());
        this.t = (TextView) findViewById(R.id.tankshoptitle);
        this.t.setTypeface(BPApplication.a());
        this.t.setTextColor(-1);
        if (this.x.getNumTanks() > 1) {
            this.t.setText(String.format(this.y.getString(R.string.managetank_tankfill_numbered), Integer.valueOf(this.x.getCurrentTankIndex() + 1), Integer.valueOf(this.x.getTankContentsSize()), Integer.valueOf(this.x.getMaxTank())));
        } else {
            this.t.setText(String.format(this.y.getString(R.string.managetank_tankfill_default), Integer.valueOf(this.x.getTankContentsSize()), Integer.valueOf(this.x.getMaxTank())));
        }
        this.w = (TextView) findViewById(R.id.leveltext);
        this.w.setTypeface(BPApplication.a());
        this.s = (TextView) findViewById(R.id.SortLabel);
        this.s.setTypeface(BPApplication.a());
        this.m = (ImageView) findViewById(R.id.tankManageBack);
        this.m.setOnClickListener(this);
        this.n = (ImageView) findViewById(R.id.helpButton);
        this.n.setOnClickListener(this);
        this.u = (Button) findViewById(R.id.emptyTankButton);
        this.u.setTypeface(BPApplication.a());
        this.u.setOnClickListener(this);
        this.v = (Button) findViewById(R.id.sortButton);
        this.v.setTypeface(BPApplication.a());
        this.v.setOnClickListener(this);
        this.k = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.k.setOnClickListener(this);
        this.L = null;
        this.e = new AlphaAnimation(0.0f, 1.0f);
        this.e.setDuration(700L);
        this.e.setFillAfter(true);
        this.f = new AlphaAnimation(1.0f, 0.0f);
        this.f.setDuration(700L);
        this.f.setFillAfter(true);
        this.g = new AlphaAnimation(0.0f, 1.0f);
        this.g.setDuration(700L);
        this.g.setFillAfter(true);
        this.h = new AlphaAnimation(1.0f, 0.0f);
        this.h.setDuration(700L);
        this.h.setFillAfter(true);
        this.i = new AlphaAnimation(0.0f, 1.0f);
        this.i.setDuration(700L);
        this.i.setFillAfter(true);
        this.i.setRepeatMode(2);
        this.i.setRepeatCount(1);
        this.j = new AlphaAnimation(0.0f, 1.0f);
        this.j.setDuration(700L);
        this.j.setFillAfter(true);
        this.j.setRepeatMode(2);
        this.j.setRepeatCount(1);
        this.e.setAnimationListener(this);
        this.f.setAnimationListener(this);
        this.g.setAnimationListener(this);
        this.h.setAnimationListener(this);
        this.i.setAnimationListener(this);
        this.j.setAnimationListener(this);
        e();
        if (this.x.needRunOneTimeTutorial(4)) {
            TutorialTipState.a(10);
            this.x.setTutorialState(4);
            com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING TUTORIAL! 4", new Object[0]);
            ((BPApplication) getApplication()).b(this.x);
            a(99);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("NOT OPENING TUTORIAL " + this.x.needRunOneTimeTutorial(1), new Object[0]);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING MANAGE TANK STORE ACTIVITY DONE", new Object[0]);
        this.F = (ImageView) findViewById(R.id.tankSelectorArrow);
        this.F.setOnClickListener(this);
        if (this.x.getTanks().size() > 1) {
            this.F.setVisibility(0);
        }
    }

    private void a(View view) {
        try {
            if (view.getBackground() != null) {
                view.getBackground().setCallback(null);
            }
            if ((view instanceof ImageView) && ((ImageView) view).getDrawable() != null) {
                ((ImageView) view).getDrawable().setCallback(null);
            }
            if ((view instanceof ViewGroup) && !(view instanceof AdapterView)) {
                for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                    a(((ViewGroup) view).getChildAt(i));
                }
                ((ViewGroup) view).removeAllViews();
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("UNBIND FAILED" + e.getMessage());
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.x = BPApplication.b();
        d();
        a();
        this.o = ((BPApplication) getApplicationContext()).k;
        this.o.a(this, R.raw.aquapets_shopping_v1);
        this.o.a(0.2f, 0.2f);
        this.o.a(true);
        if (this.x.musicOn && hasWindowFocus()) {
            this.o.a();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("manage tank resume - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        this.x = BPApplication.b();
        if (hasFocus && this.x.musicOn) {
            this.o.a();
        }
    }

    public void a() {
        this.r.setText(PlayerData.csf + this.x.pearls);
        this.q.setText(PlayerData.csf + this.x.coins);
        this.w.setText(PlayerData.csf + (this.x.level + 1));
        b();
        com.bionicpanda.aquapets.utilities.LogUtil.a("TANK BAR " + this.x.getTankContentsSize() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.x.getMaxTank(), new Object[0]);
    }

    public void b() {
        if (this.x.getNumTanks() > 1) {
            this.t.setText(String.format(this.y.getString(R.string.managetank_tankfill_numbered), Integer.valueOf(this.x.getCurrentTankIndex() + 1), Integer.valueOf(this.x.getTankContentsSize()), Integer.valueOf(this.x.getMaxTank())));
        } else {
            this.t.setText(String.format(this.y.getString(R.string.managetank_tankfill_default), Integer.valueOf(this.x.getTankContentsSize()), Integer.valueOf(this.x.getMaxTank())));
        }
        this.z.setMax(this.x.getMaxTank());
        this.z.setProgress(0);
        this.z.setProgress(this.x.getTankContentsSize());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO POPULATE FISH LIST", new Object[0]);
        this.x = BPApplication.b();
        Iterator it = ((HashMap) this.x.getFishInventory()).entrySet().iterator();
        this.H = new ArrayList<>();
        while (it.hasNext()) {
            this.H.add(((BPApplication) getApplication()).m().getFish((String) ((Map.Entry) it.next()).getKey()));
        }
        switch (this.G) {
            case 0:
                this.v.setText(String.format(this.y.getString(R.string.managetank_sort_value), "⇩"));
                Collections.sort(this.H, new com.bionicpanda.aquapets.game.FishNameComparator());
                break;
            case 1:
                this.v.setText(String.format(this.y.getString(R.string.managetank_sort_value), "⇧"));
                Collections.sort(this.H, new com.bionicpanda.aquapets.game.FishRarityComparator());
                break;
            case 2:
                this.v.setText(String.format(this.y.getString(R.string.managetank_sort_name), "⇩"));
                Collections.sort(this.H, new com.bionicpanda.aquapets.game.FishRarityComparator());
                break;
            case 3:
                this.v.setText(String.format(this.y.getString(R.string.managetank_sort_name), "⇧"));
                Collections.sort(this.H, new com.bionicpanda.aquapets.game.FishCategoryComparator());
                break;
        }
        this.H.iterator();
        com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO POPULATE FISH LIST A", new Object[0]);
        this.I = new ManageTankFishAdapter(getApplicationContext(), this);
        setListAdapter(this.I);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.n) {
            this.p.a(5);
            TutorialTipState.a(10);
            a(99);
            return;
        }
        if (view == this.m) {
            finish();
            System.gc();
            return;
        }
        if (view == this.u) {
            a(4);
            return;
        }
        if (view == this.v) {
            this.G++;
            if (this.G > 3) {
                this.G = 0;
            }
            e();
            return;
        }
        if (view == this.k) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
            return;
        }
        if (view == this.F) {
            this.x.nextTank();
            e();
            b();
            this.x.tankChanged = true;
            this.x.wallpaperChanged = true;
        }
    }

    private void f() {
        com.bionicpanda.aquapets.game.PlayerAchievementDefinition checkForPlayerAchievements = this.x.checkForPlayerAchievements(((BPApplication) getApplication()).getAchievementCatalog(), ((BPApplication) getApplication()).m());
        this.L = checkForPlayerAchievements;
        if (checkForPlayerAchievements != null) {
            if (this.L.maxSpeed.equalsIgnoreCase("pearls")) {
                c(this.L.iconName);
                this.x.pearls += this.L.iconName;
            } else if (this.L.maxSpeed.equalsIgnoreCase("coins")) {
                b(this.L.iconName);
                this.x.coins += this.L.iconName;
            }
            a(3);
        } else if (this.M) {
            a(99);
            this.M = false;
        }
        b();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        f();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        f();
    }

    public void c() {
        if (this.x.getFishFromTank(this.J.id) < this.x.getFishFromInventory(this.J.id)) {
            this.x.removeFishFromInventory(this.J.id);
        } else {
            this.x.removeFishFromInventory(this.J.id);
            this.x.removeFishFromTank(this.J.id, this.J.displaySize);
        }
        this.p.a(11);
        this.x.coins += this.J.a();
        int a2 = this.J.a();
        b(a2);
        this.K.b(this.x.getFishFromTank(this.J.id));
        this.K.a(this.x.getFishFromInventory(this.J.id) - this.x.getFishFromTank(this.J.id));
        b();
        com.bionicpanda.aquapets.game.PlayerAchievementDefinition checkForPlayerAchievements = this.x.checkForPlayerAchievements(((BPApplication) getApplication()).getAchievementCatalog(), ((BPApplication) getApplication()).m());
        this.L = checkForPlayerAchievements;
        if (checkForPlayerAchievements != null) {
            if (this.L.maxSpeed.equalsIgnoreCase("pearls")) {
                this.x.pearls += this.L.iconName;
                c(this.L.iconName);
            } else if (this.L.maxSpeed.equalsIgnoreCase("coins")) {
                this.x.coins += this.L.iconName;
                b(this.L.iconName + a2);
            }
            a(3);
        }
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 2:
                cVar.b(this.y.getString(R.string.managetank_noroom_title)).a(this.y.getString(this.x.getMaxTank() < 50 ? R.string.managetank_noroom_copy_default : R.string.managetank_noroom_copy_maxed)).a(this.y.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 3:
                cVar.b(this.y.getString(R.string.achievement_goal_title)).a(String.format(this.y.getString(R.string.achievement_goal_text), this.L.category, Integer.valueOf(this.L.iconName), this.L.maxSpeed)).a(this.y.getDrawable(this.y.getIdentifier(this.L.name, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 4:
                cVar.b(this.y.getString(R.string.managetank_emptytank_title)).a(this.y.getString(R.string.managetank_emptytank_copy)).a(this.y.getDrawable(R.drawable.icon_tank)).a(this.y.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.ManageTankActivity.6
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        ManageTankActivity.this.x.clearTank();
                        ((BPApplication) ManageTankActivity.this.getApplication()).b(ManageTankActivity.this.x);
                        ManageTankActivity.this.e();
                        ManageTankActivity.this.a();
                        dialogInterface.dismiss();
                        ManageTankActivity.this.p.a(5);
                        com.bionicpanda.aquapets.utilities.LogUtil.a("TANK SIZE: " + ManageTankActivity.this.x.getTank().size(), new Object[0]);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.y.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.ManageTankActivity.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        ManageTankActivity.this.p.a(6);
                    }
                });
                a2 = cVar.a();
                a2.category(120);
                break;
            case 5:
                cVar.b(this.y.getString(R.string.managetank_confirmsale_title)).a(this.y.getString(this.J.rarity.equalsIgnoreCase("rare") ? R.string.managetank_confirmsale_rare : R.string.managetank_confirmsale_legendary)).a(this.y.getDrawable(this.y.getIdentifier(this.J.iconName, "drawable", getPackageName()))).a(this.y.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.ManageTankActivity.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        ManageTankActivity.this.c();
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.y.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.ManageTankActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        ManageTankActivity.this.p.a(6);
                    }
                });
                a2 = cVar.a();
                a2.category(120);
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.y.getDrawable(this.y.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.y.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.ManageTankActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.d();
                        ManageTankActivity.this.M = true;
                        dialogInterface.dismiss();
                        ManageTankActivity.this.p.a(5);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.y.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.ManageTankActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.e();
                        ManageTankActivity.this.M = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        ManageTankActivity.this.p.a(6);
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
            case 2:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.y.getString(R.string.managetank_noroom_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.y.getString(this.x.getMaxTank() < 50 ? R.string.managetank_noroom_copy_default : R.string.managetank_noroom_copy_maxed));
                break;
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.y.getString(R.string.achievement_goal_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.y.getString(R.string.achievement_goal_text), this.L.category, Integer.valueOf(this.L.iconName), this.L.maxSpeed));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.y.getDrawable(this.y.getIdentifier(this.L.name, "drawable", getPackageName())));
                this.p.a(4);
                break;
            case 4:
                break;
            case 5:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.y.getString(R.string.managetank_confirmsale_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.y.getString(this.J.rarity.equalsIgnoreCase("rare") ? R.string.managetank_confirmsale_rare : R.string.managetank_confirmsale_legendary));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.y.getDrawable(this.y.getIdentifier(this.J.iconName, "drawable", getPackageName())));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(TutorialTipState.a());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(TutorialTipState.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.y.getDrawable(this.y.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
                break;
            default:
                dialog = null;
                break;
        }
        if (dialog != null) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(this);
            dialog.setOnCancelListener(this);
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ((BPApplication) getApplication()).b(this.x);
        if (this.o != null) {
            this.o.d();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("manage tank pause - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(this.x);
        this.I = null;
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("manage tank stop - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((BPApplication) getApplication()).b(this.x);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("manage tank destroy - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
        a(this.l);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Unbind finished");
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

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        if (!isFinishing()) {
            showDialog(i);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation.equals(this.f)) {
            this.q.clearAnimation();
            this.i.reset();
            this.q.setText((this.N > 0 ? "+" : PlayerData.csf) + this.N);
            this.q.startAnimation(this.i);
        }
        if (animation.equals(this.h)) {
            this.r.clearAnimation();
            this.j.reset();
            this.r.setText((this.O > 0 ? "+" : PlayerData.csf) + this.O);
            this.r.startAnimation(this.j);
        }
        if (animation.equals(this.i)) {
            this.q.clearAnimation();
            this.e.reset();
            this.q.setText(PlayerData.csf + this.x.coins);
            this.q.startAnimation(this.e);
        }
        if (animation.equals(this.j)) {
            this.r.clearAnimation();
            this.g.reset();
            this.r.setText(PlayerData.csf + this.x.pearls);
            this.r.startAnimation(this.g);
        }
    }

    private void b(int i) {
        this.N = i;
        this.f.reset();
        this.q.clearAnimation();
        this.q.startAnimation(this.f);
    }

    private void c(int i) {
        this.O = i;
        this.h.reset();
        this.r.clearAnimation();
        this.r.startAnimation(this.h);
    }

    protected void d() {
        if (!((BPApplication) getApplication()).r) {
            ((BPApplication) getApplication()).getAchievementCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).m().getFish(getResources());
            ((BPApplication) getApplication()).p().a(getResources());
            ((BPApplication) getApplication()).q().a(getResources());
            ((BPApplication) getApplication()).getRodLootTableRegistry().loadRodTableIds(getResources());
            ((BPApplication) getApplication()).s().a(getResources());
            ((BPApplication) getApplication()).getDailyTipCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).u().loadFromResources(getResources());
            ((BPApplication) getApplication()).v().a((BPApplication) getApplication(), getResources());
            ((BPApplication) getApplication()).r = true;
        }
        if (!this.x.fishOfTypePresent()) {
            this.x.initializeFishMetaData(((BPApplication) getApplication()).m());
        }
    }
}

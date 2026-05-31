package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.RodDefinition;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class RodShopActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, View.OnLongClickListener, Animation.AnimationListener {
    private static boolean u = false;
    private static boolean v = false;

    /* renamed from: a, reason: collision with root package name */
    ArrayList<RodDefinition> f170a;
    public boolean b = false;
    AlphaAnimation c;
    AlphaAnimation d;
    AlphaAnimation e;
    AlphaAnimation f;
    AlphaAnimation g;
    AlphaAnimation h;
    private RelativeLayout i;
    private RelativeLayout j;
    private ImageView k;
    private ImageView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private BPApplication q;
    private RodDefinition r;
    private com.bionicpanda.aquapets.widgets.RodShopRowWidget s;
    private com.bionicpanda.aquapets.widgets.RodShopRowWidget t;
    private int w;
    private int x;
    private boolean H = false;

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.q = (BPApplication) getApplication();
        setContentView(R.layout.rodshop);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING ROD STORE ACTIVITY", new Object[0]);
        this.j = (RelativeLayout) findViewById(R.id.rodStoreScrollContents);
        this.m = (TextView) findViewById(R.id.cointext);
        this.m.setTypeface(BPApplication.a());
        this.n = (TextView) findViewById(R.id.pearltext);
        this.n.setTypeface(BPApplication.a());
        this.o = (TextView) findViewById(R.id.rodshoptitle);
        this.o.setTypeface(BPApplication.a());
        this.o.setTextColor(-1);
        this.p = (TextView) findViewById(R.id.leveltext);
        this.p.setTypeface(BPApplication.a());
        this.k = (ImageView) findViewById(R.id.rodBack);
        this.k.setOnClickListener(this);
        this.l = (ImageView) findViewById(R.id.helpButton);
        this.l.setOnClickListener(this);
        this.i = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.i.setOnClickListener(this);
        this.r = this.q.p().a(playerData.currentRod);
        l();
        this.c = new AlphaAnimation(0.0f, 1.0f);
        this.c.setDuration(700L);
        this.c.setFillAfter(true);
        this.d = new AlphaAnimation(1.0f, 0.0f);
        this.d.setDuration(700L);
        this.d.setFillAfter(true);
        this.e = new AlphaAnimation(0.0f, 1.0f);
        this.e.setDuration(700L);
        this.e.setFillAfter(true);
        this.f = new AlphaAnimation(1.0f, 0.0f);
        this.f.setDuration(700L);
        this.f.setFillAfter(true);
        this.g = new AlphaAnimation(0.0f, 1.0f);
        this.g.setDuration(700L);
        this.g.setFillAfter(true);
        this.g.setRepeatMode(2);
        this.g.setRepeatCount(1);
        this.h = new AlphaAnimation(0.0f, 1.0f);
        this.h.setDuration(700L);
        this.h.setFillAfter(true);
        this.h.setRepeatMode(2);
        this.h.setRepeatCount(1);
        this.c.setAnimationListener(this);
        this.d.setAnimationListener(this);
        this.e.setAnimationListener(this);
        this.f.setAnimationListener(this);
        this.g.setAnimationListener(this);
        this.h.setAnimationListener(this);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING ROD STORE ACTIVITY DONE", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(playerData);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        playerData = BPApplication.b();
        this.r = this.q.p().a(playerData.currentRod);
        a();
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
    }

    public void a() {
        this.n.setText(PlayerData.csf + playerData.pearls);
        this.m.setText(PlayerData.csf + playerData.coins);
        this.p.setText(PlayerData.csf + (playerData.level + 1));
    }

    private void l() {
        playerData = BPApplication.b();
        this.j.removeViews(0, this.j.getChildCount());
        Iterator<Map.Entry<String, RodDefinition>> it = ((BPApplication) getApplication()).p().a().entrySet().iterator();
        this.f170a = new ArrayList<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (it.hasNext()) {
            RodDefinition value = it.next().getValue();
            if (value.p) {
                arrayList.add(value);
            } else {
                arrayList2.add(value);
            }
        }
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        this.f170a.addAll(arrayList);
        this.f170a.addAll(arrayList2);
        int i = 0;
        for (int i2 = 0; i2 < this.f170a.size(); i2++) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5);
            if (ScreenshotCaptureCallback > 0) {
                layoutParams.addRule(3, this.j.getChildAt(ScreenshotCaptureCallback - 1).getId());
            }
            com.bionicpanda.aquapets.widgets.RodShopRowWidget nVar = new com.bionicpanda.aquapets.widgets.RodShopRowWidget(getApplicationContext(), this.f170a.get(i2), playerData, i2);
            com.bionicpanda.aquapets.utilities.LogUtil.a(this.f170a.get(i2).f271a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + playerData.currentRod, new Object[0]);
            if (this.f170a.get(i2).f271a.equalsIgnoreCase(playerData.currentRod)) {
                this.s = nVar;
                com.bionicpanda.aquapets.utilities.LogUtil.a("ROD SELECTED", new Object[0]);
            }
            nVar.setId(ScreenshotCaptureCallback + 20000);
            i++;
            this.j.addView(nVar, layoutParams);
            nVar.a().setOnClickListener(this);
            nVar.a().setOnLongClickListener(this);
            if (nVar.b() != null) {
                nVar.b().setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        com.bionicpanda.aquapets.utilities.LogUtil.a(PlayerData.csf + view.getId(), new Object[0]);
        if (view.getId() == 3000) {
            this.r = ((com.bionicpanda.aquapets.widgets.RodShopRowWidget) view.getParent().getParent()).c;
            f(2);
            return true;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.k) {
            this.ak.a(6);
            finish();
            return;
        }
        if (view == this.l) {
            this.ak.a(5);
            TutorialTipState.a(4);
            f(99);
            return;
        }
        if (view.getId() == 3000) {
            this.r = ((com.bionicpanda.aquapets.widgets.RodShopRowWidget) view.getParent().getParent()).c;
            if (playerData.isRodUnlocked(this.r.f271a)) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("UN FLAGGING " + this.s.c.f271a, new Object[0]);
                this.s.setSelected(false);
                this.s = (com.bionicpanda.aquapets.widgets.RodShopRowWidget) view.getParent().getParent();
                com.bionicpanda.aquapets.utilities.LogUtil.a("FLAGGING " + this.s.c.f271a, new Object[0]);
                this.s.setSelected(true);
                playerData.currentRod = this.r.f271a;
                this.ak.a(5);
                return;
            }
            f(2);
            this.ak.a(6);
            return;
        }
        if (view.getId() == 4000) {
            this.t = (com.bionicpanda.aquapets.widgets.RodShopRowWidget) view.getParent().getParent();
            this.r = this.t.c;
            if (this.r.j > playerData.level + 1) {
                f(9);
                return;
            }
            if (this.r.n.equalsIgnoreCase("pearls")) {
                if (this.r.k <= playerData.pearls) {
                    this.ak.a(5);
                    f(1);
                    return;
                } else {
                    this.ak.a(6);
                    f(0);
                    this.ak.a(7);
                    return;
                }
            }
            if (this.r.k <= playerData.coins) {
                this.ak.a(5);
                f(1);
                return;
            } else {
                this.ak.a(6);
                f(0);
                this.ak.a(7);
                return;
            }
        }
        if (view == this.i) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
    }

    private void m() {
        if (u) {
            f(99);
            u = false;
        } else if (v) {
            v = false;
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
        a();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("DIALOG CANCELLED", new Object[0]);
        m();
        this.b = false;
        this.H = false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("DIALOG DISMISSED!", new Object[0]);
        m();
        this.b = false;
        this.H = false;
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 0:
                v = true;
                cVar.b(String.format(this.am.getString(R.string.rodshop_nocurrency_title), this.r.n)).a(String.format(this.am.getString(R.string.rodshop_nocurrency_text), this.r.n)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 1:
                cVar.b(String.format(this.am.getString(R.string.rodshop_purchase_title), this.r.b)).a(String.format(this.am.getString(R.string.rodshop_purchase_title), this.r.b, Integer.valueOf(this.r.k), this.r.n)).a(this.am.getDrawable(this.am.getIdentifier(this.r.c, "drawable", getPackageName()))).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RodShopActivity.4

                    /* renamed from: a, reason: collision with root package name */
                    int f174a = 0;
                    int b = 0;

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        boolean z;
                        RodShopActivity.this.ak.a(5);
                        RodShopActivity.this.ak.a(10);
                        if (!RodShopActivity.this.r.n.equalsIgnoreCase("pearls") || RodShopActivity.this.H) {
                            if (!RodShopActivity.this.H) {
                                RodShopActivity.this.H = true;
                                if (RodShopActivity.playerData.coins >= RodShopActivity.this.r.k) {
                                    RodShopActivity.playerData.coins -= RodShopActivity.this.r.k;
                                    this.f174a = -RodShopActivity.this.r.k;
                                    RodShopActivity.this.a(-RodShopActivity.this.r.k);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                        } else {
                            RodShopActivity.this.H = true;
                            if (RodShopActivity.playerData.pearls >= RodShopActivity.this.r.k) {
                                RodShopActivity.playerData.pearls -= RodShopActivity.this.r.k;
                                this.b = -RodShopActivity.this.r.k;
                                RodShopActivity.this.b(-RodShopActivity.this.r.k);
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z && !RodShopActivity.playerData.isRodUnlocked(RodShopActivity.this.r.f271a)) {
                            RodShopActivity.playerData.unlockRod(RodShopActivity.this.r.f271a);
                            RodShopActivity.this.t.c();
                            String trim = RodShopActivity.this.r.b.trim();
                            String substring = RodShopActivity.this.r.f271a.substring(0, RodShopActivity.this.r.f271a.length() - 2);
                            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Rod Purchase", substring + "_" + trim, RodShopActivity.this.r.n, RodShopActivity.this.r.k);
                            RodShopActivity.this.s.setSelected(false);
                            RodShopActivity.this.s = RodShopActivity.this.t;
                            RodShopActivity.this.s.setSelected(true);
                            RodShopActivity.playerData.currentRod = RodShopActivity.this.r.f271a;
                            ((BPApplication) RodShopActivity.this.getApplication()).b(RodShopActivity.playerData);
                        }
                        if ((BPApplication.pendingPlayerAchievement = RodShopActivity.playerData.checkForPlayerAchievements(((BPApplication) RodShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) RodShopActivity.this.getApplication()).m())) != null) {
                            if (BPApplication.pendingPlayerAchievement.f.equalsIgnoreCase("pearls")) {
                                RodShopActivity.playerData.pearls += BPApplication.pendingPlayerAchievement.e;
                                RodShopActivity.this.b(BPApplication.pendingPlayerAchievement.e + this.b);
                            } else if (BPApplication.pendingPlayerAchievement.f.equalsIgnoreCase("coins")) {
                                RodShopActivity.playerData.coins += BPApplication.pendingPlayerAchievement.e;
                                RodShopActivity.this.a(BPApplication.pendingPlayerAchievement.e + this.f174a);
                            }
                            RodShopActivity.this.f(3);
                        }
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RodShopActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        RodShopActivity.this.ak.a(6);
                    }
                });
                a2 = cVar.a();
                break;
            case 2:
                cVar.b(this.r.b).a(this.r.o).a(this.am.getDrawable(this.am.getIdentifier(this.r.c, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 3:
                cVar.b(this.am.getString(R.string.achievement_goal_title)).a(String.format(this.am.getString(R.string.achievement_goal_text), BPApplication.pendingPlayerAchievement.c, Integer.valueOf(BPApplication.pendingPlayerAchievement.e), BPApplication.pendingPlayerAchievement.f)).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.pendingPlayerAchievement.b, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 9:
                cVar.b(this.am.getString(R.string.rodshop_lowlevel_title)).a(String.format(this.am.getString(R.string.rodshop_lowlevel_text), Integer.valueOf(this.r.j))).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RodShopActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        RodShopActivity.this.b = true;
                        TutorialTipState.d();
                        boolean unused = RodShopActivity.u = true;
                        dialogInterface.dismiss();
                        RodShopActivity.this.ak.a(5);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RodShopActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        RodShopActivity.this.b = true;
                        TutorialTipState.e();
                        boolean unused = RodShopActivity.u = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        RodShopActivity.this.ak.a(6);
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
                v = true;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.rodshop_nocurrency_title), this.r.n));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.rodshop_nocurrency_text), this.r.n));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 1:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.rodshop_purchase_title), this.r.b));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.rodshop_purchase_text), this.r.b, Integer.valueOf(this.r.k), this.r.n));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.r.c, "drawable", getPackageName())));
                break;
            case 2:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.r.b);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.r.o);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.r.c, "drawable", getPackageName())));
                break;
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.achievement_goal_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.achievement_goal_text), BPApplication.pendingPlayerAchievement.c, Integer.valueOf(BPApplication.pendingPlayerAchievement.e), BPApplication.pendingPlayerAchievement.f));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.pendingPlayerAchievement.b, "drawable", getPackageName())));
                break;
            case 9:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.rodshop_lowlevel_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.rodshop_lowlevel_text), Integer.valueOf(this.r.j)));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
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

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation.equals(this.d)) {
            this.m.clearAnimation();
            this.g.reset();
            this.m.setText((this.w > 0 ? "+" : PlayerData.csf) + this.w);
            this.m.startAnimation(this.g);
        }
        if (animation.equals(this.f)) {
            this.n.clearAnimation();
            this.h.reset();
            this.n.setText((this.x > 0 ? "+" : PlayerData.csf) + this.x);
            this.n.startAnimation(this.h);
        }
        if (animation.equals(this.g)) {
            this.m.clearAnimation();
            this.c.reset();
            this.m.setText(PlayerData.csf + playerData.coins);
            this.m.startAnimation(this.c);
        }
        if (animation.equals(this.h)) {
            this.n.clearAnimation();
            this.e.reset();
            this.n.setText(PlayerData.csf + playerData.pearls);
            this.n.startAnimation(this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.w = i;
        this.d.reset();
        this.m.clearAnimation();
        this.m.startAnimation(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.x = i;
        this.f.reset();
        this.n.clearAnimation();
        this.n.startAnimation(this.f);
    }
}

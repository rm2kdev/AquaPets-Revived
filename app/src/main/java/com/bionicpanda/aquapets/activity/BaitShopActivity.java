package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class BaitShopActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, View.OnLongClickListener, Animation.AnimationListener {
    private static int p = 20000;
    private static boolean u = false;
    private static boolean v = false;
    AlphaAnimation b;
    AlphaAnimation c;
    AlphaAnimation d;
    AlphaAnimation e;
    AlphaAnimation f;
    AlphaAnimation g;
    private RelativeLayout h;
    private RelativeLayout i;
    private ImageView j;
    private ImageView k;
    private TextView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private com.bionicpanda.aquapets.game.BaitDefinition q;
    private com.bionicpanda.aquapets.widgets.BaitShopRowWidget r;
    private com.bionicpanda.aquapets.widgets.BaitShopRowWidget s;
    private int w;
    private int x;

    /* renamed from: a, reason: collision with root package name */
    ArrayList<com.bionicpanda.aquapets.game.BaitDefinition> f56a = new ArrayList<>();
    private boolean t = false;

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.baitshop);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING ROD STORE ACTIVITY", new Object[0]);
        this.i = (RelativeLayout) findViewById(R.id.baitStoreScrollContents);
        this.l = (TextView) findViewById(R.id.cointext);
        this.l.setTypeface(BPApplication.a());
        this.m = (TextView) findViewById(R.id.pearltext);
        this.m.setTypeface(BPApplication.a());
        this.n = (TextView) findViewById(R.id.baitshoptitle);
        this.n.setTypeface(BPApplication.a());
        this.n.setTextColor(-1);
        this.o = (TextView) findViewById(R.id.leveltext);
        this.o.setTypeface(BPApplication.a());
        this.h = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.h.setOnClickListener(this);
        this.j = (ImageView) findViewById(R.id.baitBack);
        this.j.setOnClickListener(this);
        this.q = ((BPApplication) getApplication()).q().a(playerData.currentBait);
        this.k = (ImageView) findViewById(R.id.helpButton);
        this.k.setOnClickListener(this);
        this.b = new AlphaAnimation(0.0f, 1.0f);
        this.b.setDuration(700L);
        this.b.setFillAfter(true);
        this.c = new AlphaAnimation(1.0f, 0.0f);
        this.c.setDuration(700L);
        this.c.setFillAfter(true);
        this.d = new AlphaAnimation(0.0f, 1.0f);
        this.d.setDuration(700L);
        this.d.setFillAfter(true);
        this.e = new AlphaAnimation(1.0f, 0.0f);
        this.e.setDuration(700L);
        this.e.setFillAfter(true);
        this.f = new AlphaAnimation(0.0f, 1.0f);
        this.f.setDuration(700L);
        this.f.setFillAfter(true);
        this.f.setRepeatMode(2);
        this.f.setRepeatCount(1);
        this.g = new AlphaAnimation(0.0f, 1.0f);
        this.g.setDuration(700L);
        this.g.setFillAfter(true);
        this.g.setRepeatMode(2);
        this.g.setRepeatCount(1);
        this.b.setAnimationListener(this);
        this.c.setAnimationListener(this);
        this.d.setAnimationListener(this);
        this.e.setAnimationListener(this);
        this.f.setAnimationListener(this);
        this.g.setAnimationListener(this);
        i();
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING ROD STORE ACTIVITY DONE", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        playerData = BPApplication.b();
        a();
        this.q = ((BPApplication) getApplication()).q().a(playerData.currentBait);
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
    }

    public void a() {
        this.m.setText(PlayerData.csf + playerData.pearls);
        this.l.setText(PlayerData.csf + playerData.coins);
        this.o.setText(PlayerData.csf + (playerData.level + 1));
    }

    private void i() {
        playerData = BPApplication.b();
        this.i.removeViews(0, this.i.getChildCount());
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.BaitDefinition>> it = ((BPApplication) getApplication()).q().a().entrySet().iterator();
        while (it.hasNext()) {
            this.f56a.add(it.next().getValue());
        }
        Collections.sort(this.f56a);
        int i = 0;
        for (int i2 = 0; i2 < this.f56a.size(); i2++) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5);
            if (i > 0) {
                layoutParams.addRule(3, this.i.getChildAt(i - 1).getId());
            }
            com.bionicpanda.aquapets.widgets.BaitShopRowWidget dVar = new com.bionicpanda.aquapets.widgets.BaitShopRowWidget(getApplicationContext(), this.f56a.get(i2), playerData, i2);
            if (!this.f56a.get(i2).f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT)) {
                dVar.b().setOnClickListener(this);
            }
            if (this.f56a.get(i2).f289a.equalsIgnoreCase(playerData.currentBait)) {
                this.r = dVar;
            }
            dVar.setId(p + i);
            i++;
            this.i.addView(dVar, layoutParams);
            dVar.c().setOnClickListener(this);
            dVar.c().setOnLongClickListener(this);
            if (dVar.b() != null) {
                dVar.b().setOnClickListener(this);
            }
        }
    }

    private com.bionicpanda.aquapets.widgets.BaitShopRowWidget k(View view) {
        if (view == null) {
            return null;
        }
        int id = view.getId();
        if (id == 3000) {
            ViewParent parent = view.getParent();
            if (parent != null) {
                ViewParent grandParent = parent.getParent();
                if (grandParent instanceof com.bionicpanda.aquapets.widgets.BaitShopRowWidget) {
                    return (com.bionicpanda.aquapets.widgets.BaitShopRowWidget) grandParent;
                }
            }
            return null;
        }
        if (id >= 300000 && id < 400000) {
            ViewParent parent = view.getParent();
            if (parent instanceof com.bionicpanda.aquapets.widgets.BaitShopRowWidget) {
                return (com.bionicpanda.aquapets.widgets.BaitShopRowWidget) parent;
            }
        }
        return null;
    }

    private boolean l(View view) {
        return view != null && (view.getId() == 3000 || (view.getId() >= 300000 && view.getId() < 400000));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.j) {
            this.ar.a(6);
            finish();
            return;
        }
        if (view == this.k) {
            this.ar.a(5);
            TutorialTipState.a(5);
            f(99);
            return;
        }
        if (l(view)) {
            playerData = BPApplication.b();
            com.bionicpanda.aquapets.widgets.BaitShopRowWidget row = k(view);
            if (row == null) {
                return;
            }
            this.q = row.b;
            if (playerData.isBaitPurchased(this.q.f289a)) {
                if (this.r != null) {
                    this.r.setSelected(false);
                }
                this.r = row;
                playerData.currentBait = this.q.f289a;
                this.r.setSelected(true);
                this.ar.a(5);
                return;
            }
            f(2);
            this.ar.a(6);
            return;
        }
        if (view.getId() == 4000) {
            this.q = ((com.bionicpanda.aquapets.widgets.BaitShopRowWidget) view.getParent().getParent()).b;
            this.s = (com.bionicpanda.aquapets.widgets.BaitShopRowWidget) view.getParent().getParent();
            com.bionicpanda.aquapets.utilities.LogUtil.a(this.q + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.s, new Object[0]);
            if (this.q.e > playerData.level + 1) {
                f(9);
                return;
            }
            if (this.q.i.equalsIgnoreCase("pearls")) {
                if (this.q.f <= playerData.pearls) {
                    this.ar.a(5);
                    f(1);
                    return;
                } else {
                    this.ar.a(6);
                    f(0);
                    this.ar.a(7);
                    return;
                }
            }
            if (this.q.f <= playerData.coins) {
                this.ar.a(5);
                f(1);
                return;
            } else {
                this.ar.a(6);
                f(0);
                this.ar.a(7);
                return;
            }
        }
        if (view == this.h) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j();
        this.t = false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        j();
        this.t = false;
    }

    private void j() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("CHECK FOR DIALOGS " + u, new Object[0]);
        if (u) {
            f(99);
            u = false;
        } else if (v) {
            v = false;
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        switch (i) {
            case 0:
                v = true;
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar.b(String.format(this.am.getString(R.string.baitshop_currency_notenough), this.q.i)).a(String.format(this.am.getString(R.string.baitshop_currency_getmore), this.q.i)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 1:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar2 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar2.b(String.format(this.am.getString(R.string.baitshop_currency_buybait_price), this.q.c, Integer.valueOf(this.q.f), this.q.i)).a(PlayerData.csf).a(this.am.getDrawable(this.am.getIdentifier(this.q.b, "drawable", getPackageName()))).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.BaitShopActivity.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        boolean z;
                        if (!BaitShopActivity.this.t) {
                            BaitShopActivity.this.t = true;
                            BaitShopActivity.this.ar.a(6);
                            BaitShopActivity.this.ar.a(10);
                            String trim = BaitShopActivity.this.q.c.trim();
                            String substring = BaitShopActivity.this.q.f289a.substring(0, BaitShopActivity.this.q.f289a.length() - 2);
                            if (BaitShopActivity.this.q.i.equalsIgnoreCase("pearls")) {
                                if (BaitShopActivity.this.q.f <= BaitShopActivity.playerData.pearls) {
                                    BaitShopActivity.playerData.pearls -= BaitShopActivity.this.q.f;
                                    BaitShopActivity.this.b(-BaitShopActivity.this.q.f);
                                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Bait Purchase", substring + "_" + trim, "Pearls", BaitShopActivity.this.q.f);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                if (BaitShopActivity.this.q.f <= BaitShopActivity.playerData.coins) {
                                    BaitShopActivity.playerData.coins -= BaitShopActivity.this.q.f;
                                    BaitShopActivity.this.a(-BaitShopActivity.this.q.f);
                                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Bait Purchase", substring + "_" + trim, "Coins", BaitShopActivity.this.q.f);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                BaitShopActivity.playerData.addBaitToInventory(BaitShopActivity.this.q.f289a, BaitShopActivity.this.q.h);
                                BaitShopActivity.this.s.a(BaitShopActivity.playerData.getBaitQuantity(BaitShopActivity.this.q.f289a));
                                BaitShopActivity.this.r.setSelected(false);
                                BaitShopActivity.this.s.setSelected(true);
                                BaitShopActivity.this.r = BaitShopActivity.this.s;
                                BaitShopActivity.playerData.currentBait = BaitShopActivity.this.q.f289a;
                            }
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                        }
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.BaitShopActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                        BaitShopActivity.this.ar.a(6);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                    }
                });
                a2 = cVar2.a();
                break;
            case 2:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar3 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar3.b(this.q.c).a(this.q.d).a(this.am.getDrawable(this.am.getIdentifier(this.q.b, "drawable", getPackageName())));
                a2 = cVar3.a();
                break;
            case 9:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar4 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar4.b(this.am.getString(R.string.baitshop_level_toolow)).a(String.format(this.am.getString(R.string.baitshop_level_requirement), Integer.valueOf(this.q.e))).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar4.a();
                break;
            case 99:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar5 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar5.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.BaitShopActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        boolean unused = BaitShopActivity.u = true;
                        TutorialTipState.d();
                        dialogInterface.dismiss();
                        BaitShopActivity.this.ar.a(5);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.BaitShopActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        boolean unused = BaitShopActivity.u = true;
                        TutorialTipState.e();
                        dialogInterface.dismiss();
                        BaitShopActivity.this.ar.a(6);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                    }
                });
                a2 = cVar5.a();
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
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.baitshop_currency_notenough), this.q.i));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.baitshop_currency_getmore), this.q.i));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 1:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.baitshop_currency_buybait), this.q.c));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.baitshop_currency_buybait_price), this.q.c, Integer.valueOf(this.q.f), this.q.i));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.q.b, "drawable", getPackageName())));
                break;
            case 2:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.q.c);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.q.d);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.q.b, "drawable", getPackageName())));
                break;
            case 9:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.baitshop_level_toolow));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.baitshop_level_requirement), Integer.valueOf(this.q.e)));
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

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(playerData);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (l(view)) {
            com.bionicpanda.aquapets.widgets.BaitShopRowWidget row = k(view);
            if (row != null) {
                this.q = row.b;
                f(2);
            }
            return true;
        }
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
        if (animation.equals(this.c)) {
            this.l.clearAnimation();
            this.f.reset();
            this.l.setText((this.w > 0 ? "+" : PlayerData.csf) + this.w);
            this.l.startAnimation(this.f);
        }
        if (animation.equals(this.e)) {
            this.m.clearAnimation();
            this.g.reset();
            this.m.setText((this.x > 0 ? "+" : PlayerData.csf) + this.x);
            this.m.startAnimation(this.g);
        }
        if (animation.equals(this.f)) {
            this.l.clearAnimation();
            this.b.reset();
            this.l.setText(PlayerData.csf + playerData.coins);
            this.l.startAnimation(this.b);
        }
        if (animation.equals(this.g)) {
            this.m.clearAnimation();
            this.d.reset();
            this.m.setText(PlayerData.csf + playerData.pearls);
            this.m.startAnimation(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.w = i;
        this.c.reset();
        this.l.clearAnimation();
        this.l.startAnimation(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.x = i;
        this.e.reset();
        this.m.clearAnimation();
        this.m.startAnimation(this.e);
    }
}

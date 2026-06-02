package com.bionicpanda.aquapets.activity;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Debug;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TankData;
import com.bionicpanda.aquapets.game.TankBackgroundDefinition;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TankShopActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, View.OnLongClickListener, Animation.AnimationListener {
    private com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget A;
    private TankBackgroundDefinition B;
    private com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget C;
    private com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget D;
    private int I;
    private int J;
    AlphaAnimation c;
    AlphaAnimation d;
    AlphaAnimation e;
    AlphaAnimation f;
    AlphaAnimation g;
    AlphaAnimation h;
    private RelativeLayout i;
    private RelativeLayout j;
    private RelativeLayout k;
    private ImageView l;
    private ImageView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private ScrollView q;
    private ScrollView r;
    private RelativeLayout s;
    private RelativeLayout t;
    private TextView u;
    private TextView v;
    private ImageView w;
    private ImageView x;
    private com.bionicpanda.aquapets.game.FishFoodItem y;
    private com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget z;

    /* renamed from: a, reason: collision with root package name */
    HashMap<Integer, com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget> f202a = new HashMap<>();
    ArrayList<com.bionicpanda.aquapets.game.FishFoodItem> b = new ArrayList<>();
    private com.bionicpanda.aquapets.game.PlayerAchievementDefinition E = null;
    private boolean F = false;
    private boolean G = false;
    private boolean H = false;

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tankshop);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING TANK STORE ACTIVITY", new Object[0]);
        this.j = (RelativeLayout) findViewById(R.id.tankshopStoreScrollContents);
        this.k = (RelativeLayout) findViewById(R.id.fishFoodStoreScrollContents);
        this.n = (TextView) findViewById(R.id.cointext);
        this.n.setTypeface(BPApplication.a());
        this.o = (TextView) findViewById(R.id.pearltext);
        this.o.setTypeface(BPApplication.a());
        this.s = (RelativeLayout) findViewById(R.id.tankShopButton);
        this.u = (TextView) findViewById(R.id.tankStoreText);
        this.w = (ImageView) findViewById(R.id.tankStoreButtonBackground);
        this.u.setTypeface(BPApplication.a());
        this.t = (RelativeLayout) findViewById(R.id.fishFoodButton);
        this.v = (TextView) findViewById(R.id.fishFoodText);
        this.x = (ImageView) findViewById(R.id.fishFoodButtonBackground);
        this.v.setTypeface(BPApplication.a());
        this.t.setOnClickListener(this);
        this.q = (ScrollView) findViewById(R.id.tankshopScrollView);
        this.r = (ScrollView) findViewById(R.id.fishFoodScrollView);
        this.p = (TextView) findViewById(R.id.leveltext);
        this.p.setTypeface(BPApplication.a());
        this.i = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.i.setOnClickListener(this);
        this.l = (ImageView) findViewById(R.id.tankshopBack);
        this.l.setOnClickListener(this);
        this.m = (ImageView) findViewById(R.id.helpButton);
        this.m.setOnClickListener(this);
        this.s.setOnClickListener(this);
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
        E();
        F();
        D();
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING TANK SHOP STORE ACTIVITY DONE", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        playerData = BPApplication.b();
        a();
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("shop resume - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    public void a() {
        this.o.setText(PlayerData.csf + playerData.pearls);
        this.n.setText(PlayerData.csf + playerData.coins);
        this.p.setText(PlayerData.csf + (playerData.level + 1));
    }

    private void D() {
        this.x.setImageResource(R.drawable.button_submenu_blue);
        this.t.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        playerData = BPApplication.b();
        this.j.removeViews(0, this.j.getChildCount());
        Iterator<Map.Entry<String, TankBackgroundDefinition>> it = ((BPApplication) getApplication()).s().a().entrySet().iterator();
        ArrayList arrayList = new ArrayList();
        com.bionicpanda.aquapets.utilities.LogUtil.a("POPULATING TANK UPGRADES", new Object[0]);
        while (it.hasNext()) {
            TankBackgroundDefinition value = it.next().getValue();
            if (value.p.equalsIgnoreCase(TankBackgroundDefinition.f273a)) {
                if (value.e.contains(PlayerData.csf + (playerData.getMaxTank() + 5)) || (playerData.getMaxTank() >= 50 && value.e.contains("50"))) {
                    arrayList.add(value);
                    com.bionicpanda.aquapets.utilities.LogUtil.a("UPGRADE ADDED", new Object[0]);
                }
            } else if (value.p.equalsIgnoreCase(TankBackgroundDefinition.c)) {
                if (value.e.contains(PlayerData.csf + playerData.getNumTanks()) || (playerData.getNumTanks() >= 4 && value.e.contains("4"))) {
                    arrayList.add(value);
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Additional Tank Upgrade added", new Object[0]);
                }
            } else {
                arrayList.add(value);
            }
        }
        Collections.sort(arrayList);
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Sorting tank widget " + i2, new Object[0]);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5);
            if (i > 0) {
                layoutParams.addRule(3, this.j.getChildAt(i - 1).getId());
            }
            com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget oVar = new com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget(getApplicationContext(), (TankBackgroundDefinition) arrayList.get(i2), playerData, i2);
            com.bionicpanda.aquapets.utilities.LogUtil.a("tank widget created " + playerData.getCurrentTankBackground() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((TankBackgroundDefinition) arrayList.get(i2)).d, new Object[0]);
            if (((TankBackgroundDefinition) arrayList.get(i2)).d.equalsIgnoreCase(playerData.getCurrentTankBackground())) {
                this.C = oVar;
                com.bionicpanda.aquapets.utilities.LogUtil.a("TANK SELECTED", new Object[0]);
            }
            int i3 = i + 20000;
            oVar.setId(i3);
            this.f202a.put(Integer.valueOf(i3), oVar);
            i++;
            this.j.addView(oVar, layoutParams);
            oVar.a().setOnClickListener(this);
            if (oVar.b() != null) {
                oVar.b().setOnClickListener(this);
            }
        }
    }

    private void F() {
        playerData = BPApplication.b();
        this.k.removeViews(0, this.k.getChildCount());
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.FishFoodItem>> it = ((BPApplication) getApplication()).getFoodCatalog().getAllFood().entrySet().iterator();
        while (it.hasNext()) {
            this.b.add(it.next().getValue());
        }
        Collections.sort(this.b);
        int i = 0;
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5);
            if (i > 0) {
                layoutParams.addRule(3, this.k.getChildAt(i - 1).getId());
            }
            com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget iVar = new com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget(getApplicationContext(), this.b.get(i2), playerData, i2);
            if (!playerData.purchasedFoodContains(this.b.get(i2).id)) {
                iVar.b().setOnClickListener(this);
            } else {
                iVar.a(true);
            }
            if (this.b.get(i2).id.equalsIgnoreCase(playerData.getCurrentFood())) {
                this.z = iVar;
            }
            iVar.setId(78000 + i);
            i++;
            this.k.addView(iVar, layoutParams);
            iVar.a().setOnClickListener(this);
            iVar.a().setOnLongClickListener(this);
            if (iVar.b() != null) {
                iVar.b().setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.l) {
            this.ar.a(6);
            finish();
            System.gc();
            return;
        }
        if (view == this.m) {
            this.ar.a(5);
            TutorialTipState.a(11);
            f(99);
            return;
        }
        if (view.getId() == 3000) {
            this.B = ((com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget) view.getParent().getParent()).c;
            if (playerData.isTankUpgradeUnlocked(this.B.d) && this.B.p.equalsIgnoreCase(TankBackgroundDefinition.b)) {
                this.C.setSelected(false);
                this.C = (com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget) view.getParent().getParent();
                this.C.setSelected(true);
                playerData.setCurrentTankBackground(this.B.d);
                this.ar.a(5);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ID", this.B.d);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Tank BG Swap", jSONObject);
                    return;
                } catch (JSONException e) {
                    com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR: Could not track event %s", "Tank BG Swap");
                    com.bionicpanda.aquapets.utilities.LogUtil.c(e);
                    return;
                }
            }
            this.ar.a(6);
            return;
        }
        if (view.getId() == 4000) {
            this.D = (com.bionicpanda.aquapets.widgets.TankBackgroundShopRowWidget) view.getParent().getParent();
            this.B = this.D.c;
            if (this.B.g > playerData.level + 1) {
                f(9);
                return;
            }
            if (this.B.j.equalsIgnoreCase("pearls")) {
                if (this.B.h <= playerData.pearls) {
                    this.ar.a(5);
                    f(1);
                    return;
                } else {
                    this.ar.a(7);
                    f(0);
                    return;
                }
            }
            if (this.B.h <= playerData.coins) {
                this.ar.a(5);
                f(1);
                return;
            } else {
                this.ar.a(7);
                f(0);
                return;
            }
        }
        if (view.getId() == 6000) {
            this.y = ((com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget) view.getParent().getParent()).f384a;
            if (playerData.purchasedFoodContains(this.y.id)) {
                if (this.z != null) {
                    this.z.setSelected(false);
                }
                this.z = (com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget) view.getParent().getParent();
                this.z.setSelected(true);
                playerData.setCurrentFood(this.y.id);
                this.ar.a(5);
                return;
            }
            f(10);
            this.ar.a(6);
            return;
        }
        if (view.getId() == 7000) {
            this.A = (com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget) view.getParent().getParent();
            this.y = this.A.f384a;
            if (this.y.e.equalsIgnoreCase("pearls")) {
                if (this.y.c <= playerData.pearls) {
                    this.ar.a(5);
                    f(4);
                    return;
                } else {
                    this.ar.a(7);
                    f(5);
                    return;
                }
            }
            if (this.y.c <= playerData.coins) {
                this.ar.a(5);
                f(4);
                return;
            } else {
                this.ar.a(7);
                f(5);
                return;
            }
        }
        if (view == this.s) {
            this.q.setVisibility(0);
            this.r.setVisibility(8);
            this.s.requestFocus();
            this.w.setImageResource(R.drawable.button_submenu_yellow);
            this.x.setImageResource(R.drawable.button_submenu_blue);
            return;
        }
        if (view == this.t) {
            this.q.setVisibility(8);
            this.r.setVisibility(0);
            this.t.requestFocus();
            this.w.setImageResource(R.drawable.button_submenu_blue);
            this.x.setImageResource(R.drawable.button_submenu_yellow);
            if (playerData.needRunOneTimeTutorial(16)) {
                TutorialTipState.a(17);
                playerData.setTutorialState(16);
                f(99);
                return;
            }
            return;
        }
        if (view == this.i) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (view.getId() == 6000) {
            this.y = ((com.bionicpanda.aquapets.widgets.FishFoodShopRowWidget) view.getParent().getParent()).f384a;
            f(10);
            return true;
        }
        return true;
    }

    private void G() {
        if (this.F) {
            f(99);
            this.F = false;
        } else if (this.G) {
            this.G = false;
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
        a();
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(playerData);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("shop stop - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))), new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Stop tank shop", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("shop destroy - Memory Used: %d MB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1048576))), new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Stop tank shop", new Object[0]);
        a(this.j);
        System.gc();
        System.runFinalization();
        System.gc();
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

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        G();
        this.H = false;
        this.H = false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        G();
        this.H = false;
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 0:
                this.G = true;
                cVar.b(String.format(this.am.getString(R.string.tankshop_nocurrency_title), this.B.j)).a(String.format(this.am.getString(R.string.tankshop_nocurrency_text), this.B.j)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 1:
                cVar.b(String.format(this.am.getString(R.string.tankshop_purchase_title), this.B.e)).a(String.format(this.am.getString(R.string.tankshop_purchase_text), this.B.e, Integer.valueOf(this.B.h), this.B.j)).a(this.am.getDrawable(this.am.getIdentifier(this.B.f, "drawable", getPackageName()))).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShopActivity.4

                    /* renamed from: a, reason: collision with root package name */
                    int f206a = 0;
                    int b = 0;

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        boolean z;
                        TankShopActivity.this.ar.a(5);
                        TankShopActivity.this.ar.a(10);
                        if (!TankShopActivity.this.B.j.equalsIgnoreCase("pearls") || TankShopActivity.this.H) {
                            if (!TankShopActivity.this.H) {
                                TankShopActivity.this.H = true;
                                if (TankShopActivity.playerData.coins >= TankShopActivity.this.B.h) {
                                    TankShopActivity.playerData.coins -= TankShopActivity.this.B.h;
                                    this.f206a = -TankShopActivity.this.B.h;
                                    TankShopActivity.this.a(-TankShopActivity.this.B.h);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                        } else {
                            TankShopActivity.this.H = true;
                            if (TankShopActivity.playerData.pearls >= TankShopActivity.this.B.h) {
                                TankShopActivity.playerData.pearls -= TankShopActivity.this.B.h;
                                this.b = -TankShopActivity.this.B.h;
                                TankShopActivity.this.b(-TankShopActivity.this.B.h);
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        com.bionicpanda.aquapets.utilities.LogUtil.a("UPGRADING TANK CAPACITY?!", new Object[0]);
                        if (PlatformUtil.IS_HONEYCOMB_OR_NEWER && !TankShopActivity.playerData.isTankUpgradeUnlocked(TankShopActivity.this.B.d)) {
                            TankShopActivity.playerData.unlockTankUpgrade(TankShopActivity.this.B.d);
                            TankShopActivity.this.D.c();
                            if (TankShopActivity.this.B.p.equalsIgnoreCase(TankBackgroundDefinition.f273a)) {
                                TankShopActivity.playerData.maxTank += 5;
                                TankShopActivity.playerData.tankUpgradesBought++;
                                com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Tank Upgrade Purchase", "tank_upgrade_purchase" + TankShopActivity.playerData.maxTank, TankShopActivity.this.B.j, TankShopActivity.this.B.h);
                            } else if (TankShopActivity.this.B.p.equalsIgnoreCase(TankBackgroundDefinition.c)) {
                                TankShopActivity.playerData.addTank(new TankData());
                                com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("New Tank Purchase", "tank_new_purchase" + TankShopActivity.playerData.getNumTanks(), TankShopActivity.this.B.j, TankShopActivity.this.B.h);
                            } else if (TankShopActivity.this.B.p.equalsIgnoreCase(TankBackgroundDefinition.b)) {
                                TankShopActivity.playerData.setCurrentTankBackground(TankShopActivity.this.B.d);
                                TankShopActivity.this.C.setSelected(false);
                                TankShopActivity.this.D.setSelected(true);
                                TankShopActivity.playerData.tankBackgroundsBought++;
                                com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Tank Background Purchase", TankShopActivity.this.B.d.substring(0, TankShopActivity.this.B.d.length() - 2) + "_" + TankShopActivity.this.B.e.trim(), TankShopActivity.this.B.j, TankShopActivity.this.B.h);
                            }
                            TankShopActivity.this.C = TankShopActivity.this.D;
                            ((BPApplication) TankShopActivity.this.getApplication()).b(TankShopActivity.playerData);
                            if (TankShopActivity.this.B.p.equalsIgnoreCase(TankBackgroundDefinition.f273a) || TankShopActivity.this.B.p.equalsIgnoreCase(TankBackgroundDefinition.c)) {
                                TankShopActivity.this.E();
                            }
                        }
                        TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements(((BPApplication) TankShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) TankShopActivity.this.getApplication()).m());
                        if (TankShopActivity.this.E != null) {
                            if (TankShopActivity.this.E.f.equalsIgnoreCase("pearls")) {
                                TankShopActivity.playerData.pearls += TankShopActivity.this.E.e;
                                TankShopActivity.this.b(TankShopActivity.this.E.e + this.b);
                            } else if (TankShopActivity.this.E.f.equalsIgnoreCase("coins")) {
                                TankShopActivity.playerData.coins += TankShopActivity.this.E.e;
                                TankShopActivity.this.a(TankShopActivity.this.E.e + this.f206a);
                            }
                            TankShopActivity.this.f(3);
                        }
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShopActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        TankShopActivity.this.ar.a(6);
                    }
                });
                a2 = cVar.a();
                break;
            case 2:
                cVar.b(this.B.e).a(this.B.k).a(this.am.getDrawable(this.am.getIdentifier(this.B.f, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 3:
                cVar.b(this.am.getString(R.string.achievement_goal_title)).a(String.format(this.am.getString(R.string.achievement_goal_text), this.E.c, Integer.valueOf(this.E.e), this.E.f)).a(this.am.getDrawable(this.am.getIdentifier(this.E.b, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 4:
                cVar.b(String.format(this.am.getString(R.string.tankshop_purchase_title), this.y.b)).a(String.format(this.am.getString(R.string.tankshop_purchase_text), this.y.b, Integer.valueOf(this.y.c), this.y.e)).a(this.am.getDrawable(this.am.getIdentifier(this.y.l, "drawable", getPackageName()))).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShopActivity.6

                    /* renamed from: a, reason: collision with root package name */
                    int f206a = 0;
                    int b = 0;

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        boolean z;
                        TankShopActivity.this.ar.a(5);
                        TankShopActivity.this.ar.a(10);
                        if (!TankShopActivity.this.y.e.equalsIgnoreCase("pearls") || TankShopActivity.this.H) {
                            if (!TankShopActivity.this.H) {
                                TankShopActivity.this.H = true;
                                if (TankShopActivity.playerData.coins >= TankShopActivity.this.y.c) {
                                    TankShopActivity.playerData.coins -= TankShopActivity.this.y.c;
                                    this.f206a = -TankShopActivity.this.y.c;
                                    TankShopActivity.this.a(-TankShopActivity.this.y.c);
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                        } else {
                            TankShopActivity.this.H = true;
                            if (TankShopActivity.playerData.pearls >= TankShopActivity.this.y.c) {
                                TankShopActivity.playerData.pearls -= TankShopActivity.this.y.c;
                                this.b = -TankShopActivity.this.y.c;
                                TankShopActivity.this.b(-TankShopActivity.this.y.c);
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z && !TankShopActivity.playerData.purchasedFoodContains(TankShopActivity.this.y.id)) {
                            TankShopActivity.playerData.addPurchasedFood(TankShopActivity.this.y.id);
                            TankShopActivity.playerData.setCurrentFood(TankShopActivity.this.y.id);
                            TankShopActivity.this.A.a(true);
                            if (TankShopActivity.this.z != null) {
                                TankShopActivity.this.z.setSelected(false);
                            }
                            TankShopActivity.this.z = TankShopActivity.this.A;
                            TankShopActivity.this.z.setSelected(true);
                            String trim = TankShopActivity.this.y.b.trim();
                            String substring = TankShopActivity.this.y.id.substring(0, TankShopActivity.this.y.id.length() - 2);
                            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Food Purchase", substring + "_" + trim, TankShopActivity.this.y.e, TankShopActivity.this.y.c);
                            ((BPApplication) TankShopActivity.this.getApplication()).b(TankShopActivity.playerData);
                        }
                        TankShopActivity.this.E = TankShopActivity.playerData.checkForPlayerAchievements(((BPApplication) TankShopActivity.this.getApplication()).getAchievementCatalog(), ((BPApplication) TankShopActivity.this.getApplication()).m());
                        if (TankShopActivity.this.E != null) {
                            if (TankShopActivity.this.E.f.equalsIgnoreCase("pearls")) {
                                TankShopActivity.playerData.pearls += TankShopActivity.this.E.e;
                                TankShopActivity.this.b(TankShopActivity.this.E.e + this.b);
                            } else if (TankShopActivity.this.E.f.equalsIgnoreCase("coins")) {
                                TankShopActivity.playerData.coins += TankShopActivity.this.E.e;
                                TankShopActivity.this.a(TankShopActivity.this.E.e + this.f206a);
                            }
                            TankShopActivity.this.f(3);
                        }
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShopActivity.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        TankShopActivity.this.ar.a(6);
                    }
                });
                a2 = cVar.a();
                break;
            case 5:
                this.G = true;
                cVar.b(String.format(this.am.getString(R.string.tankshop_nocurrency_title), this.y.e)).a(String.format(this.am.getString(R.string.tankshop_nocurrency_text), this.y.e)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 9:
                cVar.b(this.am.getString(R.string.tankshop_lowlevel_title)).a(String.format(this.am.getString(R.string.tankshop_lowlevel_text), Integer.valueOf(this.B.g))).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 10:
                cVar.b(this.y.b).a(this.y.p).a(this.am.getDrawable(this.am.getIdentifier(this.y.l, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShopActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.d();
                        TankShopActivity.this.F = true;
                        dialogInterface.dismiss();
                        TankShopActivity.this.ar.a(5);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.am.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankShopActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.e();
                        TankShopActivity.this.F = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        TankShopActivity.this.ar.a(6);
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
                this.G = true;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.tankshop_nocurrency_title), this.B.j));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.tankshop_nocurrency_text), this.B.j));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 1:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.tankshop_purchase_title), this.B.e));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.tankshop_purchase_text), this.B.e, Integer.valueOf(this.B.h), this.B.j));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.B.f, "drawable", getPackageName())));
                break;
            case 2:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.B.e);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.B.k);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.B.f, "drawable", getPackageName())));
                break;
            case 3:
                this.ar.a(4);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.achievement_goal_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.achievement_goal_text), this.E.c, Integer.valueOf(this.E.e), this.E.f));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.E.b, "drawable", getPackageName())));
                break;
            case 4:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.tankshop_purchase_title), this.y.b));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.tankshop_purchase_text), this.y.b, Integer.valueOf(this.y.c), this.y.e));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.y.l, "drawable", getPackageName())));
                break;
            case 5:
                this.G = true;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.tankshop_nocurrency_title), this.y.e));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.tankshop_nocurrency_text), this.y.e));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 9:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.tankshop_lowlevel_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.tankshop_lowlevel_text), Integer.valueOf(this.B.g)));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 10:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.y.b);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.y.p);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(this.y.l, "drawable", getPackageName())));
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
        if (animation.equals(this.d)) {
            this.n.clearAnimation();
            this.g.reset();
            this.n.setText((this.I > 0 ? "+" : PlayerData.csf) + this.I);
            this.n.startAnimation(this.g);
        }
        if (animation.equals(this.f)) {
            this.o.clearAnimation();
            this.h.reset();
            this.o.setText((this.J > 0 ? "+" : PlayerData.csf) + this.J);
            this.o.startAnimation(this.h);
        }
        if (animation.equals(this.g)) {
            this.n.clearAnimation();
            this.c.reset();
            this.n.setText(PlayerData.csf + playerData.coins);
            this.n.startAnimation(this.c);
        }
        if (animation.equals(this.h)) {
            this.o.clearAnimation();
            this.e.reset();
            this.o.setText(PlayerData.csf + playerData.pearls);
            this.o.startAnimation(this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.I = i;
        this.d.reset();
        this.n.clearAnimation();
        this.n.startAnimation(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.J = i;
        this.f.reset();
        this.o.clearAnimation();
        this.o.startAnimation(this.f);
    }
}

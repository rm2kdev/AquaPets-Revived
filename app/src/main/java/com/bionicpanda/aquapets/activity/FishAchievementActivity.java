package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.app.ListActivity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.BaitDefinition;
import com.bionicpanda.aquapets.game.GlScreenshotCapture;
import com.bionicpanda.aquapets.game.BaitDefinition;
import com.bionicpanda.aquapets.game.GlScreenshotCapture;
import com.bionicpanda.aquapets.game.BaitDefinition;
import com.bionicpanda.aquapets.game.GlScreenshotCapture;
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
public class FishAchievementActivity extends ListActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    private static boolean A;
    static ArrayList<com.bionicpanda.aquapets.game.CategoryAchievementDefinition> D;
    private static ArrayList<com.bionicpanda.aquapets.game.CategoryFishRequirement> E;
    private static ArrayList<com.bionicpanda.aquapets.game.PlayerAchievementDefinition> H;
    private static ArrayList<com.bionicpanda.aquapets.game.FishDefinition> J;
    private static com.bionicpanda.aquapets.game.FishDefinition L;

    /* renamed from: a, reason: collision with root package name */
    public static com.bionicpanda.aquapets.game.CategoryAchievementDefinition f69a;
    public static HashMap<String, com.bionicpanda.aquapets.game.FishDefinition> b;
    private static boolean y;
    private static boolean z;
    private BPApplication C;
    private BaitDefinition F;
    private CategoryFishAchievementAdapter G;
    private GlScreenshotCapture I;
    private FishopediaFishListAdapter K;
    private RelativeLayout c;
    private ImageView d;
    private ImageView e;
    private com.bionicpanda.aquapets.game.ScreenshotHelper f;
    private SoundEffectPlayer g;
    private TextView h;
    private TextView i;
    private RelativeLayout j;
    private RelativeLayout k;
    private RelativeLayout l;
    private TextView m;
    private TextView n;
    private TextView o;
    private ImageView p;
    private ImageView q;
    private ImageView r;
    private TextView s;
    private TextView t;
    private TextView u;
    private PlayerData v;
    private Resources w;
    private ListView x;
    private static int B = 0;
    private static boolean M = false;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.C = (BPApplication) getApplication();
        setContentView(R.layout.fish_achievements);
        this.v = BPApplication.b();
        c();
        this.g = ((BPApplication) getApplication()).j;
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING FISHOPEDIA ACTIVITY", new Object[0]);
        this.w = getApplicationContext().getResources();
        com.bionicpanda.aquapets.utilities.LogUtil.a("Blah", new Object[0]);
        this.h = (TextView) findViewById(R.id.cointext);
        this.h.setTypeface(BPApplication.a());
        this.i = (TextView) findViewById(R.id.pearltext);
        this.i.setTypeface(BPApplication.a());
        this.j = (RelativeLayout) findViewById(R.id.fishButton);
        this.m = (TextView) findViewById(R.id.fishopediaText);
        this.p = (ImageView) findViewById(R.id.fishopediaButtonBackground);
        this.m.setTypeface(BPApplication.a());
        this.k = (RelativeLayout) findViewById(R.id.fishCatButton);
        this.n = (TextView) findViewById(R.id.fishCatText);
        this.q = (ImageView) findViewById(R.id.fishCatButtonBackground);
        this.n.setTypeface(BPApplication.a());
        this.k.setOnClickListener(this);
        this.l = (RelativeLayout) findViewById(R.id.achievementButton);
        this.o = (TextView) findViewById(R.id.achievementsText);
        this.r = (ImageView) findViewById(R.id.achievementButtonBackground);
        this.o.setTypeface(BPApplication.a());
        this.l.setOnClickListener(this);
        this.x = getListView();
        this.x.setOnItemClickListener(this);
        this.x.setVisibility(0);
        this.u = (TextView) findViewById(R.id.leveltext);
        this.u.setTypeface(BPApplication.a());
        this.d = (ImageView) findViewById(R.id.fishBack);
        this.d.setOnClickListener(this);
        this.e = (ImageView) findViewById(R.id.helpButton);
        this.e.setOnClickListener(this);
        this.c = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.c.setOnClickListener(this);
        this.s = (TextView) findViewById(R.id.FishDiscovered);
        this.s.setTypeface(BPApplication.a());
        this.t = (TextView) findViewById(R.id.FishCaught);
        this.t.setTypeface(BPApplication.a());
        j();
        i();
        k();
        setListAdapter(this.I);
        h();
        BPApplication.f = this.C.m().a("anthias01").clone();
        y = false;
        z = false;
        A = false;
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING FISHOPEDIA ACTIVITY DONE", new Object[0]);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.v = BPApplication.b();
        a();
        BPApplication.f = this.C.m().a("anthias01").clone();
        this.f = ((BPApplication) getApplicationContext()).k;
        this.f.a(this, R.raw.aquapets_shopping_v1);
        this.f.a(0.2f, 0.2f);
        this.f.a(true);
        if (this.v.musicOn && hasWindowFocus()) {
            this.f.a();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        this.v = BPApplication.b();
        if (z2 && this.v.musicOn) {
            this.f.a();
        }
    }

    public void a() {
        this.i.setText(PlayerData.csf + this.v.pearls);
        this.h.setText(PlayerData.csf + this.v.coins);
        this.u.setText(PlayerData.csf + (this.v.level + 1));
        this.s.setText(String.format(this.w.getString(R.string.fishachieve_fishfound), Integer.valueOf(this.v.numFishUnlocked()), Integer.valueOf(J.size())));
        this.t.setText(String.format(this.w.getString(R.string.fishachieve_fishcaught), Integer.valueOf(this.v.lifetimeFishCaught)));
    }

    private void h() {
        B = 7;
        this.p.setImageResource(R.drawable.button_submenu_blue);
        this.q.setImageResource(R.drawable.button_submenu_blue);
        this.j.setOnClickListener(this);
    }

    private void i() {
        this.v = BPApplication.b();
        com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO CREATE FISHOPEDIA", new Object[0]);
        HashMap<String, com.bionicpanda.aquapets.game.FishDefinition> a2 = ((BPApplication) getApplication()).m().a();
        b = a2;
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.FishDefinition>> it = a2.entrySet().iterator();
        J = new ArrayList<>();
        com.bionicpanda.aquapets.utilities.LogUtil.a("TEST ONE", new Object[0]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.game.FishDefinition value = it.next().getValue();
            if (value.isNew) {
                arrayList.add(value);
            } else {
                arrayList2.add(value);
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("TEST TWO", new Object[0]);
        Collections.sort(arrayList);
        Collections.sort(arrayList2);
        J.addAll(arrayList);
        J.addAll(arrayList2);
        com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO CREATE FISHOPEDIA 1  " + J.size(), new Object[0]);
        this.K = new FishopediaFishListAdapter(getApplicationContext());
    }

    private void j() {
        this.v = BPApplication.b();
        com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO CREATE ACHIEVEMENTOPEDIA", new Object[0]);
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.PlayerAchievementDefinition>> it = ((BPApplication) getApplication()).getAchievementCatalog().getAllAchievements().entrySet().iterator();
        H = new ArrayList<>();
        com.bionicpanda.aquapets.utilities.LogUtil.a("TEST ONE", new Object[0]);
        while (it.hasNext()) {
            H.add(it.next().getValue());
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("TEST TWO", new Object[0]);
        Collections.sort(H);
        this.I = new FishAchievementFishAdapter(getApplicationContext());
    }

    private void k() {
        this.v = BPApplication.b();
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.CategoryAchievementDefinition>> it = ((BPApplication) getApplication()).getCategoryCatalog().getAllCategories().entrySet().iterator();
        D = new ArrayList<>();
        while (it.hasNext()) {
            D.add(it.next().getValue());
        }
        Collections.sort(D);
        this.F = new AchievementGiftAdapter(this);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (A) {
            onClick(this.k);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.d) {
            this.g.a(6);
            if (A) {
                onClick(this.k);
                return;
            } else {
                finish();
                return;
            }
        }
        if (view == this.e) {
            this.g.a(5);
            TutorialTipState.a(B);
            a(99);
            return;
        }
        if (view == this.j) {
            B = 7;
            com.bionicpanda.aquapets.utilities.LogUtil.a("FISH BUTTON CLICK", new Object[0]);
            setListAdapter(this.K);
            this.s.setVisibility(0);
            this.t.setVisibility(0);
            this.j.requestFocus();
            this.p.setImageResource(R.drawable.button_submenu_yellow);
            this.r.setImageResource(R.drawable.button_submenu_blue);
            this.q.setImageResource(R.drawable.button_submenu_blue);
            y = true;
            z = false;
            A = false;
            return;
        }
        if (view == this.k) {
            B = 22;
            if (this.v.isCollectionTutorialEnabled) {
                this.v.isCollectionTutorialEnabled = false;
                TutorialTipState.a(22);
                a(99);
            }
            setListAdapter(this.F);
            this.s.setVisibility(8);
            this.t.setVisibility(8);
            this.q.setImageResource(R.drawable.button_submenu_yellow);
            this.p.setImageResource(R.drawable.button_submenu_blue);
            this.r.setImageResource(R.drawable.button_submenu_blue);
            this.k.requestFocus();
            y = false;
            z = true;
            A = false;
            return;
        }
        if (view == this.l) {
            B = 7;
            com.bionicpanda.aquapets.utilities.LogUtil.a("ACHIEVEMENT BUTTON CLICK", new Object[0]);
            setListAdapter(this.I);
            this.s.setVisibility(8);
            this.t.setVisibility(8);
            this.r.setImageResource(R.drawable.button_submenu_yellow);
            this.p.setImageResource(R.drawable.button_submenu_blue);
            this.q.setImageResource(R.drawable.button_submenu_blue);
            y = false;
            z = false;
            A = false;
            return;
        }
        if (view == this.c) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        } else if (view.getId() == 3000) {
            L = ((com.bionicpanda.aquapets.widgets.FishopediaRowWidget) view.getParent()).f383a;
            if (this.v.isFishUnlocked(L.id)) {
                a(2);
            }
        }
    }

    public void b() {
        if (f69a != null) {
            Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.CategoryFishRequirement>> it = ((BPApplication) getApplication()).getCategoryCatalog().getAllCategories().get(f69a.id).fishRequirements.entrySet().iterator();
            E = new ArrayList<>();
            while (it.hasNext()) {
                E.add(it.next().getValue());
            }
            b = ((BPApplication) getApplication()).m().a();
            Collections.sort(E);
            this.G = new CategoryFishAchievementAdapter(getApplicationContext());
            this.s.setVisibility(8);
            this.t.setVisibility(8);
            this.k.requestFocus();
            y = false;
            z = false;
            A = true;
            setListAdapter(this.G);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        l();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        l();
    }

    private void l() {
        if (M) {
            a(99);
            M = false;
        }
        a();
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        switch (i) {
            case 2:
                int i2 = -1;
                if (BPApplication.f.rarity.equalsIgnoreCase("uncommon")) {
                    i2 = -4925277;
                } else if (BPApplication.f.rarity.equalsIgnoreCase("rare")) {
                    i2 = -9475921;
                } else if (BPApplication.f.rarity.equalsIgnoreCase("legendary")) {
                    i2 = -1391804;
                } else if (BPApplication.f.rarity.equalsIgnoreCase("gift")) {
                    i2 = -735515;
                }
                String str = BPApplication.f.name;
                if (this.v.getFishFromUnlocks(BPApplication.f.id) <= 0 && BPApplication.f.rarity.equalsIgnoreCase("legendary")) {
                    str = str.replace("[a-zA-Z]", "?");
                }
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar.b(BPApplication.f.name).c(i2).a(String.format(this.w.getString(R.string.fishachieve_rarity), BPApplication.f.rarity, str)).a(this.w.getDrawable(this.w.getIdentifier(BPApplication.f.iconName, "drawable", getPackageName())));
                a2 = cVar.a();
                break;
            case 99:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar2 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar2.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.w.getDrawable(this.w.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.w.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.FishAchievementActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TutorialTipState.d();
                        boolean unused = FishAchievementActivity.M = true;
                        dialogInterface.dismiss();
                        FishAchievementActivity.this.g.a(5);
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(this.w.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.FishAchievementActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TutorialTipState.e();
                        boolean unused = FishAchievementActivity.M = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        FishAchievementActivity.this.g.a(6);
                    }
                });
                a2 = cVar2.a();
                break;
            default:
                a2 = null;
                break;
        }
        if (a2 != null) {
            a2.setCancelable(true);
            a2.setCanceledOnTouchOutside(true);
        }
        return a2;
    }

    @Override // android.app.Activity
    protected void onPrepareDialog(int i, Dialog dialog) {
        int i2;
        switch (i) {
            case 2:
                if (BPApplication.f.rarity.equalsIgnoreCase("uncommon")) {
                    i2 = -4925277;
                } else if (BPApplication.f.rarity.equalsIgnoreCase("rare")) {
                    i2 = -9475921;
                } else if (BPApplication.f.rarity.equalsIgnoreCase("legendary")) {
                    i2 = -1391804;
                } else if (!BPApplication.f.rarity.equalsIgnoreCase("gift")) {
                    i2 = -1;
                } else {
                    i2 = -735515;
                }
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(i2);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(BPApplication.f.name);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.w.getString(R.string.fishachieve_rarity), BPApplication.f.rarity, BPApplication.f.description));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.w.getDrawable(this.w.getIdentifier(BPApplication.f.iconName, "drawable", getPackageName())));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(TutorialTipState.a());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(TutorialTipState.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.w.getDrawable(this.w.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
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
        ((BPApplication) getApplication()).b(this.v);
        if (this.f != null) {
            this.f.d();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(this.v);
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((BPApplication) getApplication()).b(this.v);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (y) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("LONG CLICKED " + view + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + ((com.bionicpanda.aquapets.widgets.FishopediaRowWidget) view).f383a.b, new Object[0]);
            BPApplication.f = ((com.bionicpanda.aquapets.widgets.FishopediaRowWidget) view).f383a;
            if (this.v.isFishUnlocked(BPApplication.f.id)) {
                a(2);
            }
        }
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (y) {
            BPApplication.f = ((com.bionicpanda.aquapets.widgets.FishopediaRowWidget) view).f383a;
            if (this.v.isFishUnlocked(BPApplication.f.id)) {
                a(2);
                return;
            }
            return;
        }
        if (z) {
            f69a = ((com.bionicpanda.aquapets.widgets.CategoryRowWidget) view).f382a;
            b();
        } else if (A) {
            BPApplication.f = ((com.bionicpanda.aquapets.widgets.CategoryFishRowWidget) view).f381a;
            a(2);
        }
    }

    private void a(int i) {
        if (!isFinishing()) {
            showDialog(i);
        }
    }

    protected void c() {
        if (!((BPApplication) getApplication()).r) {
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
        if (!this.v.fishOfTypePresent()) {
            this.v.initializeFishMetaData(((BPApplication) getApplication()).m());
        }
    }
}

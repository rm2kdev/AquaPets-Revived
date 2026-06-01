package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.amazon.inapp.purchasing.Item;
import com.amazon.inapp.purchasing.ItemDataResponse;
import com.amazon.inapp.purchasing.PurchaseResponse;
import com.amazon.inapp.purchasing.PurchaseUpdatesResponse;
import com.amazon.inapp.purchasing.PurchasingManager;
import com.bionicpanda.aquapets.activity.AmazonPurchasingObserver;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.IabPurchaseFinishedListener;
import com.bionicpanda.aquapets.utilities.IabSetupFinishedListener;
import com.bionicpanda.aquapets.utilities.IabListener;
import com.bionicpanda.aquapets.utilities.IabResult;
import com.bionicpanda.aquapets.utilities.IabPurchaseInfo;
import com.bionicpanda.aquapets.utilities.TinidreamStatsHelper;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConnect;
import com.tinidream.ngage.nGage;
import com.tinidream.ngage.nGageListener;
import java.util.HashMap;

/* loaded from: classes.dex */
public class CurrencyShopActivity extends BPActivity implements DialogInterface.OnDismissListener, View.OnClickListener, Animation.AnimationListener, nGageListener {
    private static String[] H;
    private String E;
    private com.bionicpanda.aquapets.utilities.IabHelper F;
    private HashMap<String, Item> G;
    private int I;
    private int J;

    /* renamed from: a, reason: collision with root package name */
    com.bionicpanda.aquapets.widgets.CurrencyRowWidget[] f61a;
    AlphaAnimation b;
    AlphaAnimation c;
    AlphaAnimation d;
    AlphaAnimation e;
    AlphaAnimation f;
    AlphaAnimation g;
    private RelativeLayout l;
    private ImageView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private ProgressBar s;
    private Button u;
    private Button v;
    private Button w;
    private String y;
    private static int x = -1;
    private static final String[][] A = {new String[]{"24.99", "19.99", "4.99", "0.99", "19.99", "4.99", "0.99"}, new String[]{"175", "120", "24", "4", "6000", "1200", "200"}, new String[]{"pearls_001", "pearls_0020", "pearls_003", "pearls_005", "coins_001", "coins_002", "coins_004"}};
    private static final int[] B = {R.string.currency_pearls_bigger, R.string.currency_pearls_big, R.string.currency_pearls_medium, R.string.currency_pearls_small, R.string.currency_coins_big, R.string.currency_coins_medium, R.string.currency_coins_small};
    private static boolean C = false;
    private static boolean D = false;
    private String k = "CurrencyShopActivity";
    private String t = "0";
    private String z = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA05U/wMQ/NZpguRk7J4eYD/rY/vt40cHcck52eJ70YceJGd5YNOrwTeG3rGQMXsnVmalIevW1X3ytVnsm8rgyv5S74YRzYKCxxDIf3xeMAlpXU59DWhC1rZmTevt0Oem0nBOWk/aiYA3dCjQrTnQRKxW0PbVfcq85fPI2PQ4Ck9l5tYRsm+h8AhocdXFnJ1tqtPveCIAGh4QaDnJKUivnPQjPfgFCDx+jSNO6Fz6Je3D6JdTv4sRKP6ULE8OnCUyQTEBdxIL7w3vjQWKOPX+AH4oTfwYKjeORAwU6Lq6yFnaPpC+1qrF/SAYHPQwFy9svdwPF5mRZJjUqSU+w7sUzBwIDAQAB";
    IabListener h = new IabListener() { // from class: com.bionicpanda.aquapets.activity.CurrencyShopActivity.2
    };
    IabPurchaseFinishedListener i = new IabPurchaseFinishedListener() { // from class: com.bionicpanda.aquapets.activity.CurrencyShopActivity.3
        @Override // com.bionicpanda.aquapets.utilities.IabPurchaseFinishedListener
        public void a(IabResult ajVar, IabPurchaseInfo anVar) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Purchase finished: " + ajVar + ", purchase: " + anVar, new Object[0]);
            if (ajVar.c()) {
                boolean unused = CurrencyShopActivity.C = false;
                com.bionicpanda.aquapets.utilities.LogUtil.b("Error purchasing: ", ajVar);
            } else {
                if (!CurrencyShopActivity.this.a(anVar)) {
                    boolean unused2 = CurrencyShopActivity.C = false;
                    com.bionicpanda.aquapets.utilities.LogUtil.b("Error purchasing. Authenticity verification failed.", new Object[0]);
                    return;
                }
                com.bionicpanda.aquapets.utilities.LogUtil.a("Purchase successful.", new Object[0]);
                if (anVar.a().equals(CurrencyShopActivity.this.E)) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Purchased Item is %s", CurrencyShopActivity.this.E);
                    CurrencyShopActivity.this.F.a(anVar, CurrencyShopActivity.this.j);
                }
            }
        }
    };
    com.bionicpanda.aquapets.utilities.IabConsumeFinishedListener j = new com.bionicpanda.aquapets.utilities.IabConsumeFinishedListener() { // from class: com.bionicpanda.aquapets.activity.CurrencyShopActivity.4
        @Override // com.bionicpanda.aquapets.utilities.IabConsumeFinishedListener
        public void a(IabPurchaseInfo anVar, IabResult ajVar) {
            boolean z;
            String unused = CurrencyShopActivity.an = ((TelephonyManager) CurrencyShopActivity.this.getSystemService("phone")).getDeviceId();
            boolean unused2 = CurrencyShopActivity.C = false;
            String a2 = anVar.a();
            if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][0])) {
                CurrencyShopActivity.playerData.pearls += Integer.parseInt(CurrencyShopActivity.A[1][0]);
                CurrencyShopActivity.this.c(Integer.parseInt(CurrencyShopActivity.A[1][0]));
                int unused3 = CurrencyShopActivity.x = 0;
                z = true;
            } else if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][1])) {
                CurrencyShopActivity.playerData.pearls += Integer.parseInt(CurrencyShopActivity.A[1][1]);
                CurrencyShopActivity.this.c(Integer.parseInt(CurrencyShopActivity.A[1][1]));
                int unused4 = CurrencyShopActivity.x = 1;
                z = true;
            } else if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][2])) {
                CurrencyShopActivity.playerData.pearls += Integer.parseInt(CurrencyShopActivity.A[1][2]);
                CurrencyShopActivity.this.c(Integer.parseInt(CurrencyShopActivity.A[1][2]));
                int unused5 = CurrencyShopActivity.x = 2;
                z = true;
            } else if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][3])) {
                CurrencyShopActivity.playerData.pearls += Integer.parseInt(CurrencyShopActivity.A[1][3]);
                CurrencyShopActivity.this.c(Integer.parseInt(CurrencyShopActivity.A[1][3]));
                int unused6 = CurrencyShopActivity.x = 3;
                z = true;
            } else if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][4])) {
                CurrencyShopActivity.playerData.coins += Integer.parseInt(CurrencyShopActivity.A[1][4]);
                CurrencyShopActivity.this.b(Integer.parseInt(CurrencyShopActivity.A[1][4]));
                int unused7 = CurrencyShopActivity.x = 4;
                z = true;
            } else if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][5])) {
                CurrencyShopActivity.playerData.coins += Integer.parseInt(CurrencyShopActivity.A[1][5]);
                CurrencyShopActivity.this.b(Integer.parseInt(CurrencyShopActivity.A[1][5]));
                int unused8 = CurrencyShopActivity.x = 5;
                z = true;
            } else if (a2.equalsIgnoreCase(CurrencyShopActivity.A[2][6])) {
                CurrencyShopActivity.playerData.coins += Integer.parseInt(CurrencyShopActivity.A[1][6]);
                CurrencyShopActivity.this.b(Integer.parseInt(CurrencyShopActivity.A[1][6]));
                int unused9 = CurrencyShopActivity.x = 6;
                z = true;
            } else {
                com.bionicpanda.aquapets.utilities.LogUtil.a("RETURNED UNKNOWN ITEM ID", new Object[0]);
                z = false;
            }
            if (z) {
                CurrencyShopActivity.this.f(0);
                CurrencyShopActivity.playerData.purchased = true;
                ((BPApplication) CurrencyShopActivity.this.getApplication()).b(CurrencyShopActivity.playerData);
                com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Google In-App Billing", a2, CurrencyShopActivity.A[0][CurrencyShopActivity.x]);
                TinidreamStatsHelper.a(CurrencyShopActivity.A[0][CurrencyShopActivity.x]);
            }
        }
    };

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        x = -1;
        setContentView(R.layout.currencyshop);
        nGage.getInstance().setRewardListener(this);
        this.l = (RelativeLayout) findViewById(R.id.currencyStoreScrollContents);
        this.w = (Button) findViewById(R.id.buyCurrencyNow);
        this.w.setOnClickListener(this);
        this.w.setVisibility(4);
        this.m = (ImageView) findViewById(R.id.currencyBack);
        this.m.setOnClickListener(this);
        this.o = (TextView) findViewById(R.id.leveltext);
        this.o.setTextColor(-1);
        this.o.setTypeface(BPApplication.a());
        this.o.setText(PlayerData.csf + (playerData.level + 1));
        this.n = (TextView) findViewById(R.id.choosequantity);
        this.n.setTypeface(BPApplication.a());
        this.p = (TextView) findViewById(R.id.cointext);
        this.p.setTypeface(BPApplication.a());
        this.p.setText(PlayerData.csf + playerData.coins);
        this.q = (TextView) findViewById(R.id.pearltext);
        this.q.setTypeface(BPApplication.a());
        this.q.setText(PlayerData.csf + playerData.pearls);
        this.r = (TextView) findViewById(R.id.currencyshoptitle);
        this.r.setTypeface(BPApplication.a());
        this.r.setTextColor(-1);
        this.v = (Button) findViewById(R.id.freeButton);
        this.u = (Button) findViewById(R.id.vipfreeButton);
        this.s = (ProgressBar) findViewById(R.id.storeProgress);
        this.f61a = new com.bionicpanda.aquapets.widgets.CurrencyRowWidget[7];
        for (int i2 = 0; i2 < this.f61a.length; i2++) {
            if (i2 <= 3) {
                i = R.drawable.icon_pearl_big;
            } else {
                i = R.drawable.icon_coin_big;
            }
            this.f61a[i2] = new com.bionicpanda.aquapets.widgets.CurrencyRowWidget(getApplicationContext(), i, String.format(this.am.getString(B[i2]), A[1][i2]), A[0][i2], A[1][i2], i2);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(5);
            if (this.l.getChildCount() > 0) {
                layoutParams.addRule(3, this.l.getChildAt(this.l.getChildCount() - 1).getId());
            }
            this.f61a[i2].setOnClickListener(this);
            this.l.addView(this.f61a[i2], layoutParams);
        }
        this.s.setVisibility(8);
        if (this.am.getBoolean(R.bool.tapjoy) && ((TelephonyManager) getSystemService("phone")).getDeviceId() != null && !getResources().getBoolean(R.bool.is_device_kindle)) {
            this.v.setOnClickListener(this);
        } else {
            this.v.setVisibility(8);
        }
        if (!getResources().getBoolean(R.bool.is_device_kindle)) {
            this.u.setOnClickListener(this);
        } else {
            this.u.setVisibility(8);
        }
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
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING CURRENCY STORE ACTIVITY DONE", new Object[0]);
        if (getResources().getBoolean(R.bool.is_device_kindle)) {
            this.G = new HashMap<>();
            H = getResources().getString(R.string.KINDLE_SKUS).replaceAll(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, PlayerData.csf).split(",");
            D = true;
            com.bionicpanda.aquapets.utilities.LogUtil.d("called with skus: " + H.toString());
            return;
        }
        q();
    }

    private void q() {
        this.F = new com.bionicpanda.aquapets.utilities.IabHelper(this, this.z);
        this.F.a(false);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Starting setup.", new Object[0]);
        this.F.a(new IabSetupFinishedListener() { // from class: com.bionicpanda.aquapets.activity.CurrencyShopActivity.1
            @Override // com.bionicpanda.aquapets.utilities.IabSetupFinishedListener
            public void a(IabResult ajVar) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("Setup finished.", new Object[0]);
                if (!ajVar.b()) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Problem setting up in-app billing: " + ajVar, new Object[0]);
                    CurrencyShopActivity.this.f(3);
                } else {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Setup successful. Querying inventory.", new Object[0]);
                    boolean unused = CurrencyShopActivity.D = true;
                }
            }
        });
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (getResources().getBoolean(R.bool.is_device_kindle)) {
            PurchasingManager.registerObserver(new AmazonPurchasingObserver(this, this));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("View: " + view, new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("Pearls Bigger: " + this.f61a[0], new Object[0]);
        if (view == this.m) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("EXIT CURRENCY SHOP", new Object[0]);
            this.ar.a(6);
            finish();
        }
        if (!D) {
            f(3);
            return;
        }
        if (!getResources().getBoolean(R.bool.is_device_kindle)) {
            if (view == this.f61a[0]) {
                x = 0;
                this.E = A[2][0];
                r();
            } else if (view == this.f61a[1]) {
                x = 1;
                this.E = A[2][1];
                r();
            } else if (view == this.f61a[2]) {
                x = 2;
                this.E = A[2][2];
                r();
            } else if (view == this.f61a[3]) {
                x = 3;
                this.E = A[2][3];
                r();
            } else if (view == this.f61a[4]) {
                x = 4;
                this.E = A[2][4];
                r();
            } else if (view == this.f61a[5]) {
                x = 5;
                this.E = A[2][5];
                r();
            } else if (view == this.f61a[6]) {
                x = 6;
                this.E = A[2][6];
                r();
            }
            if (view == this.v && !C) {
                if (TapjoyConnect.getTapjoyConnectInstance() == null) {
                    TapjoyConnect.requestTapjoyConnect(getApplicationContext(), "86803a3f-2295-4c97-bb15-9a1a458ed8fd", "E4UWqnoW[paSVrY$~PaGc*m.=N,$5!y>");
                }
                if (TapjoyConnect.getTapjoyConnectInstance() == null) {
                    Toast.makeText(getApplicationContext(), this.am.getString(R.string.msg_connection_error), 1).show();
                } else {
                    ((BPApplication) getApplication()).f();
                    ((BPApplication) getApplication()).g();
                    TapjoyConnect.getTapjoyConnectInstance().showOffers();
                }
            }
            if (view == this.u && !C) {
                nGage.getInstance().showAchievements();
                return;
            }
            return;
        }
        for (int i = 0; i < this.f61a.length; i++) {
            if (view == this.f61a[i]) {
                PurchasingManager.initiatePurchaseRequest(H[i]);
                com.bionicpanda.aquapets.utilities.LogUtil.d("initiatePurchaseRequest called with sku: " + H[i]);
                return;
            }
        }
    }

    private void r() {
        if (!C) {
            C = true;
            this.ar.a(5);
            switch (x) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    com.bionicpanda.aquapets.utilities.LogUtil.a("***** Tried a credit card payment for goods ****", new Object[0]);
                    try {
                        this.F.a(this, this.E, 10001, this.i, playerData.getDeviceInfo());
                        break;
                    } catch (NullPointerException e) {
                        C = false;
                        Toast.makeText(getApplicationContext(), R.string.accept_market_eula, 1).show();
                        return;
                    }
            }
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.F.a(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        } else {
            Log.d(this.k, "onActivityResult handled by IABUtil.");
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        C = false;
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (getResources().getBoolean(R.bool.is_device_kindle)) {
            PurchasingManager.initiateGetUserIdRequest();
        }
        nGage.getInstance().getPendingRewards();
        com.bionicpanda.aquapets.utilities.LogUtil.d("initiateGetUserIdRequest");
        com.bionicpanda.aquapets.utilities.LogUtil.a("CURRENCY SHOP ON RESUME", new Object[0]);
        playerData = BPApplication.b();
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(playerData);
        C = false;
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C = false;
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        switch (i) {
            case 0:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar.b(this.am.getString(R.string.currency_success)).a(this.am.getString(R.string.currency_purchase_success)).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                a2 = cVar.a();
                break;
            case 1:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar2 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar2.b(this.am.getString(R.string.bpapi_generic_failure_title)).a(this.am.getString(R.string.payment_failed)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar2.a();
                break;
            case 2:
            default:
                a2 = null;
                break;
            case 3:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar3 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar3.b(this.am.getString(R.string.bpapi_generic_failure_title)).a(this.am.getString(R.string.payment_setup_failed)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar3.a();
                break;
            case 4:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar4 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar4.b(this.am.getString(R.string.reward_success)).a(String.format(this.am.getString(R.string.reward_received_amount), this.t)).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                a2 = cVar4.a();
                break;
        }
        if (a2 != null) {
            a2.setCancelable(true);
            a2.setCanceledOnTouchOutside(true);
            a2.setOnDismissListener(this);
        }
        return a2;
    }

    @Override // android.app.Activity
    protected void onPrepareDialog(int i, Dialog dialog) {
        switch (i) {
            case 0:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.currency_success));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.currency_purchase_success));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                break;
            case 1:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_generic_failure_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.payment_failed));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 2:
            default:
                dialog = null;
                break;
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_generic_failure_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.payment_setup_failed));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 4:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.reward_success));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.reward_received_amount), this.t));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                break;
        }
        if (dialog != null) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(this);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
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
            this.p.clearAnimation();
            this.f.reset();
            this.p.setText((this.I > 0 ? "+" : PlayerData.csf) + this.I);
            this.p.startAnimation(this.f);
        }
        if (animation.equals(this.e)) {
            this.q.clearAnimation();
            this.g.reset();
            this.q.setText((this.J > 0 ? "+" : PlayerData.csf) + this.J);
            this.q.startAnimation(this.g);
        }
        if (animation.equals(this.f)) {
            this.p.clearAnimation();
            this.b.reset();
            this.p.setText(PlayerData.csf + playerData.coins);
            this.p.startAnimation(this.b);
        }
        if (animation.equals(this.g)) {
            this.q.clearAnimation();
            this.d.reset();
            this.q.setText(PlayerData.csf + playerData.pearls);
            this.q.startAnimation(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        this.I = i;
        this.c.reset();
        this.p.clearAnimation();
        this.p.startAnimation(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    void c(String str) {
        boolean z;
        if (str.equalsIgnoreCase(A[2][0])) {
            playerData.pearls += Integer.parseInt(A[1][0]);
            c(Integer.parseInt(A[1][0]));
            x = 0;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][1])) {
            playerData.pearls += Integer.parseInt(A[1][1]);
            c(Integer.parseInt(A[1][1]));
            x = 1;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][2])) {
            playerData.pearls += Integer.parseInt(A[1][2]);
            c(Integer.parseInt(A[1][2]));
            x = 2;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][3])) {
            playerData.pearls += Integer.parseInt(A[1][3]);
            c(Integer.parseInt(A[1][3]));
            x = 3;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][4])) {
            playerData.coins += Integer.parseInt(A[1][4]);
            b(Integer.parseInt(A[1][4]));
            x = 4;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][5])) {
            playerData.coins += Integer.parseInt(A[1][5]);
            b(Integer.parseInt(A[1][5]));
            x = 5;
            z = true;
        } else if (str.equalsIgnoreCase(A[2][6])) {
            playerData.coins += Integer.parseInt(A[1][6]);
            b(Integer.parseInt(A[1][6]));
            x = 6;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f(0);
            playerData.purchased = true;
            ((BPApplication) getApplication()).b(playerData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        this.J = i;
        this.e.reset();
        this.q.clearAnimation();
        this.q.startAnimation(this.e);
    }

    boolean a(IabPurchaseInfo anVar) {
        return anVar.b().equals(playerData.getDeviceInfo());
    }

    /* renamed from: com.bionicpanda.aquapets.activity.CurrencyShopActivity$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f67a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d = new int[PurchaseUpdatesResponse.PurchaseUpdatesRequestStatus.values().length];

        static {
            try {
                d[PurchaseUpdatesResponse.PurchaseUpdatesRequestStatus.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                d[PurchaseUpdatesResponse.PurchaseUpdatesRequestStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            c = new int[PurchaseResponse.PurchaseRequestStatus.values().length];
            try {
                c[PurchaseResponse.PurchaseRequestStatus.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                c[PurchaseResponse.PurchaseRequestStatus.ALREADY_ENTITLED.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                c[PurchaseResponse.PurchaseRequestStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                c[PurchaseResponse.PurchaseRequestStatus.INVALID_SKU.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            b = new int[Item.ItemType.values().length];
            try {
                b[Item.ItemType.CONSUMABLE.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                b[Item.ItemType.ENTITLED.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                b[Item.ItemType.SUBSCRIPTION.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            f67a = new int[ItemDataResponse.ItemDataRequestStatus.values().length];
            try {
                f67a[ItemDataResponse.ItemDataRequestStatus.SUCCESSFUL_WITH_UNAVAILABLE_SKUS.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                f67a[ItemDataResponse.ItemDataRequestStatus.SUCCESSFUL.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                f67a[ItemDataResponse.ItemDataRequestStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
        }
    }

    String a() {
        return this.y;
    }

    void a(String str) {
        this.y = str;
    }

    public void b() {
        this.q.setText(PlayerData.csf + playerData.pearls);
        this.p.setText(PlayerData.csf + playerData.coins);
    }

    @Override // com.tinidream.ngage.nGageListener
    public void nGageReward(int i) {
        if (i > 0) {
            playerData.pearls += i;
            this.t = PlayerData.csf + i;
            ((BPApplication) getApplication()).b(playerData);
            runOnUiThread(new Runnable() { // from class: com.bionicpanda.aquapets.activity.CurrencyShopActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    CurrencyShopActivity.this.b();
                    CurrencyShopActivity.this.f(4);
                }
            });
        }
    }
}

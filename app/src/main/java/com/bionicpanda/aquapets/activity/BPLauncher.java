package com.bionicpanda.aquapets.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.TinidreamStatsHelper;
import com.bionicpanda.aquapets.utilities.TinidreamStatsHelper;
import com.bionicpanda.aquapets.utilities.TinidreamStatsHelper;
import com.bionicpanda.aquapets.game.SalesDataModel;
import com.bionicpanda.aquapets.game.RodDefinition;
import com.bionicpanda.aquapets.game.TankBackgroundDefinition;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.SaleItem;
import com.bionicpanda.aquapets.utilities.TinidreamStatsHelper;
import com.bionicpanda.aquapets.utilities.StringUtil;
import com.flurry.android.FlurryAgent;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConstants;
import com.tinidream.ngage.nGage;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class BPLauncher extends Activity implements View.OnClickListener, Animation.AnimationListener, com.bionicpanda.aquapets.utilities.ApiResponseCallback {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f55a;
    private static boolean g;
    private static boolean h;
    private static boolean i;
    private static boolean j;
    static boolean k;
    private ImageView b;
    private ImageView c;
    private TextView d;
    private ImageView e;
    private ProgressBar f;
    private AnimationSet l;
    private PlayerData m;
    private BPLauncherInitTask n;
    HashMap<String, HashMap<String, SaleItem>> o;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.m = BPApplication.b();
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a(getApplicationContext(), "5d548df04a8be1ca360dce8aa3abc19d");
        TinidreamStatsHelper.a(this, false);
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
        f55a = false;
        g = false;
        h = false;
        i = false;
        j = false;
        k = false;
        ((WifiManager) getSystemService(TapjoyConstants.TJC_CONNECTION_TYPE_WIFI)).getConnectionInfo().getMacAddress();
        setContentView(R.layout.main);
        com.bionicpanda.aquapets.utilities.LogUtil.a("CREATION OF BPLAUNCHER", new Object[0]);
        this.c = (ImageView) findViewById(R.id.titleImage);
        this.e = (ImageView) findViewById(R.id.tapStart);
        this.f = (ProgressBar) findViewById(R.id.loadProgress);
        this.d = (TextView) findViewById(R.id.loadText);
        this.d.setTypeface(BPApplication.a());
        ((RelativeLayout) findViewById(R.id.loaderLayout)).setOnClickListener(this);
        this.l = new AnimationSet(false);
        this.b = (ImageView) findViewById(R.id.logoImage);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(1700L);
        alphaAnimation2.setDuration(1700L);
        alphaAnimation2.setStartOffset(4000L);
        this.l.addAnimation(alphaAnimation);
        this.l.addAnimation(alphaAnimation2);
        this.l.setAnimationListener(this);
        this.b.setAnimation(this.l);
        this.l.start();
        this.b.setVisibility(0);
        PlayerData b = BPApplication.b();
        this.n = new BPLauncherInitTask();
        this.n.a((BPApplication) getApplication(), this);
        this.n.execute(new Object[0]);
        if (this.m.firstSessionEverRecorded == 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Medium", b.referrerMedium);
                jSONObject.put("Campaign", b.referrerCampaign);
                jSONObject.put("Source", b.referrerSource);
                com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Install", jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            TinidreamStatsHelper.a();
        } else {
            TinidreamStatsHelper.b();
        }
        c();
        d();
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("aqua_pets_PREFS", 0);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.m.firstSessionEverRecorded);
        try {
            Context applicationContext = getApplicationContext();
            str = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
        } catch (Exception e2) {
            str = null;
        }
        String c = com.bionicpanda.aquapets.servercommunication.SessionState.c();
        if (c.startsWith("@")) {
            c = "<Unregistered>";
        }
        String str2 = sharedPreferences.getString("utm_source", PlayerData.csf) + "-" + sharedPreferences.getString("utm_medium", PlayerData.csf);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Install Year-Month-Day", calendar.get(1) + "-" + (calendar.get(2) + 1) + "-" + (calendar.get(5) + 1));
        if (str2.equals("-")) {
            str2 = PlayerData.csf;
        }
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Install Source-Medium", str2);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Name", c);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Level", this.m.level);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("APK Version", str);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("Date", new Date(System.currentTimeMillis()).toString());
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Play Session", jSONObject2);
        } catch (JSONException e3) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("Error when attempting to track event: %s", "Play Session");
            com.bionicpanda.aquapets.utilities.LogUtil.c(e3);
        }
        if (!StringUtil.a(com.bionicpanda.aquapets.servercommunication.SessionState.a())) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("ATTEMPTING TOKEN RETRIEVAL!!");
            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, this.m);
        }
        if (StringUtil.a(com.bionicpanda.aquapets.servercommunication.SessionState.a()) && !StringUtil.a(b.giftId)) {
            b.addClaimableToRegistry(new com.bionicpanda.aquapets.servercommunication.ServerErrorEvent());
        }
        TutorialTipState.a(getApplicationContext().getResources().getBoolean(R.bool.is_device_kindle));
        com.bionicpanda.aquapets.servercommunication.ApiClient.g((BPApplication) getApplication(), this);
    }

    private void c() {
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.m.lastSessionRecorded;
        com.bionicpanda.aquapets.utilities.LogUtil.a("TRACKING SESSION A " + j2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + PlayerData.SESSION_INCREMENT, new Object[0]);
        if (j2 / TapjoyConstants.RESUME_TOTAL_TIME > 0) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("TRACKING SESSION", new Object[0]);
            Date date = new Date(currentTimeMillis);
            Date date2 = new Date(this.m.lastSessionRecorded);
            boolean z = date.getDate() > date2.getDate();
            if (date.getMonth() > date2.getMonth()) {
                z = true;
            }
            if (date.getYear() > date2.getYear()) {
                z = true;
            }
            if (z) {
                if (this.m.lastSessionRecorded == 0) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("First session ever", new Object[0]);
                    this.m.firstSessionEverRecorded = currentTimeMillis;
                    BPApplication.o = new Date(this.m.firstSessionEverRecorded);
                } else {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("New session for today", new Object[0]);
                    BPApplication.h = true;
                }
                this.m.lastSessionRecorded = currentTimeMillis;
            }
        }
    }

    private void d() {
        nGage ngage = nGage.getInstance();
        ngage.showDebugLog(false);
        ngage.onCreate(this, "f637d95a34b17c0d8c07cd4dae1ecf4f772e70b4");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("BREAK 4", new Object[0]);
            try {
                this.l.start();
            } catch (Exception e) {
                com.bionicpanda.aquapets.utilities.LogUtil.a(e.toString(), new Object[0]);
            }
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bionicpanda.aquapets.utilities.LogUtil.a("DESTROYING BPLAUNCHER", new Object[0]);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        f55a = false;
    }

    private void e() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("ANIMATION COMPLETE", new Object[0]);
        f55a = true;
        f();
        com.bionicpanda.aquapets.utilities.LogUtil.a("MAIN LOGO COMPLETED -" + com.bionicpanda.aquapets.servercommunication.SessionState.a() + "-" + com.bionicpanda.aquapets.servercommunication.SessionState.a().length(), new Object[0]);
        this.b.setVisibility(4);
        this.c.setVisibility(0);
        if (!i) {
            this.f.setVisibility(0);
            this.d.setVisibility(0);
        }
        this.d.setTextColor(-15132304);
        com.bionicpanda.aquapets.utilities.LogUtil.a("***********BACKGROUND SHOULD BE SET, SPINNER IN FOREGROUND", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.bionicpanda.aquapets.utilities.LogUtil.c("sales=" + g + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + f55a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + g + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + com.bionicpanda.aquapets.servercommunication.SessionState.a().length());
        if (g && f55a && k) {
            if (j || com.bionicpanda.aquapets.servercommunication.SessionState.a().length() <= 0) {
                i = true;
                this.f.setVisibility(4);
                this.d.setVisibility(4);
                this.e.setVisibility(0);
                com.bionicpanda.aquapets.utilities.LogUtil.a("*************SETTING THINGS TO INVISIBLE", new Object[0]);
            }
        }
    }

    public void a() {
        if (h) {
            Toast toast = new Toast(getApplicationContext());
            TextView textView = new TextView(getApplicationContext());
            textView.setText(getApplicationContext().getResources().getString(R.string.launch_incorrect_password_detected));
            textView.setBackgroundColor(-9653792);
            textView.setPadding(10, 15, 10, 15);
            textView.setTextSize(18.0f);
            textView.setTextColor(-1);
            textView.setTypeface(BPApplication.a());
            toast.setView(textView);
            toast.setGravity(17, 0, 0);
            toast.setDuration(1);
            toast.show();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO START GAME", new Object[0]);
        this.b.clearAnimation();
        this.b = null;
        this.l = null;
        this.n = null;
        ((RelativeLayout) findViewById(R.id.loaderLayout)).setOnClickListener(null);
        startActivity(new Intent(getApplicationContext(), (Class<?>) GameMainMenuActivity.class));
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (i) {
            a();
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("CLICKY HERE!", new Object[0]);
            e();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("animation ended", new Object[0]);
        e();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i2, String str, JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(i2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
        com.bionicpanda.aquapets.utilities.LogUtil.c("NO ERROR, needToStartRegistration = " + h);
        if (20000 == i2 && str.equalsIgnoreCase("bpapi_sales_success")) {
            if (jSONObject != null) {
                new SalesDataLoadTask(this).execute(jSONObject.toString());
            }
        } else {
            if (!"bpapi_success_get_friend_list".equalsIgnoreCase(str)) {
                com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), null);
            }
            g = true;
            f();
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i2, String str, JSONObject jSONObject, String str2) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("ENCOUNTERING ERROR, needToStartRegistration = " + h);
        com.bionicpanda.aquapets.utilities.LogUtil.c(i2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
        com.bionicpanda.aquapets.utilities.LogUtil.a("network failure " + i2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str, new Object[0]);
        switch (i2) {
            case 60004:
            case 60006:
                if (!StringUtil.a(com.bionicpanda.aquapets.servercommunication.SessionState.b()) && !StringUtil.a(com.bionicpanda.aquapets.servercommunication.SessionState.a())) {
                    h = true;
                    com.bionicpanda.aquapets.servercommunication.SessionState.a(true);
                    break;
                }
                break;
        }
        g = true;
        if (str2.equalsIgnoreCase("bpapi_sales_success")) {
            k = true;
            a((BPApplication) getApplication());
        }
        f();
    }

    public void a(String str) {
        this.d.setText(String.format(getResources().getString(R.string.launch_loading), str));
    }

    public void b() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("LOAD DICTIONARIES FINISHED", new Object[0]);
        j = true;
        a((BPApplication) getApplication());
        this.n = null;
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BPApplication bPApplication) {
        if (g && k) {
            if (this.o == null) {
                return;
            }
            Iterator<Map.Entry<String, RodDefinition>> it = ((BPApplication) getApplication()).p().a().entrySet().iterator();
            HashMap<String, SaleItem> hashMap = this.o.get(SalesDataModel.ROD_MAP);
            while (it.hasNext()) {
                RodDefinition value = it.next().getValue();
                SaleItem saleItem = hashMap.get(value.f271a);
                value.l = value.k;
                if (saleItem != null) {
                    value.k = saleItem.purchaseCost;
                    value.q = true;
                }
            }
            Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.BaitDefinition>> it2 = ((BPApplication) getApplication()).q().a().entrySet().iterator();
            HashMap<String, SaleItem> hashMap2 = this.o.get(SalesDataModel.BAIT_MAP);
            while (it2.hasNext()) {
                com.bionicpanda.aquapets.game.BaitDefinition value2 = it2.next().getValue();
                SaleItem saleItem2 = hashMap2.get(value2.f289a);
                value2.g = value2.f;
                if (saleItem2 != null) {
                    value2.f = saleItem2.purchaseCost;
                    value2.o = true;
                }
            }
            Iterator<Map.Entry<String, com.bionicpanda.aquapets.game.FishFoodItem>> it3 = ((BPApplication) getApplication()).u().getAllFood().entrySet().iterator();
            HashMap<String, SaleItem> hashMap3 = this.o.get(SalesDataModel.FOOD_MAP);
            while (it3.hasNext()) {
                com.bionicpanda.aquapets.game.FishFoodItem value3 = it3.next().getValue();
                SaleItem saleItem3 = hashMap3.get(value3.id);
                value3.originalCoinCost = value3.coinCost;
                if (saleItem3 != null) {
                    value3.coinCost = saleItem3.purchaseCost;
                    value3.onSale = true;
                }
                value3.syncLegacyFieldAliases();
            }
            Iterator<Map.Entry<String, TankBackgroundDefinition>> it4 = ((BPApplication) getApplication()).getTankBackgroundCatalog().a().entrySet().iterator();
            HashMap<String, SaleItem> hashMap4 = this.o.get(SalesDataModel.TANK_MAP);
            while (it4.hasNext()) {
                TankBackgroundDefinition value4 = it4.next().getValue();
                SaleItem saleItem4 = hashMap4.get(value4.d);
                value4.i = value4.h;
                if (saleItem4 != null) {
                    value4.h = saleItem4.purchaseCost;
                    value4.q = true;
                }
            }
        }
    }
}

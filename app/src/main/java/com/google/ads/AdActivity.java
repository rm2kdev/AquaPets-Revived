package com.google.ads;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.google.ads.util.AdUtil;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdActivity extends Activity implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.ads.b.e f395a = com.google.ads.b.e.f422a.b();
    private static final Object b = new Object();
    private static AdActivity c = null;
    private static com.google.ads.b.m d = null;
    private static AdActivity e = null;
    private static AdActivity f = null;
    private static final b g = new b();
    private com.google.ads.b.d h;
    private FrameLayout i;
    private int j;
    private boolean l;
    private long m;
    private RelativeLayout n;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private com.google.ads.b.b t;
    private ViewGroup k = null;
    private AdActivity o = null;

    protected View a(int i, boolean z) {
        this.j = (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
        this.i = new FrameLayout(getApplicationContext());
        this.i.setMinimumWidth(this.j);
        this.i.setMinimumHeight(this.j);
        this.i.setOnClickListener(this);
        a(z);
        return this.i;
    }

    private void a(String str) {
        com.google.ads.util.g.b(str);
        finish();
    }

    private void a(String str, Throwable th) {
        com.google.ads.util.g.b(str, th);
        finish();
    }

    public com.google.ads.b.b a() {
        return this.t;
    }

    public static boolean b() {
        return g.a();
    }

    public static boolean c() {
        return g.b();
    }

    public static void a(com.google.ads.b.m mVar, com.google.ads.b.n nVar) {
        g.a(mVar, nVar);
    }

    protected void a(HashMap<String, String> hashMap, com.google.ads.b.m mVar) {
        int i;
        if (hashMap == null) {
            a("Could not get the paramMap in launchIntent()");
            return;
        }
        Intent intent = new Intent();
        String str = hashMap.get("u");
        String str2 = hashMap.get("m");
        String str3 = hashMap.get("i");
        String str4 = hashMap.get("p");
        String str5 = hashMap.get("c");
        String str6 = hashMap.get("f");
        String str7 = hashMap.get("e");
        boolean z = !TextUtils.isEmpty(str);
        boolean z2 = !TextUtils.isEmpty(str2);
        if (z && z2) {
            intent.setDataAndType(Uri.parse(str), str2);
        } else if (z) {
            intent.setData(Uri.parse(str));
        } else if (z2) {
            intent.setType(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intent.setAction(str3);
        } else if (z) {
            intent.setAction("android.intent.action.VIEW");
        }
        if (!TextUtils.isEmpty(str4) && AdUtil.f480a >= 4) {
            com.google.ads.util.n.a(intent, str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            String[] split = str5.split("/");
            if (split.length < 2) {
                com.google.ads.util.g.e("Warning: Could not parse component name from open GMSG: " + str5);
            }
            intent.setClassName(split[0], split[1]);
        }
        if (!TextUtils.isEmpty(str6)) {
            try {
                i = Integer.parseInt(str6);
            } catch (NumberFormatException e2) {
                com.google.ads.util.g.e("Warning: Could not parse flags from open GMSG: " + str6);
                i = 0;
            }
            intent.addFlags(i);
        }
        if (!TextUtils.isEmpty(str7)) {
            try {
                JSONObject jSONObject = new JSONObject(str7);
                JSONArray names = jSONObject.names();
                for (int i2 = 0; i2 < names.length(); i2++) {
                    String string = names.getString(i2);
                    JSONObject jSONObject2 = jSONObject.getJSONObject(string);
                    int i3 = jSONObject2.getInt("t");
                    switch (i3) {
                        case 1:
                            intent.putExtra(string, jSONObject2.getBoolean("v"));
                            break;
                        case 2:
                            intent.putExtra(string, jSONObject2.getDouble("v"));
                            break;
                        case 3:
                            intent.putExtra(string, jSONObject2.getInt("v"));
                            break;
                        case 4:
                            intent.putExtra(string, jSONObject2.getLong("v"));
                            break;
                        case 5:
                            intent.putExtra(string, jSONObject2.getString("v"));
                            break;
                        default:
                            com.google.ads.util.g.e("Warning: Unknown type in extras from open GMSG: " + string + " (type: " + i3 + ")");
                            break;
                    }
                }
            } catch (JSONException e3) {
                com.google.ads.util.g.e("Warning: Could not parse extras from open GMSG: " + str7);
            }
        }
        if (intent.filterEquals(new Intent())) {
            a("Tried to launch empty intent.");
            return;
        }
        try {
            com.google.ads.util.g.a("Launching an intent from AdActivity: " + intent);
            startActivity(intent);
            a(mVar);
        } catch (ActivityNotFoundException e4) {
            a(e4.getMessage(), e4);
        }
    }

    protected void a(com.google.ads.b.m mVar) {
        this.h = null;
        this.m = SystemClock.elapsedRealtime();
        this.p = true;
        synchronized (b) {
            if (c == null) {
                c = this;
                mVar.u();
            }
        }
    }

    protected com.google.ads.b.b a(Activity activity) {
        return new com.google.ads.b.b(activity, this.h);
    }

    public void a(int i, int i2, int i3, int i4) {
        if (this.t != null) {
            this.t.setLayoutParams(c(i, i2, i3, i4));
            this.t.requestLayout();
        }
    }

    public void b(int i, int i2, int i3, int i4) {
        if (this.t == null) {
            this.t = a(this);
            this.n.addView(this.t, 0, c(i, i2, i3, i4));
            synchronized (b) {
                if (d == null) {
                    com.google.ads.util.g.e("currentAdManager was null while trying to get the opening AdWebView.");
                } else {
                    d.l().b(false);
                }
            }
        }
    }

    private RelativeLayout.LayoutParams c(int i, int i2, int i3, int i4) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i4);
        layoutParams.setMargins(i, i2, 0, 0);
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        return layoutParams;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean j;
        int i;
        boolean z = false;
        super.onCreate(bundle);
        this.l = false;
        synchronized (b) {
            if (d != null) {
                com.google.ads.b.m mVar = d;
                if (e == null) {
                    e = this;
                    mVar.t();
                }
                if (this.o == null && f != null) {
                    this.o = f;
                }
                f = this;
                if ((mVar.h().a() && e == this) || (mVar.h().b() && this.o == e)) {
                    mVar.v();
                }
                boolean q = mVar.q();
                bl a2 = mVar.h().d.a().b.a();
                this.s = AdUtil.f480a >= a2.b.a().intValue();
                this.r = AdUtil.f480a >= a2.d.a().intValue();
                this.n = null;
                this.p = false;
                this.q = true;
                this.t = null;
                Bundle bundleExtra = getIntent().getBundleExtra("com.google.ads.AdOpener");
                if (bundleExtra == null) {
                    a("Could not get the Bundle used to create AdActivity.");
                    return;
                }
                com.google.ads.b.n nVar = new com.google.ads.b.n(bundleExtra);
                String b2 = nVar.b();
                HashMap<String, String> c2 = nVar.c();
                if (b2.equals("intent")) {
                    a(c2, mVar);
                    return;
                }
                this.n = new RelativeLayout(getApplicationContext());
                if (b2.equals("webapp")) {
                    this.h = new com.google.ads.b.d(mVar.h(), null);
                    com.google.ads.b.s a3 = com.google.ads.b.s.a(mVar, com.google.ads.b.e.d, true, !q);
                    a3.d(true);
                    if (q) {
                        a3.a(true);
                    }
                    this.h.setWebViewClient(a3);
                    String str = c2.get("u");
                    String str2 = c2.get("baseurl");
                    String str3 = c2.get("html");
                    if (str != null) {
                        this.h.loadUrl(str);
                    } else if (str3 != null) {
                        this.h.loadDataWithBaseURL(str2, str3, "text/html", "utf-8", null);
                    } else {
                        a("Could not get the URL or HTML parameter to show a web app.");
                        return;
                    }
                    String str4 = c2.get("o");
                    if ("p".equals(str4)) {
                        i = AdUtil.b();
                    } else if ("l".equals(str4)) {
                        i = AdUtil.a();
                    } else if (this == e) {
                        i = mVar.n();
                    } else {
                        i = -1;
                    }
                    a(this.h, false, i, q, c2 != null && "1".equals(c2.get("custom_close")));
                    return;
                }
                if (b2.equals("interstitial") || b2.equals("expand")) {
                    this.h = mVar.k();
                    int n = mVar.n();
                    if (b2.equals("expand")) {
                        this.h.d(true);
                        this.q = false;
                        if (c2 != null && "1".equals(c2.get("custom_close"))) {
                            z = true;
                        }
                        if (!this.r || this.s) {
                            j = z;
                        } else {
                            com.google.ads.util.g.a("Re-enabling hardware acceleration on expanding MRAID WebView.");
                            this.h.h();
                            j = z;
                        }
                    } else {
                        j = this.h.j();
                    }
                    a(this.h, true, n, q, j);
                    return;
                }
                a("Unknown AdOpener, <action: " + b2 + ">");
                return;
            }
            a("Could not get currentAdManager.");
        }
    }

    protected void a(com.google.ads.b.d dVar, boolean z, int i, boolean z2, boolean z3) {
        requestWindowFeature(1);
        Window window = getWindow();
        window.setFlags(1024, 1024);
        if (AdUtil.f480a >= 11) {
            if (this.r) {
                com.google.ads.util.g.a("Enabling hardware acceleration on the AdActivity window.");
                com.google.ads.util.p.a(window);
            } else {
                com.google.ads.util.g.a("Disabling hardware acceleration on the AdActivity WebView.");
                dVar.g();
            }
        }
        ViewParent parent = dVar.getParent();
        if (parent != null) {
            if (z2) {
                if (parent instanceof ViewGroup) {
                    this.k = (ViewGroup) parent;
                    this.k.removeView(dVar);
                } else {
                    a("MRAID banner was not a child of a ViewGroup.");
                    return;
                }
            } else {
                a("Interstitial created with an AdWebView that has a parent.");
                return;
            }
        }
        if (dVar.i() != null) {
            a("Interstitial created with an AdWebView that is already in use by another AdActivity.");
            return;
        }
        setRequestedOrientation(i);
        dVar.a(this);
        View a2 = a(z2 ? 50 : 32, z3);
        this.n.addView(dVar, -1, -1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (z2) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        }
        this.n.addView(a2, layoutParams);
        this.n.setKeepScreenOn(true);
        setContentView(this.n);
        this.n.getRootView().setBackgroundColor(-16777216);
        if (z) {
            f395a.a(dVar);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (this.n != null) {
            this.n.removeAllViews();
        }
        if (isFinishing()) {
            h();
            if (this.q && this.h != null) {
                this.h.stopLoading();
                this.h.destroy();
                this.h = null;
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        if (isFinishing()) {
            h();
        }
        super.onPause();
    }

    private void h() {
        if (!this.l) {
            if (this.h != null) {
                f395a.b(this.h);
                this.h.a((AdActivity) null);
                this.h.d(false);
                if (!this.q && this.n != null && this.k != null) {
                    if (this.r && !this.s) {
                        com.google.ads.util.g.a("Disabling hardware acceleration on collapsing MRAID WebView.");
                        this.h.g();
                    } else if (!this.r && this.s) {
                        com.google.ads.util.g.a("Re-enabling hardware acceleration on collapsing MRAID WebView.");
                        this.h.h();
                    }
                    this.n.removeView(this.h);
                    this.k.addView(this.h);
                }
            }
            if (this.t != null) {
                this.t.e();
                this.t = null;
            }
            if (this == c) {
                c = null;
            }
            f = this.o;
            synchronized (b) {
                if (d != null && this.q && this.h != null) {
                    if (this.h == d.k()) {
                        d.a();
                    }
                    this.h.stopLoading();
                }
                if (this == e) {
                    e = null;
                    if (d != null) {
                        d.s();
                        d = null;
                    } else {
                        com.google.ads.util.g.e("currentAdManager is null while trying to destroy AdActivity.");
                    }
                }
            }
            this.l = true;
            com.google.ads.util.g.a("AdActivity is closing.");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (this.p && z && SystemClock.elapsedRealtime() - this.m > 250) {
            com.google.ads.util.g.d("Launcher AdActivity got focus and is closing.");
            finish();
        }
        super.onWindowFocusChanged(z);
    }

    public void a(boolean z) {
        if (this.i != null) {
            this.i.removeAllViews();
            if (!z) {
                ImageButton imageButton = new ImageButton(this);
                imageButton.setImageResource(R.drawable.btn_dialog);
                imageButton.setBackgroundColor(0);
                imageButton.setOnClickListener(this);
                imageButton.setPadding(0, 0, 0, 0);
                this.i.addView(imageButton, new FrameLayout.LayoutParams(this.j, this.j, 17));
            }
        }
    }
}

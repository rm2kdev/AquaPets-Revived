package com.google.ads.b;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.flurry.android.AdCreative;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.google.ads.AdView;
import com.google.ads.ah;
import com.google.ads.aj;
import com.google.ads.ax;
import com.google.ads.ay;
import com.google.ads.az;
import com.google.ads.bj;
import com.google.ads.bk;
import com.google.ads.bm;
import com.google.ads.util.AdUtil;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* loaded from: classes.dex */
public class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    boolean f424a;
    private String b;
    private String c;
    private String d;
    private String e;
    private boolean f;
    private o g;
    private com.google.ads.d h;
    private WebView i;
    private bj j;
    private String k;
    private String l;
    private LinkedList<String> m;
    private String n;
    private com.google.ads.g o;
    private boolean p;
    private volatile boolean q;
    private boolean r;
    private com.google.ads.e s;
    private boolean t;
    private int u;
    private Thread v;
    private boolean w;
    private k x;

    public synchronized void a(boolean z) {
        this.p = z;
    }

    protected g() {
        this.p = false;
        this.x = k.ONLINE_SERVER_REQUEST;
    }

    public g(bj bjVar) {
        this.p = false;
        this.x = k.ONLINE_SERVER_REQUEST;
        this.j = bjVar;
        this.k = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.m = new LinkedList<>();
        this.s = null;
        this.t = false;
        this.u = -1;
        this.f = false;
        this.r = false;
        this.n = null;
        this.o = null;
        if (bjVar.f458a.a().c.a() != null) {
            this.i = new d(bjVar.f458a.a(), null);
            this.i.setWebViewClient(s.a(bjVar.f458a.a().b.a(), e.b, false, false));
            this.i.setVisibility(8);
            this.i.setWillNotDraw(true);
            this.g = new o(bjVar);
            return;
        }
        this.i = null;
        this.g = null;
        com.google.ads.util.g.e("activity was null while trying to create an AdLoader.");
    }

    protected synchronized void a(String str) {
        this.m.add(str);
    }

    protected void a(com.google.ads.d dVar) {
        this.h = dVar;
        this.q = false;
        this.v = new Thread(this);
        this.v.start();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:122:0x044d A[Catch: all -> 0x003a, Throwable -> 0x0115, TryCatch #4 {Throwable -> 0x0115, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x0019, B:11:0x002d, B:16:0x003d, B:18:0x0079, B:20:0x0085, B:21:0x0089, B:23:0x0093, B:24:0x0097, B:26:0x00a1, B:27:0x00a5, B:29:0x00af, B:31:0x00b7, B:32:0x0109, B:34:0x0111, B:35:0x00ba, B:37:0x00c4, B:39:0x00cc, B:40:0x00e1, B:42:0x00e5, B:154:0x00e9, B:155:0x00ed, B:180:0x00ff, B:158:0x0102, B:162:0x015e, B:164:0x0162, B:167:0x016b, B:169:0x016f, B:172:0x0194, B:174:0x01ac, B:176:0x01b4, B:183:0x0145, B:44:0x01c2, B:45:0x01e2, B:46:0x01e5, B:48:0x01e9, B:50:0x020d, B:51:0x023c, B:53:0x0243, B:55:0x0247, B:57:0x024b, B:59:0x024f, B:61:0x025a, B:63:0x02b5, B:67:0x02bc, B:69:0x02c0, B:72:0x02c9, B:74:0x02cd, B:78:0x030f, B:80:0x0313, B:82:0x0317, B:85:0x0333, B:87:0x0337, B:89:0x0341, B:91:0x034b, B:94:0x0372, B:96:0x0384, B:98:0x0388, B:101:0x0396, B:103:0x03b4, B:106:0x03d5, B:108:0x03d9, B:109:0x03e1, B:111:0x03fa, B:113:0x03fe, B:115:0x0402, B:117:0x041a, B:127:0x0420, B:129:0x042b, B:120:0x0449, B:122:0x044d, B:125:0x0452, B:134:0x0430, B:142:0x025f, B:146:0x02f2, B:147:0x0278, B:148:0x0288, B:149:0x0292, B:150:0x029f, B:188:0x0125, B:192:0x000c), top: B:4:0x0004, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0452 A[Catch: all -> 0x003a, Throwable -> 0x0115, TRY_LEAVE, TryCatch #4 {Throwable -> 0x0115, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x0019, B:11:0x002d, B:16:0x003d, B:18:0x0079, B:20:0x0085, B:21:0x0089, B:23:0x0093, B:24:0x0097, B:26:0x00a1, B:27:0x00a5, B:29:0x00af, B:31:0x00b7, B:32:0x0109, B:34:0x0111, B:35:0x00ba, B:37:0x00c4, B:39:0x00cc, B:40:0x00e1, B:42:0x00e5, B:154:0x00e9, B:155:0x00ed, B:180:0x00ff, B:158:0x0102, B:162:0x015e, B:164:0x0162, B:167:0x016b, B:169:0x016f, B:172:0x0194, B:174:0x01ac, B:176:0x01b4, B:183:0x0145, B:44:0x01c2, B:45:0x01e2, B:46:0x01e5, B:48:0x01e9, B:50:0x020d, B:51:0x023c, B:53:0x0243, B:55:0x0247, B:57:0x024b, B:59:0x024f, B:61:0x025a, B:63:0x02b5, B:67:0x02bc, B:69:0x02c0, B:72:0x02c9, B:74:0x02cd, B:78:0x030f, B:80:0x0313, B:82:0x0317, B:85:0x0333, B:87:0x0337, B:89:0x0341, B:91:0x034b, B:94:0x0372, B:96:0x0384, B:98:0x0388, B:101:0x0396, B:103:0x03b4, B:106:0x03d5, B:108:0x03d9, B:109:0x03e1, B:111:0x03fa, B:113:0x03fe, B:115:0x0402, B:117:0x041a, B:127:0x0420, B:129:0x042b, B:120:0x0449, B:122:0x044d, B:125:0x0452, B:134:0x0430, B:142:0x025f, B:146:0x02f2, B:147:0x0278, B:148:0x0288, B:149:0x0292, B:150:0x029f, B:188:0x0125, B:192:0x000c), top: B:4:0x0004, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x042b A[Catch: all -> 0x003a, Throwable -> 0x0115, InterruptedException -> 0x042f, LOOP:1: B:110:0x03fa->B:129:0x042b, LOOP_END, TRY_LEAVE, TryCatch #2 {InterruptedException -> 0x042f, blocks: (B:111:0x03fa, B:113:0x03fe, B:115:0x0402, B:117:0x041a, B:127:0x0420, B:129:0x042b), top: B:110:0x03fa, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f2 A[Catch: all -> 0x003a, Throwable -> 0x0115, TRY_ENTER, TryCatch #4 {Throwable -> 0x0115, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x0019, B:11:0x002d, B:16:0x003d, B:18:0x0079, B:20:0x0085, B:21:0x0089, B:23:0x0093, B:24:0x0097, B:26:0x00a1, B:27:0x00a5, B:29:0x00af, B:31:0x00b7, B:32:0x0109, B:34:0x0111, B:35:0x00ba, B:37:0x00c4, B:39:0x00cc, B:40:0x00e1, B:42:0x00e5, B:154:0x00e9, B:155:0x00ed, B:180:0x00ff, B:158:0x0102, B:162:0x015e, B:164:0x0162, B:167:0x016b, B:169:0x016f, B:172:0x0194, B:174:0x01ac, B:176:0x01b4, B:183:0x0145, B:44:0x01c2, B:45:0x01e2, B:46:0x01e5, B:48:0x01e9, B:50:0x020d, B:51:0x023c, B:53:0x0243, B:55:0x0247, B:57:0x024b, B:59:0x024f, B:61:0x025a, B:63:0x02b5, B:67:0x02bc, B:69:0x02c0, B:72:0x02c9, B:74:0x02cd, B:78:0x030f, B:80:0x0313, B:82:0x0317, B:85:0x0333, B:87:0x0337, B:89:0x0341, B:91:0x034b, B:94:0x0372, B:96:0x0384, B:98:0x0388, B:101:0x0396, B:103:0x03b4, B:106:0x03d5, B:108:0x03d9, B:109:0x03e1, B:111:0x03fa, B:113:0x03fe, B:115:0x0402, B:117:0x041a, B:127:0x0420, B:129:0x042b, B:120:0x0449, B:122:0x044d, B:125:0x0452, B:134:0x0430, B:142:0x025f, B:146:0x02f2, B:147:0x0278, B:148:0x0288, B:149:0x0292, B:150:0x029f, B:188:0x0125, B:192:0x000c), top: B:4:0x0004, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01e9 A[Catch: all -> 0x003a, Throwable -> 0x0115, TryCatch #4 {Throwable -> 0x0115, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x0019, B:11:0x002d, B:16:0x003d, B:18:0x0079, B:20:0x0085, B:21:0x0089, B:23:0x0093, B:24:0x0097, B:26:0x00a1, B:27:0x00a5, B:29:0x00af, B:31:0x00b7, B:32:0x0109, B:34:0x0111, B:35:0x00ba, B:37:0x00c4, B:39:0x00cc, B:40:0x00e1, B:42:0x00e5, B:154:0x00e9, B:155:0x00ed, B:180:0x00ff, B:158:0x0102, B:162:0x015e, B:164:0x0162, B:167:0x016b, B:169:0x016f, B:172:0x0194, B:174:0x01ac, B:176:0x01b4, B:183:0x0145, B:44:0x01c2, B:45:0x01e2, B:46:0x01e5, B:48:0x01e9, B:50:0x020d, B:51:0x023c, B:53:0x0243, B:55:0x0247, B:57:0x024b, B:59:0x024f, B:61:0x025a, B:63:0x02b5, B:67:0x02bc, B:69:0x02c0, B:72:0x02c9, B:74:0x02cd, B:78:0x030f, B:80:0x0313, B:82:0x0317, B:85:0x0333, B:87:0x0337, B:89:0x0341, B:91:0x034b, B:94:0x0372, B:96:0x0384, B:98:0x0388, B:101:0x0396, B:103:0x03b4, B:106:0x03d5, B:108:0x03d9, B:109:0x03e1, B:111:0x03fa, B:113:0x03fe, B:115:0x0402, B:117:0x041a, B:127:0x0420, B:129:0x042b, B:120:0x0449, B:122:0x044d, B:125:0x0452, B:134:0x0430, B:142:0x025f, B:146:0x02f2, B:147:0x0278, B:148:0x0288, B:149:0x0292, B:150:0x029f, B:188:0x0125, B:192:0x000c), top: B:4:0x0004, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0313 A[Catch: all -> 0x003a, Throwable -> 0x0115, TryCatch #4 {Throwable -> 0x0115, blocks: (B:5:0x0004, B:7:0x0008, B:9:0x0019, B:11:0x002d, B:16:0x003d, B:18:0x0079, B:20:0x0085, B:21:0x0089, B:23:0x0093, B:24:0x0097, B:26:0x00a1, B:27:0x00a5, B:29:0x00af, B:31:0x00b7, B:32:0x0109, B:34:0x0111, B:35:0x00ba, B:37:0x00c4, B:39:0x00cc, B:40:0x00e1, B:42:0x00e5, B:154:0x00e9, B:155:0x00ed, B:180:0x00ff, B:158:0x0102, B:162:0x015e, B:164:0x0162, B:167:0x016b, B:169:0x016f, B:172:0x0194, B:174:0x01ac, B:176:0x01b4, B:183:0x0145, B:44:0x01c2, B:45:0x01e2, B:46:0x01e5, B:48:0x01e9, B:50:0x020d, B:51:0x023c, B:53:0x0243, B:55:0x0247, B:57:0x024b, B:59:0x024f, B:61:0x025a, B:63:0x02b5, B:67:0x02bc, B:69:0x02c0, B:72:0x02c9, B:74:0x02cd, B:78:0x030f, B:80:0x0313, B:82:0x0317, B:85:0x0333, B:87:0x0337, B:89:0x0341, B:91:0x034b, B:94:0x0372, B:96:0x0384, B:98:0x0388, B:101:0x0396, B:103:0x03b4, B:106:0x03d5, B:108:0x03d9, B:109:0x03e1, B:111:0x03fa, B:113:0x03fe, B:115:0x0402, B:117:0x041a, B:127:0x0420, B:129:0x042b, B:120:0x0449, B:122:0x044d, B:125:0x0452, B:134:0x0430, B:142:0x025f, B:146:0x02f2, B:147:0x0278, B:148:0x0288, B:149:0x0292, B:150:0x029f, B:188:0x0125, B:192:0x000c), top: B:4:0x0004, outer: #5 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.b.g.run():void");
    }

    protected void a() {
        try {
            if (TextUtils.isEmpty(this.e)) {
                com.google.ads.util.g.b("Got a mediation response with no content type. Aborting mediation.");
                a(com.google.ads.e.INTERNAL_ERROR, false);
            } else if (!this.e.startsWith("application/json")) {
                com.google.ads.util.g.b("Got a mediation response with a content type: '" + this.e + "'. Expected something starting with 'application/json'. Aborting mediation.");
                a(com.google.ads.e.INTERNAL_ERROR, false);
            } else {
                final ay a2 = ay.a(this.c);
                a(this.d, a2, this.j.f458a.a().b.a().i());
                bk.a().c.a().post(new Runnable() { // from class: com.google.ads.b.g.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (g.this.i != null) {
                            g.this.i.stopLoading();
                            g.this.i.destroy();
                        }
                        g.this.j.f458a.a().b.a().a(g.this.n);
                        if (g.this.o != null) {
                            g.this.j.f458a.a().g.a().b(g.this.o);
                        }
                        g.this.j.f458a.a().b.a().a(a2);
                    }
                });
            }
        } catch (JSONException e) {
            com.google.ads.util.g.b("AdLoader can't parse gWhirl server configuration.", e);
            a(com.google.ads.e.INTERNAL_ERROR, false);
        }
    }

    static void a(String str, ay ayVar, az azVar) {
        if (str != null && !str.contains("no-store") && !str.contains("no-cache")) {
            Matcher matcher = Pattern.compile("max-age\\s*=\\s*(\\d+)").matcher(str);
            if (matcher.find()) {
                try {
                    int parseInt = Integer.parseInt(matcher.group(1));
                    azVar.a(ayVar, parseInt);
                    com.google.ads.util.g.c(String.format(Locale.US, "Caching gWhirl configuration for: %d seconds", Integer.valueOf(parseInt)));
                    return;
                } catch (NumberFormatException e) {
                    com.google.ads.util.g.b("Caught exception trying to parse cache control directive. Overflow?", e);
                    return;
                }
            }
            com.google.ads.util.g.c("Unrecognized cacheControlDirective: '" + str + "'. Not caching configuration.");
        }
    }

    public String a(Map<String, Object> map, Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        q m = this.j.f458a.a().b.a().m();
        long m2 = m.m();
        if (m2 > 0) {
            map.put("prl", Long.valueOf(m2));
        }
        long n = m.n();
        if (n > 0) {
            map.put("prnl", Long.valueOf(n));
        }
        Object l = m.l();
        if (l != null) {
            map.put("ppcl", l);
        }
        Object k = m.k();
        if (k != null) {
            map.put("pcl", k);
        }
        long j = m.j();
        if (j > 0) {
            map.put("pcc", Long.valueOf(j));
        }
        map.put("preqs", Long.valueOf(m.o()));
        map.put("oar", Long.valueOf(m.p()));
        map.put("bas_on", Long.valueOf(m.s()));
        map.put("bas_off", Long.valueOf(m.v()));
        if (m.y()) {
            map.put("aoi_timeout", "true");
        }
        if (m.A()) {
            map.put("aoi_nofill", "true");
        }
        Object D = m.D();
        if (D != null) {
            map.put("pit", D);
        }
        map.put("ptime", Long.valueOf(q.E()));
        m.a();
        m.i();
        if (this.j.f458a.a().b()) {
            map.put("format", "interstitial_mb");
        } else {
            com.google.ads.g c = this.j.f458a.a().g.a().c();
            if (c.c()) {
                map.put("smart_w", "full");
            }
            if (c.d()) {
                map.put("smart_h", "auto");
            }
            if (!c.e()) {
                map.put("format", c.toString());
            } else {
                HashMap hashMap = new HashMap();
                hashMap.put("w", Integer.valueOf(c.a()));
                hashMap.put("h", Integer.valueOf(c.b()));
                map.put("ad_frame", hashMap);
            }
        }
        map.put("slotname", this.j.f458a.a().h.a());
        map.put("js", "afma-sdk-a-v6.4.1");
        try {
            int i = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionCode;
            String f = AdUtil.f(applicationContext);
            if (!TextUtils.isEmpty(f)) {
                map.put("mv", f);
            }
            String a2 = bk.a().f459a.a();
            if (!TextUtils.isEmpty(a2)) {
                map.put("imbf", a2);
            }
            map.put("msid", applicationContext.getPackageName());
            map.put("app_name", i + ".android." + applicationContext.getPackageName());
            map.put("isu", AdUtil.a(applicationContext));
            Object d = AdUtil.d(applicationContext);
            if (d == null) {
                d = DataFileConstants.NULL_CODEC;
            }
            map.put("net", d);
            String e = AdUtil.e(applicationContext);
            if (e != null && e.length() != 0) {
                map.put("cap", e);
            }
            map.put("u_audio", Integer.valueOf(AdUtil.g(applicationContext).ordinal()));
            DisplayMetrics a3 = AdUtil.a(activity);
            map.put("u_sd", Float.valueOf(a3.density));
            map.put("u_h", Integer.valueOf(AdUtil.a(applicationContext, a3)));
            map.put("u_w", Integer.valueOf(AdUtil.b(applicationContext, a3)));
            map.put("hl", Locale.getDefault().getLanguage());
            bm a4 = this.j.f458a.a();
            ah a5 = a4.r.a();
            if (a5 == null) {
                a5 = ah.a("afma-sdk-a-v6.4.1", activity);
                a4.r.a(a5);
                a4.s.a(new aj(a5));
            }
            map.put("ms", a5.a(applicationContext));
            if (this.j.f458a.a().j != null && this.j.f458a.a().j.a() != null) {
                AdView a6 = this.j.f458a.a().j.a();
                if (a6.getParent() != null) {
                    int[] iArr = new int[2];
                    a6.getLocationOnScreen(iArr);
                    int i2 = iArr[0];
                    int i3 = iArr[1];
                    DisplayMetrics displayMetrics = this.j.f458a.a().f.a().getResources().getDisplayMetrics();
                    int i4 = (!a6.isShown() || a6.getWidth() + i2 <= 0 || a6.getHeight() + i3 <= 0 || i2 > displayMetrics.widthPixels || i3 > displayMetrics.heightPixels) ? 0 : 1;
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("x", Integer.valueOf(i2));
                    hashMap2.put("y", Integer.valueOf(i3));
                    hashMap2.put(AdCreative.kFixWidth, Integer.valueOf(a6.getWidth()));
                    hashMap2.put(AdCreative.kFixHeight, Integer.valueOf(a6.getHeight()));
                    hashMap2.put("visible", Integer.valueOf(i4));
                    map.put("ad_pos", hashMap2);
                }
            }
            StringBuilder sb = new StringBuilder();
            com.google.ads.g[] a7 = this.j.f458a.a().n.a();
            if (a7 != null) {
                for (com.google.ads.g gVar : a7) {
                    if (sb.length() != 0) {
                        sb.append("|");
                    }
                    sb.append(gVar.a() + "x" + gVar.b());
                }
                map.put("sz", sb.toString());
            }
            TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
            String networkOperator = telephonyManager.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator)) {
                map.put("carrier", networkOperator);
            }
            map.put("pt", Integer.valueOf(telephonyManager.getPhoneType()));
            map.put("gnt", Integer.valueOf(telephonyManager.getNetworkType()));
            if (AdUtil.c()) {
                map.put("simulator", 1);
            }
            map.put("session_id", ax.a().b().toString());
            map.put("seq_num", ax.a().c().toString());
            if (this.j.f458a.a().g.a().b()) {
                map.put("swipeable", 1);
            }
            if (this.j.f458a.a().t.a().booleanValue()) {
                map.put("d_imp_hdr", 1);
            }
            String a8 = AdUtil.a(map);
            String str = this.j.f458a.a().d.a().b.a().o.a().booleanValue() ? f() + c() + "(" + a8 + ");" + g() : f() + d() + c() + "(" + a8 + ");" + g();
            com.google.ads.util.g.c("adRequestUrlHtml: " + str);
            return str;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new i(this, "NameNotFoundException");
        }
    }

    private String c() {
        return this.h instanceof com.google.ads.d.a ? "AFMA_buildAdURL" : "AFMA_buildAdURL";
    }

    private String d() {
        return this.h instanceof com.google.ads.d.a ? "AFMA_getSdkConstants();" : "AFMA_getSdkConstants();";
    }

    private String e() {
        return this.h instanceof com.google.ads.d.a ? "http://www.gstatic.com/safa/" : "http://media.admob.com/";
    }

    private String f() {
        return this.h instanceof com.google.ads.d.a ? "<html><head><script src=\"http://www.gstatic.com/safa/sdk-core-v40.js\"></script><script>" : "<html><head><script src=\"http://media.admob.com/sdk-core-v40.js\"></script><script>";
    }

    private String g() {
        return this.h instanceof com.google.ads.d.a ? "</script></head><body></body></html>" : "</script></head><body></body></html>";
    }

    protected void a(com.google.ads.e eVar, boolean z) {
        bk.a().c.a().post(new h(this.j.f458a.a().b.a(), this.i, this.g, eVar, z));
    }

    private void b(String str, String str2) {
        bk.a().c.a().post(new j(this, this.i, str2, str));
    }

    private void h() {
        d k = this.j.f458a.a().b.a().k();
        this.j.f458a.a().b.a().l().c(true);
        this.j.f458a.a().b.a().m().h();
        bk.a().c.a().post(new j(this, k, this.b, this.c));
    }

    private void i() {
        bk.a().c.a().post(new l(this, this.j.f458a.a().b.a(), this.i, this.m, this.u, this.r, this.n, this.o));
    }

    protected synchronized void b(boolean z) {
        this.f = z;
    }

    protected synchronized void b(String str) {
        this.e = str;
    }

    protected synchronized void a(String str, String str2) {
        this.b = str2;
        this.c = str;
        notify();
    }

    protected synchronized void c(String str) {
        this.d = str;
    }

    public synchronized void d(String str) {
        this.k = str;
        notify();
    }

    public synchronized void e(String str) {
        this.l = str;
    }

    public synchronized void f(String str) {
        this.n = str;
    }

    public synchronized void a(com.google.ads.g gVar) {
        this.o = gVar;
    }

    public synchronized void a(com.google.ads.e eVar) {
        this.s = eVar;
        notify();
    }

    protected synchronized void b() {
        this.t = true;
        notify();
    }

    public synchronized void c(boolean z) {
        this.r = z;
    }

    public synchronized void a(int i) {
        this.u = i;
    }

    public synchronized void d(boolean z) {
        this.w = z;
    }

    public synchronized void a(k kVar) {
        this.x = kVar;
    }

    public synchronized void e(boolean z) {
        this.f424a = z;
    }
}

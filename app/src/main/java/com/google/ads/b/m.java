package com.google.ads.b;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.ads.AdActivity;
import com.google.ads.AdView;
import com.google.ads.as;
import com.google.ads.ax;
import com.google.ads.ay;
import com.google.ads.az;
import com.google.ads.ba;
import com.google.ads.bb;
import com.google.ads.bc;
import com.google.ads.be;
import com.google.ads.bj;
import com.google.ads.bk;
import com.google.ads.bm;
import com.google.ads.util.AdUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f433a = new Object();
    private final bm b;
    private d f;
    private s g;
    private long i;
    private boolean j;
    private SharedPreferences o;
    private com.google.ads.p q;
    private boolean r;
    private LinkedList<String> s;
    private LinkedList<String> t;
    private LinkedList<String> u;
    private Boolean w;
    private az x;
    private ba y;
    private bb z;
    private boolean h = false;
    private int v = -1;
    private String A = null;
    private String B = null;
    private q e = new q();
    private g c = null;
    private com.google.ads.d d = null;
    private boolean k = false;
    private long p = 60000;
    private boolean l = false;
    private boolean n = false;
    private boolean m = true;

    public m(com.google.ads.a aVar, Activity activity, com.google.ads.g gVar, String str, ViewGroup viewGroup, boolean z) {
        this.r = z;
        r a2 = gVar == null ? r.f437a : r.a(gVar, activity.getApplicationContext());
        if (aVar instanceof com.google.ads.a.c) {
            a2.a(true);
        }
        if (activity == null) {
            this.b = new bm(bk.a(), aVar, aVar instanceof AdView ? (AdView) aVar : null, aVar instanceof com.google.ads.i ? (com.google.ads.i) aVar : null, str, null, null, viewGroup, a2, this);
            return;
        }
        synchronized (f433a) {
            this.o = activity.getApplicationContext().getSharedPreferences("GoogleAdMobAdsPrefs", 0);
            if (z) {
                long j = this.o.getLong("Timeout" + str, -1L);
                if (j < 0) {
                    this.i = 5000L;
                } else {
                    this.i = j;
                }
            } else {
                this.i = 60000L;
            }
        }
        this.b = new bm(bk.a(), aVar, aVar instanceof AdView ? (AdView) aVar : null, aVar instanceof com.google.ads.i ? (com.google.ads.i) aVar : null, str, activity, activity.getApplicationContext(), viewGroup, a2, this);
        this.q = new com.google.ads.p(this);
        this.s = new LinkedList<>();
        this.t = new LinkedList<>();
        this.u = new LinkedList<>();
        a();
        AdUtil.h(this.b.f.a());
        this.x = new az();
        this.y = new ba(this);
        this.w = null;
        this.z = null;
    }

    public synchronized void a() {
        com.google.ads.g c = this.b.g.a().c();
        this.f = AdUtil.f480a >= 14 ? new com.google.ads.util.c(this.b, c) : new d(this.b, c);
        this.f.setVisibility(8);
        this.g = s.a(this, e.d, true, this.b.b());
        this.f.setWebViewClient(this.g);
        if (AdUtil.f480a < this.b.d.a().b.a().b.a().intValue() && !this.b.g.a().a()) {
            com.google.ads.util.g.a("Disabling hardware acceleration for a banner.");
            this.f.g();
        }
    }

    public void a(String str) {
        this.B = str;
        Uri build = new Uri.Builder().encodedQuery(str).build();
        StringBuilder sb = new StringBuilder();
        HashMap<String, String> b = AdUtil.b(build);
        for (String str2 : b.keySet()) {
            sb.append(str2).append(" = ").append(b.get(str2)).append("\n");
        }
        this.A = sb.toString().trim();
        if (TextUtils.isEmpty(this.A)) {
            this.A = null;
        }
    }

    public String b() {
        return this.A;
    }

    public String c() {
        return this.B;
    }

    public synchronized void d() {
        this.m = false;
        com.google.ads.util.g.a("Refreshing is no longer allowed on this AdView.");
    }

    public synchronized void e() {
        if (this.l) {
            com.google.ads.util.g.a("Disabling refreshing.");
            bk.a().c.a().removeCallbacks(this.q);
            this.l = false;
        } else {
            com.google.ads.util.g.a("Refreshing is already disabled.");
        }
    }

    public synchronized void f() {
        this.n = false;
        if (this.b.a()) {
            if (this.m) {
                if (!this.l) {
                    com.google.ads.util.g.a("Enabling refreshing every " + this.p + " milliseconds.");
                    bk.a().c.a().postDelayed(this.q, this.p);
                    this.l = true;
                } else {
                    com.google.ads.util.g.a("Refreshing is already enabled.");
                }
            } else {
                com.google.ads.util.g.a("Refreshing disabled on this AdView");
            }
        } else {
            com.google.ads.util.g.a("Tried to enable refreshing on something other than an AdView.");
        }
    }

    public void g() {
        f();
        this.n = true;
    }

    public bm h() {
        return this.b;
    }

    public synchronized az i() {
        return this.x;
    }

    public synchronized g j() {
        return this.c;
    }

    public synchronized d k() {
        return this.f;
    }

    public synchronized s l() {
        return this.g;
    }

    public q m() {
        return this.e;
    }

    public synchronized void a(int i) {
        this.v = i;
    }

    public synchronized int n() {
        return this.v;
    }

    public long o() {
        return this.i;
    }

    public synchronized boolean p() {
        return this.c != null;
    }

    public synchronized boolean q() {
        return this.j;
    }

    public synchronized boolean r() {
        return this.l;
    }

    public synchronized void a(com.google.ads.d dVar) {
        com.google.ads.util.g.d("v6.4.1 RC00");
        if (this.h) {
            com.google.ads.util.g.e("loadAd called after ad was destroyed.");
        } else if (p()) {
            com.google.ads.util.g.e("loadAd called while the ad is already loading, so aborting.");
        } else if (AdActivity.b()) {
            com.google.ads.util.g.e("loadAd called while an interstitial or landing page is displayed, so aborting");
        } else if (AdUtil.c(this.b.f.a()) && AdUtil.b(this.b.f.a())) {
            if (as.a(this.b.f.a(), this.o.getLong("GoogleAdMobDoritosLife", 60000L))) {
                as.a(this.b.c.a());
            }
            this.k = false;
            this.s.clear();
            this.t.clear();
            this.d = dVar;
            if (this.x.a()) {
                this.y.a(this.x.b(), dVar);
            } else {
                bj bjVar = new bj(this.b);
                this.b.m.a(bjVar);
                this.c = bjVar.b.a();
                this.c.a(dVar);
            }
        }
    }

    public synchronized void a(com.google.ads.e eVar) {
        this.c = null;
        if (eVar == com.google.ads.e.NETWORK_ERROR) {
            a(60.0f);
            if (!r()) {
                g();
            }
        }
        if (this.b.b()) {
            if (eVar == com.google.ads.e.NO_FILL) {
                this.e.B();
            } else if (eVar == com.google.ads.e.NETWORK_ERROR) {
                this.e.z();
            }
        }
        com.google.ads.util.g.c("onFailedToReceiveAd(" + eVar + ")");
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onFailedToReceiveAd(this.b.f461a.a(), eVar);
        }
    }

    public synchronized void a(ay ayVar) {
        this.c = null;
        this.y.a(ayVar, this.d);
    }

    public synchronized void a(View view, be beVar, bb bbVar, boolean z) {
        com.google.ads.util.g.a("AdManager.onReceiveGWhirlAd() called.");
        this.k = true;
        this.z = bbVar;
        if (this.b.a()) {
            a(view);
            a(bbVar, Boolean.valueOf(z));
        }
        this.y.a(beVar);
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onReceiveAd(this.b.f461a.a());
        }
    }

    public synchronized void b(ay ayVar) {
        com.google.ads.util.g.a("AdManager.onGWhirlNoFill() called.");
        a(ayVar.i(), ayVar.c());
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onFailedToReceiveAd(this.b.f461a.a(), com.google.ads.e.NO_FILL);
        }
    }

    public synchronized void s() {
        this.e.C();
        com.google.ads.util.g.c("onDismissScreen()");
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onDismissScreen(this.b.f461a.a());
        }
    }

    public synchronized void t() {
        com.google.ads.util.g.c("onPresentScreen()");
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onPresentScreen(this.b.f461a.a());
        }
    }

    public synchronized void u() {
        com.google.ads.util.g.c("onLeaveApplication()");
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onLeaveApplication(this.b.f461a.a());
        }
    }

    public synchronized void a(String str, String str2) {
        com.google.ads.h a2 = this.b.p.a();
        if (a2 != null) {
            a2.a(this.b.f461a.a(), str, str2);
        }
    }

    public void v() {
        this.e.f();
        z();
    }

    private void a(bb bbVar, Boolean bool) {
        List<String> d = bbVar.d();
        if (d == null) {
            d = new ArrayList<>();
            d.add("http://e.admob.com/imp?ad_loc=@gw_adlocid@&qdata=@gw_qdata@&ad_network_id=@gw_adnetid@&js=@gw_sdkver@&session_id=@gw_sessid@&seq_num=@gw_seqnum@&nr=@gw_adnetrefresh@&adt=@gw_adt@&aec=@gw_aec@");
        }
        a(d, bbVar.a(), bbVar.b(), bbVar.c(), bool, this.e.d(), this.e.e());
    }

    private void a(List<String> list, String str) {
        List<String> list2;
        if (list == null) {
            list2 = new ArrayList<>();
            list2.add("http://e.admob.com/nofill?ad_loc=@gw_adlocid@&qdata=@gw_qdata@&js=@gw_sdkver@&session_id=@gw_sessid@&seq_num=@gw_seqnum@&adt=@gw_adt@&aec=@gw_aec@");
        } else {
            list2 = list;
        }
        a(list2, null, null, str, null, this.e.d(), this.e.e());
    }

    private void a(List<String> list, String str, String str2, String str3, Boolean bool, String str4, String str5) {
        String a2 = AdUtil.a(this.b.f.a());
        ax a3 = ax.a();
        String bigInteger = a3.b().toString();
        String bigInteger2 = a3.c().toString();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            new Thread(new com.google.ads.o(bc.a(it.next(), this.b.h.a(), bool, a2, str, str2, str3, bigInteger, bigInteger2, str4, str5), this.b.f.a())).start();
        }
        this.e.b();
    }

    public synchronized void w() {
        Activity a2 = this.b.c.a();
        if (a2 == null) {
            com.google.ads.util.g.e("activity was null while trying to ping tracking URLs.");
        } else {
            Iterator<String> it = this.s.iterator();
            while (it.hasNext()) {
                new Thread(new com.google.ads.o(it.next(), a2.getApplicationContext())).start();
            }
        }
    }

    public synchronized void x() {
        if (!this.h) {
            if (this.d != null) {
                if (this.b.a()) {
                    if (this.b.j.a().isShown() && AdUtil.d()) {
                        com.google.ads.util.g.c("Refreshing ad.");
                        a(this.d);
                    } else {
                        com.google.ads.util.g.a("Not refreshing because the ad is not visible.");
                    }
                    if (this.n) {
                        e();
                    } else {
                        bk.a().c.a().postDelayed(this.q, this.p);
                    }
                } else {
                    com.google.ads.util.g.a("Tried to refresh an ad that wasn't an AdView.");
                }
            } else {
                com.google.ads.util.g.a("Tried to refresh before calling loadAd().");
            }
        }
    }

    public void a(long j) {
        synchronized (f433a) {
            SharedPreferences.Editor edit = this.o.edit();
            edit.putLong("Timeout" + this.b.h, j);
            edit.commit();
            if (this.r) {
                this.i = j;
            }
        }
    }

    public synchronized void a(boolean z) {
        this.j = z;
    }

    public void a(View view) {
        this.b.i.a().setVisibility(0);
        this.b.i.a().removeAllViews();
        this.b.i.a().addView(view);
        if (this.b.g.a().b()) {
            this.b.b.a().a(this.b.l.a(), false, -1, -1, -1, -1);
            if (this.b.e.a().a()) {
                this.b.i.a().addView(this.b.e.a(), AdUtil.a(this.b.f.a(), this.b.g.a().c().a()), AdUtil.a(this.b.f.a(), this.b.g.a().c().b()));
            }
        }
    }

    public synchronized void a(float f) {
        long j = this.p;
        this.p = (long) (1000.0f * f);
        if (r() && this.p != j) {
            e();
            f();
        }
    }

    public synchronized void b(long j) {
        if (j > 0) {
            this.o.edit().putLong("GoogleAdMobDoritosLife", j).commit();
        }
    }

    public synchronized void y() {
        com.google.ads.util.e.a(this.b.b());
        if (this.k) {
            this.k = false;
            if (this.w == null) {
                com.google.ads.util.g.b("isMediationFlag is null in show() with isReady() true. we should have an ad and know whether this is a mediation request or not. ");
            } else if (this.w.booleanValue()) {
                if (this.y.b()) {
                    a(this.z, (Boolean) false);
                }
            } else {
                AdActivity.a(this, new n("interstitial"));
                w();
            }
        } else {
            com.google.ads.util.g.c("Cannot show interstitial because it is not loaded and ready.");
        }
    }

    protected synchronized void z() {
        Activity a2 = this.b.c.a();
        if (a2 == null) {
            com.google.ads.util.g.e("activity was null while trying to ping click tracking URLs.");
        } else {
            Iterator<String> it = this.u.iterator();
            while (it.hasNext()) {
                new Thread(new com.google.ads.o(it.next(), a2.getApplicationContext())).start();
            }
        }
    }

    protected synchronized void A() {
        this.c = null;
        this.k = true;
        this.f.setVisibility(0);
        if (this.b.a()) {
            a(this.f);
        }
        this.e.g();
        if (this.b.a()) {
            w();
        }
        com.google.ads.util.g.c("onReceiveAd()");
        com.google.ads.c a2 = this.b.o.a();
        if (a2 != null) {
            a2.onReceiveAd(this.b.f461a.a());
        }
        this.b.l.a(this.b.m.a());
        this.b.m.a(null);
    }

    protected synchronized void b(String str) {
        com.google.ads.util.g.a("Adding a tracking URL: " + str);
        this.s.add(str);
    }

    protected synchronized void c(String str) {
        com.google.ads.util.g.a("Adding a manual tracking URL: " + str);
        B().add(str);
    }

    protected synchronized void a(LinkedList<String> linkedList) {
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            com.google.ads.util.g.a("Adding a click tracking URL: " + it.next());
        }
        this.u = linkedList;
    }

    public void b(boolean z) {
        this.w = Boolean.valueOf(z);
    }

    public void a(bj bjVar, boolean z, int i, int i2, int i3, int i4) {
        this.b.e.a().b(!z);
        a(i, i2, i3, i4);
        if (this.b.q.a() != null) {
            if (z) {
                this.b.q.a().a(this.b.f461a.a());
            } else {
                this.b.q.a().b(this.b.f461a.a());
            }
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        a a2 = this.b.e.a();
        int a3 = AdUtil.a(this.b.f.a(), i3 < 0 ? this.b.g.a().c().a() : i3);
        Context a4 = this.b.f.a();
        if (i4 < 0) {
            i4 = this.b.g.a().c().b();
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a3, AdUtil.a(a4, i4));
        if (i3 < 0) {
            i5 = 0;
            i6 = 0;
        } else {
            i5 = i2;
            i6 = i;
        }
        int d = i6 < 0 ? this.b.e.a().d() : i6;
        if (i5 < 0) {
            i5 = this.b.e.a().c();
        }
        this.b.e.a().b(d);
        this.b.e.a().a(i5);
        layoutParams.setMargins(AdUtil.a(this.b.f.a(), d), AdUtil.a(this.b.f.a(), i5), 0, 0);
        a2.setLayoutParams(layoutParams);
    }

    public LinkedList<String> B() {
        return this.t;
    }
}

package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import com.google.ads.util.AdUtil;
import java.util.HashMap;

/* loaded from: classes.dex */
public class bw implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        bm h = mVar.h();
        bl a2 = h.d.a().b.a();
        c(hashMap, "as_domains", a2.f460a);
        c(hashMap, "bad_ad_report_path", a2.h);
        a(hashMap, "min_hwa_banner", a2.b);
        a(hashMap, "min_hwa_activation_overlay", a2.c);
        a(hashMap, "min_hwa_overlay", a2.d);
        c(hashMap, "mraid_banner_path", a2.e);
        c(hashMap, "mraid_expanded_banner_path", a2.f);
        c(hashMap, "mraid_interstitial_path", a2.g);
        b(hashMap, "ac_max_size", a2.i);
        b(hashMap, "ac_padding", a2.j);
        b(hashMap, "ac_total_quota", a2.k);
        b(hashMap, "db_total_quota", a2.l);
        b(hashMap, "db_quota_per_origin", a2.m);
        b(hashMap, "db_quota_step_size", a2.n);
        com.google.ads.b.d k = mVar.k();
        if (AdUtil.f480a >= 11) {
            com.google.ads.util.p.a(k.getSettings(), h);
            com.google.ads.util.p.a(webView.getSettings(), h);
        }
        if (!h.g.a().a()) {
            boolean k2 = k.k();
            boolean z = AdUtil.f480a < a2.b.a().intValue();
            if (!z && k2) {
                com.google.ads.util.g.a("Re-enabling hardware acceleration for a banner after reading constants.");
                k.h();
            } else if (z && !k2) {
                com.google.ads.util.g.a("Disabling hardware acceleration for a banner after reading constants.");
                k.g();
            }
        }
        com.google.ads.b.a a3 = h.e.a();
        if (!h.g.a().b() && a3 != null) {
            boolean k3 = a3.k();
            boolean z2 = AdUtil.f480a < a2.c.a().intValue();
            if (!z2 && k3) {
                com.google.ads.util.g.a("Re-enabling hardware acceleration for an activation overlay after reading constants.");
                a3.h();
            } else if (z2 && !k3) {
                com.google.ads.util.g.a("Disabling hardware acceleration for an activation overlay after reading constants.");
                a3.g();
            }
        }
        String a4 = a2.f460a.a();
        aj a5 = h.s.a();
        if (a5 != null && !TextUtils.isEmpty(a4)) {
            a5.a(a4);
        }
        a2.o.a(true);
    }

    private void a(HashMap<String, String> hashMap, String str, com.google.ads.util.w<Integer> wVar) {
        try {
            String str2 = hashMap.get(str);
            if (!TextUtils.isEmpty(str2)) {
                wVar.a(Integer.valueOf(str2));
            }
        } catch (NumberFormatException e) {
            com.google.ads.util.g.a("Could not parse \"" + str + "\" constant.");
        }
    }

    private void b(HashMap<String, String> hashMap, String str, com.google.ads.util.w<Long> wVar) {
        try {
            String str2 = hashMap.get(str);
            if (!TextUtils.isEmpty(str2)) {
                wVar.a(Long.valueOf(str2));
            }
        } catch (NumberFormatException e) {
            com.google.ads.util.g.a("Could not parse \"" + str + "\" constant.");
        }
    }

    private void c(HashMap<String, String> hashMap, String str, com.google.ads.util.w<String> wVar) {
        String str2 = hashMap.get(str);
        if (!TextUtils.isEmpty(str2)) {
            wVar.a(str2);
        }
    }
}

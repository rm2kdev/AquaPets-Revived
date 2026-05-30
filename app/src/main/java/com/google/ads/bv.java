package com.google.ads;

import android.text.TextUtils;
import android.webkit.WebView;
import com.facebook.internal.ServerProtocol;
import com.flurry.android.FlurryFullscreenTakeoverActivity;
import com.google.ads.util.AdUtil;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes.dex */
public class bv implements bn {
    @Override // com.google.ads.bn
    public void a(com.google.ads.b.m mVar, HashMap<String, String> hashMap, WebView webView) {
        com.google.ads.b.k kVar;
        String str = hashMap.get(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL);
        String str2 = hashMap.get(ServerProtocol.DIALOG_PARAM_TYPE);
        String str3 = hashMap.get("afma_notify_dt");
        String str4 = hashMap.get("activation_overlay_url");
        String str5 = hashMap.get("check_packages");
        boolean equals = "1".equals(hashMap.get("drt_include"));
        String str6 = hashMap.get("request_scenario");
        boolean equals2 = "1".equals(hashMap.get("use_webview_loadurl"));
        if (com.google.ads.b.k.OFFLINE_EMPTY.e.equals(str6)) {
            kVar = com.google.ads.b.k.OFFLINE_EMPTY;
        } else if (com.google.ads.b.k.OFFLINE_USING_BUFFERED_ADS.e.equals(str6)) {
            kVar = com.google.ads.b.k.OFFLINE_USING_BUFFERED_ADS;
        } else if (com.google.ads.b.k.ONLINE_USING_BUFFERED_ADS.e.equals(str6)) {
            kVar = com.google.ads.b.k.ONLINE_USING_BUFFERED_ADS;
        } else {
            kVar = com.google.ads.b.k.ONLINE_SERVER_REQUEST;
        }
        com.google.ads.util.g.c("Received ad url: <url: \"" + str + "\" type: \"" + str2 + "\" afmaNotifyDt: \"" + str3 + "\" activationOverlayUrl: \"" + str4 + "\" useWebViewLoadUrl: \"" + equals2 + "\">");
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str)) {
            BigInteger bigInteger = new BigInteger(new byte[1]);
            String[] split = str5.split(",");
            BigInteger bigInteger2 = bigInteger;
            for (int i = 0; i < split.length; i++) {
                if (AdUtil.a(mVar.h().c.a(), split[i])) {
                    bigInteger2 = bigInteger2.setBit(i);
                }
            }
            String format = String.format(Locale.US, "%X", bigInteger2);
            str = str.replaceAll("%40installed_markets%40", format);
            bk.a().f459a.a(format);
            com.google.ads.util.g.c("Ad url modified to " + str);
        }
        com.google.ads.b.g j = mVar.j();
        if (j != null) {
            j.d(equals);
            j.a(kVar);
            j.e(equals2);
            j.e(str4);
            j.d(str);
        }
    }
}

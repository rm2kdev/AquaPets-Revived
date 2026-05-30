package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;
import com.tapjoy.TapjoyConstants;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class ea {
    private static String p = "FlurryAgent";
    private FlurryAds fI;

    ea(FlurryAds flurryAds) {
        this.fI = flurryAds;
    }

    private static boolean h(String str, String str2) {
        return str2.equals("%{" + str + "}");
    }

    final String a(cw cwVar, AdUnit adUnit, String str, String str2) {
        String str3;
        if (h("fids", str2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(0).append(":").append(FlurryAds.getPhoneId());
            Map<ReportedIdType, ByteBuffer> bi = this.fI.bi();
            if (bi != null) {
                for (Map.Entry<ReportedIdType, ByteBuffer> entry : bi.entrySet()) {
                    sb.append(",").append(entry.getKey().eS).append(":");
                    if (entry.getKey().eT) {
                        sb.append(entry.getValue().array());
                    } else {
                        sb.append(fl.d(entry.getValue().array()));
                    }
                }
            }
            cy.c(p, "Replacing param fids with: " + sb.toString());
            return str.replace(str2, fl.D(sb.toString()));
        }
        if (h("sid", str2)) {
            String valueOf = String.valueOf(this.fI.aJ());
            cy.c(p, "Replacing param sid with: " + valueOf);
            return str.replace(str2, fl.D(valueOf));
        }
        if (h("lid", str2)) {
            String valueOf2 = String.valueOf(cwVar.getIndex());
            cy.c(p, "Replacing param lid with: " + valueOf2);
            return str.replace(str2, fl.D(valueOf2));
        }
        if (h(TapjoyConstants.TJC_GUID, str2)) {
            String aA = cwVar.aA();
            cy.c(p, "Replacing param guid with: " + aA);
            return str.replace(str2, fl.D(aA));
        }
        if (h("ats", str2)) {
            String valueOf3 = String.valueOf(System.currentTimeMillis());
            cy.c(p, "Replacing param ats with: " + valueOf3);
            return str.replace(str2, fl.D(valueOf3));
        }
        if (h("apik", str2)) {
            String y = FlurryAds.y();
            cy.c(p, "Replacing param apik with: " + y);
            return str.replace(str2, fl.D(y));
        }
        if (h("hid", str2)) {
            String obj = adUnit.getAdSpace().toString();
            cy.c(p, "Replacing param hid with: " + obj);
            return str.replace(str2, fl.D(obj));
        }
        if (h("eso", str2)) {
            String l = Long.toString(System.currentTimeMillis() - this.fI.aJ());
            cy.c(p, "Replacing param eso with: " + l);
            return str.replace(str2, fl.D(l));
        }
        if (h("uc", str2)) {
            String str4 = PlayerData.csf;
            Iterator<Map.Entry<String, String>> it = this.fI.bk().entrySet().iterator();
            while (true) {
                str3 = str4;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, String> next = it.next();
                str4 = str3 + "c_" + fl.D(next.getKey()) + "=" + fl.D(next.getValue()) + "&";
            }
            cy.c(p, "Replacing param uc with: " + str3);
            String replace = str.replace(str2, str3);
            if (str3.equals(PlayerData.csf) && replace.length() > 0) {
                return replace.substring(0, replace.length() - 1);
            }
            return replace;
        }
        cy.c(p, "Unknown param: " + str2);
        return str.replace(str2, PlayerData.csf);
    }
}

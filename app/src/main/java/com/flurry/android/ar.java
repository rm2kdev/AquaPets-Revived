package com.flurry.android;

import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class ar {
    private static final String p = ar.class.getSimpleName();
    private File av;

    public ar(File file) {
        this.av = file;
        String str = "Referrer file Name if it exists:  " + this.av;
    }

    public final Map<String, List<String>> W() {
        if (!this.av.exists()) {
            return null;
        }
        cy.e(p, "Loading referrer info from file:  " + this.av.getAbsolutePath());
        String b = b(this.av);
        if (b == null) {
            return null;
        }
        return h(b);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String b(java.io.File r7) {
        /*
            r0 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L3e
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L3e
            java.lang.StringBuffer r2 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L3c java.lang.Throwable -> L42
            r2.<init>()     // Catch: java.lang.Throwable -> L3c java.lang.Throwable -> L42
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1f java.lang.Throwable -> L3c
        Lf:
            int r4 = r3.read(r1)     // Catch: java.lang.Throwable -> L1f java.lang.Throwable -> L3c
            if (r4 <= 0) goto L31
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L1f java.lang.Throwable -> L3c
            r6 = 0
            r5.<init>(r1, r6, r4)     // Catch: java.lang.Throwable -> L1f java.lang.Throwable -> L3c
            r2.append(r5)     // Catch: java.lang.Throwable -> L1f java.lang.Throwable -> L3c
            goto Lf
        L1f:
            r1 = move-exception
        L20:
            java.lang.String r4 = com.flurry.android.ar.p     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = "Error when loading persistent file"
            com.flurry.android.cy.b(r4, r5, r1)     // Catch: java.lang.Throwable -> L3c
            com.flurry.android.fl.a(r3)
        L2a:
            if (r2 == 0) goto L30
            java.lang.String r0 = r2.toString()
        L30:
            return r0
        L31:
            com.flurry.android.fl.a(r3)
            goto L2a
        L35:
            r1 = move-exception
            r3 = r0
            r0 = r1
        L38:
            com.flurry.android.fl.a(r3)
            throw r0
        L3c:
            r0 = move-exception
            goto L38
        L3e:
            r1 = move-exception
            r2 = r0
            r3 = r0
            goto L20
        L42:
            r1 = move-exception
            r2 = r0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.android.ar.b(java.io.File):java.lang.String");
    }

    private static Map<String, List<String>> h(String str) {
        HashMap hashMap = new HashMap();
        String[] split = str.split("&");
        int length = split.length;
        for (int i = 0; i < length; i++) {
            String[] split2 = split[i].split("=");
            if (split2.length != 2) {
                cy.c(p, "Invalid referrer Element: " + split[i] + " in referrer tag " + str);
            } else {
                String decode = URLDecoder.decode(split2[0]);
                String decode2 = URLDecoder.decode(split2[1]);
                if (hashMap.get(decode) == null) {
                    hashMap.put(decode, new ArrayList());
                }
                ((List) hashMap.get(decode)).add(decode2);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (hashMap.get("utm_source") == null) {
            sb.append("Campaign Source is missing.\n");
        }
        if (hashMap.get("utm_medium") == null) {
            sb.append("Campaign Medium is missing.\n");
        }
        if (hashMap.get("utm_campaign") == null) {
            sb.append("Campaign Name is missing.\n");
        }
        if (sb.length() > 0) {
            cy.g("Detected missing referrer keys", sb.toString());
        }
        return hashMap;
    }
}

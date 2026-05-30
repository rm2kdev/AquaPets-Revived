package com.flurry.android;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class i implements ba {
    private static final Map<String, ba> A;
    private static String p = i.class.getSimpleName();

    i() {
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("FLURRY", new fg());
        hashMap.put("THIRD_PARTY", new bb());
        A = Collections.unmodifiableMap(hashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    @Override // com.flurry.android.ba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.flurry.android.ae a(android.content.Context r6, com.flurry.android.FlurryAds r7, com.flurry.android.cw r8, com.flurry.android.AdUnit r9) {
        /*
            r5 = this;
            r3 = 1
            r1 = 0
            if (r6 == 0) goto La
            if (r7 == 0) goto La
            if (r8 == 0) goto La
            if (r9 != 0) goto Lc
        La:
            r0 = r1
        Lb:
            return r0
        Lc:
            if (r9 == 0) goto L4d
            java.util.List r0 = r9.getAdFrames()
            if (r0 == 0) goto L1a
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L1f
        L1a:
            r2 = r1
        L1b:
            if (r2 != 0) goto L4f
            r0 = r1
            goto Lb
        L1f:
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.flurry.android.AdFrame r0 = (com.flurry.android.AdFrame) r0
            if (r0 == 0) goto L4d
            java.lang.Integer r0 = r0.getBinding()
            int r0 = r0.intValue()
            java.lang.Integer r2 = r9.getCombinable()
            int r2 = r2.intValue()
            if (r2 == r3) goto L42
            r2 = 2
            if (r0 == r2) goto L42
            if (r0 == r3) goto L42
            r2 = 3
            if (r0 != r2) goto L46
        L42:
            java.lang.String r0 = "FLURRY"
            r2 = r0
            goto L1b
        L46:
            r2 = 4
            if (r0 != r2) goto L4d
            java.lang.String r0 = "THIRD_PARTY"
            r2 = r0
            goto L1b
        L4d:
            r2 = r1
            goto L1b
        L4f:
            java.util.Map<java.lang.String, com.flurry.android.ba> r0 = com.flurry.android.i.A
            java.lang.Object r0 = r0.get(r2)
            com.flurry.android.ba r0 = (com.flurry.android.ba) r0
            if (r0 != 0) goto L73
            java.lang.String r0 = com.flurry.android.i.p
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Cannot create ad takeover for type: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r0, r2)
            r0 = r1
            goto Lb
        L73:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Creating ad takeover for type: "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r1.toString()
            com.flurry.android.ae r0 = r0.a(r6, r7, r8, r9)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.android.i.a(android.content.Context, com.flurry.android.FlurryAds, com.flurry.android.cw, com.flurry.android.AdUnit):com.flurry.android.ae");
    }
}

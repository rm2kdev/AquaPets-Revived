package com.flurry.android;

import android.os.AsyncTask;

/* loaded from: classes.dex */
final class cj extends AsyncTask<Void, Void, Void> {
    private /* synthetic */ FlurryAds du;

    cj(FlurryAds flurryAds) {
        this.du = flurryAds;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
        return aw();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:8|9|(5:10|11|25|16|17)|18|19|(2:21|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        com.flurry.android.cy.b(com.flurry.android.FlurryAds.p, com.bionicpanda.aquapets.game.PlayerData.csf, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[Catch: Throwable -> 0x0065, TRY_LEAVE, TryCatch #3 {Throwable -> 0x0065, blocks: (B:19:0x0036, B:21:0x003e), top: B:18:0x0036, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Void aw() {
        /*
            r5 = this;
            r2 = 0
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L5a
            java.io.File r0 = com.flurry.android.FlurryAds.a(r0)     // Catch: java.lang.Throwable -> L5a
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L5a
            if (r0 == 0) goto L4a
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L70
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L70
            com.flurry.android.FlurryAds r3 = r5.du     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L70
            java.io.File r3 = com.flurry.android.FlurryAds.a(r3)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L70
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L70
            java.util.List r0 = com.flurry.android.cg.a(r1)     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
            com.flurry.android.FlurryAds r3 = r5.du     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
            java.util.List<com.flurry.android.cw> r3 = r3.hv     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
            com.flurry.android.FlurryAds r4 = r5.du     // Catch: java.lang.Throwable -> L4b
            java.util.List<com.flurry.android.cw> r4 = r4.hv     // Catch: java.lang.Throwable -> L4b
            r4.addAll(r0)     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4b
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
            com.flurry.android.FlurryAds.b(r0)     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
            com.flurry.android.fl.a(r1)     // Catch: java.lang.Throwable -> L5a
        L36:
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L65
            boolean r0 = com.flurry.android.FlurryAds.c(r0)     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L4a
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L65
            java.io.File r0 = com.flurry.android.FlurryAds.a(r0)     // Catch: java.lang.Throwable -> L65
            boolean r0 = r0.delete()     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L4a
        L4a:
            return r2
        L4b:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4b
            throw r0     // Catch: java.lang.Throwable -> L4e java.lang.Throwable -> L6e
        L4e:
            r0 = move-exception
        L4f:
            java.lang.String r3 = com.flurry.android.FlurryAds.p     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = "Error when loading ad log data: "
            com.flurry.android.cy.b(r3, r4, r0)     // Catch: java.lang.Throwable -> L6e
            com.flurry.android.fl.a(r1)     // Catch: java.lang.Throwable -> L5a
            goto L36
        L5a:
            r0 = move-exception
            r0.printStackTrace()
            goto L4a
        L5f:
            r0 = move-exception
            r1 = r2
        L61:
            com.flurry.android.fl.a(r1)     // Catch: java.lang.Throwable -> L5a
            throw r0     // Catch: java.lang.Throwable -> L5a
        L65:
            r0 = move-exception
            java.lang.String r1 = com.flurry.android.FlurryAds.p     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = ""
            com.flurry.android.cy.b(r1, r3, r0)     // Catch: java.lang.Throwable -> L5a
            goto L4a
        L6e:
            r0 = move-exception
            goto L61
        L70:
            r0 = move-exception
            r1 = r2
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.android.cj.aw():java.lang.Void");
    }
}

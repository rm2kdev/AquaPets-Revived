package com.flurry.android;

import android.os.AsyncTask;

/* loaded from: classes.dex */
final class ck extends AsyncTask<Void, Void, Void> {
    private /* synthetic */ FlurryAds du;

    ck(FlurryAds flurryAds) {
        this.du = flurryAds;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
        return aw();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d A[Catch: Throwable -> 0x005a, TRY_LEAVE, TryCatch #0 {Throwable -> 0x005a, blocks: (B:14:0x0025, B:16:0x002d, B:20:0x0052), top: B:13:0x0025, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[Catch: Throwable -> 0x005a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Throwable -> 0x005a, blocks: (B:14:0x0025, B:16:0x002d, B:20:0x0052), top: B:13:0x0025, outer: #5 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005b -> B:18:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.Void aw() {
        /*
            r5 = this;
            r2 = 0
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L47
            java.io.File r0 = com.flurry.android.FlurryAds.d(r0)     // Catch: java.lang.Throwable -> L47
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L39
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L4c
            com.flurry.android.FlurryAds r1 = r5.du     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L4c
            java.io.File r1 = com.flurry.android.FlurryAds.d(r1)     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L4c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L4c
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L4c
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L3a java.lang.Throwable -> L4c
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L63 java.lang.Throwable -> L65
            r0.a(r1)     // Catch: java.lang.Throwable -> L63 java.lang.Throwable -> L65
            com.flurry.android.fl.a(r1)     // Catch: java.lang.Throwable -> L47
        L25:
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L5a
            boolean r0 = com.flurry.android.FlurryAds.e(r0)     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L52
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L5a
            java.io.File r0 = com.flurry.android.FlurryAds.d(r0)     // Catch: java.lang.Throwable -> L5a
            boolean r0 = r0.delete()     // Catch: java.lang.Throwable -> L5a
            if (r0 != 0) goto L39
        L39:
            return r2
        L3a:
            r0 = move-exception
            r1 = r2
        L3c:
            java.lang.String r3 = com.flurry.android.FlurryAds.p     // Catch: java.lang.Throwable -> L63
            java.lang.String r4 = "Error when loading persistent freqCap file"
            com.flurry.android.cy.b(r3, r4, r0)     // Catch: java.lang.Throwable -> L63
            com.flurry.android.fl.a(r1)     // Catch: java.lang.Throwable -> L47
            goto L25
        L47:
            r0 = move-exception
            r0.printStackTrace()
            goto L39
        L4c:
            r0 = move-exception
            r1 = r2
        L4e:
            com.flurry.android.fl.a(r1)     // Catch: java.lang.Throwable -> L47
            throw r0     // Catch: java.lang.Throwable -> L47
        L52:
            com.flurry.android.FlurryAds r0 = r5.du     // Catch: java.lang.Throwable -> L5a
            com.flurry.android.ca r0 = r0.ho     // Catch: java.lang.Throwable -> L5a
            r0.as()     // Catch: java.lang.Throwable -> L5a
            goto L39
        L5a:
            r0 = move-exception
            java.lang.String r1 = com.flurry.android.FlurryAds.p     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = ""
            com.flurry.android.cy.b(r1, r3, r0)     // Catch: java.lang.Throwable -> L47
            goto L39
        L63:
            r0 = move-exception
            goto L4e
        L65:
            r0 = move-exception
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.android.ck.aw():java.lang.Void");
    }
}

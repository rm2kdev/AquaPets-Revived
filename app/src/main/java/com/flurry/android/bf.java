package com.flurry.android;

/* loaded from: classes.dex */
final class bf implements AppCloudResponseHandler {
    private /* synthetic */ String dg;
    private /* synthetic */ long dh;
    private /* synthetic */ bv di;

    bf(bv bvVar, String str, long j) {
        this.di = bvVar;
        this.dg = str;
        this.dh = j;
    }

    @Override // com.flurry.android.AppCloudResponseHandler
    public final void handleResponse(AppCloudResponse appCloudResponse) {
        bv.a(this.di, appCloudResponse, this.dg);
        this.di.a(this.dg, Long.valueOf(this.dh));
    }
}

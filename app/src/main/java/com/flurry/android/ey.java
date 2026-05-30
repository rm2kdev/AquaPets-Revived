package com.flurry.android;

import com.flurry.android.responses.AppCloudEnumSearchResultCompletionHandler;
import com.flurry.android.responses.AppCloudError;
import com.flurry.android.responses.AppCloudSearchResultCompletionHandler;

/* loaded from: classes.dex */
final class ey implements AppCloudSearchResultCompletionHandler {
    private /* synthetic */ AppCloudEnumSearchResultCompletionHandler gE;
    private /* synthetic */ int gF;
    private /* synthetic */ int gG;
    private /* synthetic */ boolean gH;
    private /* synthetic */ AppCloudSearch gq;

    ey(AppCloudSearch appCloudSearch, AppCloudEnumSearchResultCompletionHandler appCloudEnumSearchResultCompletionHandler, int i, int i2, boolean z) {
        this.gq = appCloudSearch;
        this.gE = appCloudEnumSearchResultCompletionHandler;
        this.gF = i;
        this.gG = i2;
        this.gH = z;
    }

    @Override // com.flurry.android.responses.AppCloudSearchResultCompletionHandler
    public final void onOperationSucceed(Object[] objArr) {
        boolean onOperationSucceed = this.gE.onOperationSucceed(objArr, this.gF);
        boolean z = objArr.length >= this.gG + (-1);
        if (onOperationSucceed && z) {
            this.gq.a(this.gG, this.gF + 1, this.gE, true);
        }
    }

    @Override // com.flurry.android.responses.AppCloudSearchResultCompletionHandler
    public final void onError(AppCloudError appCloudError) {
        if (!this.gH || appCloudError.getErrorCode() != 404 || !appCloudError.getErrorMessage().equals("Not Found")) {
            this.gE.onError(appCloudError);
        }
    }
}

package com.flurry.android.responses;

/* loaded from: classes.dex */
public interface AppCloudEnumSearchResultCompletionHandler {
    void onError(AppCloudError appCloudError);

    boolean onOperationSucceed(Object[] objArr, int i);
}

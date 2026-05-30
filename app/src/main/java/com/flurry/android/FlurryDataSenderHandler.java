package com.flurry.android;

/* loaded from: classes.dex */
public interface FlurryDataSenderHandler {
    void onResponse(int i, String str, String str2);

    void onServerError(String str);
}

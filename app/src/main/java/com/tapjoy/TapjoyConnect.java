package com.tapjoy;

import android.content.Context;

/** No-op Tapjoy stub for offline revived build. */
public final class TapjoyConnect {
    private static TapjoyConnect instance;

    private TapjoyConnect() {}

    public static void requestTapjoyConnect(Context context, String appId, String secretKey) {
        if (instance == null) {
            instance = new TapjoyConnect();
        }
    }

    public static TapjoyConnect getTapjoyConnectInstance() {
        return instance;
    }

    public void setUserID(String userId) {}

    public void actionComplete(String actionId) {}

    public void showOffers() {}
}

package com.tinidream.statstracker;

import android.app.Activity;

/** No-op stats tracker stub. */
public class StatsTracker {
    public StatsTracker(Activity activity, boolean debug) {}

    public void createUserWithOpenUDID(String openUdid, String deviceId) {}

    public void loginUserWithOpenUDID(String openUdid, String deviceId) {}

    public void purchasInAppWithOpenUDID(String openUdid, String deviceId, String sku) {}
}

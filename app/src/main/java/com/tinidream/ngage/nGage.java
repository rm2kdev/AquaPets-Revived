package com.tinidream.ngage;

import android.app.Activity;

/** No-op nGage engagement; rewards always 0. */
public class nGage {
    private static nGage instance;
    private nGageListener listener;

    public static nGage getInstance() {
        if (instance == null) {
            instance = new nGage();
        }
        return instance;
    }

    public void setTrackerListener(nGageListener listener) {
        this.listener = listener;
    }

    public void setRewardListener(nGageListener listener) {
        this.listener = listener;
    }

    public void showDebugLog(boolean enabled) {}

    public void onCreate(Activity activity) {}

    public void onCreate(Activity activity, String apiKey) {}

    public void completeAction(String action) {}

    public void completeAction(String action, long delayMs) {}

    public void getPendingRewards() {
        deliverReward(0);
    }

    public void getPendingRewards(int attempts, int delayMs) {
        deliverReward(0);
    }

    public void showAchievements() {}

    public void onDestroy() {}

    private void deliverReward(int reward) {
        if (listener != null) {
            listener.nGageReward(reward);
        }
    }
}

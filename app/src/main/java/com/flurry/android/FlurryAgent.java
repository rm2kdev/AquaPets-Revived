package com.flurry.android;

import android.content.Context;
import java.util.Map;

/** Compile-only stub; original Flurry SDK pruned for chunk 17. */
public final class FlurryAgent {
    private FlurryAgent() {}

    public static void onStartSession(Context context, String apiKey) {}

    public static void onEndSession(Context context) {}

    public static void logEvent(String eventName, Map<String, String> parameters) {}
}

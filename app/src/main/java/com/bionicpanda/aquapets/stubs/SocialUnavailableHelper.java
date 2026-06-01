package com.bionicpanda.aquapets.stubs;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
/** User-facing messaging when cloud / social SDKs are disabled in this build. */
public final class SocialUnavailableHelper {
    public static final boolean CLOUD_API_ENABLED = false;
    public static final boolean SOCIAL_SDK_ENABLED = false;

    private static final String SOCIAL_MESSAGE =
            "Social / cloud save unavailable in this build.";
    private static final String CLOUD_MESSAGE =
            "Cloud save and account linking are unavailable in this build. Progress is stored locally on your device.";

    private SocialUnavailableHelper() {}

    public static void showSocialUnavailable(Context context) {
        toast(context, SOCIAL_MESSAGE);
    }

    public static void showCloudSaveUnavailable(Context context) {
        toast(context, CLOUD_MESSAGE);
    }

    public static void showSocialUnavailable(Activity activity) {
        if (activity != null) {
            showSocialUnavailable((Context) activity);
        }
    }

    public static void showCloudSaveUnavailable(Activity activity) {
        if (activity != null) {
            showCloudSaveUnavailable((Context) activity);
        }
    }

    private static void toast(Context context, String message) {
        if (context == null) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), message, Toast.LENGTH_LONG).show();
    }
}

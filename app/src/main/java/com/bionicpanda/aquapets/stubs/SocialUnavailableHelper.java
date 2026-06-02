package com.bionicpanda.aquapets.stubs;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;

/** User-facing messaging when cloud / social SDKs are disabled in this build. */
public final class SocialUnavailableHelper {
    private static final String TAG = "SocialUnavailableHelper";

    public static final boolean CLOUD_API_ENABLED = false;
    public static final boolean SOCIAL_SDK_ENABLED = false;

    /** Minimum gap between social-unavailable toasts (user actions / screen opens). */
    private static final long SOCIAL_DEBOUNCE_MS = 10_000L;

    private static final Object LOCK = new Object();
    private static Toast activeToast;
    private static long lastSocialToastElapsedMs;
    private static boolean cloudToastShownThisSession;

    private SocialUnavailableHelper() {}

    public static void showSocialUnavailable(Context context) {
        toast(context, resolveSocialMessage(context), Kind.SOCIAL);
    }

    public static void showCloudSaveUnavailable(Context context) {
        toast(context, resolveCloudMessage(context), Kind.CLOUD);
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

    private enum Kind {
        SOCIAL,
        CLOUD
    }

    private static String resolveSocialMessage(Context context) {
        return context.getApplicationContext().getString(R.string.social_unavailable_message);
    }

    private static String resolveCloudMessage(Context context) {
        return context.getApplicationContext().getString(R.string.cloud_save_unavailable_message);
    }

    private static void toast(Context context, String message, Kind kind) {
        if (context == null) {
            return;
        }
        Context app = context.getApplicationContext();
        synchronized (LOCK) {
            long now = SystemClock.elapsedRealtime();
            if (kind == Kind.CLOUD) {
                if (cloudToastShownThisSession) {
                    Log.d(TAG, "Skipping duplicate cloud-unavailable toast");
                    return;
                }
                cloudToastShownThisSession = true;
            } else if (now - lastSocialToastElapsedMs < SOCIAL_DEBOUNCE_MS) {
                Log.d(TAG, "Skipping duplicate social-unavailable toast");
                return;
            }
            if (kind == Kind.SOCIAL) {
                lastSocialToastElapsedMs = now;
            }
            if (activeToast != null) {
                activeToast.cancel();
            }
            activeToast = Toast.makeText(app, message, Toast.LENGTH_LONG);
            activeToast.show();
        }
    }
}

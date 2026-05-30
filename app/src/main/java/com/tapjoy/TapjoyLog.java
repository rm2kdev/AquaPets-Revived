package com.tapjoy;

import android.util.Log;

/* loaded from: classes.dex */
public class TapjoyLog {
    private static final int MAX_STRING_SIZE = 4096;
    private static boolean showLog = false;

    public static void enableLogging(boolean z) {
        Log.i("TapjoyLog", "enableLogging: " + z);
        showLog = z;
    }

    public static void i(String str, String str2) {
        if (showLog) {
            if (str2.length() > MAX_STRING_SIZE) {
                for (int i = 0; i <= str2.length() / MAX_STRING_SIZE; i++) {
                    int i2 = i * MAX_STRING_SIZE;
                    int i3 = (i + 1) * MAX_STRING_SIZE;
                    if (i3 > str2.length()) {
                        i3 = str2.length();
                    }
                    Log.i(str, str2.substring(i2, i3));
                }
                return;
            }
            Log.i(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (showLog) {
            Log.e(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (showLog) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (showLog) {
            Log.d(str, str2);
        }
    }

    public static void v(String str, String str2) {
        if (showLog) {
            Log.v(str, str2);
        }
    }
}

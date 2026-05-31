package com.bionicpanda.aquapets.utilities;

import android.os.Build;

/** Honeycomb (API 11)+ feature gate used throughout legacy layout/rendering code. */
public final class PlatformUtil {
    public static final boolean IS_HONEYCOMB_OR_NEWER = Build.VERSION.SDK_INT >= 11;

    private PlatformUtil() {
    }
}

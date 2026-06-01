package com.amazon.android.framework.util;

/** Compile stub for Amazon Appstore logging. */
public class KiwiLogger {
    public static final boolean ERROR_ON = false;
    public static final boolean TRACE_ON = false;

    public KiwiLogger(String tag) {}

    public static boolean isTestEnabled() {
        return false;
    }

    public void error(String message) {}

    public void test(String message) {}

    public void trace(String message) {}
}

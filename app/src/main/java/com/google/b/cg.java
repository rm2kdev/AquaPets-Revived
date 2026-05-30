package com.google.b;

/* loaded from: classes.dex */
final class cg {
    public static void a(Object obj) {
        a(obj != null);
    }

    public static void a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException("condition failed: " + z);
        }
    }

    public static void b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException("condition failed: " + z);
        }
    }
}

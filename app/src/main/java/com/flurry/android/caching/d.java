package com.flurry.android.caching;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
final class d {
    d() {
    }

    public static LinkedHashMap<Integer, Long> a(int i, long j) {
        LinkedHashMap<Integer, Long> linkedHashMap = new LinkedHashMap<>();
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 < 7) {
                linkedHashMap.put(Integer.valueOf(i3), Long.valueOf(i3 == 0 ? 0L : j));
                i2 = i3 + 1;
            } else {
                return linkedHashMap;
            }
        }
    }
}

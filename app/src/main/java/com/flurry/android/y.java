package com.flurry.android;

import java.util.Map;

/* loaded from: classes.dex */
final class y {
    final String bi;
    final Map<String, String> bj;
    final gt bk;

    y(String str, Map<String, String> map, gt gtVar) {
        this.bi = str;
        this.bj = map;
        this.bk = gtVar;
    }

    public final String toString() {
        return "action=" + this.bi + ",params=" + this.bj + "," + this.bk;
    }
}

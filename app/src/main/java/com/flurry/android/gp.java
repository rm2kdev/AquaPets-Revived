package com.flurry.android;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
final class gp {
    public static final gp iO = new gp("NONE_OR_UNKNOWN", 0, 0);
    public static final gp iP = new gp("WIFI", 1, 1);
    public static final gp iQ = new gp("CELL", 2, 2);
    private int dO;

    static {
        gp[] gpVarArr = {iO, iP, iQ};
    }

    private gp(String str, int i, int i2) {
        this.dO = i2;
    }

    final int getValue() {
        return this.dO;
    }
}

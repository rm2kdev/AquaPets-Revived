package com.google.ads.d;

import com.flurry.android.AdCreative;

/* loaded from: classes.dex */
public enum b {
    NONE(AdCreative.kFixNone),
    DASHED("dashed"),
    DOTTED("dotted"),
    SOLID("solid");

    private String e;

    b(String str) {
        this.e = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.e;
    }
}

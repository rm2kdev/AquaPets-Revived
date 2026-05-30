package com.flurry.android;

import android.content.pm.ActivityInfo;
import java.util.List;

/* loaded from: classes.dex */
final class gl {
    private final String iC;
    private final List<cs> iD;
    private final List<String> iE;
    private final List<String> iF;
    private final List<ActivityInfo> iG;

    public gl(String str, List<cs> list, List<String> list2, List<String> list3, List<ActivityInfo> list4) {
        this.iC = str;
        this.iD = list;
        this.iE = list2;
        this.iF = list3;
        this.iG = list4;
    }

    public final String O() {
        return this.iC;
    }

    public final List<cs> bG() {
        return this.iD;
    }

    public final List<String> bH() {
        return this.iE;
    }

    public final List<String> bI() {
        return this.iF;
    }

    public final List<ActivityInfo> bJ() {
        return this.iG;
    }
}

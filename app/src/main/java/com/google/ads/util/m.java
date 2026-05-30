package com.google.ads.util;

import android.os.Build;

/* loaded from: classes.dex */
class m {
    static final m d = new m();
    static final m e = new m("unknown", "generic", "generic");
    static final m f = new m("unknown", "generic_x86", "Android");

    /* renamed from: a, reason: collision with root package name */
    public final String f487a;
    public final String b;
    public final String c;

    m() {
        this.f487a = Build.BOARD;
        this.b = Build.DEVICE;
        this.c = Build.BRAND;
    }

    m(String str, String str2, String str3) {
        this.f487a = str;
        this.b = str2;
        this.c = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return a(this.f487a, mVar.f487a) && a(this.b, mVar.b) && a(this.c, mVar.c);
    }

    private static boolean a(String str, String str2) {
        if (str != null) {
            return str.equals(str2);
        }
        return str == str2;
    }

    public int hashCode() {
        int hashCode = this.f487a != null ? 0 + this.f487a.hashCode() : 0;
        if (this.b != null) {
            hashCode += this.b.hashCode();
        }
        if (this.c != null) {
            return hashCode + this.c.hashCode();
        }
        return hashCode;
    }
}

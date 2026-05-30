package com.flurry.android;

/* loaded from: classes.dex */
final class bm {
    String dC;
    String dD;
    String dE;
    String dF;
    String dG;

    bm(String str, String str2, String str3, String str4, String str5) {
        this.dG = null;
        this.dC = str;
        this.dD = str2;
        this.dE = str3;
        this.dF = str4;
        this.dG = str5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            bm bmVar = (bm) obj;
            return bmVar.dC.equals(this.dC) && bmVar.dE.equals(this.dE);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.dC.hashCode() + 1296) * 36) + this.dE.hashCode();
    }
}

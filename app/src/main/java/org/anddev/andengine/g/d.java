package org.anddev.andengine.g;

/* loaded from: classes.dex */
public enum d implements Comparable<d> {
    NONE,
    ERROR,
    WARNING,
    INFO,
    DEBUG,
    VERBOSE;

    public static d g = VERBOSE;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static d[] valuesCustom() {
        d[] valuesCustom = values();
        int length = valuesCustom.length;
        d[] dVarArr = new d[length];
        System.arraycopy(valuesCustom, 0, dVarArr, 0, length);
        return dVarArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(d dVar) {
        return compareTo(dVar) >= 0;
    }
}

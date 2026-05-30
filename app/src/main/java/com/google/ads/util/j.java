package com.google.ads.util;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f485a;

    static {
        f485a = !j.class.desiredAssertionStatus();
    }

    public static byte[] a(String str) {
        return a(str.getBytes(), 0);
    }

    public static byte[] a(byte[] bArr, int i) {
        return a(bArr, 0, bArr.length, i);
    }

    public static byte[] a(byte[] bArr, int i, int i2, int i3) {
        l lVar = new l(i3, new byte[(i2 * 3) / 4]);
        if (!lVar.a(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        if (lVar.b == lVar.f486a.length) {
            return lVar.f486a;
        }
        byte[] bArr2 = new byte[lVar.b];
        System.arraycopy(lVar.f486a, 0, bArr2, 0, lVar.b);
        return bArr2;
    }

    private j() {
    }
}

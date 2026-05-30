package org.anddev.andengine.f.e;

/* loaded from: classes.dex */
public class a extends c {
    private static final int c = Float.floatToRawIntBits(0.0f);

    public a(int i, boolean z) {
        super(8, i, z);
    }

    public synchronized void a(float f, float f2) {
        int i = c;
        int i2 = c;
        int floatToRawIntBits = Float.floatToRawIntBits(f);
        int floatToRawIntBits2 = Float.floatToRawIntBits(f2);
        int[] iArr = this.f616a;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = i;
        iArr[3] = floatToRawIntBits2;
        iArr[4] = floatToRawIntBits;
        iArr[5] = i2;
        iArr[6] = floatToRawIntBits;
        iArr[7] = floatToRawIntBits2;
        org.anddev.andengine.f.d.a b = b();
        b.a(0);
        b.a(iArr);
        b.a(0);
        super.d();
    }
}

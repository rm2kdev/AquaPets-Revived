package org.anddev.andengine.f.e;

import org.anddev.andengine.f.b.d;
import org.anddev.andengine.g.e;

/* loaded from: classes.dex */
public class b extends c {
    private static /* synthetic */ int[] d;
    private final e c;

    static /* synthetic */ int[] g() {
        int[] iArr = d;
        if (iArr == null) {
            iArr = new int[e.valuesCustom().length];
            try {
                iArr[e.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[e.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[e.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            d = iArr;
        }
        return iArr;
    }

    public b(int i, e eVar, int i2, boolean z) {
        super(i * 12, i2, z);
        this.c = eVar;
    }

    public synchronized void a(org.anddev.andengine.f.b.a aVar, int i, int[] iArr, String[] strArr) {
        int i2;
        int[] iArr2 = this.f616a;
        int i3 = 0;
        int b = aVar.b();
        int length = strArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            String str = strArr[i4];
            switch (g()[this.c.ordinal()]) {
                case 2:
                    i2 = (i - iArr[i4]) >> 1;
                    break;
                case 3:
                    i2 = i - iArr[i4];
                    break;
                default:
                    i2 = 0;
                    break;
            }
            int floatToRawIntBits = Float.floatToRawIntBits(i4 * (aVar.b() + aVar.a()));
            int length2 = str.length();
            for (int i5 = 0; i5 < length2; i5++) {
                d a2 = aVar.a(str.charAt(i5));
                int i6 = a2.b + i2;
                int floatToRawIntBits2 = Float.floatToRawIntBits(i2);
                int floatToRawIntBits3 = Float.floatToRawIntBits(i6);
                int floatToRawIntBits4 = Float.floatToRawIntBits((float) b);
                int i7 = i3 + 1;
                iArr2[i3] = floatToRawIntBits2;
                int i8 = i7 + 1;
                iArr2[i7] = floatToRawIntBits;
                int i9 = i8 + 1;
                iArr2[i8] = floatToRawIntBits2;
                int i10 = i9 + 1;
                iArr2[i9] = floatToRawIntBits4;
                int i11 = i10 + 1;
                iArr2[i10] = floatToRawIntBits3;
                int i12 = i11 + 1;
                iArr2[i11] = floatToRawIntBits4;
                int i13 = i12 + 1;
                iArr2[i12] = floatToRawIntBits3;
                int i14 = i13 + 1;
                iArr2[i13] = floatToRawIntBits4;
                int i15 = i14 + 1;
                iArr2[i14] = floatToRawIntBits3;
                int i16 = i15 + 1;
                iArr2[i15] = floatToRawIntBits;
                int i17 = i16 + 1;
                iArr2[i16] = floatToRawIntBits2;
                i3 = i17 + 1;
                iArr2[i17] = floatToRawIntBits;
                i2 += a2.f621a;
            }
        }
        org.anddev.andengine.f.d.a aVar2 = this.b;
        aVar2.a(0);
        aVar2.a(iArr2);
        aVar2.a(0);
        super.d();
    }
}

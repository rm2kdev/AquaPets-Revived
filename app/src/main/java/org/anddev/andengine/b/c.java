package org.anddev.andengine.b;

/* loaded from: classes.dex */
public class c extends a {
    public static boolean a(float[] fArr, int i, float f, float f2) {
        int i2 = i - 4;
        int i3 = 0;
        while (i2 >= 0) {
            int a2 = a.a(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3], f, f2);
            if (a2 == 0) {
                return true;
            }
            i2 -= 2;
            i3 += a2;
        }
        int a3 = a.a(fArr[i - 2], fArr[i - 1], fArr[0], fArr[1], f, f2);
        if (a3 == 0) {
            return true;
        }
        int i4 = a3 + i3;
        int i5 = i / 2;
        return i4 == i5 || i4 == (-i5);
    }
}

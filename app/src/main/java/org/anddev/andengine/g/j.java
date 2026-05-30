package org.anddev.andengine.g;

/* loaded from: classes.dex */
public class j {
    public static int a(String str, char c) {
        int i = 0;
        int indexOf = str.indexOf(c, 0);
        while (indexOf != -1) {
            i++;
            indexOf = str.indexOf(c, indexOf + 1);
        }
        return i;
    }

    public static String[] a(String str, char c, String[] strArr) {
        int a2 = a(str, c) + 1;
        if (!(strArr != null && strArr.length == a2)) {
            strArr = new String[a2];
        }
        if (a2 == 0) {
            strArr[0] = str;
        } else {
            int i = 0;
            for (int i2 = 0; i2 < a2 - 1; i2++) {
                int indexOf = str.indexOf(c, i);
                strArr[i2] = str.substring(i, indexOf);
                i = indexOf + 1;
            }
            strArr[a2 - 1] = str.substring(i, str.length());
        }
        return strArr;
    }
}

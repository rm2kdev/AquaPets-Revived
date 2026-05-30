package com.google.ads;

/* loaded from: classes.dex */
public final class ap {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f405a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    private static final char[] b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
    private static final byte[] c = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
    private static final byte[] d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static char[] a(byte[] r4, int r5, int r6, char[] r7, int r8, char[] r9) {
        /*
            r3 = 61
            r0 = 0
            if (r6 <= 0) goto L28
            r1 = r4[r5]
            int r1 = r1 << 24
            int r1 = r1 >>> 8
            r2 = r1
        Lc:
            r1 = 1
            if (r6 <= r1) goto L2a
            int r1 = r5 + 1
            r1 = r4[r1]
            int r1 = r1 << 24
            int r1 = r1 >>> 16
        L17:
            r1 = r1 | r2
            r2 = 2
            if (r6 <= r2) goto L23
            int r0 = r5 + 2
            r0 = r4[r0]
            int r0 = r0 << 24
            int r0 = r0 >>> 24
        L23:
            r0 = r0 | r1
            switch(r6) {
                case 1: goto L6e;
                case 2: goto L4f;
                case 3: goto L2c;
                default: goto L27;
            }
        L27:
            return r7
        L28:
            r2 = r0
            goto Lc
        L2a:
            r1 = r0
            goto L17
        L2c:
            int r1 = r0 >>> 18
            char r1 = r9[r1]
            r7[r8] = r1
            int r1 = r8 + 1
            int r2 = r0 >>> 12
            r2 = r2 & 63
            char r2 = r9[r2]
            r7[r1] = r2
            int r1 = r8 + 2
            int r2 = r0 >>> 6
            r2 = r2 & 63
            char r2 = r9[r2]
            r7[r1] = r2
            int r1 = r8 + 3
            r0 = r0 & 63
            char r0 = r9[r0]
            r7[r1] = r0
            goto L27
        L4f:
            int r1 = r0 >>> 18
            char r1 = r9[r1]
            r7[r8] = r1
            int r1 = r8 + 1
            int r2 = r0 >>> 12
            r2 = r2 & 63
            char r2 = r9[r2]
            r7[r1] = r2
            int r1 = r8 + 2
            int r0 = r0 >>> 6
            r0 = r0 & 63
            char r0 = r9[r0]
            r7[r1] = r0
            int r0 = r8 + 3
            r7[r0] = r3
            goto L27
        L6e:
            int r1 = r0 >>> 18
            char r1 = r9[r1]
            r7[r8] = r1
            int r1 = r8 + 1
            int r0 = r0 >>> 12
            r0 = r0 & 63
            char r0 = r9[r0]
            r7[r1] = r0
            int r0 = r8 + 2
            r7[r0] = r3
            int r0 = r8 + 3
            r7[r0] = r3
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.ap.a(byte[], int, int, char[], int, char[]):char[]");
    }

    public static String a(byte[] bArr, boolean z) {
        return a(bArr, 0, bArr.length, b, z);
    }

    public static String a(byte[] bArr, int i, int i2, char[] cArr, boolean z) {
        char[] a2 = a(bArr, i, i2, cArr, Integer.MAX_VALUE);
        int length = a2.length;
        while (!z && length > 0 && a2[length - 1] == '=') {
            length--;
        }
        return new String(a2, 0, length);
    }

    public static char[] a(byte[] bArr, int i, int i2, char[] cArr, int i3) {
        int i4 = ((i2 + 2) / 3) * 4;
        char[] cArr2 = new char[i4 + (i4 / i3)];
        int i5 = i2 - 2;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i8 < i5) {
            int i9 = ((bArr[i8 + i] << 24) >>> 8) | ((bArr[(i8 + 1) + i] << 24) >>> 16) | ((bArr[(i8 + 2) + i] << 24) >>> 24);
            cArr2[i7] = cArr[i9 >>> 18];
            cArr2[i7 + 1] = cArr[(i9 >>> 12) & 63];
            cArr2[i7 + 2] = cArr[(i9 >>> 6) & 63];
            cArr2[i7 + 3] = cArr[i9 & 63];
            int i10 = i6 + 4;
            if (i10 == i3) {
                cArr2[i7 + 4] = '\n';
                i7++;
                i10 = 0;
            }
            i8 += 3;
            i7 += 4;
            i6 = i10;
        }
        if (i8 < i2) {
            a(bArr, i8 + i, i2 - i8, cArr2, i7, cArr);
            if (i6 + 4 == i3) {
                cArr2[i7 + 4] = '\n';
                i7++;
            }
            int i11 = i7 + 4;
        }
        return cArr2;
    }

    private static int a(char[] cArr, int i, byte[] bArr, int i2, byte[] bArr2) {
        if (cArr[i + 2] == '=') {
            bArr[i2] = (byte) ((((bArr2[cArr[i]] << 24) >>> 6) | ((bArr2[cArr[i + 1]] << 24) >>> 12)) >>> 16);
            return 1;
        }
        if (cArr[i + 3] == '=') {
            int i3 = ((bArr2[cArr[i]] << 24) >>> 6) | ((bArr2[cArr[i + 1]] << 24) >>> 12) | ((bArr2[cArr[i + 2]] << 24) >>> 18);
            bArr[i2] = (byte) (i3 >>> 16);
            bArr[i2 + 1] = (byte) (i3 >>> 8);
            return 2;
        }
        int i4 = ((bArr2[cArr[i]] << 24) >>> 6) | ((bArr2[cArr[i + 1]] << 24) >>> 12) | ((bArr2[cArr[i + 2]] << 24) >>> 18) | ((bArr2[cArr[i + 3]] << 24) >>> 24);
        bArr[i2] = (byte) (i4 >> 16);
        bArr[i2 + 1] = (byte) (i4 >> 8);
        bArr[i2 + 2] = (byte) i4;
        return 3;
    }

    public static byte[] a(String str) {
        char[] charArray = str.toCharArray();
        return a(charArray, 0, charArray.length);
    }

    public static byte[] a(char[] cArr, int i, int i2) {
        return a(cArr, i, i2, c);
    }

    public static byte[] a(char[] cArr, int i, int i2, byte[] bArr) {
        int i3;
        byte[] bArr2 = new byte[((i2 * 3) / 4) + 2];
        int i4 = 0;
        char[] cArr2 = new char[4];
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2) {
            char c2 = cArr[i5 + i];
            char c3 = (char) (c2 & 127);
            byte b2 = bArr[c3];
            if (c3 == c2 && b2 < -5) {
                throw new ao("Bad Base64 input character at " + i5 + ": " + ((int) cArr[i5 + i]) + "(decimal)");
            }
            if (b2 < -1) {
                i3 = i4;
            } else if (c3 == '=') {
                if (z) {
                    i3 = i4;
                } else {
                    if (i5 < 2) {
                        throw new ao("Invalid padding char found in position " + i5);
                    }
                    z = true;
                    char c4 = (char) (cArr[(i2 - 1) + i] & 127);
                    if (c4 != '=' && c4 != '\n') {
                        throw new ao("encoded value has invalid trailing char");
                    }
                    i3 = i4;
                }
            } else {
                if (z) {
                    throw new ao("Data found after trailing padding char at index " + i5);
                }
                int i7 = i6 + 1;
                cArr2[i6] = c3;
                if (i7 == 4) {
                    i3 = i4 + a(cArr2, 0, bArr2, i4, bArr);
                    i6 = 0;
                } else {
                    i6 = i7;
                    i3 = i4;
                }
            }
            i5++;
            i4 = i3;
        }
        if (i6 != 0) {
            if (i6 == 1) {
                throw new ao("single trailing character at offset " + (i2 - 1));
            }
            cArr2[i6] = '=';
            i4 += a(cArr2, 0, bArr2, i4, bArr);
        }
        byte[] bArr3 = new byte[i4];
        System.arraycopy(bArr2, 0, bArr3, 0, i4);
        return bArr3;
    }
}

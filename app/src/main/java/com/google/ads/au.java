package com.google.ads;

import java.io.OutputStream;

/* loaded from: classes.dex */
public final class au {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f411a;
    private final int b;
    private final OutputStream e;
    private int d = 0;
    private int c = 0;

    private au(OutputStream outputStream, byte[] bArr) {
        this.e = outputStream;
        this.f411a = bArr;
        this.b = bArr.length;
    }

    public static au a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static au a(OutputStream outputStream, int i) {
        return new au(outputStream, new byte[i]);
    }

    public void a(int i, long j) {
        a(i, 0);
        a(j);
    }

    public void a(int i, String str) {
        a(i, 2);
        a(str);
    }

    public void a(long j) {
        b(j);
    }

    public void a(String str) {
        byte[] bytes = str.getBytes("UTF-8");
        b(bytes.length);
        a(bytes);
    }

    private void b() {
        if (this.e == null) {
            throw new av();
        }
        this.e.write(this.f411a, 0, this.c);
        this.c = 0;
    }

    public void a() {
        if (this.e != null) {
            b();
        }
    }

    public void a(byte b) {
        if (this.c == this.b) {
            b();
        }
        byte[] bArr = this.f411a;
        int i = this.c;
        this.c = i + 1;
        bArr[i] = b;
        this.d++;
    }

    public void a(int i) {
        a((byte) i);
    }

    public void a(byte[] bArr) {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.b - this.c >= i2) {
            System.arraycopy(bArr, i, this.f411a, this.c, i2);
            this.c += i2;
            this.d += i2;
            return;
        }
        int i3 = this.b - this.c;
        System.arraycopy(bArr, i, this.f411a, this.c, i3);
        int i4 = i + i3;
        int i5 = i2 - i3;
        this.c = this.b;
        this.d = i3 + this.d;
        b();
        if (i5 <= this.b) {
            System.arraycopy(bArr, i4, this.f411a, 0, i5);
            this.c = i5;
        } else {
            this.e.write(bArr, i4, i5);
        }
        this.d += i5;
    }

    public void a(int i, int i2) {
        b(aw.a(i, i2));
    }

    public void b(int i) {
        while ((i & (-128)) != 0) {
            a((i & 127) | 128);
            i >>>= 7;
        }
        a(i);
    }

    public void b(long j) {
        while (((-128) & j) != 0) {
            a((((int) j) & 127) | 128);
            j >>>= 7;
        }
        a((int) j);
    }
}

package org.anddev.andengine.d.e;

/* loaded from: classes.dex */
public class a extends e {

    /* renamed from: a, reason: collision with root package name */
    private boolean f609a;
    private long b;
    private long c;
    private long[] d;
    private int e;
    private int f;
    private int g;
    private b h;
    private int i;
    private int[] j;

    public a(float f, float f2, org.anddev.andengine.f.c.d_.c cVar) {
        super(f, f2, cVar);
    }

    @Override // org.anddev.andengine.d.a
    protected void a(float f) {
        super.a(f);
        if (this.f609a) {
            this.b = ((long) (1.0E9f * f)) + this.b;
            if (this.b > this.c) {
                this.b %= this.c;
                if (this.f != -1) {
                    this.g--;
                }
            }
            if (this.f == -1 || this.g >= 0) {
                int a2 = a();
                if (this.j == null) {
                    a(a2 + this.e);
                    return;
                } else {
                    a(this.j[a2]);
                    return;
                }
            }
            this.f609a = false;
            if (this.h != null) {
                this.h.a(this);
            }
        }
    }

    private int a() {
        long j = this.b;
        long[] jArr = this.d;
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            if (jArr[i2] > j) {
                return i2;
            }
        }
        return i - 1;
    }
}

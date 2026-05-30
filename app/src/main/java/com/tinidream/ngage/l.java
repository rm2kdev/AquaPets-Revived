package com.tinidream.ngage;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    int f567a;
    int b;
    q[] c;
    nGage d;
    boolean e;
    public int f;
    int l;
    int m;
    boolean p;
    final int g = Integer.MIN_VALUE;
    final int h = 0;
    final int i = 1;
    final int j = 2;
    final int k = 3;
    final int n = 0;
    final int o = 1;

    public l(nGage ngage) {
        this.d = ngage;
        a();
    }

    final synchronized void a() {
        if (this.e && this.p) {
            this.e = false;
            this.f567a = -1;
            this.b = -1;
            this.p = false;
        }
        this.f = -1;
    }
}

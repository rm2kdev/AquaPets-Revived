package org.anddev.andengine.f.c;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f637a = new f(9728, 9728, 33071, 33071, false);
    public static final f b = new f(9729, 9729, 33071, 33071, false);
    public static final f c = new f(9728, 9728, 10497, 10497, false);
    public static final f d = new f(9729, 9729, 10497, 10497, false);
    public static final f e = new f(9728, 9728, 33071, 33071, true);
    public static final f f = new f(9729, 9729, 33071, 33071, true);
    public static final f g = new f(9728, 9728, 10497, 10497, true);
    public static final f h = new f(9729, 9729, 10497, 10497, true);
    public static final f i = e;
    public final int j;
    public final int k;
    public final float l;
    public final float m;
    public final boolean n;

    public f(int i2, int i3, int i4, int i5, boolean z) {
        this.k = i2;
        this.j = i3;
        this.l = i4;
        this.m = i5;
        this.n = z;
    }

    public void a(GL10 gl10) {
        gl10.glTexParameterf(3553, 10241, this.k);
        gl10.glTexParameterf(3553, 10240, this.j);
        gl10.glTexParameterf(3553, 10242, this.m);
        gl10.glTexParameterf(3553, 10243, this.l);
        gl10.glTexEnvf(8960, 8704, 8448.0f);
    }
}

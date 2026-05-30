package org.anddev.andengine.f.d;

import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public class a {
    private static SoftReference<int[]> b = new SoftReference<>(new int[0]);

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f638a;
    private final FloatBuffer c;
    private final IntBuffer d;

    public a(int i) {
        this.f638a = ByteBuffer.allocateDirect(i * 4).order(ByteOrder.nativeOrder());
        this.c = this.f638a.asFloatBuffer();
        this.d = this.f638a.asIntBuffer();
    }

    public void a(float f) {
        ByteBuffer byteBuffer = this.f638a;
        IntBuffer intBuffer = this.d;
        byteBuffer.position(byteBuffer.position() + 4);
        this.c.put(f);
        intBuffer.position(intBuffer.position() + 1);
    }

    public void a(int[] iArr) {
        ByteBuffer byteBuffer = this.f638a;
        byteBuffer.position(byteBuffer.position() + (iArr.length * 4));
        FloatBuffer floatBuffer = this.c;
        floatBuffer.position(floatBuffer.position() + iArr.length);
        this.d.put(iArr, 0, iArr.length);
    }

    public void a(int i) {
        this.f638a.position(i * 4);
        this.c.position(i);
        this.d.position(i);
    }
}

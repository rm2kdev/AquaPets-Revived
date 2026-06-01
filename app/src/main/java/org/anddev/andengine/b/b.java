package org.anddev.andengine.b;

/* loaded from: classes.dex */
public class b extends c {

    /* renamed from: a, reason: collision with root package name */
    private static final float[] f591a = new float[8];
    private static final float[] b = new float[8];
    private static final float[] c = new float[8];

    public static boolean a(org.anddev.andengine.d.d.b bVar, float f, float f2) {
        a(bVar, f591a);
        return org.anddev.andengine.b.c.a(f591a, 8, f, f2);
    }

    public static void a(org.anddev.andengine.d.d.b bVar, float[] fArr) {
        float d_ = bVar.d_();
        float v = bVar.v();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = d_;
        fArr[3] = 0.0f;
        fArr[4] = d_;
        fArr[5] = v;
        fArr[6] = 0.0f;
        fArr[7] = v;
        bVar.o().a(fArr);
    }
}

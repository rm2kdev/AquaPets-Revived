package org.anddev.andengine.g.a_.a_;

/* loaded from: classes.dex */
public class b implements f {
    private static b b;

    private b() {
    }

    public static b a() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    @Override // org.anddev.andengine.g.a_.a_.f
    public float a(float f, float f2) {
        return a(f / f2);
    }

    public static float a(float f) {
        return (-f) * (f - 2.0f);
    }
}

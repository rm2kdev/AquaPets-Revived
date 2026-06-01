package org.anddev.andengine.g.a_.a_;

/* loaded from: classes.dex */
public class a implements f {
    private static a b;

    private a() {
    }

    public static a a() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    @Override // org.anddev.andengine.g.a_.a_.f
    public float a(float f, float f2) {
        return f / f2;
    }
}

package org.anddev.andengine.g.a_.a_;

import android.util.FloatMath;

/* loaded from: classes.dex */
public class e implements f {
    private static e b;

    private e() {
    }

    public static e a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    @Override // org.anddev.andengine.g.a_.a_.f
    public float a(float f, float f2) {
        return a(f / f2);
    }

    public static float a(float f) {
        return (float) Math.sin(1.5707964f * f);
    }
}

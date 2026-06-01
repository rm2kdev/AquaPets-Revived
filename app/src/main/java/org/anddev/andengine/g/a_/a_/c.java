package org.anddev.andengine.g.a_.a_;

import android.util.FloatMath;

/* loaded from: classes.dex */
public class c implements f {
    private static c b;

    private c() {
    }

    public static c a() {
        if (b == null) {
            b = new c();
        }
        return b;
    }

    @Override // org.anddev.andengine.g.a_.a_.f
    public float a(float f, float f2) {
        return a(f / f2);
    }

    public static float a(float f) {
        return (-(float) Math.cos(1.5707964f * f)) + 1.0f;
    }
}

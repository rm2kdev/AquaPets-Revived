package org.anddev.andengine.g.a_.a_;

import android.util.FloatMath;

/* loaded from: classes.dex */
public class d implements f {
    private static d b;

    private d() {
    }

    public static d a() {
        if (b == null) {
            b = new d();
        }
        return b;
    }

    @Override // org.anddev.andengine.g.a_.a_.f
    public float a(float f, float f2) {
        return ((float) Math.cos((f / f2) * 3.1415927f) - 1.0f) * (-0.5f);
    }
}

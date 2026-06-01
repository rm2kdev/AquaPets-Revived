package org.anddev.andengine.sensor.a_;

import java.util.Arrays;

/* loaded from: classes.dex */
public class a extends org.anddev.andengine.sensor.a {
    private static final b[] d = new b[4];

    static {
        d[0] = new b() { // from class: org.anddev.andengine.sensor.a_.a.1
            @Override // org.anddev.andengine.sensor.a_.b
            public void a(float[] fArr) {
                float f = -fArr[0];
                float f2 = fArr[1];
                fArr[0] = f;
                fArr[1] = f2;
            }
        };
        d[1] = new b() { // from class: org.anddev.andengine.sensor.a_.a.2
            @Override // org.anddev.andengine.sensor.a_.b
            public void a(float[] fArr) {
                float f = fArr[1];
                float f2 = fArr[0];
                fArr[0] = f;
                fArr[1] = f2;
            }
        };
        d[2] = new b() { // from class: org.anddev.andengine.sensor.a_.a.3
            @Override // org.anddev.andengine.sensor.a_.b
            public void a(float[] fArr) {
                float f = fArr[0];
                float f2 = -fArr[1];
                fArr[0] = f;
                fArr[1] = f2;
            }
        };
        d[3] = new b() { // from class: org.anddev.andengine.sensor.a_.a.4
            @Override // org.anddev.andengine.sensor.a_.b
            public void a(float[] fArr) {
                float f = -fArr[1];
                float f2 = -fArr[0];
                fArr[0] = f;
                fArr[1] = f2;
            }
        };
    }

    @Override // org.anddev.andengine.sensor.a
    public void a(float[] fArr) {
        super.a(fArr);
        d[this.c].a(this.f659a);
    }

    @Override // org.anddev.andengine.sensor.a
    public String toString() {
        return "Accelerometer: " + Arrays.toString(this.f659a);
    }
}

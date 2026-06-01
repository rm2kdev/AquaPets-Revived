package org.anddev.andengine.sensor.b_;

import android.hardware.SensorManager;
import java.util.Arrays;

/* loaded from: classes.dex */
public class b extends org.anddev.andengine.sensor.a {
    private final float[] d = new float[3];
    private final float[] e = new float[3];
    private final float[] f = new float[9];
    private int g;

    @Override // org.anddev.andengine.sensor.a
    @Deprecated
    public void a(float[] fArr) {
        super.a(fArr);
    }

    @Override // org.anddev.andengine.sensor.a
    @Deprecated
    public void a(int i) {
        super.a(i);
    }

    public void b(float[] fArr) {
        System.arraycopy(fArr, 0, this.d, 0, fArr.length);
        a();
    }

    public void c(float[] fArr) {
        System.arraycopy(fArr, 0, this.e, 0, fArr.length);
        a();
    }

    private void a() {
        SensorManager.getRotationMatrix(this.f, null, this.d, this.e);
        switch (this.c) {
            case 1:
                SensorManager.remapCoordinateSystem(this.f, 2, 129, this.f);
                break;
        }
        float[] fArr = this.f659a;
        SensorManager.getOrientation(this.f, fArr);
        for (int length = fArr.length - 1; length >= 0; length--) {
            fArr[length] = fArr[length] * 57.295776f;
        }
    }

    public void b(int i) {
        super.a(i);
    }

    public void c(int i) {
        this.g = i;
    }

    @Override // org.anddev.andengine.sensor.a
    public String toString() {
        return "Orientation: " + Arrays.toString(this.f659a);
    }
}

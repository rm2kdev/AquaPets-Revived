package org.anddev.andengine.g;

import android.util.FloatMath;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private float f658a = 1.0f;
    private float b = 0.0f;
    private float c = 0.0f;
    private float d = 1.0f;
    private float e = 0.0f;
    private float f = 0.0f;

    public String toString() {
        return "Transformation{[" + this.f658a + ", " + this.c + ", " + this.e + "][" + this.b + ", " + this.d + ", " + this.f + "][0.0, 0.0, 1.0]}";
    }

    public void a() {
        this.f658a = 1.0f;
        this.d = 1.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.e = 0.0f;
        this.f = 0.0f;
    }

    public void a(k kVar) {
        this.f658a = kVar.f658a;
        this.d = kVar.d;
        this.b = kVar.b;
        this.c = kVar.c;
        this.e = kVar.e;
        this.f = kVar.f;
    }

    public void a(float f, float f2) {
        this.e += f;
        this.f += f2;
    }

    public void b(float f, float f2) {
        this.f658a *= f;
        this.b *= f2;
        this.c *= f;
        this.d *= f2;
        this.e *= f;
        this.f *= f2;
    }

    public void a(float f) {
        float a2 = org.anddev.andengine.g.f.a(f);
        float sin = (float) Math.sin(a2);
        float cos = (float) Math.cos(a2);
        float f2 = this.f658a;
        float f3 = this.b;
        float f4 = this.c;
        float f5 = this.d;
        float f6 = this.e;
        float f7 = this.f;
        this.f658a = (f2 * cos) - (f3 * sin);
        this.b = (f2 * sin) + (f3 * cos);
        this.c = (f4 * cos) - (f5 * sin);
        this.d = (f4 * sin) + (f5 * cos);
        this.e = (f6 * cos) - (f7 * sin);
        this.f = (cos * f7) + (sin * f6);
    }

    public void b(k kVar) {
        a(kVar.f658a, kVar.b, kVar.c, kVar.d, kVar.e, kVar.f);
    }

    private void a(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = this.f658a;
        float f8 = this.b;
        float f9 = this.c;
        float f10 = this.d;
        float f11 = this.e;
        float f12 = this.f;
        this.f658a = (f7 * f) + (f8 * f3);
        this.b = (f7 * f2) + (f8 * f4);
        this.c = (f9 * f) + (f10 * f3);
        this.d = (f9 * f2) + (f10 * f4);
        this.e = (f11 * f) + (f12 * f3) + f5;
        this.f = (f11 * f2) + (f12 * f4) + f6;
    }

    public void a(float[] fArr) {
        int i = 0;
        int length = fArr.length >> 1;
        int i2 = 0;
        while (true) {
            length--;
            if (length >= 0) {
                int i3 = i2 + 1;
                float f = fArr[i2];
                i2 = i3 + 1;
                float f2 = fArr[i3];
                int i4 = i + 1;
                fArr[i] = (this.f658a * f) + (this.c * f2) + this.e;
                i = i4 + 1;
                fArr[i4] = (f2 * this.d) + (f * this.b) + this.f;
            } else {
                return;
            }
        }
    }
}

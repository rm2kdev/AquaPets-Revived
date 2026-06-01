package org.anddev.andengine.sensor;

import java.util.Arrays;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    protected final float[] f659a = new float[3];
    protected int b;
    protected int c;

    public void a(float[] fArr) {
        System.arraycopy(fArr, 0, this.f659a, 0, fArr.length);
    }

    public void a(int i) {
        this.b = i;
    }

    public String toString() {
        return "Values: " + Arrays.toString(this.f659a);
    }
}

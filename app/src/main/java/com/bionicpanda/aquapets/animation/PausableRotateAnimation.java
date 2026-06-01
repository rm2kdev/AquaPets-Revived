package com.bionicpanda.aquapets.animation;

import android.view.animation.RotateAnimation;
import android.view.animation.Transformation;
import com.bionicpanda.aquapets.utilities.LogUtil;

/* loaded from: classes.dex */
public class PausableRotateAnimation extends RotateAnimation {

    /* renamed from: a, reason: collision with root package name */
    private float f54a;
    private float b;
    private boolean c;
    private float d;
    private int e;
    private int f;
    private float g;
    private float h;
    private float i;
    private float j;
    private float k;

    public PausableRotateAnimation(float f, float f2, int i, float f3, int i2, float f4) {
        super(f, f2, i, f3, i2, f4);
        this.c = false;
        this.e = 0;
        this.f = 0;
        this.g = 0.0f;
        this.h = 0.0f;
        this.f54a = f;
        this.b = f2;
        this.g = f3;
        this.e = i;
        this.h = f4;
        this.f = i2;
    }

    @Override // android.view.animation.RotateAnimation, android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        if (!this.c) {
            this.d = this.f54a + ((this.b - this.f54a) * f);
        }
        this.k = f;
        if (this.i == 0.0f && this.j == 0.0f) {
            transformation.getMatrix().setRotate(this.d);
        } else {
            transformation.getMatrix().setRotate(this.d, this.i, this.j);
        }
    }

    @Override // android.view.animation.RotateAnimation, android.view.animation.Animation
    public void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
        this.i = resolveSize(this.e, this.g, i, i3);
        this.j = resolveSize(this.f, this.h, i2, i4);
    }

    public float a() {
        return this.d;
    }

    public void b() {
        this.c = false;
    }

    public void c() {
        this.c = true;
        LogUtil.a("DEGREES OF ANIMATION AT STOP: " + this.d, new Object[0]);
    }
}

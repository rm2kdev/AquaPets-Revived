package org.anddev.andengine.g.a_;

import java.util.Arrays;

/* loaded from: classes.dex */
public class h<T> extends c<T> implements f<T> {

    /* renamed from: a, reason: collision with root package name */
    private float f650a;
    private final float c;
    private final e<T>[] e;
    private boolean f;

    public h(e<T>... eVarArr) {
        this(null, eVarArr);
    }

    public h(f<T> fVar, e<T>... eVarArr) {
        super(fVar);
        if (eVarArr.length == 0) {
            throw new IllegalArgumentException("pModifiers must not be empty!");
        }
        Arrays.sort(eVarArr, d);
        this.e = eVarArr;
        e<T> eVar = eVarArr[0];
        this.c = eVar.b();
        eVar.a(this);
    }

    @Override // org.anddev.andengine.g.a_.e
    public float b() {
        return this.c;
    }

    @Override // org.anddev.andengine.g.a_.e
    public float b(float f, T t) {
        if (this.b) {
            return 0.0f;
        }
        e<T>[] eVarArr = this.e;
        this.f = false;
        float f2 = f;
        while (f2 > 0.0f && !this.f) {
            float f3 = 0.0f;
            for (int length = eVarArr.length - 1; length >= 0; length--) {
                f3 = Math.max(f3, eVarArr[length].b(f, t));
            }
            f2 -= f3;
        }
        this.f = false;
        float f4 = f - f2;
        this.f650a += f4;
        return f4;
    }

    @Override // org.anddev.andengine.g.a_.f
    public void b(e<T> eVar, T t) {
        b(t);
    }

    @Override // org.anddev.andengine.g.a_.f
    public void a(e<T> eVar, T t) {
        this.b = true;
        this.f = true;
        c(t);
    }
}

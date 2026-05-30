package org.anddev.andengine.f.b;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f621a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final char h;

    d(char c, int i, int i2, int i3, float f, float f2, float f3, float f4) {
        this.h = c;
        this.f621a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = f4;
    }

    public int hashCode() {
        return this.h + 31;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.h == ((d) obj).h;
    }
}

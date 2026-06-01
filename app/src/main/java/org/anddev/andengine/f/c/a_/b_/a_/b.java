package org.anddev.andengine.f.c.a_.b_.a_;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private b f626a;
    private b b;
    private final c c;
    private org.anddev.andengine.f.c.e_.b d;

    public b(int i, int i2, int i3, int i4) {
        this(new c(i, i2, i3, i4));
    }

    public b(c cVar) {
        this.c = cVar;
    }

    public b a(org.anddev.andengine.f.c.e_.b bVar, int i, int i2, int i3) {
        if (this.f626a != null && this.b != null) {
            b a2 = this.f626a.a(bVar, i, i2, i3);
            return a2 != null ? a2 : this.b.a(bVar, i, i2, i3);
        }
        if (this.d != null) {
            return null;
        }
        int a3 = bVar.a();
        int b = bVar.b();
        int a4 = this.c.a();
        int b2 = this.c.b();
        if (a3 > a4 || b > b2) {
            return null;
        }
        int i4 = a3 + i3;
        int i5 = b + i3;
        int c = this.c.c();
        boolean z = b == b2 && this.c.d() + b == i2;
        boolean z2 = a3 == a4 && c + a3 == i;
        if (i4 == a4) {
            if (i5 == b2) {
                this.d = bVar;
                return this;
            }
            if (z) {
                this.d = bVar;
                return this;
            }
        }
        if (z2) {
            if (i5 == b2) {
                this.d = bVar;
                return this;
            }
            if (z) {
                this.d = bVar;
                return this;
            }
            if (i5 > b2) {
                return null;
            }
            return a(bVar, i, i2, i3, a4 - a3, b2 - i5);
        }
        if (z) {
            if (i4 == a4) {
                this.d = bVar;
                return this;
            }
            if (i4 > a4) {
                return null;
            }
            return a(bVar, i, i2, i3, a4 - i4, b2 - b);
        }
        if (i4 > a4 || i5 > b2) {
            return null;
        }
        return a(bVar, i, i2, i3, a4 - i4, b2 - i5);
    }

    private b a(org.anddev.andengine.f.c.e_.b bVar, int i, int i2, int i3, int i4, int i5) {
        c cVar = this.c;
        if (i4 >= i5) {
            this.f626a = new b(cVar.c(), cVar.d(), bVar.a() + i3, cVar.b());
            this.b = new b(cVar.c() + bVar.a() + i3, cVar.d(), cVar.a() - (bVar.a() + i3), cVar.b());
        } else {
            this.f626a = new b(cVar.c(), cVar.d(), cVar.a(), bVar.b() + i3);
            this.b = new b(cVar.c(), cVar.d() + bVar.b() + i3, cVar.a(), cVar.b() - (bVar.b() + i3));
        }
        return this.f626a.a(bVar, i, i2, i3);
    }
}

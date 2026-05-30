package android.support.v4.d;

import android.graphics.Canvas;
import android.os.Build;

/* loaded from: classes.dex */
public class a {
    private static final d b;

    /* renamed from: a, reason: collision with root package name */
    private Object f37a;

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            b = new c();
        } else {
            b = new b();
        }
    }

    public void a(int i, int i2) {
        b.a(this.f37a, i, i2);
    }

    public boolean a() {
        return b.a(this.f37a);
    }

    public void b() {
        b.b(this.f37a);
    }

    public boolean a(float f) {
        return b.a(this.f37a, f);
    }

    public boolean c() {
        return b.c(this.f37a);
    }

    public boolean a(Canvas canvas) {
        return b.a(this.f37a, canvas);
    }
}

package com.tinidream.ngage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    Bitmap f568a;
    Point b;
    Point c;
    int d;
    p e;
    n f;

    public m() {
        this.b = new Point();
        this.c = new Point();
        this.f = n.enNeverLoaded;
    }

    public m(int i, float f, float f2) {
        a(i, f, f2);
    }

    public m(int i, float f, float f2, byte b) {
        a(i, f, f2);
        this.e = new p();
    }

    private void a(int i, float f, float f2) {
        this.d = i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(nGage.getInstance().o.getResources(), i, options);
        Point point = new Point(options.outWidth, options.outHeight);
        this.b = new Point();
        this.c = new Point(Math.round(point.x * f), Math.round(point.y * f2));
        this.f = n.enNeverLoaded;
    }

    public final void a() {
        Bitmap bitmap;
        int round;
        if (this.f568a != null) {
            b();
        }
        int i = this.d;
        int i2 = this.c.x;
        int i3 = this.c.y;
        if (i == 0) {
            bitmap = null;
        } else {
            if (this.f568a == null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeResource(nGage.getInstance().o.getResources(), i, options);
                int i4 = options.outHeight;
                int i5 = options.outWidth;
                if (i4 > i3 || i5 > i2) {
                    round = Math.round(i4 / i3);
                    int round2 = Math.round(i5 / i2);
                    if (round >= round2) {
                        round = round2;
                    }
                } else {
                    round = 1;
                }
                options.inSampleSize = round;
                options.inPurgeable = true;
                options.inJustDecodeBounds = false;
                this.f568a = Bitmap.createScaledBitmap(BitmapFactory.decodeResource(nGage.getInstance().o.getResources(), i, options), i2, i3, true);
            }
            bitmap = this.f568a;
        }
        this.f568a = bitmap;
        if (this.f568a != null) {
            this.f = n.enLoaded;
        }
    }

    public final void a(int i) {
        b();
        this.d = i;
    }

    public final void a(int i, int i2) {
        this.c.set(i, i2);
    }

    public final void a(Canvas canvas) {
        if (this.f568a != null) {
            canvas.drawBitmap(this.f568a, this.b.x, this.b.y, (Paint) null);
        }
    }

    public final void a(Canvas canvas, int i, int i2, Paint paint) {
        if (this.f568a != null) {
            canvas.drawBitmap(this.f568a, i, i2, paint);
        }
    }

    public final void b() {
        if (this.f568a != null) {
            this.f568a = null;
        }
        this.f = n.enCleared;
    }

    public final void b(int i, int i2) {
        this.b.set(i, i2);
    }

    public final void b(Canvas canvas) {
        if (this.f568a != null) {
            p pVar = this.e;
            canvas.save();
            pVar.a(canvas, this.f568a, this.b.x, this.b.y, this.c.x, this.c.y);
            canvas.restore();
        }
    }

    final int c() {
        return this.b.x + (this.c.x / 2);
    }

    public final void c(Canvas canvas) {
        this.e.a(canvas, this.f568a, this.b.x, this.b.y, this.c.x, this.c.y);
    }

    final int d() {
        return this.b.y + (this.c.y / 2);
    }

    final int e() {
        return this.b.x + this.c.x;
    }

    final int f() {
        return this.b.y + this.c.y;
    }
}

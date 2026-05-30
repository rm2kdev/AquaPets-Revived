package com.tinidream.ngage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    byte f578a;
    float b;
    float c;
    public boolean d;
    boolean e;
    Paint f;
    int g;
    byte h;
    private float i;

    public p() {
        this.f578a = (byte) 0;
        this.b = 1.0f;
        this.c = 1.0f;
        this.d = false;
        this.f = new Paint();
    }

    public p(int i) {
        this.f578a = (byte) 0;
        this.b = 1.0f;
        this.c = 1.0f;
        this.d = false;
        this.f = new Paint(65);
    }

    private void a() {
        this.d = false;
        this.e = false;
    }

    public final void a(byte b, int i) {
        this.g = 0;
        if (b == 5) {
            this.b = 0.001f;
        } else if (b == 1) {
            this.b = 10.0f;
            this.i = this.b;
            this.f.setAlpha(0);
        } else if (b == 2 || b == 4) {
            this.b = 1.0f;
        }
        this.c = this.b;
        if (this.g == 0) {
            this.d = true;
        }
        this.h = b;
        this.f578a = (byte) 1;
        this.e = true;
    }

    public final void a(Canvas canvas) {
        if (this.d) {
            canvas.restore();
        }
    }

    public final void a(Canvas canvas, Bitmap bitmap, int i, int i2, int i3, int i4) {
        int i5 = (i3 / 2) + i;
        int i6 = (i4 / 2) + i2;
        if (this.h == 5) {
            if (this.f578a == 1 && this.g <= 0) {
                if (this.b < 1.1d) {
                    this.b = (float) (this.b + 0.08d + (this.b / 6.0f));
                } else {
                    this.f578a = (byte) (this.f578a + 1);
                }
                this.c = this.b;
            } else if (this.f578a == 2) {
                if (this.b > 0.83d) {
                    this.b = (float) (this.b - (0.03d + (this.b / 10.0f)));
                } else {
                    this.f578a = (byte) (this.f578a + 1);
                }
                this.c = this.b;
            } else if (this.f578a == 3) {
                if (this.b < 1.0f) {
                    this.b = (float) (this.b + 0.01d + (this.b / 15.0f));
                } else {
                    this.b = 1.0f;
                    this.f578a = (byte) 0;
                    a();
                }
                this.c = this.b;
            }
            if (this.f578a == -1) {
                if (this.b > 0.1d) {
                    this.b = (float) (this.b - (0.07d + (this.b / 4.0f)));
                } else {
                    a();
                    this.f578a = (byte) 0;
                }
                this.c = this.b;
            }
        } else if (this.h == 1) {
            if (this.f578a == 1 && this.g <= 0) {
                if (this.b > 1.0f) {
                    this.f.setAlpha((int) ((((this.i + 1.0E-4d) - this.b) * 200.0d) / this.i));
                    this.b = (float) (this.b - (0.08d + (this.b / 4.0f)));
                    this.c = this.b;
                } else {
                    this.f.setAlpha(255);
                    this.b = 1.0f;
                    a();
                    this.f578a = (byte) 0;
                    this.c = this.b;
                }
            }
        } else if (this.h == 2) {
            if (this.f578a == 1) {
                if (this.b > 0.8d) {
                    this.b = (float) (this.b - (0.08d + (this.b / 40.0f)));
                } else {
                    this.f578a = (byte) (this.f578a + 1);
                }
                this.c = this.b;
            } else if (this.f578a == 2) {
                if (this.b < 1.1d) {
                    this.b = (float) (this.b + 0.03d + (this.b / 60.0f));
                } else {
                    this.f578a = (byte) (this.f578a + 1);
                }
                this.c = this.b;
            } else if (this.f578a == 3) {
                if (this.b > 1.0f) {
                    this.b = (float) (this.b - (0.05d + (this.b / 80.0f)));
                } else {
                    this.b = 1.0f;
                    this.f578a = (byte) 0;
                    a();
                }
                this.c = this.b;
            }
        } else if (this.h == 3) {
            if (this.f578a == 1 && this.g <= 0) {
                if (this.b > 0.01d) {
                    this.b = (float) (this.b - (0.07d + (this.b / 4.0f)));
                    this.c = this.b;
                } else {
                    this.f578a = (byte) 0;
                    a();
                }
            }
            this.c = this.b;
        } else if (this.h == 4 && this.f578a == 1 && this.g <= 0) {
            if (this.b < 1.1d) {
                this.b = (float) (this.b + 0.002d + (this.b / 50.0f));
            } else {
                this.f578a = (byte) 0;
                a();
            }
        }
        canvas.translate(i5, i6);
        canvas.scale(this.b, this.c);
        canvas.translate(-i5, -i6);
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, i, i2, this.f);
        }
    }
}

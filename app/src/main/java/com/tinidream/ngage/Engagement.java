package com.tinidream.ngage;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Engagement extends View {
    final float A;
    int B;
    Paint C;
    Paint D;
    Paint E;
    Paint F;
    Paint G;
    Paint H;
    Paint I;
    Paint J;
    Paint K;
    Paint L;
    RectF M;
    RectF N;
    int O;
    final int P;
    final int Q;
    final int R;
    long S;
    int T;
    int U;
    m V;
    m W;
    m X;
    int Y;
    int Z;

    /* renamed from: a, reason: collision with root package name */
    nGage f558a;
    int aa;
    final int ab;
    final int ac;
    final int ad;
    final int ae;
    ArrayList af;
    p ag;
    boolean ah;
    final int ai;
    m aj;
    int ak;
    boolean al;
    int am;
    boolean an;
    int ao;
    RectF ap;
    private float aq;
    private float ar;
    g b;
    p c;
    l d;
    String e;
    boolean f;
    ProgressDialog g;
    int h;
    int i;
    m j;
    m k;
    m[] l;
    m m;
    m[] n;
    m o;
    m p;
    m q;
    m r;
    m s;
    m t;
    m[] u;
    m v;
    m w;
    m x;
    int y;
    int z;

    public Engagement(nGageActivity ngageactivity) {
        super(ngageactivity);
        this.e = "nGage";
        this.f = false;
        this.A = getContext().getResources().getDisplayMetrics().density;
        this.C = new Paint(65);
        this.D = new Paint(65);
        this.E = new Paint(65);
        this.F = new Paint(65);
        this.G = new Paint(65);
        this.H = new Paint(65);
        this.I = new Paint(65);
        this.J = new Paint(65);
        this.K = new Paint(65);
        this.L = new Paint(65);
        this.P = 0;
        this.Q = 1;
        this.R = 2;
        this.ab = 0;
        this.ac = 1;
        this.ad = 2;
        this.ae = 3;
        this.af = new ArrayList();
        this.ah = true;
        this.ai = 8;
        this.am = -4000;
        this.f558a = nGage.getInstance();
        this.b = this.f558a.n;
        this.d = new l(this.f558a);
    }

    private void a(int i, int i2) {
        this.ao = i;
        this.aj.b(this.n[i2].c(), this.n[i2].d() - this.aj.c.y);
        if (this.b.k == 1) {
            this.an = true;
        }
    }

    private void a(String str, String str2) {
        try {
            Intent launchIntentForPackage = this.f558a.d.getPackageManager().getLaunchIntentForPackage(str2);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
                this.f558a.d.startActivity(launchIntentForPackage);
            } else if (str.equals("amazon")) {
                this.f558a.openLink("http://www.amazon.com/gp/mas/dl/android?p=" + str2);
            } else {
                this.f558a.openLink("https://play.google.com/store/apps/details?id=" + str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int b(int i) {
        return (int) (i * this.aq);
    }

    private static int b(Paint paint, String str) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    private void b() {
        for (int i = 0; i < this.b.o.length; i++) {
            f.a(this.b.o[i].i, new WeakReference(this.u[i]), this.u[i].d, false);
        }
        this.j.a();
        this.k.a();
        this.v.a();
        this.w.a();
        this.m.a();
        for (int i2 = 0; i2 < this.b.q; i2++) {
            for (int i3 = 0; i3 < this.b.r; i3++) {
                int i4 = (this.b.r * i2) + i3;
                this.n[(this.b.r * i2) + i3].a();
                f.a(this.b.o[i2].m[i3].h, new WeakReference(this.n[i4]), this.n[i4].d, false);
            }
        }
        this.o.a();
        this.p.a();
        if (this.b.p[0].j == 1) {
            f.a(this.b.p[0].e, new WeakReference(this.q), 0, false);
        }
        this.r.a();
        this.V.a();
        this.W.f568a = this.m.f568a;
        this.s.a();
        this.t.a();
        this.aj.a();
    }

    private int c(int i) {
        return (int) (i * this.ar);
    }

    private void c() {
        this.c = new p(65);
        this.c.a((byte) 5, 0);
        this.ag = new p();
        this.B = c(74);
        this.C.setColor(-1);
        this.C.setStrokeWidth(2.0f);
        this.C.setTextAlign(Paint.Align.CENTER);
        this.C.setTextSize(d(19));
        this.C.setFlags(32);
        this.C.setAntiAlias(true);
        this.D.setColor(-65536);
        this.D.setTextAlign(Paint.Align.CENTER);
        this.D.setTextSize(d(15));
        this.D.setFlags(32);
        this.D.setAntiAlias(true);
        this.E.setColor(-16777216);
        this.E.setTextAlign(Paint.Align.CENTER);
        this.E.setTextSize(d(13));
        this.E.setFlags(32);
        this.E.setAntiAlias(true);
        this.J.setColor(-10590869);
        this.J.setTextAlign(Paint.Align.CENTER);
        this.J.setTextSize(d(13));
        this.J.setFlags(32);
        this.J.setAntiAlias(true);
        this.F.setColor(-16777216);
        this.F.setTextAlign(Paint.Align.CENTER);
        this.F.setTextSize(d(17));
        this.F.setFlags(32);
        this.F.setAntiAlias(true);
        this.G.setColor(-1);
        this.G.setTextAlign(Paint.Align.CENTER);
        this.G.setTextSize(d(17));
        this.G.setFlags(32);
        this.G.setAntiAlias(true);
        this.K.setColor(-1);
        this.K.setStyle(Paint.Style.FILL_AND_STROKE);
        this.K.setAntiAlias(true);
        this.H.setAlpha(63);
        this.I.setAlpha(127);
        this.L.setColor(1720481875);
        this.L.setStyle(Paint.Style.FILL_AND_STROKE);
        this.L.setAntiAlias(true);
        this.j = new m(R.drawable.aa_dialog_landscape_iphone, this.aq, this.ar);
        this.j.b((this.h - this.j.c.x) / 2, (this.i - this.j.c.y) / 2);
        this.V = new m(R.drawable.aa_dialog_landscape_iphone, this.aq * 0.7f, this.ar * 0.6f, (byte) 0);
        this.V.b((this.h - this.V.c.x) / 2, (this.i - this.V.c.y) / 2);
        this.W = new m(R.drawable.aa_pd_close_button, this.aq, this.ar);
        this.W.b(this.V.e() - (this.W.c.x / 2), this.V.b.y - (this.W.c.y / 3));
        float f = this.ar * 1.1f;
        float f2 = this.ar * 1.0f;
        this.X = new m(R.drawable.aa_buttons_red, f, f2, (byte) 0);
        this.X.b(this.V.c() - (this.X.c.x / 2), (this.V.f() - this.W.c.y) - c(50));
        this.z = c(130);
        int i = 4 - this.b.q;
        this.y = (i == 1 ? b(40) * i : i == 2 ? b(60) * i : 0) + b(180);
        int b = (b(40) * i) + b(30);
        this.u = new m[this.b.q];
        for (int i2 = 0; i2 < this.u.length; i2++) {
            this.u[i2] = new m(R.drawable.aa_generic_appicon, this.ar * 1.0f, this.ar * 1.0f, (byte) 0);
            this.u[i2].b(this.j.b.x + b + (this.y * i2), this.j.b.y + c(65));
        }
        int textSize = this.u[0].b.y + this.u[0].c.y + (this.z / 2) + ((int) this.E.getTextSize()) + c(17);
        int i3 = R.drawable.aa_tier_line;
        this.k = new m(i3, this.aq * 0.95f, this.ar);
        this.k.a(this.k.c.x - (i * b(20)), this.k.c.y);
        this.k.b(this.u[0].c(), textSize - (this.k.c.y / 2));
        this.t = new m(i3, this.aq * 0.95f, this.ar);
        this.t.a(this.k.c.x - this.y, this.k.c.y);
        this.t.b(this.k.e(), this.k.f());
        this.l = new m[this.b.r];
        for (int i4 = 0; i4 < this.l.length; i4++) {
            this.l[i4] = new m(R.drawable.aa_buttons_red, f, f2, (byte) 0);
            this.l[i4].b(this.j.b.x + b + (this.y * this.u.length), (this.k.d() - (this.l[0].c.y / 2)) + (this.z * i4));
        }
        this.m = new m(R.drawable.aa_pd_close_button, this.ar, this.ar);
        this.m.b((this.j.b.x + this.j.c.x) - ((this.m.c.x * 2) / 3), this.j.b.y - (this.m.c.y / 4));
        this.n = new m[this.b.r * this.b.q];
        for (int i5 = 0; i5 < this.b.q; i5++) {
            for (int i6 = 0; i6 < this.b.r; i6++) {
                int i7 = (this.b.r * i5) + i6;
                this.n[i7] = new m(R.drawable.aa_i_play, this.ar, this.ar, (byte) 0);
                this.n[i7].b((this.k.b.x - (this.n[0].c.x / 2)) + (this.y * i5), (this.k.d() - (this.n[0].c.y / 2)) + (this.z * i6));
            }
        }
        this.o = new m(R.drawable.aa_dialog_plus_badge, this.ar, this.ar);
        this.p = new m(R.drawable.aa_dialog_equals_badge, this.ar, this.ar);
        this.o.b((this.k.b.x - (this.o.c.x / 2)) + (this.y / 2), this.k.d() - (this.o.c.y / 2));
        this.q = new m();
        this.q.a(b(60), c(60));
        this.q.b(this.l[0].c() - (this.q.c.x / 2), 0);
        this.r = new m(R.drawable.aa_completed, this.ar, this.ar);
        this.x = new m(R.drawable.aa_buttons_red, f, f2);
        this.M = new RectF();
        if (this.b.d == 0) {
            this.M.set(this.j.e() - b(180), this.B + c(5), this.j.e() - b(5), r0 + c(60));
        } else {
            this.M.set(this.j.e() - b(210), this.j.b.y, this.j.e() - b(45), r0 + c(60));
            this.x.b(this.j.b.x + b + (this.y * this.u.length), (this.k.d() - (this.x.c.y / 2)) - this.z);
            this.D = this.E;
        }
        this.o.c();
        this.u[0].c();
        this.N = new RectF();
        this.N.set(this.j.b.x, this.B, this.o.c(), this.j.f());
        this.v = new m(R.drawable.aa_buttons_red, f, f2, (byte) 0);
        this.w = new m(R.drawable.aa_buttons_green, f, f2, (byte) 0);
        this.s = new m(R.drawable.aa_help_icon, this.ar, this.ar, (byte) 0);
        this.s.b(this.j.b.x + b(10), ((this.j.b.y + (this.B / 2)) - (this.s.c.y / 2)) - c(7));
        this.aj = new m(R.drawable.aa_arrow, this.ar, this.ar);
        a();
        this.ap = new RectF(this.u[0].b.x - b(50), 0.0f, this.o.b.x + ((this.b.q - 1) * this.y) + this.p.c.x + b(20), 0.0f);
    }

    private int d(int i) {
        this.f558a.d.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        double sqrt = Math.sqrt(Math.pow(r0.widthPixels / r0.xdpi, 2.0d) + Math.pow(r0.heightPixels / r0.ydpi, 2.0d));
        nGage.log("Screen inches : " + sqrt);
        return (int) (((sqrt * (i * this.A)) / 5.0d) + 0.5d);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[LOOP:0: B:9:0x0018->B:21:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x001f A[EDGE_INSN: B:22:0x001f->B:23:0x001f BREAK  A[LOOP:0: B:9:0x0018->B:21:0x0065], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d() {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tinidream.ngage.Engagement.d():void");
    }

    private void e() {
        for (int i = 0; i < this.u.length; i++) {
            this.u[i].b();
        }
        this.j.b();
        this.k.b();
        this.v.b();
        this.w.b();
        this.m.b();
        for (int i2 = 0; i2 < this.b.q; i2++) {
            for (int i3 = 0; i3 < this.b.r; i3++) {
                this.n[(this.b.r * i2) + i3].b();
            }
        }
        this.o.b();
        this.p.b();
        this.q.b();
        this.r.b();
        this.V.b();
        this.W.b();
        this.s.b();
        this.t.b();
        this.aj.b();
        this.f558a.r.removeView(this.f558a.o);
        this.f558a.d.finish();
    }

    final void a() {
        int i;
        if (this.aj != null) {
            int i2 = this.b.l;
            this.b.getClass();
            if (i2 == 0) {
                int i3 = 0;
                for (int i4 = 0; i4 < this.b.r; i4++) {
                    int i5 = 0;
                    while (i5 < this.b.q) {
                        if (this.b.o[i5].f560a == this.b.h) {
                            i = i5;
                        } else {
                            int i6 = (this.b.r * i5) + i4;
                            if (this.b.o[i5].m[i4].c == 1 && this.b.o[i5].m[i4].m != 1) {
                                a(i4, i6);
                                return;
                            }
                            i = i3;
                        }
                        i5++;
                        i3 = i;
                    }
                }
                for (int i7 = 0; i7 < this.b.r; i7++) {
                    int i8 = (this.b.r * i3) + i7;
                    if (this.b.o[i3].m[i7].c == 1 && this.b.o[i3].m[i7].m != 1) {
                        a(i7, i8);
                        return;
                    }
                }
            } else {
                for (int i9 = 0; i9 < this.b.r; i9++) {
                    for (int i10 = 0; i10 < this.b.q; i10++) {
                        int i11 = (this.b.r * i10) + i9;
                        if (this.b.o[i10].m[i9].c == 1 && this.b.o[i10].m[i9].m != 1) {
                            a(i9, i11);
                            return;
                        }
                    }
                }
            }
        }
        this.an = false;
        this.ao = -1;
    }

    final void a(int i) {
        if (i == 0) {
            l lVar = this.d;
            this.d.getClass();
            lVar.l = this.b.q + 3;
            this.d.m = this.d.l + this.b.r;
            l lVar2 = this.d;
            int i2 = (this.b.q * this.b.r) + this.b.r + this.b.q;
            this.d.getClass();
            lVar2.c = new q[i2 + 3];
            q[] qVarArr = this.d.c;
            this.d.getClass();
            qVarArr[0] = new q(this.m);
            q[] qVarArr2 = this.d.c;
            this.d.getClass();
            qVarArr2[1] = new q(0, 0, this.s.e() + b(10), this.s.f() + c(10));
            q[] qVarArr3 = this.d.c;
            this.d.getClass();
            qVarArr3[2] = new q(this.x);
            for (int i3 = 0; i3 < this.b.q; i3++) {
                q[] qVarArr4 = this.d.c;
                this.d.getClass();
                qVarArr4[i3 + 3] = new q(this.u[i3]);
            }
            for (int i4 = 0; i4 < this.b.r; i4++) {
                this.d.c[this.d.l + i4] = new q(this.l[i4]);
            }
            for (int i5 = 0; i5 < this.b.q; i5++) {
                for (int i6 = 0; i6 < this.b.r; i6++) {
                    this.d.c[this.d.m + (this.b.r * i5) + i6] = new q(this.n[(this.b.r * i5) + i6]);
                }
            }
        } else if (i == 2) {
            this.c.a((byte) 3, 0);
        } else if (i == 1) {
            this.V.e.a((byte) 5, 0);
            if (this.aa == 0 || this.aa == 1) {
                this.d.c = new q[2];
                q[] qVarArr5 = this.d.c;
                this.d.getClass();
                qVarArr5[0] = new q(this.W);
                q[] qVarArr6 = this.d.c;
                this.d.getClass();
                qVarArr6[1] = new q(this.X);
            } else {
                this.d.c = new q[1];
                q[] qVarArr7 = this.d.c;
                this.d.getClass();
                qVarArr7[0] = new q(this.W);
            }
        }
        this.O = i;
    }

    final void a(Paint paint, String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        StringBuffer stringBuffer2 = new StringBuffer();
        StringBuffer stringBuffer3 = new StringBuffer();
        this.af.clear();
        int b = b(20);
        for (int i = 0; i < stringBuffer.length(); i++) {
            if (stringBuffer.charAt(i) == '\n') {
                if (b(paint, String.valueOf(stringBuffer3.toString()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringBuffer2.toString()) >= this.V.c.x - b) {
                    this.af.add(stringBuffer3.toString());
                    stringBuffer3.delete(0, stringBuffer3.length());
                    this.af.add(stringBuffer2.toString());
                    stringBuffer2.delete(0, stringBuffer2.length());
                } else {
                    this.af.add(String.valueOf(stringBuffer3.toString()) + stringBuffer2.toString());
                    stringBuffer3.delete(0, stringBuffer3.length());
                    stringBuffer2.delete(0, stringBuffer2.length());
                }
            } else if (stringBuffer.charAt(i) == ' ') {
                if (b(paint, String.valueOf(stringBuffer3.toString()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringBuffer2.toString()) >= this.V.c.x - b) {
                    this.af.add(stringBuffer3.toString());
                    stringBuffer3.delete(0, stringBuffer3.length());
                }
                stringBuffer3.append(((Object) stringBuffer2) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                stringBuffer2.delete(0, stringBuffer2.length());
            } else {
                stringBuffer2.append(stringBuffer.charAt(i));
            }
        }
        if (b(paint, String.valueOf(stringBuffer3.toString()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + stringBuffer2.toString()) < this.V.c.x - b) {
            this.af.add(String.valueOf(stringBuffer3.toString()) + stringBuffer2.toString());
        } else {
            this.af.add(stringBuffer3.toString());
            this.af.add(stringBuffer2.toString());
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f558a.s) {
            canvas.drawText("Loading...", this.h / 2, this.i / 2, this.G);
            return;
        }
        this.T = (int) (System.currentTimeMillis() - this.S);
        this.S = System.currentTimeMillis();
        this.U += this.T;
        this.c.a(canvas, this.j.f568a, this.j.b.x, this.j.b.y, this.j.c.x, this.j.c.y);
        canvas.drawText("Play Every Day - Get Free VIP Rewards!", this.h / 2, c(60), this.C);
        if (this.b.d != 1) {
            canvas.drawRoundRect(this.M, c(10), c(10), this.H);
        }
        if (this.b.i == 0) {
            canvas.drawRoundRect(this.N, c(5), c(5), this.H);
        }
        if (this.ao != -1 && this.b.i == 1) {
            this.ap.top = (this.k.d() - (this.l[0].c.y / 2)) + (this.ao * this.z);
            this.ap.bottom = r0 + this.z;
            canvas.drawRoundRect(this.ap, c(15), c(15), this.L);
        }
        int textSize = (int) (this.M.top + this.E.getTextSize());
        canvas.drawText("Resets In", this.M.centerX(), textSize, this.E);
        int textSize2 = (int) (textSize + this.D.getTextSize());
        int i = this.f558a.n.f - (this.U / PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        int i2 = i / 86400;
        int i3 = i % 86400;
        int i4 = i3 / 3600;
        int i5 = i3 % 3600;
        int i6 = i5 / 60;
        int i7 = i5 % 60;
        canvas.drawText(i2 > 0 ? String.valueOf(i2) + "d " + i4 + "h " + i6 + "m " + i7 + "s" : String.valueOf(i4) + "h " + i6 + "m " + i7 + "s", this.M.centerX(), textSize2, this.D);
        this.s.a(canvas);
        if (this.b.d == 1) {
            this.w.a(canvas, this.x.b.x, this.x.b.y, this.c.f);
            canvas.drawText("Reset", this.x.c(), this.x.d() + (this.C.getTextSize() / 2.0f), this.C);
            canvas.drawText("Testing Mode", this.x.c(), this.x.b.y - c(5), this.E);
        }
        for (int i8 = 0; i8 < this.b.q; i8++) {
            int f = this.u[0].f() + ((int) this.E.getTextSize());
            this.u[i8].b(canvas);
            if (i8 == 0) {
                canvas.drawText("This App", this.u[i8].c(), f, this.E);
            } else {
                canvas.drawText(this.b.o[i8].c, this.u[i8].c(), f, this.E);
            }
            for (int i9 = 0; i9 < this.b.r; i9++) {
                int i10 = (this.b.r * i8) + i9;
                if (i8 == 0) {
                    if (this.b.p[i9].i == 0) {
                        this.t.a(canvas, this.k.b.x, this.k.b.y + (this.z * i9), this.c.f);
                    } else {
                        this.k.a(canvas, this.k.b.x, this.k.b.y + (this.z * i9), this.c.f);
                        canvas.drawText(String.valueOf(this.b.p[i9].f577a) + " Reward", this.l[0].c(), (this.l[0].b.y - c(5)) + (this.z * i9), this.E);
                        if (this.b.p[i9].h == 1) {
                            this.r.a(canvas, this.l[i9].c() - (this.r.c.x / 2), this.l[i9].d() - (this.r.c.y / 2), this.c.f);
                        } else {
                            this.l[i9].c(canvas);
                            int d = this.l[i9].d() - c(10);
                            if (this.b.p[i9].g == 1) {
                                this.w.a(canvas, this.l[i9].b.x, this.l[i9].b.y, this.c.f);
                                canvas.drawText("Claim " + this.b.p[i9].i, this.l[i9].c(), d, this.C);
                            } else {
                                this.v.a(canvas, this.l[i9].b.x, this.l[i9].b.y, this.c.f);
                                canvas.drawText(String.valueOf(this.b.p[i9].i) + " Free", this.l[i9].c(), d, this.C);
                            }
                            if (this.b.p[0].j == 1) {
                                this.q.a(canvas, this.q.b.x, d, this.c.f);
                            } else {
                                canvas.drawText(this.b.o[0].k, this.q.c(), d + this.J.getTextSize() + c(13), this.G);
                            }
                            this.l[i9].e.a(canvas);
                        }
                    }
                }
                canvas.drawText(this.b.o[i8].m[i9].d, this.n[i10].c(), this.n[i10].f() + this.E.getTextSize(), this.J);
                if (this.b.o[i8].m[i9].c == 0 || this.b.o[i8].m[i9].m == 1) {
                    this.r.a(canvas, this.n[i10].b.x, this.n[i10].b.y, this.c.f);
                } else {
                    this.n[i10].b(canvas);
                    if (this.b.o[i8].m[i9].g > 1) {
                        int f2 = this.n[i10].f() - c(20);
                        canvas.drawCircle(this.n[i10].e(), f2, c(25), this.K);
                        canvas.drawText(String.valueOf(this.b.o[i8].m[i9].f) + "/" + this.b.o[i8].m[i9].g, this.n[i10].e(), f2 + (this.E.getTextSize() / 2.0f), this.E);
                    }
                }
                if (i8 < this.b.q - 1) {
                    this.o.a(canvas, this.o.b.x + (this.y * i8), this.o.b.y + (this.z * i9), this.c.f);
                } else if (this.b.p[i9].i != 0) {
                    this.p.a(canvas, this.o.b.x + (this.y * i8), this.o.b.y + (this.z * i9), this.c.f);
                }
            }
        }
        if (this.an) {
            this.am += this.T;
            if (this.am > 0) {
                if (this.al) {
                    if (this.ak < c(70)) {
                        this.ak += c(4);
                    } else {
                        this.al = !this.al;
                    }
                } else if (this.ak > 0) {
                    this.ak -= c(4);
                } else {
                    this.al = !this.al;
                }
                this.aj.a(canvas, this.aj.b.x + this.ak, this.aj.b.y - this.ak, this.c.f);
                if (this.am > 4000 && !this.al) {
                    this.am = -4000;
                }
            }
        }
        this.m.a(canvas);
        if (this.O == 1) {
            canvas.drawRect(this.j.b.x, this.j.b.y, this.j.e(), this.j.f(), this.I);
            this.V.c(canvas);
            this.W.a(canvas);
            int c = this.V.b.y + c(80);
            int size = (this.af.size() <= 0 || this.af.size() > 8) ? c : (int) (c + (((8 - this.af.size()) / 2) * this.F.getTextSize()));
            for (int i11 = 0; i11 < this.af.size(); i11++) {
                canvas.drawText((String) this.af.get(i11), this.V.c(), size + (this.F.getTextSize() * i11), this.F);
            }
            if (this.aa == 0) {
                this.ag.a(canvas, this.v.f568a, this.X.b.x, this.X.b.y, this.X.c.x, this.X.c.y);
                canvas.drawText("Launch", this.X.c(), this.X.d() + (this.F.getTextSize() / 2.0f), this.G);
                this.ag.a(canvas);
            }
            this.V.e.a(canvas);
        }
        this.c.a(canvas);
        d();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (!this.f) {
            this.f558a = nGage.getInstance();
            this.g = new ProgressDialog(this.f558a.d);
            this.g.setMessage("Loading...");
            this.g.setCancelable(false);
            this.h = i;
            this.i = i2;
            this.aq = this.h / 960.0f;
            this.ar = this.i / 640.0f;
            c();
            b();
            a(0);
            this.S = System.currentTimeMillis();
            this.f = true;
        }
        nGage.log("onSizeChanged Called");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            this.d.f567a = (int) motionEvent.getX();
            this.d.b = (int) motionEvent.getY();
            this.d.f = motionEvent.getAction();
            if (motionEvent.getAction() == 0) {
                this.d.e = true;
            }
        } else if (motionEvent.getAction() == 1) {
            this.d.f567a = (int) motionEvent.getX();
            this.d.b = (int) motionEvent.getY();
            this.d.f = motionEvent.getAction();
            nGage.log("Key X: " + this.d.f567a + " Key Y: " + this.d.b);
        }
        return true;
    }
}

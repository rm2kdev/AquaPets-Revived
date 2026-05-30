package com.bionicpanda.aquapets.game;

import java.util.ArrayList;
import java.util.Random;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class q extends am {
    private static final Random aa = new Random();

    /* renamed from: a, reason: collision with root package name */
    public float f312a;
    private org.anddev.andengine.d.a.e ab;
    private boolean ac;
    private float ad;
    private boolean ae;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public boolean g;
    public float h;
    public boolean i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public boolean s;
    public int t;
    public String u;
    public ArrayList<String> v;

    public q(float f, float f2, org.anddev.andengine.f.c.d.c cVar, float f3, float f4, float f5, boolean z, float f6, float f7, float f8, float f9, float f10, boolean z2, int i, String str, boolean z3, ArrayList<String> arrayList) {
        super(f, f2, cVar, f3, f8 / 2.0f, z2);
        this.e = (1.0f + ((f3 - 1.0f) * 0.25f)) * f4;
        this.h = f5;
        this.i = z;
        this.n = f6;
        this.o = f7;
        this.p = f8;
        this.q = f9;
        this.r = f10;
        this.t = i;
        this.u = str;
        if (z3) {
            d();
        }
        this.v = new ArrayList<>(arrayList);
        a();
    }

    public void a() {
        this.f = false;
        this.g = false;
        this.s = false;
        this.ac = false;
        this.ad = 1.0f;
    }

    public void b() {
        this.g = false;
        if (this.ae) {
            this.ae = false;
            if (!this.ac) {
                e();
            }
        }
        this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.1
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                q.this.b();
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }
        };
        this.f312a = (aa.nextFloat() * (this.p - d_())) / this.q;
        if (this.i) {
            this.b = (aa.nextFloat() * ((this.o * this.h) - v())) / this.r;
        } else {
            this.b = ((aa.nextFloat() * ((this.o * (1.0f - this.h)) - v())) + (this.o * this.h)) / this.r;
        }
        c(1.0f);
    }

    public void a(float f, float f2, float f3) {
        this.g = false;
        if (this.ae) {
            this.ae = false;
            if (!this.ac) {
                e();
            }
        }
        this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.2
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                q.this.f312a = q.this.c;
                q.this.b = q.this.d;
                q.this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.2.1
                    @Override // org.anddev.andengine.g.a.f
                    public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                        q.this.b();
                    }

                    @Override // org.anddev.andengine.g.a.f
                    public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                    }
                };
                q.this.c(1.0f);
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }
        };
        float nextFloat = aa.nextFloat();
        this.f312a = (((nextFloat * 0.25f) + 0.05f) * (this.f312a - i())) + i();
        this.b = (((nextFloat * 0.25f) + 0.05f) * (this.b - j())) + j();
        if (this.i || this.h < 0.85f) {
            if (f / this.q > i() + (this.w * (f3 - this.x))) {
                this.c = ((((f - 8.0f) + (aa.nextFloat() * 16.0f)) / this.q) - d_()) - (this.w * (f3 - this.x));
            } else {
                this.c = (((f - 8.0f) + (aa.nextFloat() * 16.0f)) / this.q) - (this.w * (f3 - this.x));
            }
            this.d = ((f2 - 4.0f) + (aa.nextFloat() * 8.0f)) / this.r;
            c(1.0f);
            return;
        }
        if (f2 <= this.o * 0.85f) {
            b();
            return;
        }
        if (f / this.q > i() + (this.w * (f3 - this.x))) {
            this.c = ((((f - 8.0f) + (aa.nextFloat() * 16.0f)) / this.q) - d_()) - (this.w * (f3 - this.x));
        } else {
            this.c = (((f - 8.0f) + (aa.nextFloat() * 16.0f)) / this.q) - (this.w * (f3 - this.x));
        }
        this.d = j();
        c(1.0f);
    }

    public void b(float f) {
        this.g = true;
        if (this.ae) {
            this.ae = false;
            if (!this.ac) {
                e();
            }
        }
        this.ab = new AnonymousClass3();
        if (f < 0.0f) {
            this.k = Math.min((this.p - d_()) / this.q, i() + ((this.n * 0.375f) / this.q));
            this.f312a = (aa.nextFloat() * (this.k - i())) + i();
            this.j = Math.max(0.0f, this.f312a - ((this.n * 0.375f) / this.q));
            this.c = this.f312a - (aa.nextFloat() * (this.f312a - this.j));
        } else {
            this.j = Math.max(0.0f, i() - ((this.n * 0.375f) / this.q));
            this.f312a = i() - (aa.nextFloat() * (i() - this.j));
            this.k = Math.min((this.p - d_()) / this.q, this.f312a + ((this.n * 0.375f) / this.q));
            this.c = (aa.nextFloat() * (this.k - this.f312a)) + this.f312a;
        }
        if (!this.i && this.h >= 0.85f) {
            this.b = j();
            this.d = j();
        } else {
            float max = Math.max(-j(), -((this.o * 0.25f) / this.r));
            this.m = Math.min(((this.o * 0.25f) / this.r) + j(), (this.o - v()) / this.r);
            this.l = Math.max(j() - ((this.o * 0.25f) / this.r), 0.0f);
            this.b = max + (aa.nextFloat() * (this.m - this.l)) + j();
            float max2 = Math.max(-this.b, -((this.o * 0.25f) / this.r));
            this.m = Math.min(((this.o * 0.25f) / this.r) + this.b, (this.o - v()) / this.r);
            this.l = Math.max(this.b - ((this.o * 0.25f) / this.r), 0.0f);
            this.d = max2 + (aa.nextFloat() * (this.m - this.l)) + this.b;
        }
        c(4.0f);
    }

    /* renamed from: com.bionicpanda.aquapets.game.q$3, reason: invalid class name */
    class AnonymousClass3 implements org.anddev.andengine.d.a.e {
        AnonymousClass3() {
        }

        @Override // org.anddev.andengine.g.a.f
        public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            q.this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.3.1
                @Override // org.anddev.andengine.g.a.f
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                    q.this.f312a = q.this.c;
                    q.this.b = q.this.d;
                    q.this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.3.1.1
                        @Override // org.anddev.andengine.g.a.f
                        public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar3, org.anddev.andengine.d.b bVar3) {
                            q.this.g = false;
                            q.this.b();
                        }

                        @Override // org.anddev.andengine.g.a.f
                        public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar3, org.anddev.andengine.d.b bVar3) {
                        }
                    };
                    q.this.c(4.0f);
                }

                @Override // org.anddev.andengine.g.a.f
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                }
            };
            q.this.f312a = q.this.c;
            q.this.b = q.this.d;
            if (!q.this.f) {
                q.this.j = Math.max(0.0f, q.this.f312a - ((q.this.n * 0.375f) / q.this.q));
                q.this.c = q.this.f312a - (q.aa.nextFloat() * (q.this.f312a - q.this.j));
            } else {
                q.this.k = Math.min((q.this.p - q.this.d_()) / q.this.q, q.this.f312a + (q.this.n * 0.375f));
                q.this.c = (q.aa.nextFloat() * (q.this.k - q.this.f312a)) + q.this.f312a;
            }
            if (!q.this.i && q.this.h >= 0.85f) {
                q.this.d = q.this.j();
            } else {
                float max = Math.max(-q.this.b, -(q.this.o * 0.25f));
                q.this.m = Math.min((q.this.o * 0.25f) + q.this.b, q.this.o - q.this.v());
                q.this.l = Math.max(q.this.b - (q.this.o * 0.25f), 0.0f);
                q.this.d = max + (q.aa.nextFloat() * (q.this.m - q.this.l)) + q.this.b;
            }
            q.this.c(4.0f);
        }

        @Override // org.anddev.andengine.g.a.f
        public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
        }
    }

    public void c(float f) {
        float sqrt = ((float) Math.sqrt(Math.pow(this.f312a - i(), 2.0d) + Math.pow(this.b - j(), 2.0d))) / (this.e * f);
        if (this.f312a < i()) {
            this.f = false;
            b(this.f);
            a(new org.anddev.andengine.d.a.i(this.ab, new org.anddev.andengine.d.a.g(sqrt, i(), this.f312a, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.b, org.anddev.andengine.g.a.a.e.a())));
        } else if (this.f312a > i()) {
            this.f = true;
            b(this.f);
            a(new org.anddev.andengine.d.a.i(this.ab, new org.anddev.andengine.d.a.g(sqrt, i(), this.f312a, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.b, org.anddev.andengine.g.a.a.e.a())));
        }
    }

    public void a(float f, float f2, float f3, float f4, String str) {
        if (this.ae) {
            this.ae = false;
            if (!this.ac) {
                e();
            }
        }
        this.s = true;
        if (this.v.contains(str)) {
            this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.4
                @Override // org.anddev.andengine.g.a.f
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                    q.this.s = false;
                    q.this.c();
                }

                @Override // org.anddev.andengine.g.a.f
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                }
            };
        } else {
            this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.5
                @Override // org.anddev.andengine.g.a.f
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                    q.this.s = false;
                    q.this.b();
                }

                @Override // org.anddev.andengine.g.a.f
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                }
            };
        }
        if (f > i()) {
            this.f = true;
            b(this.f);
            com.bionicpanda.aquapets.utilities.c.a("PDURATION A " + f3, new Object[0]);
            a(new org.anddev.andengine.d.a.i(this.ab, new org.anddev.andengine.d.a.g(f3, i(), (f - (d_() * 0.75f)) + (0.2f * f4), org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(f3, j(), f2, org.anddev.andengine.g.a.a.e.a())));
            return;
        }
        this.f = false;
        b(this.f);
        com.bionicpanda.aquapets.utilities.c.a("PDURATION A " + f3, new Object[0]);
        a(new org.anddev.andengine.d.a.i(this.ab, new org.anddev.andengine.d.a.g(f3, i(), (f - (d_() * 0.25f)) + (0.8f * f4), org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(f3, j(), f2, org.anddev.andengine.g.a.a.e.a())));
    }

    public void c() {
        org.anddev.andengine.d.a.e eVar = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.6
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
                q.this.ae = false;
                if (!q.this.ac) {
                    q.this.e();
                }
                q.this.b();
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
            }
        };
        this.ab = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.q.7
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
                q.this.b();
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
            }
        };
        this.ae = true;
        this.f312a = (aa.nextFloat() * (this.p - d_())) / this.q;
        if (this.i) {
            this.b = (aa.nextFloat() * ((this.o * this.h) - v())) / this.r;
        } else {
            this.b = ((aa.nextFloat() * ((this.o * (1.0f - this.h)) - v())) + (this.o * this.h)) / this.r;
        }
        float sqrt = ((float) Math.sqrt(Math.pow(this.f312a - i(), 2.0d) + Math.pow(this.b - j(), 2.0d))) / this.e;
        if (this.f312a < i()) {
            this.f = false;
            b(this.f);
            a(new org.anddev.andengine.d.a.i(new org.anddev.andengine.d.a.a(Math.min(sqrt, 2.2f), 1.0f, 1.0f, eVar), new org.anddev.andengine.d.a.g(sqrt, i(), this.f312a, this.ab, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.b, this.ab, org.anddev.andengine.g.a.a.e.a())));
        } else if (this.f312a > i()) {
            this.f = true;
            b(this.f);
            a(new org.anddev.andengine.d.a.i(new org.anddev.andengine.d.a.a(Math.min(sqrt, 2.2f), 1.0f, 1.0f, eVar), new org.anddev.andengine.d.a.g(sqrt, i(), this.f312a, this.ab, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.b, this.ab, org.anddev.andengine.g.a.a.e.a())));
        }
    }

    public void d() {
        this.ac = true;
    }

    public void e() {
        this.ac = false;
        b(1.0f, 1.0f, 1.0f);
        g(1.0f);
    }

    public boolean f() {
        return this.ac;
    }

    @Override // org.anddev.andengine.d.a
    protected void a(GL10 gl10) {
        org.anddev.andengine.f.d.b.i(gl10);
        float f = this.L;
        if (f != 0.0f) {
            float f2 = this.M;
            float f3 = this.N;
            gl10.glTranslatef(f2, f3, 0.0f);
            gl10.glRotatef(f, 0.0f, 1.0f, 0.0f);
            gl10.glTranslatef(-f2, -f3, 0.0f);
        }
    }

    @Override // org.anddev.andengine.d.d.b, org.anddev.andengine.d.d.c
    protected void b(GL10 gl10, org.anddev.andengine.c.a.a aVar) {
        super.b(gl10, aVar);
        org.anddev.andengine.f.d.b.h(gl10);
    }

    @Override // com.bionicpanda.aquapets.game.am, org.anddev.andengine.d.a
    protected void a(float f) {
        super.a(f);
        if (this.ac || this.ae) {
            this.ad += 1.4f * f;
            this.ad %= 3.0f;
            float abs = 0.5f + Math.abs(this.ad - 1.5f);
            b(abs, abs, abs);
            g(10.0f);
        }
    }
}

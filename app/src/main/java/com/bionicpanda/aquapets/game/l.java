package com.bionicpanda.aquapets.game;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.hardware.SensorEvent;
import android.util.DisplayMetrics;
import android.widget.TextView;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public class l {
    private static final Random b = new Random();
    private static boolean bg;
    private int A;
    private int B;
    private int C;
    private float D;
    private boolean E;
    private boolean F;
    private float G;
    private float H;
    private boolean I;
    private float J;
    private float K;
    private ArrayList<Integer> L;
    private ArrayList<Integer> M;
    private ai N;
    private g O;
    private org.anddev.andengine.c.a.a.a P;
    private org.anddev.andengine.f.c.d.b Q;
    private org.anddev.andengine.f.c.d.b R;
    private org.anddev.andengine.f.c.d.b S;
    private org.anddev.andengine.d.f.a T;
    private org.anddev.andengine.d.f.a U;
    private org.anddev.andengine.d.f.a V;
    private org.anddev.andengine.f.c.d.b W;
    private org.anddev.andengine.f.c.d.b X;
    private org.anddev.andengine.f.c.d.b Y;
    private org.anddev.andengine.f.c.d.b Z;

    /* renamed from: a, reason: collision with root package name */
    public org.anddev.andengine.c.a.a f291a;
    private float[] aA;
    private float[] aB;
    private ArrayList<org.anddev.andengine.d.f.a> aC;
    private ai aD;
    private ArrayList<org.anddev.andengine.d.b> aE;
    private boolean aF;
    private w aG;
    private final WeakReference<Context> aH;
    private final WeakReference<BPApplication> aI;
    private final WeakReference<Resources> aJ;
    private float aK;
    private float aL;
    private boolean aM;
    private int aN;
    private long aO;
    private int aP;
    private int aQ;
    private int aR;
    private Map<String, Integer> aS;
    private boolean aT;
    private WeakReference<com.bionicpanda.aquapets.utilities.m> aU;
    private WeakReference<com.bionicpanda.aquapets.utilities.n> aV;
    private WeakReference<com.bionicpanda.aquapets.utilities.au> aW;
    private ax aX;
    private boolean aY;
    private boolean aZ;
    private org.anddev.andengine.f.c.d.b aa;
    private org.anddev.andengine.f.c.d.b ab;
    private org.anddev.andengine.d.f.a ac;
    private org.anddev.andengine.d.f.a ad;
    private org.anddev.andengine.d.f.a ae;
    private org.anddev.andengine.d.f.a af;
    private org.anddev.andengine.d.f.a ag;
    private e ah;
    private e ai;
    private int aj;
    private int ak;
    private int al;
    private int am;
    private float an;
    private org.anddev.andengine.f.b.a ao;
    private at ap;
    private x[] aq;
    private org.anddev.andengine.f.c.d.c ar;
    private ab as;
    private int at;
    private ArrayList<Integer> au;
    private int[] av;
    private int[] aw;
    private float[] ax;
    private float[] ay;
    private float[] az;
    private boolean ba;
    private int bb;
    private boolean bc;
    private boolean bd;
    private org.anddev.andengine.d.e.d be;
    private boolean bf;
    private int c;
    private int d;
    private float e;
    private ArrayList<m>[] f;
    private ArrayList<org.anddev.andengine.f.c.d.c> g;
    private ArrayList<q> h;
    private HashMap<String, Integer> i;
    private org.anddev.andengine.f.c.d.b j;
    private org.anddev.andengine.f.c.d.b k;
    private org.anddev.andengine.f.c.d.b l;
    private float m;
    private float n;
    private float o;
    private e p;
    private e q;
    private long r;
    private float s;
    private float t;
    private float u;
    private float v;
    private float w;
    private float x;
    private int y;
    private int z;

    public l(Context context, BPApplication bPApplication) {
        this.r = -1L;
        this.aF = false;
        this.aK = 0.0f;
        this.aL = 0.0f;
        this.aO = 0L;
        this.p = null;
        this.q = null;
        this.ai = null;
        this.ah = null;
        this.aH = new WeakReference<>(context);
        this.aI = new WeakReference<>(bPApplication);
        this.aJ = new WeakReference<>(context.getResources());
        if (this.aI.get().m() != null) {
            this.aG = this.aI.get().m();
        } else {
            this.aG = new w(this.aJ.get());
        }
        this.aS = new HashMap();
        this.aP = 0;
        this.aQ = 0;
        this.aR = 0;
        this.r = System.currentTimeMillis();
        this.ba = false;
        this.bc = false;
        this.bf = false;
        bg = false;
    }

    public l(Context context, BPApplication bPApplication, PlayerData playerData) {
        this(context, bPApplication);
        a(playerData);
    }

    public void a(boolean z) {
        this.ba = z;
    }

    public void a(PlayerData playerData) {
        this.aP = playerData.level;
        this.aQ = playerData.coins;
        this.aR = playerData.pearls;
        a(playerData.getGlowingFish());
        this.aT = playerData.dailyPearlClaim;
    }

    public void a(com.bionicpanda.aquapets.utilities.m mVar) {
        this.aU = new WeakReference<>(mVar);
    }

    public void a(com.bionicpanda.aquapets.utilities.n nVar) {
        this.aV = new WeakReference<>(nVar);
    }

    public void a(com.bionicpanda.aquapets.utilities.au auVar) {
        this.aW = new WeakReference<>(auVar);
    }

    public void a(Map<String, Integer> map) {
        this.aS = new HashMap(map);
    }

    public org.anddev.andengine.c.a a(DisplayMetrics displayMetrics) {
        org.anddev.andengine.c.c.a aVar;
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        this.I = displayMetrics.densityDpi > 320;
        this.c = i;
        this.d = i2;
        this.e = Math.max(this.c, this.d);
        if (this.d > this.c) {
            this.e *= this.d;
            this.e /= this.c;
        }
        this.f291a = new org.anddev.andengine.c.a.a((this.e / 2.0f) - (this.c / 2), 0.0f, this.c, this.d);
        if (this.d > this.c) {
            aVar = new org.anddev.andengine.c.c.a(true, org.anddev.andengine.c.c.b.PORTRAIT, new org.anddev.andengine.c.c.a.c(this.c, this.d), this.f291a);
            this.E = true;
            this.F = true;
        } else {
            aVar = new org.anddev.andengine.c.c.a(true, org.anddev.andengine.c.c.b.LANDSCAPE, new org.anddev.andengine.c.c.a.c(this.c, this.d), this.f291a);
            this.E = false;
            this.F = false;
        }
        aVar.b().b();
        return new org.anddev.andengine.c.a(aVar);
    }

    public void b(boolean z) {
        this.bf = z;
    }

    public void a(org.anddev.andengine.f.c.e eVar) {
        b(eVar);
        k();
    }

    public void a(ar arVar) {
        this.p = new e(this.B, this.C, org.anddev.andengine.f.c.f.i);
        d.a("gfx/backgrounds/");
        this.l = d.a(this.p, this.aH.get(), arVar.n);
        this.k = d.a(this.p, this.aH.get(), arVar.m);
        this.j = d.a(this.p, this.aH.get(), arVar.l);
        this.m = Integer.parseInt(arVar.o.substring(0, 2), 16) / 255.0f;
        this.n = Integer.parseInt(arVar.o.substring(2, 4), 16) / 255.0f;
        this.o = Integer.parseInt(arVar.o.substring(4, 6), 16) / 255.0f;
    }

    private void j() {
        this.ah = new e(this.aj, this.ak, org.anddev.andengine.f.c.f.f637a);
        d.a("gfx/HUD/");
        this.W = d.a(this.ah, this.aH.get(), "button_back_arrow.png");
        this.Q = d.a(this.ah, this.aH.get(), "icon_level_star.png");
        this.S = d.a(this.ah, this.aH.get(), "icon_pearl.png");
        this.R = d.a(this.ah, this.aH.get(), "icon_coin.png");
    }

    public void a() {
        j();
        this.X = d.a(this.ah, this.aH.get(), "icon_tank_shop.png");
        this.Y = d.a(this.ah, this.aH.get(), "icon_storage.png");
        this.Z = d.a(this.ah, this.aH.get(), "icon_message.png");
        this.aa = d.a(this.ah, this.aH.get(), "icon_camera.png");
        this.ab = d.a(this.ah, this.aH.get(), "icon_wallpaper.png");
    }

    public void a(ab abVar) {
        a();
        this.as = abVar;
        if (this.as != null) {
            d.a("gfx/fish_food/");
            this.ar = d.a(this.ah, this.aH.get(), this.as.m, 1, 1);
        }
    }

    public void b() {
        this.aZ = true;
    }

    public void c() {
        this.bc = false;
        this.bd = false;
        j();
        this.aa = d.a(this.ah, this.aH.get(), "icon_send_gift.png");
        this.Z = d.a(this.ah, this.aH.get(), "icon_message.png");
        if (this.aY) {
            this.ar = d.a(this.ah, this.aH.get(), "gift_chest.png", 1, 1);
        }
    }

    public void c(boolean z) {
        this.bc = z;
        this.bd = true;
        j();
        this.aa = d.a(this.ah, this.aH.get(), "icon_add_as_friend.png");
        this.Z = d.a(this.ah, this.aH.get(), "icon_message.png");
        if (this.bc) {
            this.ab = d.a(this.ah, this.aH.get(), "icon_next_tank.png");
        }
        if (this.aY) {
            this.ar = d.a(this.ah, this.aH.get(), "gift_chest.png", 1, 1);
        }
    }

    public void d() {
        Typeface a2 = BPApplication.a();
        this.ai = new e(this.al, this.am, org.anddev.andengine.f.c.f.f637a);
        this.ao = new org.anddev.andengine.f.b.a(this.ai, a2, this.y, true, -1);
    }

    public boolean b(Map<String, Integer> map) {
        v a2;
        boolean z;
        this.i = new HashMap<>(map);
        this.bb = -1;
        if (this.i.size() <= 0) {
            return false;
        }
        d.a("gfx/fish/");
        this.g = new ArrayList<>();
        this.q = new e(this.z, this.A, org.anddev.andengine.f.c.f.i);
        this.f = new ArrayList[5];
        for (int i = 0; i < 5; i++) {
            this.f[i] = new ArrayList<>();
        }
        boolean z2 = false;
        for (String str : this.i.keySet()) {
            if (this.aG != null) {
                a2 = this.aG.a(str);
            } else {
                this.aG = new w(this.aH.get().getResources());
                a2 = this.aG.a(str);
            }
            int size = this.g.size();
            if (a2 != null) {
                this.g.add(size, d.a(this.q, this.aH.get(), a2.d, 3, 1));
                this.f[a2.h].add(new m(this, a2, this.i.get(str).intValue(), size));
                z = z2;
            } else {
                if (this.bb == -1) {
                    v a3 = this.aG.a("anthias01");
                    a3.d = "silhouette.png";
                    a3.h = 0;
                    this.bb = this.f[0].size();
                    this.g.add(size, d.a(this.q, this.aH.get(), a3.d, 3, 1));
                    this.f[a3.h].add(new m(this, a3, 1, size));
                } else {
                    this.f[0].get(this.bb).a(1);
                }
                z = true;
            }
            z2 = z;
        }
        return z2;
    }

    public void a(org.anddev.andengine.f.c.e eVar, org.anddev.andengine.f.b.c cVar) {
        try {
            if (this.p != null) {
                this.p.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.p);
            }
            if (this.ah != null) {
                this.ah.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.ah);
            }
            if (this.ai != null) {
                this.ai.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.ai);
                cVar.a(this.ao);
            }
            if (this.i.size() > 0 && this.q != null) {
                this.q.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.q);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.c.a("FAILED TO LOAD TEXTURE: " + e.toString(), new Object[0]);
        }
    }

    private void k() {
        int min = Math.min(this.d, this.c);
        this.C = 512;
        this.B = 512;
        this.z = 1024;
        this.ak = 256;
        if (min >= 480) {
            this.y = 24;
            this.A = 1024;
            this.aj = 512;
            this.D = 5.0f;
            this.an = 25.0f;
            if (min >= 600) {
                this.al = 512;
                this.am = 512;
                return;
            } else {
                this.al = 256;
                this.am = 256;
                return;
            }
        }
        if (min >= 320) {
            this.y = 16;
            this.A = 512;
            this.aj = 256;
            this.D = 3.3333333f;
            this.an = 16.0f;
            this.al = 128;
            this.am = 128;
            return;
        }
        this.y = 16;
        this.A = 512;
        this.aj = 256;
        this.D = 3.3333333f;
        this.an = 15.0f;
        this.al = 128;
        this.am = 128;
        com.bionicpanda.aquapets.utilities.c.a("Attempting to load on a phone with width less than 320!", new Object[0]);
    }

    private void b(org.anddev.andengine.f.c.e eVar) {
        if (this.p != null) {
            this.p.g();
            eVar.b(this.p);
        }
        if (this.q != null) {
            this.q.g();
            eVar.b(this.q);
        }
        if (this.ai != null) {
            this.ai.g();
            eVar.b(this.ai);
        }
        if (this.ah != null) {
            this.ah.g();
            eVar.b(this.ah);
        }
        this.p = null;
        this.q = null;
        this.ai = null;
        this.ah = null;
    }

    public void a(Configuration configuration) {
        if (this.E && configuration.orientation == 2) {
            this.e = Math.max(this.c, this.d);
            if (this.F) {
                this.e *= this.c / this.d;
            }
            this.E = false;
        }
        if (!this.E && configuration.orientation == 1) {
            this.e = Math.max(this.c, this.d);
            if (this.d > this.c) {
                this.e *= this.d;
                this.e /= this.c;
            } else {
                this.e *= this.c;
                this.e /= this.d;
            }
            this.E = true;
        }
    }

    public void a(float f, float f2, float f3) {
        if (System.currentTimeMillis() - this.aO < 500 && this.as != null) {
            b(f, f2);
        } else {
            c(f, f2);
        }
        this.aK = f3;
        this.aM = false;
        this.aN = 0;
        if (this.aW.get() != null) {
            this.aW.get().c(6);
        }
    }

    private void b(float f, float f2) {
        int i;
        boolean z;
        q qVar;
        float f3;
        int i2;
        this.aO = 0L;
        float f4 = 60.0f;
        int i3 = -1;
        float f5 = Float.MAX_VALUE;
        int i4 = 0;
        while (i4 < this.h.size()) {
            q qVar2 = this.h.get(i4);
            if (!qVar2.s) {
                float sqrt = (float) Math.sqrt(Math.pow(((f - (qVar2.w * (this.f291a.h() - (this.e / 2.0f)))) / this.G) - qVar2.i(), 2.0d) + Math.pow((f2 / this.H) - qVar2.j(), 2.0d));
                if (sqrt < f5) {
                    float f6 = sqrt / (qVar2.e * 2.0f);
                    if (qVar2.i || qVar2.h < 0.85d) {
                        f5 = sqrt;
                        i2 = i4;
                        f3 = f6;
                    } else {
                        if (Math.min((this.d - (qVar2.v() / 2.0f)) / this.H, ((f2 - (qVar2.v() / 2.0f)) / this.H) + (10.0f * f6)) >= qVar2.h * (this.d / this.H)) {
                            i3 = i4;
                        }
                        f5 = sqrt;
                        i2 = i3;
                        f3 = f6;
                    }
                    i4++;
                    f4 = f3;
                    i3 = i2;
                }
            }
            f3 = f4;
            i2 = i3;
            i4++;
            f4 = f3;
            i3 = i2;
        }
        float f7 = 0.0f;
        if (i3 > -1 && i3 < this.h.size() && this.h.get(i3) != null) {
            f7 = this.h.get(i3).w;
        }
        int i5 = 0;
        while (true) {
            if (i5 >= 5) {
                i = -1;
                z = false;
                break;
            }
            float h = (f - ((this.f291a.h() - (this.e / 2.0f)) * f7)) / this.G;
            if (this.aq[i5] != null) {
                if (this.aq[i5].a()) {
                    i5++;
                } else {
                    this.aq[i5].w = f7;
                    this.aw[i5] = 1;
                    this.ax[i5] = h;
                    this.ay[i5] = f2 / this.H;
                    this.aB[i5] = f4;
                    z = true;
                    i = i5;
                    break;
                }
            } else {
                this.aq[i5] = new x(h, f2 / this.H, this.d / this.H, this.ar, f7, this.e / 2.0f, this.E);
                this.aw[i5] = 2;
                this.aB[i5] = f4;
                z = true;
                i = i5;
                break;
            }
        }
        if (i3 > -1 && i3 < this.h.size() && z && i >= 0 && (qVar = this.h.get(i3)) != null) {
            this.az[i] = (f - (qVar.w * (this.f291a.h() - (this.e / 2.0f)))) / this.G;
            this.aA[i] = Math.min((this.d - (qVar.v() / 2.0f)) / this.H, ((f2 - (qVar.v() / 2.0f)) / this.H) + (10.0f * f4));
            this.av[i] = i3;
        }
    }

    private void c(float f, float f2) {
        this.aO = System.currentTimeMillis();
        this.J = f;
        this.K = f2;
        synchronized (this.L) {
            for (int i = 0; i < this.h.size(); i++) {
                if (!this.h.get(i).s) {
                    this.L.add(Integer.valueOf(i));
                }
            }
        }
    }

    public void a(float f) {
        this.aL = f - this.aK;
        if (this.aN >= 6 || Math.abs(this.aL) > 10.0f) {
            this.aM = true;
        }
        float h = this.f291a.h() - this.aL;
        this.aK = f;
        if (h > this.e - (this.c / 2) || h < this.c / 2) {
            h = this.f291a.h();
        }
        this.f291a.a(h, this.f291a.i());
        if (Math.abs(this.aL) >= 1.0f) {
            this.aN++;
        }
    }

    public void e() {
        this.f291a.a(this.e / 2.0f, this.f291a.i());
    }

    public void a(float f, float f2, List<String> list) {
        float f3;
        int nextInt;
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.aM) {
            if (this.E) {
                f3 = this.f291a.h() - (this.e / 2.0f);
            } else {
                f3 = 0.0f;
            }
            if (this.aX != null && this.aX.b(f, f2) && this.aY) {
                int nextInt2 = b.nextInt(10) + 1;
                if (this.aV.get() != null) {
                    this.aV.get().a(nextInt2);
                    ((com.bionicpanda.aquapets.utilities.u) this.aV.get()).d();
                }
                a(this.aX.i(), this.aX.j(), nextInt2, true);
                this.aQ += nextInt2;
                this.U.a(PlayerData.csf + this.aQ);
                this.aE.add(this.aX);
                this.aY = false;
            }
            synchronized (this.M) {
                for (int i5 = 0; i5 < this.h.size(); i5++) {
                    q qVar = this.h.get(i5);
                    if (qVar.b(f - ((qVar.w * f3) * this.G), f2) && !qVar.s) {
                        if (qVar.f()) {
                            qVar.e();
                            int i6 = -1;
                            int i7 = -1;
                            int i8 = 0;
                            while (i8 < list.size()) {
                                if (this.aI.get().u().a(list.get(i8)).c > i7) {
                                    i3 = this.aI.get().u().a(list.get(i8)).c;
                                    i4 = i8;
                                } else {
                                    i3 = i7;
                                    i4 = i6;
                                }
                                i8++;
                                i6 = i4;
                                i7 = i3;
                            }
                            if (i5 == this.at) {
                                int i9 = this.aI.get().u().a(list.get(i6)).o;
                                this.aR += i9;
                                this.V.a(PlayerData.csf + this.aR);
                                ((com.bionicpanda.aquapets.utilities.z) this.aV.get()).b(i9);
                                ((com.bionicpanda.aquapets.utilities.z) this.aV.get()).a(false);
                                a(qVar.i() + (qVar.w * (this.f291a.h() - (this.e / 2.0f))) + (qVar.d_() / 2.0f), qVar.j() - 10.0f, i9, false);
                            } else {
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < list.size()) {
                                    if (this.aI.get().u().a(list.get(i10)).c <= i11 || !this.h.get(i5).v.contains(list.get(i10))) {
                                        i = i11;
                                        i2 = i12;
                                    } else {
                                        i = this.aI.get().u().a(list.get(i10)).c;
                                        i2 = i10;
                                    }
                                    i10++;
                                    i12 = i2;
                                    i11 = i;
                                }
                                if (i12 > -1) {
                                    ab a2 = this.aI.get().u().a(list.get(i12));
                                    nextInt = b.nextInt((a2.j - a2.i) + 1) + a2.i;
                                } else {
                                    ab a3 = this.aI.get().u().a(list.get(i6));
                                    nextInt = b.nextInt((a3.g - a3.f) + 1) + a3.f;
                                }
                                int i13 = nextInt * this.h.get(i5).t;
                                this.aQ += i13;
                                this.U.a(PlayerData.csf + this.aQ);
                                if (this.aV.get() != null) {
                                    this.aV.get().a(i13);
                                }
                                a(this.h.get(i5).i() + (this.h.get(i5).w * (this.f291a.h() - (this.e / 2.0f))) + (this.h.get(i5).d_() / 2.0f), this.h.get(i5).j() - 10.0f, i13, true);
                            }
                            if (this.aV.get() != null) {
                                ((com.bionicpanda.aquapets.utilities.z) this.aV.get()).a(this.h.get(i5).u);
                                ((com.bionicpanda.aquapets.utilities.z) this.aV.get()).b(true);
                            }
                            if (this.aW.get() != null) {
                                this.aW.get().c(11);
                            }
                        } else {
                            this.M.add(Integer.valueOf(i5));
                        }
                    }
                }
            }
        }
    }

    public void a(float f, float f2) {
        float f3;
        boolean z;
        boolean z2 = false;
        if (this.E) {
            f3 = this.f291a.h() - (this.e / 2.0f);
        } else {
            f3 = 0.0f;
        }
        synchronized (this.M) {
            int i = 0;
            while (i < this.h.size()) {
                if (this.h.get(i).b(f - (this.G * (this.h.get(i).w * f3)), f2)) {
                    this.M.add(Integer.valueOf(i));
                    z = true;
                } else {
                    z = z2;
                }
                i++;
                z2 = z;
            }
        }
        if (!z2) {
            c(f, f2);
        }
    }

    public void b(float f) {
        int i = this.c;
        if (this.E != this.F) {
            i = this.d;
        }
        if (this.f291a != null && this.E) {
            this.f291a.a((i / 2) + ((this.e - i) * f), this.f291a.i());
        }
    }

    private void a(float f, float f2, int i, boolean z) {
        String format;
        Resources resources = this.aJ.get();
        if (z) {
            if (i == 1) {
                format = resources.getString(R.string.basetank_add_coin);
            } else {
                format = String.format(resources.getString(R.string.basetank_add_coins), Integer.valueOf(i));
            }
        } else if (i == 1) {
            format = resources.getString(R.string.basetank_add_pearl);
        } else {
            format = String.format(resources.getString(R.string.basetank_add_pearls), Integer.valueOf(i));
        }
        org.anddev.andengine.d.f.a aVar = new org.anddev.andengine.d.f.a(f, f2, this.ao, format, org.anddev.andengine.g.e.CENTER, format.length());
        aVar.b(z ? 1.0f : 0.853f, z ? 0.843f : 0.853f, z ? 0.0f : 0.853f);
        org.anddev.andengine.d.a.d[] dVarArr = new org.anddev.andengine.d.a.d[3];
        dVarArr[0] = new org.anddev.andengine.d.a.k(3.0f, z ? 0.8f : 1.0f, z ? 1.0f : 1.2f);
        dVarArr[1] = new org.anddev.andengine.d.a.a(3.0f, 1.0f, 0.0f);
        dVarArr[2] = new org.anddev.andengine.d.a.h(3.0f, f2, f2 - 8.0f);
        org.anddev.andengine.d.a.i iVar = new org.anddev.andengine.d.a.i(dVarArr);
        iVar.a(new org.anddev.andengine.g.a.f<org.anddev.andengine.d.b>() { // from class: com.bionicpanda.aquapets.game.l.1
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                synchronized (l.this.aE) {
                    l.this.aE.add(bVar);
                }
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }
        });
        aVar.a(770, 771);
        aVar.a(iVar);
        synchronized (this.aC) {
            this.aC.add(aVar);
        }
    }

    public org.anddev.andengine.d.c.b a(int i) {
        return a(i, PlayerData.csf, 0, 0, 0);
    }

    public org.anddev.andengine.d.c.b a(int i, String str) {
        return a(i, str, 0, 0, 0);
    }

    public org.anddev.andengine.d.c.b a(int i, String str, int i2, int i3, int i4) {
        l();
        final org.anddev.andengine.d.c.b bVar = new org.anddev.andengine.d.c.b();
        bVar.e(this.G);
        bVar.f(this.H);
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.l.9
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (l.this.ba) {
                    synchronized (l.this.aE) {
                        Iterator it = l.this.aE.iterator();
                        while (it.hasNext()) {
                            l.this.aD.c((org.anddev.andengine.d.b) it.next());
                        }
                        l.this.aE.clear();
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.l.10
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (l.this.ba && l.this.aF) {
                    bVar.c(l.this.O);
                    l.this.O = null;
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.l.11
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (l.this.ba) {
                    synchronized (l.this.aC) {
                        Iterator it = l.this.aC.iterator();
                        while (it.hasNext()) {
                            l.this.aD.b((org.anddev.andengine.d.f.a) it.next());
                        }
                        l.this.aC.clear();
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.l.12
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (l.this.ba) {
                    int i5 = 0;
                    while (true) {
                        int i6 = i5;
                        if (i6 < 5) {
                            if (l.this.aB[i6] > 0.0f) {
                                if (l.this.aw[i6] == 1) {
                                    l.this.aq[i6].a_(l.this.ax[i6], l.this.ay[i6]);
                                    l.this.aq[i6].b(l.this.aB[i6]);
                                    l.this.aw[i6] = -1;
                                } else if (l.this.aw[i6] == 2) {
                                    l.this.aD.b(l.this.aq[i6]);
                                    l.this.aq[i6].b(l.this.aB[i6]);
                                    l.this.aw[i6] = -1;
                                }
                                if (l.this.av[i6] >= 0) {
                                    ((q) l.this.h.get(l.this.av[i6])).k();
                                    ((q) l.this.h.get(l.this.av[i6])).a(l.this.az[i6], l.this.aA[i6], l.this.aB[i6], l.this.ar.b(), l.this.as.f258a);
                                    ((com.bionicpanda.aquapets.utilities.z) l.this.aV.get()).b(l.this.as.f258a);
                                    l.this.av[i6] = -1;
                                }
                                l.this.aB[i6] = -1.0f;
                            }
                            i5 = i6 + 1;
                        } else {
                            return;
                        }
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.l.13
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (l.this.ba) {
                    synchronized (l.this.L) {
                        Iterator it = l.this.L.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ((q) l.this.h.get(intValue)).k();
                            ((q) l.this.h.get(intValue)).a(l.this.J, l.this.K, l.this.f291a.h());
                        }
                        l.this.L.clear();
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.l.14
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                synchronized (l.this.M) {
                    Iterator it = l.this.M.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ((q) l.this.h.get(intValue)).k();
                        ((q) l.this.h.get(intValue)).b(l.b.nextFloat() - 0.5f);
                        ((q) l.this.h.get(intValue)).a((long) (320.0f + (l.b.nextFloat() * 60.0f)));
                    }
                    l.this.M.clear();
                }
            }
        });
        m();
        n();
        bVar.a(this.aU.get());
        bVar.a((org.anddev.andengine.d.c.a.c) this.ap);
        b(i, str);
        if (this.i.size() > 0) {
            int i5 = 0;
            while (true) {
                int i6 = i5;
                if (i6 >= this.h.size()) {
                    break;
                }
                this.h.get(i6).a((long) ((60.0f * b.nextFloat()) + 320.0f));
                this.N.b(this.h.get(i6));
                i5 = i6 + 1;
            }
        }
        this.aD.b(this.O);
        if (this.aZ) {
            b(i2, i3, i4);
        }
        if (this.aY) {
            o();
        }
        bVar.b(this.N);
        bVar.b(this.aD);
        e();
        return bVar;
    }

    private void l() {
        this.r = System.currentTimeMillis();
        this.h = new ArrayList<>();
        this.O = new g();
        this.aF = false;
        if (this.I && this.E) {
            this.G = 2.0f;
            this.H = 2.0f;
        } else if (this.E) {
            this.G = 1.0f;
            this.H = 1.0f;
        } else {
            this.G = 0.75f;
            this.H = 0.75f;
        }
        if (this.E != this.F) {
            this.G *= this.c / this.d;
            this.H *= this.d / this.c;
        }
        this.aq = new x[5];
        this.aD = new ai();
        this.N = new ai();
        this.aE = new ArrayList<>();
        this.L = new ArrayList<>();
        this.M = new ArrayList<>();
        this.aC = new ArrayList<>();
        this.ax = new float[5];
        this.ay = new float[5];
        this.az = new float[5];
        this.aA = new float[5];
        this.aB = new float[5];
        this.av = new int[5];
        this.aw = new int[5];
        for (int i = 0; i < 5; i++) {
            this.av[i] = -1;
            this.aw[i] = -1;
        }
        a(this.aV.get().c_());
    }

    private void m() {
        this.ap = new at(this.m, this.n, this.o, this.e / 2.0f, this.G, this.E);
        float c = this.d - (this.k.c() * (1.0f - ((1.0f - this.H) / 2.0f)));
        float c2 = this.d - (this.l.c() * (1.0f - ((1.0f - this.H) / 2.0f)));
        au auVar = new au(0.0f, new org.anddev.andengine.d.e.d(0.0f, -(this.j.c() * ((1.0f - this.H) / 2.0f)), this.j));
        au auVar2 = new au(0.16666667f, new org.anddev.andengine.d.e.d(0.0f, c, this.k));
        au auVar3 = new au(0.33333334f, new org.anddev.andengine.d.e.d(0.0f, c2, this.l));
        auVar2.a(this.G);
        auVar3.a(this.G);
        auVar.a(this.G);
        auVar2.b(this.H);
        auVar3.b(this.H);
        auVar.b(this.H);
        this.ap.a(auVar);
        this.ap.a(auVar2);
        this.ap.a(auVar3);
        this.ap.b(3.0f);
    }

    private void n() {
        float f;
        float nextFloat;
        this.au = new ArrayList<>();
        if (this.i != null && this.i.size() > 0) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= 5) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    int i4 = i3;
                    if (i4 < this.f[i2].size()) {
                        m mVar = this.f[i2].get(i4);
                        float f2 = mVar.f308a.j;
                        boolean z = mVar.f308a.k;
                        if (f2 >= 0.85f && !z) {
                            f = 0.0f;
                        } else {
                            f = (mVar.f308a.h * 0.4f) + 1.0f;
                        }
                        int i5 = mVar.b;
                        float b2 = this.g.get(mVar.c).b();
                        float c = this.g.get(mVar.c).c();
                        int i6 = 0;
                        while (true) {
                            int i7 = i6;
                            if (i7 < i5) {
                                float nextFloat2 = ((b.nextFloat() * (this.c - (b2 / 10.0f))) + (this.e / 2.0f)) - (this.c / 2);
                                if (z) {
                                    nextFloat = b.nextFloat() * ((this.d * f2) - c);
                                } else {
                                    nextFloat = (b.nextFloat() * ((this.d * (1.0f - f2)) - c)) + (this.d * f2);
                                }
                                boolean z2 = false;
                                if (this.aS.containsKey(mVar.f308a.f326a)) {
                                    z2 = i7 < this.aS.get(mVar.f308a.f326a).intValue();
                                }
                                float f3 = this.e;
                                if (this.F && !this.E) {
                                    f3 = this.c;
                                }
                                this.h.add(new q(nextFloat2 / this.G, nextFloat / this.H, this.g.get(mVar.c).r(), f, mVar.f308a.f * this.D, f2, z, this.c, this.d, f3, this.G, this.H, this.E, mVar.f308a.s, mVar.f308a.f326a, z2, mVar.f308a.t));
                                if (z2) {
                                    com.bionicpanda.aquapets.utilities.c.a("SPAM SET GLOW!", new Object[0]);
                                    this.h.get(this.h.size() - 1).d();
                                }
                                if (this.aT && z2) {
                                    this.au.add(Integer.valueOf(this.h.size() - 1));
                                }
                                i6 = i7 + 1;
                            }
                        }
                        i3 = i4 + 1;
                    }
                }
                i = i2 + 1;
            }
            if (this.au.size() > 0) {
                this.at = this.au.get(b.nextInt(this.au.size())).intValue();
            } else {
                this.at = -1;
            }
            int i8 = 0;
            while (true) {
                int i9 = i8;
                if (i9 < this.h.size()) {
                    this.h.get(i9).b();
                    i8 = i9 + 1;
                } else {
                    return;
                }
            }
        }
    }

    private void b(int i, String str) {
        if (i != 0) {
            this.P = new org.anddev.andengine.c.a.a.a();
            p();
            switch (i) {
                case 1:
                    e(!this.aH.get().getResources().getBoolean(R.bool.is_device_kindle));
                    break;
                case 2:
                    e(false);
                    break;
                case 3:
                    a(str);
                    break;
            }
            this.f291a.a(this.P);
        }
    }

    private void e(boolean z) {
        org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d(14.0f, (this.d - this.Y.c()) - 14, this.X) { // from class: com.bionicpanda.aquapets.game.l.15
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.c.a("STORE SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.y) l.this.aU.get()).d();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d(((this.c - this.Y.b()) - 14) - 8, (this.d - this.Y.c()) - 14, this.Y) { // from class: com.bionicpanda.aquapets.game.l.16
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.c.a("STORAGE SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.y) l.this.aU.get()).e();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar3 = new org.anddev.andengine.d.e.d(14.0f, this.W.c() + 29, this.aa) { // from class: com.bionicpanda.aquapets.game.l.2
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.c.a("CAMERA SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.y) l.this.aU.get()).a(l.this.O, l.this.N);
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar4 = new org.anddev.andengine.d.e.d((this.c - this.Y.b()) / 2, dVar3.j(), this.ab) { // from class: com.bionicpanda.aquapets.game.l.3
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.c.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                Toast toast = new Toast((Context) l.this.aH.get());
                TextView textView = new TextView((Context) l.this.aH.get());
                textView.setText(((Resources) l.this.aJ.get()).getString(R.string.basetank_tap_warning));
                textView.setBackgroundColor(-9653792);
                textView.setPadding(10, 15, 10, 15);
                textView.setTextSize(18.0f);
                textView.setTextColor(-1);
                textView.setTypeface(BPApplication.a());
                toast.setView(textView);
                toast.setGravity(17, 0, 0);
                toast.setDuration(1);
                toast.show();
                ((com.bionicpanda.aquapets.utilities.y) l.this.aU.get()).f();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar5 = new org.anddev.andengine.d.e.d(((this.c - this.Y.b()) - 14) - 8, dVar3.j(), this.Z) { // from class: com.bionicpanda.aquapets.game.l.4
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.c.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.y) l.this.aU.get()).a(true, false);
                return true;
            }
        };
        Resources resources = this.aJ.get();
        this.ac = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar2.j() + dVar2.v()) - this.an, this.ao, resources.getString(R.string.basetank_storage), org.anddev.andengine.g.e.LEFT, 7);
        this.ac.a_((dVar2.i() - (this.ac.d_() / 2.0f)) + (dVar2.d_() / 2.0f), this.ac.j());
        this.ae = new org.anddev.andengine.d.f.a(dVar.i(), (dVar.j() + dVar.v()) - this.an, this.ao, resources.getString(R.string.basetank_store), org.anddev.andengine.g.e.LEFT, 5);
        this.ae.a_((dVar.i() - (this.ae.d_() / 2.0f)) + (dVar.d_() / 2.0f), this.ae.j());
        this.af = new org.anddev.andengine.d.f.a(dVar3.i(), (dVar3.j() + dVar3.v()) - this.an, this.ao, resources.getString(R.string.basetank_share), org.anddev.andengine.g.e.LEFT, 5);
        this.af.a_((dVar3.i() - (this.af.d_() / 2.0f)) + (dVar3.d_() / 2.0f), this.af.j());
        this.ad = new org.anddev.andengine.d.f.a(dVar5.i(), (dVar4.j() + dVar4.v()) - this.an, this.ao, resources.getString(R.string.basetank_message), org.anddev.andengine.g.e.LEFT, 9);
        this.ad.a_((dVar5.i() - (this.ad.d_() / 2.0f)) + (dVar4.d_() / 2.0f), this.ad.j());
        this.ag = new org.anddev.andengine.d.f.a(dVar4.i(), (dVar4.j() + dVar4.v()) - this.an, this.ao, resources.getString(R.string.basetank_wallpaper), org.anddev.andengine.g.e.LEFT, 9);
        this.ag.a_((dVar4.i() - (this.ag.d_() / 2.0f)) + (dVar4.d_() / 2.0f), this.ag.j());
        this.P.a((org.anddev.andengine.d.c.e) dVar);
        this.P.a((org.anddev.andengine.d.c.e) dVar2);
        this.P.a((org.anddev.andengine.d.c.e) dVar3);
        this.P.b((org.anddev.andengine.d.b) dVar);
        this.P.b((org.anddev.andengine.d.b) dVar2);
        this.P.b((org.anddev.andengine.d.b) dVar3);
        this.P.b((org.anddev.andengine.d.b) this.ac);
        this.P.b((org.anddev.andengine.d.b) this.ae);
        this.P.b((org.anddev.andengine.d.b) this.af);
        if (z) {
            this.P.b((org.anddev.andengine.d.b) dVar4);
            this.P.b((org.anddev.andengine.d.b) this.ag);
            this.P.a((org.anddev.andengine.d.c.e) dVar4);
        }
        this.P.a((org.anddev.andengine.d.c.e) dVar5);
        this.P.b((org.anddev.andengine.d.b) dVar5);
        this.P.b((org.anddev.andengine.d.b) this.ad);
    }

    private void a(String str) {
        String format;
        float f = 14.0f;
        Resources resources = this.aJ.get();
        if (str.length() > 16) {
            format = String.format(resources.getString(R.string.basetank_tank_label), str.substring(0, 16), "...");
        } else {
            format = String.format(resources.getString(R.string.basetank_tank_label), str, PlayerData.csf);
        }
        org.anddev.andengine.d.f.a aVar = new org.anddev.andengine.d.f.a(this.c / 2, this.U.j() + this.U.v() + 8.0f, this.ao, format, org.anddev.andengine.g.e.CENTER, 26);
        aVar.a_((this.c - aVar.d_()) - 14.0f, aVar.j());
        this.P.b((org.anddev.andengine.d.b) aVar);
        if (!this.bd || !this.bf) {
            this.be = new org.anddev.andengine.d.e.d(f, aVar.j() + aVar.v() + 8.0f, this.aa) { // from class: com.bionicpanda.aquapets.game.l.5
                @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
                public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                    com.bionicpanda.aquapets.utilities.c.a("CAMERA SPRITE TOUCHED", new Object[0]);
                    if (!l.this.bd) {
                        ((com.bionicpanda.aquapets.utilities.v) l.this.aU.get()).a_();
                        return true;
                    }
                    ((com.bionicpanda.aquapets.utilities.v) l.this.aU.get()).f();
                    l.this.P.b((org.anddev.andengine.d.c.e) l.this.be);
                    return true;
                }
            };
            this.af = new org.anddev.andengine.d.f.a(this.be.i(), (this.be.j() + this.be.v()) - this.an, this.ao, this.bd ? resources.getString(R.string.tankAddFrnd) : resources.getString(R.string.tankSendGift), org.anddev.andengine.g.e.CENTER, 20);
            this.af.a_(Math.max(0.0f, (this.be.i() - (this.af.d_() / 2.0f)) + (this.be.d_() / 2.0f)), this.af.j());
            this.P.a((org.anddev.andengine.d.c.e) this.be);
            this.P.b((org.anddev.andengine.d.b) this.be);
            this.P.b((org.anddev.andengine.d.b) this.af);
        }
        com.bionicpanda.aquapets.utilities.c.a("TANK TITLE POS = " + aVar.i() + "," + aVar.j(), new Object[0]);
        org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d((this.c - 14) - this.Z.b(), aVar.j() + aVar.v(), this.Z) { // from class: com.bionicpanda.aquapets.game.l.6
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                com.bionicpanda.aquapets.utilities.c.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.v) l.this.aU.get()).a(false, !l.this.bc);
                return true;
            }
        };
        this.ad = new org.anddev.andengine.d.f.a(dVar.i(), (dVar.j() + dVar.v()) - this.an, this.ao, resources.getString(R.string.basetank_message), org.anddev.andengine.g.e.LEFT, 9);
        this.ad.a_((dVar.i() - (this.ad.d_() / 2.0f)) + (dVar.d_() / 2.0f), this.ad.j());
        this.P.a((org.anddev.andengine.d.c.e) dVar);
        this.P.b((org.anddev.andengine.d.b) dVar);
        this.P.b((org.anddev.andengine.d.b) this.ad);
        if (this.bc) {
            org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d((this.c - this.ab.b()) / 2, aVar.v() + aVar.j(), this.ab) { // from class: com.bionicpanda.aquapets.game.l.7
                @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
                public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                    if (!l.this.bc) {
                        ((com.bionicpanda.aquapets.utilities.y) l.this.aU.get()).f();
                    } else if (!l.bg) {
                        boolean unused = l.bg = true;
                        ((com.bionicpanda.aquapets.utilities.v) l.this.aU.get()).e();
                    }
                    return true;
                }
            };
            this.ag = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar.j() + dVar.v()) - this.an, this.ao, this.bc ? resources.getString(R.string.tankNextTank) : resources.getString(R.string.tankTrading), org.anddev.andengine.g.e.LEFT, 15);
            this.ag.a_((dVar2.i() - (this.ag.d_() / 2.0f)) + (dVar2.d_() / 2.0f), this.ag.j());
            this.P.a((org.anddev.andengine.d.c.e) dVar2);
            this.P.b((org.anddev.andengine.d.b) dVar2);
            this.P.b((org.anddev.andengine.d.b) this.ag);
        }
    }

    private void b(int i, int i2, int i3) {
    }

    private void o() {
        this.aX = new ax((((b.nextFloat() * (this.c - this.ar.b())) + (this.e / 2.0f)) - (this.c / 2)) / this.G, ((b.nextFloat() * ((this.d * 0.5f) - this.ar.c())) + (this.d * 0.2f)) / this.H, this.ar, (b.nextFloat() * 20.0f) + 5.0f);
        this.aX.a();
        this.aD.b(this.aX);
    }

    private void p() {
        org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d(22.0f, 19.0f, this.W) { // from class: com.bionicpanda.aquapets.game.l.8
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2) {
                ((com.bionicpanda.aquapets.utilities.m) l.this.aU.get()).h();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d(14.0f + dVar.d_() + 10.0f, 6.0f, this.Q);
        this.T = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar2.v() / 2.0f) + 6.0f, this.ao, PlayerData.csf + (this.aP + 1), org.anddev.andengine.g.e.LEFT, 3);
        this.T.a_((dVar2.i() - (this.T.d_() / 2.0f)) + (dVar2.d_() / 2.0f), (dVar2.j() + (dVar2.v() / 2.0f)) - (this.T.v() / 2.0f));
        this.V = new org.anddev.andengine.d.f.a(0.0f, 29.5f, this.ao, PlayerData.csf + this.aR, org.anddev.andengine.g.e.LEFT, 6);
        org.anddev.andengine.d.e.d dVar3 = new org.anddev.andengine.d.e.d(((this.c - 14) - 100) - this.V.d_(), 19.0f, this.S);
        this.V.a_(dVar3.i() + dVar3.d_() + 5.0f, this.V.j());
        this.U = new org.anddev.andengine.d.f.a(0.0f, 29.5f, this.ao, PlayerData.csf + this.aQ, org.anddev.andengine.g.e.LEFT, 6);
        org.anddev.andengine.d.e.d dVar4 = new org.anddev.andengine.d.e.d(((dVar3.i() - this.U.d_()) - this.R.b()) - 15.0f, 19.0f, this.R);
        this.U.a_(dVar4.i() + dVar4.d_() + 5.0f, this.U.j());
        this.P.a((org.anddev.andengine.d.c.e) dVar);
        this.P.b((org.anddev.andengine.d.b) dVar);
        this.P.b((org.anddev.andengine.d.b) dVar2);
        this.P.b((org.anddev.andengine.d.b) dVar4);
        this.P.b((org.anddev.andengine.d.b) dVar3);
        this.P.b((org.anddev.andengine.d.b) this.T);
        this.P.b((org.anddev.andengine.d.b) this.U);
        this.P.b((org.anddev.andengine.d.b) this.V);
    }

    public void a(int i, int i2, int i3) {
        this.aP = i;
        this.aQ = i2;
        this.aR = i3;
        if (this.T != null) {
            this.T.a(PlayerData.csf + (this.aP + 1));
        }
        if (this.U != null) {
            this.U.a(PlayerData.csf + this.aQ);
        }
        if (this.V != null) {
            this.V.a(PlayerData.csf + this.aR);
        }
    }

    public void a(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 2) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.r > 100) {
                long j = currentTimeMillis - this.r;
                this.r = currentTimeMillis;
                this.s = sensorEvent.values[0];
                this.t = sensorEvent.values[1];
                this.u = sensorEvent.values[2];
                float abs = (Math.abs(((this.s - this.v) + (this.t - this.w)) + (this.u - this.x)) / j) * 10000.0f;
                if (abs > 1000.0f) {
                    com.bionicpanda.aquapets.utilities.c.a("Shaking works? Speed = " + abs, new Object[0]);
                    if (this.h != null) {
                        synchronized (this.M) {
                            for (int i = 0; i < this.h.size(); i++) {
                                if (!this.h.get(i).g) {
                                    this.M.add(Integer.valueOf(i));
                                }
                            }
                        }
                    }
                }
                this.v = this.s;
                this.w = this.t;
                this.x = this.u;
            }
        }
    }

    public void f() {
        this.aY = true;
    }

    public void g() {
        if (this.be != null) {
            this.be.a_(-100.0f, -100.0f);
        }
        if (this.af != null) {
            this.af.a_(-100.0f, -100.0f);
        }
    }
}

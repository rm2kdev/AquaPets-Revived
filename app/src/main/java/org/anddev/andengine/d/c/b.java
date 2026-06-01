package org.anddev.andengine.d.c;

import android.util.SparseArray;
import javax.microedition.khronos.opengles.GL10;
import org.anddev.andengine.g.h;

/* loaded from: classes.dex */
public class b extends org.anddev.andengine.d.a {

    /* renamed from: a, reason: collision with root package name */
    private float f607a;
    protected b b;
    private boolean d;
    private boolean e;
    private boolean f;
    private d h;
    private c i;
    protected h<e> c = new h<>(4);
    private final org.anddev.andengine.c.b_.a_.a g = new org.anddev.andengine.c.b_.a_.a();
    private org.anddev.andengine.d.c.a_.c j = new org.anddev.andengine.d.c.a_.b(0.0f, 0.0f, 0.0f);
    private boolean k = true;
    private boolean l = true;
    private boolean m = false;
    private final SparseArray<e> n = new SparseArray<>();
    private boolean o = false;
    private final SparseArray<d> p = new SparseArray<>();

    public void a(org.anddev.andengine.d.c.a_.c cVar) {
        this.j = cVar;
    }

    public void a(boolean z) {
        this.k = z;
    }

    public void a(d dVar) {
        this.h = dVar;
    }

    @Override // org.anddev.andengine.d.a
    protected void a_(GL10 gl10, org.anddev.andengine.c.a_.a aVar) {
        b bVar = this.b;
        if (bVar == null || !this.d) {
            if (this.k) {
                aVar.c(gl10);
                org.anddev.andengine.f.d.b.w(gl10);
                this.j.a(gl10, aVar);
            }
            aVar.b(gl10);
            org.anddev.andengine.f.d.b.w(gl10);
            super.a_(gl10, aVar);
        }
        if (bVar != null) {
            bVar.a(gl10, aVar);
        }
    }

    @Override // org.anddev.andengine.d.a
    protected void a(float f) {
        this.f607a += f;
        this.g.a_(f);
        b bVar = this.b;
        if (bVar == null || !this.e) {
            this.j.a_(f);
            super.a(f);
        }
        if (bVar != null) {
            bVar.a_(f);
        }
    }

    public boolean a(org.anddev.andengine.e.a.a aVar) {
        int size;
        Boolean a2;
        Boolean a3;
        SparseArray<e> sparseArray;
        e eVar;
        int e = aVar.e();
        boolean f = aVar.f();
        if (!f) {
            if (this.o && this.p.get(aVar.d()) != null) {
                switch (e) {
                    case 1:
                    case 3:
                        this.p.remove(aVar.d());
                        break;
                }
                Boolean valueOf = Boolean.valueOf(this.h.a(this, aVar));
                if (valueOf != null && valueOf.booleanValue()) {
                    return true;
                }
            }
            if (this.m && (eVar = (sparseArray = this.n).get(aVar.d())) != null) {
                float b = aVar.b();
                float c = aVar.c();
                switch (e) {
                    case 1:
                    case 3:
                        sparseArray.remove(aVar.d());
                        break;
                }
                Boolean a4 = a(aVar, b, c, eVar);
                if (a4 != null && a4.booleanValue()) {
                    return true;
                }
            }
        }
        if (this.b != null) {
            if (b(aVar)) {
                return true;
            }
            if (this.f) {
                return false;
            }
        }
        float b2 = aVar.b();
        float c2 = aVar.c();
        h<e> hVar = this.c;
        if (hVar != null && (size = hVar.size()) > 0) {
            if (this.l) {
                for (int i = 0; i < size; i++) {
                    e eVar2 = hVar.get(i);
                    if (eVar2.b(b2, c2) && (a3 = a(aVar, b2, c2, eVar2)) != null && a3.booleanValue()) {
                        if (this.m && f) {
                            this.n.put(aVar.d(), eVar2);
                        }
                        return true;
                    }
                }
            } else {
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    e eVar3 = hVar.get(i2);
                    if (eVar3.b(b2, c2) && (a2 = a(aVar, b2, c2, eVar3)) != null && a2.booleanValue()) {
                        if (this.m && f) {
                            this.n.put(aVar.d(), eVar3);
                        }
                        return true;
                    }
                }
            }
        }
        if (this.h == null) {
            return false;
        }
        Boolean valueOf2 = Boolean.valueOf(this.h.a(this, aVar));
        if (valueOf2 == null || !valueOf2.booleanValue()) {
            return false;
        }
        if (this.o && f) {
            this.p.put(aVar.d(), this.h);
        }
        return true;
    }

    private Boolean a(org.anddev.andengine.e.a.a aVar, float f, float f2, e eVar) {
        float[] e = eVar.e(f, f2);
        float f3 = e[0];
        float f4 = e[1];
        if (eVar.a(aVar, f3, f4)) {
            return Boolean.TRUE;
        }
        if (this.i != null) {
            return Boolean.valueOf(this.i.a(aVar, eVar, f3, f4));
        }
        return null;
    }

    protected boolean b(org.anddev.andengine.e.a.a aVar) {
        return this.b.a(aVar);
    }

    @Override // org.anddev.andengine.d.a, org.anddev.andengine.d.b
    public void a(org.anddev.andengine.d.b bVar) {
    }

    public void a(e eVar) {
        this.c.add(eVar);
    }

    public boolean b(e eVar) {
        return this.c.remove(eVar);
    }
}

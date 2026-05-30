package com.google.b;

import java.lang.reflect.Array;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
final class bm implements ca {

    /* renamed from: a, reason: collision with root package name */
    private final cb f525a;
    private final ce<bn<?>> b;
    private final boolean c;
    private final bk d;
    private final bv e;
    private bc f;

    bm(cb cbVar, boolean z, ce<bn<?>> ceVar, bk bkVar, bv bvVar) {
        this.f525a = cbVar;
        this.c = z;
        this.b = ceVar;
        this.d = bkVar;
        this.e = bvVar;
    }

    @Override // com.google.b.ca
    public Object b() {
        return null;
    }

    @Override // com.google.b.ca
    public void a(cc ccVar) {
        if (ccVar != null) {
            if (this.e.b(ccVar)) {
                throw new c(ccVar);
            }
            this.e.a(ccVar);
        }
    }

    @Override // com.google.b.ca
    public void b(cc ccVar) {
        if (ccVar != null) {
            this.e.a();
        }
    }

    @Override // com.google.b.ca
    public void a(Object obj) {
        a((bc) new bg());
    }

    @Override // com.google.b.ca
    public void a(Object obj, Type type) {
        a((bc) new av());
        int length = Array.getLength(obj);
        Type e = cr.a(type).e();
        for (int i = 0; i < length; i++) {
            d(new cc(Array.get(obj, i), e, false));
        }
    }

    @Override // com.google.b.ca
    public void a(an anVar, Type type, Object obj) {
        try {
            if (a(anVar, obj)) {
                if (this.c) {
                    a(anVar, (bc) bf.a());
                    return;
                }
                return;
            }
            a(anVar, new cc(b(anVar, obj), type, false));
        } catch (c e) {
            throw e.a(anVar);
        }
    }

    @Override // com.google.b.ca
    public void b(an anVar, Type type, Object obj) {
        try {
            if (a(anVar, obj)) {
                if (this.c) {
                    a(anVar, (bc) bf.a());
                    return;
                }
                return;
            }
            a(anVar, new cc(b(anVar, obj), type, false));
        } catch (c e) {
            throw e.a(anVar);
        }
    }

    @Override // com.google.b.ca
    public void b(Object obj) {
        a(obj == null ? bf.a() : new bj(obj));
    }

    private void a(an anVar, cc ccVar) {
        a(anVar, e(ccVar));
    }

    private void a(an anVar, bc bcVar) {
        this.f.s().a(this.f525a.a().a(anVar), bcVar);
    }

    private void d(cc ccVar) {
        if (ccVar.a() == null) {
            this.f.t().a(bf.a());
        } else {
            this.f.t().a(e(ccVar));
        }
    }

    private bc e(cc ccVar) {
        bz a2 = this.f525a.a(ccVar);
        bm bmVar = new bm(this.f525a, this.c, this.b, this.d, this.e);
        a2.a((ca) bmVar);
        return bmVar.a();
    }

    @Override // com.google.b.ca
    public boolean c(cc ccVar) {
        try {
            if (ccVar.a() == null) {
                if (!this.c) {
                    return true;
                }
                a((bc) bf.a());
                return true;
            }
            bc f = f(ccVar);
            if (f != null) {
                a(f);
                return true;
            }
            return false;
        } catch (c e) {
            throw e.a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private bc f(cc ccVar) {
        cd a2 = ccVar.a((ce) this.b);
        if (a2 == null) {
            return null;
        }
        bn bnVar = (bn) a2.f535a;
        cc ccVar2 = (cc) a2.b;
        a(ccVar2);
        try {
            bc a3 = bnVar.a(ccVar2.a(), ccVar2.b(), this.d);
            if (a3 == null) {
                a3 = bf.a();
            }
            return a3;
        } finally {
            b(ccVar2);
        }
    }

    @Override // com.google.b.ca
    public boolean c(an anVar, Type type, Object obj) {
        try {
            cg.b(this.f.p());
            Object a2 = anVar.a(obj);
            if (a2 == null) {
                if (!this.c) {
                    return true;
                }
                a(anVar, (bc) bf.a());
                return true;
            }
            bc f = f(new cc(a2, type, false));
            if (f == null) {
                return false;
            }
            a(anVar, f);
            return true;
        } catch (c e) {
            throw e.a(anVar);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException();
        }
    }

    private void a(bc bcVar) {
        cg.a(bcVar);
        this.f = bcVar;
    }

    private boolean a(an anVar, Object obj) {
        return b(anVar, obj) == null;
    }

    private Object b(an anVar, Object obj) {
        try {
            return anVar.a(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public bc a() {
        return this.f;
    }
}

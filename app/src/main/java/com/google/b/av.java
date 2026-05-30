package com.google.b;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class av extends bc implements Iterable<bc> {

    /* renamed from: a, reason: collision with root package name */
    private final List<bc> f509a = new ArrayList();

    public void a(bc bcVar) {
        if (bcVar == null) {
            bcVar = bf.a();
        }
        this.f509a.add(bcVar);
    }

    public int a() {
        return this.f509a.size();
    }

    @Override // java.lang.Iterable
    public Iterator<bc> iterator() {
        return this.f509a.iterator();
    }

    public bc a(int i) {
        return this.f509a.get(i);
    }

    @Override // com.google.b.bc
    public Number b() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public String c() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public double d() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public BigDecimal e() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).e();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public BigInteger f() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).f();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public float g() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).g();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public long h() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).h();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public int i() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).i();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public byte j() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).j();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public char k() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).k();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public short l() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).l();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    public boolean m() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).m();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    Object n() {
        if (this.f509a.size() == 1) {
            return this.f509a.get(0).n();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.b.bc
    protected void a(Appendable appendable, aj ajVar) {
        appendable.append('[');
        boolean z = true;
        for (bc bcVar : this.f509a) {
            if (z) {
                z = false;
            } else {
                appendable.append(',');
            }
            bcVar.a(appendable, ajVar);
        }
        appendable.append(']');
    }
}

package com.google.b;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes.dex */
public abstract class bc {

    /* renamed from: a, reason: collision with root package name */
    private static final aj f519a = new aj(false);

    protected abstract void a(Appendable appendable, aj ajVar);

    public boolean o() {
        return this instanceof av;
    }

    public boolean p() {
        return this instanceof bg;
    }

    public boolean q() {
        return this instanceof bj;
    }

    public boolean r() {
        return this instanceof bf;
    }

    public bg s() {
        if (p()) {
            return (bg) this;
        }
        throw new IllegalStateException("This is not a JSON Object.");
    }

    public av t() {
        if (o()) {
            return (av) this;
        }
        throw new IllegalStateException("This is not a JSON Array.");
    }

    public bj u() {
        if (q()) {
            return (bj) this;
        }
        throw new IllegalStateException("This is not a JSON Primitive.");
    }

    public boolean m() {
        throw new UnsupportedOperationException();
    }

    Boolean v() {
        throw new UnsupportedOperationException();
    }

    public Number b() {
        throw new UnsupportedOperationException();
    }

    public String c() {
        throw new UnsupportedOperationException();
    }

    public double d() {
        throw new UnsupportedOperationException();
    }

    public float g() {
        throw new UnsupportedOperationException();
    }

    public long h() {
        throw new UnsupportedOperationException();
    }

    public int i() {
        throw new UnsupportedOperationException();
    }

    public byte j() {
        throw new UnsupportedOperationException();
    }

    public char k() {
        throw new UnsupportedOperationException();
    }

    public BigDecimal e() {
        throw new UnsupportedOperationException();
    }

    public BigInteger f() {
        throw new UnsupportedOperationException();
    }

    public short l() {
        throw new UnsupportedOperationException();
    }

    Object n() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            a(sb, f519a);
            return sb.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

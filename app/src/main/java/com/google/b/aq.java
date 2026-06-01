package com.google.b;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class aq {

    /* renamed from: a, reason: collision with root package name */
    static final a f507a = new a();
    static final cn b = new cn(true);
    static final bw c = new bw(128, 8);
    static final ao d = new cj(new au());
    private static final ak e = a(-1.0d);
    private final ak f;
    private final ak g;
    private final ao h;
    private final bu i;
    private final ce<bn<?>> j;
    private final ce<ba<?>> k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;

    public aq() {
        this(e, e, d, new bu(d.c()), false, d.a(), d.b(), false, true, false);
    }

    aq(ak akVar, ak akVar2, ao aoVar, bu buVar, boolean z, ce<bn<?>> ceVar, ce<ba<?>> ceVar2, boolean z2, boolean z3, boolean z4) {
        this.f = akVar;
        this.g = akVar2;
        this.h = aoVar;
        this.i = buVar;
        this.l = z;
        this.j = ceVar;
        this.k = ceVar2;
        this.n = z2;
        this.m = z3;
        this.o = z4;
    }

    private cb a(ak akVar) {
        return new cb(akVar, this.h);
    }

    private static ak a(double d2) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(f507a);
        linkedList.add(b);
        linkedList.add(c);
        if (d2 != -1.0d) {
            linkedList.add(new cu(d2));
        }
        return new ai(linkedList);
    }

    public bc a(Object obj, Type type) {
        if (obj == null) {
            return bf.a();
        }
        return new bl(a(this.f), this.l, this.j).a(obj, type, true);
    }

    public String b(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(a(obj, type), stringWriter);
        return stringWriter.toString();
    }

    public void a(bc bcVar, Appendable appendable) {
        try {
            if (this.n) {
                appendable.append(")]}'\n");
            }
            com.google.b.b_.d dVar = new com.google.b.b_.d(ck.a(appendable));
            if (this.o) {
                dVar.a("  ");
            }
            a(bcVar, dVar);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void a(bc bcVar, com.google.b.b_.d dVar) {
        boolean a2 = dVar.a();
        dVar.a(true);
        boolean b2 = dVar.b();
        dVar.b(this.m);
        try {
            try {
                ck.a(bcVar, this.l, dVar);
            } catch (IOException e2) {
                throw new be(e2);
            }
        } finally {
            dVar.a(a2);
            dVar.b(b2);
        }
    }

    public <T> T a(String str, Class<T> cls) {
        return (T) ch.b(cls).cast(a(str, (Type) cls));
    }

    public <T> T a(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) a((Reader) new StringReader(str), type);
    }

    public <T> T a(Reader reader, Type type) {
        com.google.b.b_.a aVar = new com.google.b.b_.a(reader);
        T t = (T) a(aVar, type);
        a(t, aVar);
        return t;
    }

    private static void a(Object obj, com.google.b.b_.a aVar) {
        if (obj != null) {
            try {
                if (aVar.g() != com.google.b.b_.c.END_DOCUMENT) {
                    throw new be("JSON document was not fully consumed.");
                }
            } catch (com.google.b.b_.e e2) {
                throw new bo(e2);
            } catch (IOException e3) {
                throw new be(e3);
            }
        }
    }

    public <T> T a(com.google.b.b_.a aVar, Type type) {
        boolean a2 = aVar.a();
        aVar.a(true);
        try {
            return (T) a(ck.a(aVar), type);
        } finally {
            aVar.a(a2);
        }
    }

    public <T> T a(bc bcVar, Type type) {
        if (bcVar == null) {
            return null;
        }
        return (T) new ay(a(this.g), this.k, this.i).a(bcVar, type);
    }

    public String toString() {
        return "{serializeNulls:" + this.l + ",serializers:" + this.j + ",deserializers:" + this.k + ",instanceCreators:" + this.i + "}";
    }
}

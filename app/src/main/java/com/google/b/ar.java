package com.google.b;

import com.bionicpanda.aquapets.game.PlayerData;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class ar {

    /* renamed from: a, reason: collision with root package name */
    private static final as f508a = new as();
    private static final am b = new am();
    private static final al c = new al();
    private final Collection<ak> d = new HashSet();
    private double e;
    private bw f;
    private boolean g;
    private boolean h;
    private bp i;
    private ao j;
    private final ce<at<?>> k;
    private final ce<bn<?>> l;
    private final ce<ba<?>> m;
    private boolean n;
    private String o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;

    public ar() {
        this.d.add(aq.f507a);
        this.d.add(aq.b);
        this.e = -1.0d;
        this.g = true;
        this.t = false;
        this.s = true;
        this.f = aq.c;
        this.h = false;
        this.i = bp.DEFAULT;
        this.j = aq.d;
        this.k = new ce<>();
        this.l = new ce<>();
        this.m = new ce<>();
        this.n = false;
        this.p = 2;
        this.q = 2;
        this.r = false;
        this.u = false;
    }

    public ar a(double d) {
        this.e = d;
        return this;
    }

    public aq a() {
        LinkedList linkedList = new LinkedList(this.d);
        LinkedList linkedList2 = new LinkedList(this.d);
        linkedList.add(this.f);
        linkedList2.add(this.f);
        if (!this.g) {
            linkedList.add(f508a);
            linkedList2.add(f508a);
        }
        if (this.e != -1.0d) {
            linkedList.add(new cu(this.e));
            linkedList2.add(new cu(this.e));
        }
        if (this.h) {
            linkedList.add(b);
            linkedList2.add(c);
        }
        ai aiVar = new ai(linkedList);
        ai aiVar2 = new ai(linkedList2);
        ce<bn<?>> b2 = this.l.b();
        ce<ba<?>> b3 = this.m.b();
        a(this.o, this.p, this.q, b2, b3);
        b2.a(d.a(this.r, this.i));
        b3.a(d.b());
        ce<at<?>> b4 = this.k.b();
        b4.a(d.c());
        b2.a();
        b3.a();
        this.k.a();
        return new aq(aiVar, aiVar2, this.j, new bu(b4), this.n, b2, b3, this.u, this.s, this.t);
    }

    private static void a(String str, int i, int i2, ce<bn<?>> ceVar, ce<ba<?>> ceVar2) {
        k kVar = null;
        if (str != null && !PlayerData.csf.equals(str.trim())) {
            kVar = new k(str);
        } else if (i != 2 && i2 != 2) {
            kVar = new k(i, i2);
        }
        if (kVar != null) {
            if (!ceVar.b((Type) Date.class)) {
                ceVar.a((Type) Date.class, (Class) kVar);
            }
            if (!ceVar2.b((Type) Date.class)) {
                ceVar2.a((Type) Date.class, (Class) kVar);
            }
        }
    }
}

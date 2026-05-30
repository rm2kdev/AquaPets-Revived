package com.google.b;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.SortedSet;
import java.util.UUID;

/* loaded from: classes.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final k f548a = new k();
    private static final l b = new l();
    private static final m c = new m();
    private static final n d = new n();
    private static final q e = new q();
    private static final ag f = new ag();
    private static final af g = new af();
    private static final ah h = new ah();
    private static final w i = new w();
    private static final j j = new j();
    private static final z k = new z();
    private static final e l = new e();
    private static final f m = new f();
    private static final g n = new g();
    private static final h o = new h();
    private static final i p = new i();
    private static final o q = new o();
    private static final r r = new r();
    private static final v s = new v();
    private static final x t = new x();
    private static final aa u = new aa();
    private static final ac v = new ac();
    private static final ad w = new ad();
    private static final ab x = new ab();
    private static final ae y = new ae();
    private static final u z = new u();
    private static final t A = new t();
    private static final ce<bn<?>> B = d();
    private static final ce<ba<?>> C = e();
    private static final ce<at<?>> D = f();

    private static ce<bn<?>> d() {
        ce<bn<?>> ceVar = new ce<>();
        ceVar.a(Enum.class, (Class<?>) e);
        ceVar.a((Type) URL.class, (Class) f);
        ceVar.a((Type) URI.class, (Class) g);
        ceVar.a((Type) UUID.class, (Class) h);
        ceVar.a((Type) Locale.class, (Class) i);
        ceVar.a(Collection.class, (Class<?>) j);
        ceVar.a(Map.class, (Class<?>) k);
        ceVar.a((Type) Date.class, (Class) f548a);
        ceVar.a((Type) java.sql.Date.class, (Class) b);
        ceVar.a((Type) Timestamp.class, (Class) f548a);
        ceVar.a((Type) Time.class, (Class) c);
        ceVar.a((Type) Calendar.class, (Class) A);
        ceVar.a((Type) GregorianCalendar.class, (Class) A);
        ceVar.a((Type) BigDecimal.class, (Class) l);
        ceVar.a((Type) BigInteger.class, (Class) m);
        ceVar.a((Type) Boolean.class, (Class) n);
        ceVar.a((Type) Boolean.TYPE, (Class) n);
        ceVar.a((Type) Byte.class, (Class) o);
        ceVar.a((Type) Byte.TYPE, (Class) o);
        ceVar.a((Type) Character.class, (Class) p);
        ceVar.a((Type) Character.TYPE, (Class) p);
        ceVar.a((Type) Integer.class, (Class) s);
        ceVar.a((Type) Integer.TYPE, (Class) s);
        ceVar.a((Type) Number.class, (Class) u);
        ceVar.a((Type) Short.class, (Class) v);
        ceVar.a((Type) Short.TYPE, (Class) v);
        ceVar.a((Type) String.class, (Class) w);
        ceVar.a();
        return ceVar;
    }

    private static ce<ba<?>> e() {
        ce<ba<?>> ceVar = new ce<>();
        ceVar.a(Enum.class, (Class<?>) a(e));
        ceVar.a((Type) URL.class, (Class) a(f));
        ceVar.a((Type) URI.class, (Class) a(g));
        ceVar.a((Type) UUID.class, (Class) a(h));
        ceVar.a((Type) Locale.class, (Class) a(i));
        ceVar.a(Collection.class, (Class<?>) a(j));
        ceVar.a(Map.class, (Class<?>) a(k));
        ceVar.a((Type) Date.class, (Class) a(f548a));
        ceVar.a((Type) java.sql.Date.class, (Class) a(b));
        ceVar.a((Type) Timestamp.class, (Class) a(d));
        ceVar.a((Type) Time.class, (Class) a(c));
        ceVar.a((Type) Calendar.class, (Class) A);
        ceVar.a((Type) GregorianCalendar.class, (Class) A);
        ceVar.a((Type) BigDecimal.class, (Class) a(l));
        ceVar.a((Type) BigInteger.class, (Class) a(m));
        ceVar.a((Type) Boolean.class, (Class) a(n));
        ceVar.a((Type) Boolean.TYPE, (Class) a(n));
        ceVar.a((Type) Byte.class, (Class) a(o));
        ceVar.a((Type) Byte.TYPE, (Class) a(o));
        ceVar.a((Type) Character.class, (Class) a(p));
        ceVar.a((Type) Character.TYPE, (Class) a(p));
        ceVar.a((Type) Double.class, (Class) a(q));
        ceVar.a((Type) Double.TYPE, (Class) a(q));
        ceVar.a((Type) Float.class, (Class) a(r));
        ceVar.a((Type) Float.TYPE, (Class) a(r));
        ceVar.a((Type) Integer.class, (Class) a(s));
        ceVar.a((Type) Integer.TYPE, (Class) a(s));
        ceVar.a((Type) Long.class, (Class) a(t));
        ceVar.a((Type) Long.TYPE, (Class) a(t));
        ceVar.a((Type) Number.class, (Class) a(u));
        ceVar.a((Type) Short.class, (Class) a(v));
        ceVar.a((Type) Short.TYPE, (Class) a(v));
        ceVar.a((Type) String.class, (Class) a(w));
        ceVar.a();
        return ceVar;
    }

    private static ce<at<?>> f() {
        ce<at<?>> ceVar = new ce<>();
        ceVar.a(Map.class, (Class<?>) k);
        ceVar.a(Collection.class, (Class<?>) j);
        ceVar.a(Set.class, (Class<?>) z);
        ceVar.a(SortedSet.class, (Class<?>) y);
        ceVar.a((Type) Properties.class, (Class) x);
        ceVar.a();
        return ceVar;
    }

    private static ba<?> a(ba<?> baVar) {
        return new bb(baVar);
    }

    static ce<bn<?>> a() {
        return a(false, bp.DEFAULT);
    }

    static ce<bn<?>> a(boolean z2, bp bpVar) {
        ce<bn<?>> ceVar = new ce<>();
        p pVar = new p(z2);
        ceVar.b(Double.class, pVar);
        ceVar.b(Double.TYPE, pVar);
        s sVar = new s(z2);
        ceVar.b(Float.class, sVar);
        ceVar.b(Float.TYPE, sVar);
        y yVar = new y(bpVar);
        ceVar.b(Long.class, yVar);
        ceVar.b(Long.TYPE, yVar);
        ceVar.a(B);
        return ceVar;
    }

    static ce<ba<?>> b() {
        return C;
    }

    static ce<at<?>> c() {
        return D;
    }
}

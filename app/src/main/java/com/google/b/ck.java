package com.google.b;

import com.facebook.android.R;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
final class ck {
    static bc a(com.google.b.b_.a aVar) {
        boolean z = true;
        try {
            aVar.g();
            z = false;
            return b(aVar);
        } catch (com.google.b.b_.e e) {
            throw new bo(e);
        } catch (EOFException e2) {
            if (z) {
                return bf.a();
            }
            throw new be(e2);
        } catch (IOException e3) {
            throw new be(e3);
        } catch (NumberFormatException e4) {
            throw new bo(e4);
        }
    }

    /* renamed from: com.google.b.ck$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f540a = new int[com.google.b.b_.c.values().length];

        static {
            try {
                f540a[com.google.b.b_.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f540a[com.google.b.b_.c.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f540a[com.google.b.b_.c.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f540a[com.google.b.b_.c.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                f540a[com.google.b.b_.c.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                f540a[com.google.b.b_.c.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                f540a[com.google.b.b_.c.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                f540a[com.google.b.b_.c.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                f540a[com.google.b.b_.c.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                f540a[com.google.b.b_.c.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    private static bc b(com.google.b.b_.a aVar) {
        switch (AnonymousClass1.f540a[aVar.g().ordinal()]) {
            case 1:
                return new bj(aVar.i());
            case 2:
                return new bj(bj.a(aVar.i()));
            case 3:
                return new bj(Boolean.valueOf(aVar.j()));
            case 4:
                aVar.k();
                return bf.a();
            case 5:
                av avVar = new av();
                aVar.b();
                while (aVar.f()) {
                    avVar.a(b(aVar));
                }
                aVar.c();
                return avVar;
            case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                bg bgVar = new bg();
                aVar.d();
                while (aVar.f()) {
                    bgVar.a(aVar.h(), b(aVar));
                }
                aVar.e();
                return bgVar;
            default:
                throw new IllegalArgumentException();
        }
    }

    static void a(bc bcVar, boolean z, com.google.b.b_.d dVar) {
        if (bcVar == null || bcVar.r()) {
            if (z) {
                dVar.g();
                return;
            }
            return;
        }
        if (bcVar.q()) {
            bj u = bcVar.u();
            if (u.w()) {
                dVar.a(u.b());
                return;
            } else if (u.a()) {
                dVar.c(u.m());
                return;
            } else {
                dVar.c(u.c());
                return;
            }
        }
        if (bcVar.o()) {
            dVar.c();
            Iterator<bc> it = bcVar.t().iterator();
            while (it.hasNext()) {
                bc next = it.next();
                if (next.r()) {
                    dVar.g();
                } else {
                    a(next, z, dVar);
                }
            }
            dVar.d();
            return;
        }
        if (bcVar.p()) {
            dVar.e();
            for (Map.Entry<String, bc> entry : bcVar.s().a()) {
                bc value = entry.getValue();
                if (z || !value.r()) {
                    dVar.b(entry.getKey());
                    a(value, z, dVar);
                }
            }
            dVar.f();
            return;
        }
        throw new IllegalArgumentException("Couldn't write " + bcVar.getClass());
    }

    static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new cl(appendable, null);
    }
}

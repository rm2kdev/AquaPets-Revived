package org.anddev.andengine.f.c.c_;

import org.anddev.andengine.f.b.d;

/* loaded from: classes.dex */
public class a extends org.anddev.andengine.f.a_.a {
    public a(int i, int i2, boolean z) {
        super(i, i2, z);
    }

    public synchronized void a(org.anddev.andengine.f.b.a aVar, String[] strArr) {
        org.anddev.andengine.f.d.a b = b();
        b.a(0);
        for (String str : strArr) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                d a2 = aVar.a(str.charAt(i));
                float f = a2.d;
                float f2 = a2.e;
                float f3 = a2.f + f;
                float f4 = a2.g + f2;
                b.a(f);
                b.a(f2);
                b.a(f);
                b.a(f4);
                b.a(f3);
                b.a(f4);
                b.a(f3);
                b.a(f4);
                b.a(f3);
                b.a(f2);
                b.a(f);
                b.a(f2);
            }
        }
        b.a(0);
        d();
    }
}

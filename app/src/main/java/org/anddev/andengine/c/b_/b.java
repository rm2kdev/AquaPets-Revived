package org.anddev.andengine.c.b_;

import org.anddev.andengine.g.h;

/* loaded from: classes.dex */
public class b extends h<a> implements a {
    public b() {
    }

    public b(int i) {
        super(i);
    }

    @Override // org.anddev.andengine.c.b_.a
    public void a_(float f) {
        for (int size = size() - 1; size >= 0; size--) {
            ((a) get(size)).a_(f);
        }
    }
}

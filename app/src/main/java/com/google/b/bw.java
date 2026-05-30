package com.google.b;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
final class bw implements ak {

    /* renamed from: a, reason: collision with root package name */
    private final Collection<Integer> f530a = new HashSet();

    public bw(int... iArr) {
        if (iArr != null) {
            for (int i : iArr) {
                this.f530a.add(Integer.valueOf(i));
            }
        }
    }

    @Override // com.google.b.ak
    public boolean a(an anVar) {
        Iterator<Integer> it = this.f530a.iterator();
        while (it.hasNext()) {
            if (anVar.a(it.next().intValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.b.ak
    public boolean a(Class<?> cls) {
        return false;
    }
}

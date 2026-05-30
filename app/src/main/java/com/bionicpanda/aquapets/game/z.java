package com.bionicpanda.aquapets.game;

import java.util.Comparator;

/* loaded from: classes.dex */
public class z implements Comparator<v> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(v vVar, v vVar2) {
        if (vVar.a() < vVar2.a()) {
            return 1;
        }
        if (vVar.a() > vVar2.a()) {
            return -1;
        }
        return vVar.b.compareToIgnoreCase(vVar2.b);
    }
}

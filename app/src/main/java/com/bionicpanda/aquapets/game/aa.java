package com.bionicpanda.aquapets.game;

import java.util.Comparator;

/* loaded from: classes.dex */
public class aa implements Comparator<v> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(v vVar, v vVar2) {
        return vVar2.b.compareToIgnoreCase(vVar.b);
    }
}

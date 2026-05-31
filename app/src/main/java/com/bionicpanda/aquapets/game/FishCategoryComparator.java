package com.bionicpanda.aquapets.game;

import java.util.Comparator;

/* loaded from: classes.dex */
public class FishCategoryComparator implements Comparator<FishDefinition> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(FishDefinition vVar, FishDefinition vVar2) {
        return vVar2.name.compareToIgnoreCase(vVar.name);
    }
}

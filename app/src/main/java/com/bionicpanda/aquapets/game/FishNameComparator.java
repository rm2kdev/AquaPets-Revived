package com.bionicpanda.aquapets.game;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import java.util.Comparator;

/* loaded from: classes.dex */
public class PlatformUtil.IS_HONEYCOMB_OR_NEWER implements Comparator<FishDefinition> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(FishDefinition vVar, FishDefinition vVar2) {
        if (vVar.getRarityBaseValue() < vVar2.getRarityBaseValue()) {
            return 1;
        }
        if (vVar.getRarityBaseValue() > vVar2.getRarityBaseValue()) {
            return -1;
        }
        return vVar.name.compareToIgnoreCase(vVar2.name);
    }
}

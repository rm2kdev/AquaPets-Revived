package com.tinidream.OpenUDID;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
final class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f556a;

    private b(a aVar) {
        this.f556a = aVar;
    }

    /* synthetic */ b(a aVar, byte b) {
        this(aVar);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        map = this.f556a.c;
        int intValue = ((Integer) map.get(obj)).intValue();
        map2 = this.f556a.c;
        if (intValue < ((Integer) map2.get(obj2)).intValue()) {
            return 1;
        }
        map3 = this.f556a.c;
        Object obj3 = map3.get(obj);
        map4 = this.f556a.c;
        return obj3 == map4.get(obj2) ? 0 : -1;
    }
}

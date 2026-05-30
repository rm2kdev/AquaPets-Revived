package org.OpenUDID;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f587a;

    private b(a aVar) {
        this.f587a = aVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Map map;
        Map map2;
        Map map3;
        Map map4;
        map = this.f587a.c;
        int intValue = ((Integer) map.get(obj)).intValue();
        map2 = this.f587a.c;
        if (intValue >= ((Integer) map2.get(obj2)).intValue()) {
            map3 = this.f587a.c;
            Object obj3 = map3.get(obj);
            map4 = this.f587a.c;
            if (obj3 == map4.get(obj2)) {
                return 0;
            }
            return -1;
        }
        return 1;
    }
}

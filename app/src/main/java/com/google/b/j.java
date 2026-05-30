package com.google.b;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
class j implements at<Collection>, ba<Collection>, bn<Collection> {
    private j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.reflect.Type] */
    @Override // com.google.b.bn
    public bc a(Collection collection, Type type, bk bkVar) {
        if (collection == null) {
            return bf.a();
        }
        av avVar = new av();
        Class<?> cls = null;
        if (type instanceof ParameterizedType) {
            cls = new cq(type).a();
        }
        for (Object obj : collection) {
            if (obj == null) {
                avVar.a(bf.a());
            } else {
                avVar.a(bkVar.a(obj, (cls == null || cls == Object.class) ? obj.getClass() : cls));
            }
        }
        return avVar;
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Collection b(bc bcVar, Type type, ax axVar) {
        if (bcVar.r()) {
            return null;
        }
        Collection a2 = a(type, axVar);
        Type a3 = new cq(type).a();
        Iterator<bc> it = bcVar.t().iterator();
        while (it.hasNext()) {
            bc next = it.next();
            if (next == null || next.r()) {
                a2.add(null);
            } else {
                a2.add(axVar.a(next, a3));
            }
        }
        return a2;
    }

    private Collection a(Type type, ax axVar) {
        return (Collection) ((ay) axVar).a().a(type);
    }

    @Override // com.google.b.at
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Collection b(Type type) {
        return new LinkedList();
    }
}

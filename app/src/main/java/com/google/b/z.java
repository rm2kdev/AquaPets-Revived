package com.google.b;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
class z implements at<Map>, ba<Map>, bn<Map> {
    z() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.reflect.Type] */
    @Override // com.google.b.bn
    public bc a(Map map, Type type, bk bkVar) {
        Class<?> cls;
        bc a2;
        bg bgVar = new bg();
        if (!(type instanceof ParameterizedType)) {
            cls = null;
        } else {
            cls = new cs(type).b();
        }
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value == null) {
                a2 = bf.a();
            } else {
                a2 = bkVar.a(value, cls == null ? value.getClass() : cls);
            }
            bgVar.a(String.valueOf(entry.getKey()), a2);
        }
        return bgVar;
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map b(bc bcVar, Type type, ax axVar) {
        Map a2 = a(type, axVar);
        cs csVar = new cs(type);
        for (Map.Entry<String, bc> entry : bcVar.s().a()) {
            a2.put(axVar.a(new bj(entry.getKey()), csVar.a()), axVar.a(entry.getValue(), csVar.b()));
        }
        return a2;
    }

    private Map a(Type type, ax axVar) {
        return (Map) ((ay) axVar).a().a(type);
    }

    @Override // com.google.b.at
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map b(Type type) {
        return new LinkedHashMap();
    }

    public String toString() {
        return z.class.getSimpleName();
    }
}

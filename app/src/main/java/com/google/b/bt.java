package com.google.b;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class bt<K, V> extends LinkedHashMap<K, V> implements b<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private final int f527a;

    bt(int i) {
        super(i, 0.7f, true);
        this.f527a = i;
    }

    @Override // com.google.b.b
    public void a(K k, V v) {
        put(k, v);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
    }

    @Override // com.google.b.b
    public V a(K k) {
        return get(k);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public int size() {
        return super.size();
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.f527a;
    }
}

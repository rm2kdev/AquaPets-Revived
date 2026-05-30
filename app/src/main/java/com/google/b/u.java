package com.google.b;

import java.lang.reflect.Type;
import java.util.HashSet;

/* loaded from: classes.dex */
class u implements at<HashSet<?>> {
    private u() {
    }

    @Override // com.google.b.at
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HashSet<?> b(Type type) {
        return new HashSet<>();
    }

    public String toString() {
        return u.class.getSimpleName();
    }
}

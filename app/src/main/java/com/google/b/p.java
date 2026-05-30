package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class p implements bn<Double> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f552a;

    p(boolean z) {
        this.f552a = z;
    }

    @Override // com.google.b.bn
    public bc a(Double d, Type type, bk bkVar) {
        if (!this.f552a && (Double.isNaN(d.doubleValue()) || Double.isInfinite(d.doubleValue()))) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialDoubleValues() method.");
        }
        return new bj((Number) d);
    }
}

package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class s implements bn<Float> {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f553a;

    s(boolean z) {
        this.f553a = z;
    }

    @Override // com.google.b.bn
    public bc a(Float f, Type type, bk bkVar) {
        if (!this.f553a && (Float.isNaN(f.floatValue()) || Float.isInfinite(f.floatValue()))) {
            throw new IllegalArgumentException(f + " is not a valid float value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
        return new bj((Number) f);
    }
}

package com.google.ads.util;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class x<T> extends u<WeakReference<T>> {
    final /* synthetic */ t d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(t tVar, String str, T t) {
        super(tVar, str, new WeakReference(t));
        this.d = tVar;
    }

    public T a() {
        return (T) ((WeakReference) this.f497a).get();
    }

    @Override // com.google.ads.util.u
    public String toString() {
        return this.d.toString() + "." + this.b + " = " + a() + " (?)";
    }
}

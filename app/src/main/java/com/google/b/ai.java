package com.google.b;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
final class ai implements ak {

    /* renamed from: a, reason: collision with root package name */
    private final Collection<ak> f503a;

    public ai(Collection<ak> collection) {
        cg.a(collection);
        this.f503a = collection;
    }

    @Override // com.google.b.ak
    public boolean a(an anVar) {
        Iterator<ak> it = this.f503a.iterator();
        while (it.hasNext()) {
            if (it.next().a(anVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.b.ak
    public boolean a(Class<?> cls) {
        Iterator<ak> it = this.f503a.iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }
}

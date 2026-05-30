package com.google.b;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collection;

/* loaded from: classes.dex */
abstract class ci implements ao {
    protected abstract String a(String str, Type type, Collection<Annotation> collection);

    ci() {
    }

    @Override // com.google.b.ao
    public final String a(an anVar) {
        cg.a(anVar);
        return a(anVar.a(), anVar.b(), anVar.d());
    }
}

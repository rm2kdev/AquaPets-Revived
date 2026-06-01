package com.google.b;

/* loaded from: classes.dex */
final class cu implements ak {

    /* renamed from: a, reason: collision with root package name */
    private final double f547a;

    public cu(double d) {
        cg.a(d >= 0.0d);
        this.f547a = d;
    }

    @Override // com.google.b.ak
    public boolean a(an anVar) {
        return !a((com.google.b.a_.c) anVar.a(com.google.b.a_.c.class), (com.google.b.a_.d) anVar.a(com.google.b.a_.d.class));
    }

    @Override // com.google.b.ak
    public boolean a(Class<?> cls) {
        return !a((com.google.b.a_.c) cls.getAnnotation(com.google.b.a_.c.class), (com.google.b.a_.d) cls.getAnnotation(com.google.b.a_.d.class));
    }

    private boolean a(com.google.b.a_.c cVar, com.google.b.a_.d dVar) {
        return a(cVar) && a(dVar);
    }

    private boolean a(com.google.b.a_.c cVar) {
        return cVar == null || cVar.a() <= this.f547a;
    }

    private boolean a(com.google.b.a_.d dVar) {
        return dVar == null || dVar.a() > this.f547a;
    }
}

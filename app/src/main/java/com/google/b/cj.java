package com.google.b;

/* loaded from: classes.dex */
final class cj implements ao {

    /* renamed from: a, reason: collision with root package name */
    private static final bd f539a = new bd();
    private final ao b;

    public cj(ao aoVar) {
        this.b = aoVar;
    }

    @Override // com.google.b.ao
    public String a(an anVar) {
        cg.a(anVar);
        com.google.b.a_.b bVar = (com.google.b.a_.b) anVar.a(com.google.b.a_.b.class);
        return bVar == null ? this.b.a(anVar) : f539a.a(bVar.a());
    }
}

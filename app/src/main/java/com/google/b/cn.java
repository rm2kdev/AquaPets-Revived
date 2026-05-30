package com.google.b;

/* loaded from: classes.dex */
class cn implements ak {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f543a;

    cn(boolean z) {
        this.f543a = z;
    }

    @Override // com.google.b.ak
    public boolean a(Class<?> cls) {
        return false;
    }

    @Override // com.google.b.ak
    public boolean a(an anVar) {
        return this.f543a && anVar.e();
    }
}

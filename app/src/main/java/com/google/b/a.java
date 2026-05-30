package com.google.b;

/* loaded from: classes.dex */
final class a implements ak {
    a() {
    }

    @Override // com.google.b.ak
    public boolean a(an anVar) {
        return b(anVar.c());
    }

    @Override // com.google.b.ak
    public boolean a(Class<?> cls) {
        return b(cls);
    }

    private boolean b(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }
}

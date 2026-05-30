package com.google.b;

/* loaded from: classes.dex */
class as implements ak {
    as() {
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
        return cls.isMemberClass() && !c(cls);
    }

    private boolean c(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }
}

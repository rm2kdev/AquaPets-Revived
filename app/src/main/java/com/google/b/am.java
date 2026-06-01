package com.google.b;

/* loaded from: classes.dex */
final class am implements ak {
    am() {
    }

    @Override // com.google.b.ak
    public boolean a(Class<?> cls) {
        return false;
    }

    @Override // com.google.b.ak
    public boolean a(an anVar) {
        com.google.b.a_.a aVar = (com.google.b.a_.a) anVar.a(com.google.b.a_.a.class);
        if (aVar == null) {
            return true;
        }
        return !aVar.a();
    }
}

package com.google.b;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
class i implements ba<Character>, bn<Character> {
    private i() {
    }

    @Override // com.google.b.bn
    public bc a(Character ch, Type type, bk bkVar) {
        return new bj(ch);
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Character b(bc bcVar, Type type, ax axVar) {
        return Character.valueOf(bcVar.k());
    }

    public String toString() {
        return i.class.getSimpleName();
    }
}

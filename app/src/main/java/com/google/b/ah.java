package com.google.b;

import java.lang.reflect.Type;
import java.util.UUID;

/* loaded from: classes.dex */
class ah implements ba<UUID>, bn<UUID> {
    private ah() {
    }

    @Override // com.google.b.bn
    public bc a(UUID uuid, Type type, bk bkVar) {
        return new bj(uuid.toString());
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UUID b(bc bcVar, Type type, ax axVar) {
        return UUID.fromString(bcVar.c());
    }

    public String toString() {
        return ah.class.getSimpleName();
    }
}

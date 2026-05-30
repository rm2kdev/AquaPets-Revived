package com.google.b;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
class n implements ba<Timestamp> {
    n() {
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Timestamp b(bc bcVar, Type type, ax axVar) {
        return new Timestamp(((Date) axVar.a(bcVar, Date.class)).getTime());
    }
}

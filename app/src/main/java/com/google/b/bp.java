package com.google.b;

/* loaded from: classes.dex */
public enum bp {
    DEFAULT(new bq()),
    STRING(new bs());

    private final br c;

    bp(br brVar) {
        this.c = brVar;
    }

    public bc a(Long l) {
        return this.c.a(l);
    }
}

package com.google.b;

import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes.dex */
class ag implements ba<URL>, bn<URL> {
    private ag() {
    }

    @Override // com.google.b.bn
    public bc a(URL url, Type type, bk bkVar) {
        return new bj(url.toExternalForm());
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public URL b(bc bcVar, Type type, ax axVar) {
        try {
            return new URL(bcVar.c());
        } catch (MalformedURLException e) {
            throw new bo(e);
        }
    }

    public String toString() {
        return ag.class.getSimpleName();
    }
}

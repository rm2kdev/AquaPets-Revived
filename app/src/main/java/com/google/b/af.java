package com.google.b;

import java.lang.reflect.Type;
import java.net.URI;
import java.net.URISyntaxException;

/* loaded from: classes.dex */
class af implements ba<URI>, bn<URI> {
    private af() {
    }

    @Override // com.google.b.bn
    public bc a(URI uri, Type type, bk bkVar) {
        return new bj(uri.toASCIIString());
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public URI b(bc bcVar, Type type, ax axVar) {
        try {
            return new URI(bcVar.c());
        } catch (URISyntaxException e) {
            throw new bo(e);
        }
    }

    public String toString() {
        return af.class.getSimpleName();
    }
}

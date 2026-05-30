package com.google.b;

import java.lang.reflect.Type;
import java.util.Locale;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
class w implements ba<Locale>, bn<Locale> {
    private w() {
    }

    @Override // com.google.b.bn
    public bc a(Locale locale, Type type, bk bkVar) {
        return new bj(locale.toString());
    }

    @Override // com.google.b.ba
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Locale b(bc bcVar, Type type, ax axVar) {
        StringTokenizer stringTokenizer = new StringTokenizer(bcVar.c(), "_");
        String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
        if (nextToken2 == null && nextToken3 == null) {
            return new Locale(nextToken);
        }
        if (nextToken3 == null) {
            return new Locale(nextToken, nextToken2);
        }
        return new Locale(nextToken, nextToken2, nextToken3);
    }

    public String toString() {
        return w.class.getSimpleName();
    }
}

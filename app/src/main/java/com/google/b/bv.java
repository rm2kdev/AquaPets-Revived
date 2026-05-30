package com.google.b;

import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes.dex */
final class bv {

    /* renamed from: a, reason: collision with root package name */
    private final Stack<cc> f529a = new Stack<>();

    bv() {
    }

    public cc a(cc ccVar) {
        cg.a(ccVar);
        return this.f529a.push(ccVar);
    }

    public cc a() {
        return this.f529a.pop();
    }

    public boolean b(cc ccVar) {
        if (ccVar == null) {
            return false;
        }
        Iterator<cc> it = this.f529a.iterator();
        while (it.hasNext()) {
            cc next = it.next();
            if (next.a() == ccVar.a() && next.f534a.equals(ccVar.f534a)) {
                return true;
            }
        }
        return false;
    }
}

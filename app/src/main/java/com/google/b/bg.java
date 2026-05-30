package com.google.b;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class bg extends bc {

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, bc> f522a = new LinkedHashMap();

    public void a(String str, bc bcVar) {
        cg.a(str);
        if (bcVar == null) {
            bcVar = bf.a();
        }
        this.f522a.put(str, bcVar);
    }

    public void a(String str, Number number) {
        a(str, a(number));
    }

    private bc a(Object obj) {
        return obj == null ? bf.a() : new bj(obj);
    }

    public Set<Map.Entry<String, bc>> a() {
        return this.f522a.entrySet();
    }

    public bc a(String str) {
        if (!this.f522a.containsKey(str)) {
            return null;
        }
        bc bcVar = this.f522a.get(str);
        return bcVar == null ? bf.a() : bcVar;
    }

    @Override // com.google.b.bc
    protected void a(Appendable appendable, aj ajVar) {
        boolean z;
        appendable.append('{');
        boolean z2 = true;
        for (Map.Entry<String, bc> entry : this.f522a.entrySet()) {
            if (z2) {
                z = false;
            } else {
                appendable.append(',');
                z = z2;
            }
            appendable.append('\"');
            appendable.append(ajVar.a(entry.getKey()));
            appendable.append("\":");
            entry.getValue().a(appendable, ajVar);
            z2 = z;
        }
        appendable.append('}');
    }
}

package com.google.b;

/* loaded from: classes.dex */
final class c extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final Object f532a;

    c(Object obj) {
        super("circular reference error");
        this.f532a = obj;
    }

    public IllegalStateException a(an anVar) {
        StringBuilder sb = new StringBuilder(getMessage());
        if (anVar != null) {
            sb.append("\n  ").append("Offending field: ").append(anVar.a() + "\n");
        }
        if (this.f532a != null) {
            sb.append("\n  ").append("Offending object: ").append(this.f532a);
        }
        return new IllegalStateException(sb.toString(), this);
    }
}

package com.google.b;

/* loaded from: classes.dex */
final class cd<FIRST, SECOND> {

    /* renamed from: a, reason: collision with root package name */
    final FIRST f535a;
    final SECOND b;

    cd(FIRST first, SECOND second) {
        this.f535a = first;
        this.b = second;
    }

    public int hashCode() {
        return ((this.f535a != null ? this.f535a.hashCode() : 0) * 17) + ((this.b != null ? this.b.hashCode() : 0) * 17);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof cd)) {
            return false;
        }
        cd cdVar = (cd) obj;
        return a(this.f535a, cdVar.f535a) && a(this.b, cdVar.b);
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public String toString() {
        return String.format("{%s,%s}", this.f535a, this.b);
    }
}

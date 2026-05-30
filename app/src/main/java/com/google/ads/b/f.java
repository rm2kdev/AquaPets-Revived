package com.google.ads.b;

/* loaded from: classes.dex */
public final class f extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f423a;

    public f(String str, boolean z) {
        super(str);
        this.f423a = z;
    }

    public f(String str, boolean z, Throwable th) {
        super(str, th);
        this.f423a = z;
    }

    public void a(String str) {
        com.google.ads.util.g.b(c(str));
        com.google.ads.util.g.a((String) null, this);
    }

    public void b(String str) {
        String c = c(str);
        if (!this.f423a) {
            this = null;
        }
        throw new RuntimeException(c, this);
    }

    public String c(String str) {
        if (this.f423a) {
            return str + ": " + getMessage();
        }
        return str;
    }
}

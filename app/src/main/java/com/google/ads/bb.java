package com.google.ads;

import java.util.List;

/* loaded from: classes.dex */
public class bb {

    /* renamed from: a, reason: collision with root package name */
    private final String f450a;
    private final String b;
    private final String c;
    private final List<String> d;
    private final List<String> e;
    private final List<String> f;

    public bb(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3) {
        com.google.ads.util.e.a(str2);
        if (str != null) {
            com.google.ads.util.e.a(str);
        }
        com.google.ads.util.e.a(str3);
        this.f450a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = list3;
    }

    public String a() {
        return this.f450a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public List<String> d() {
        return this.d;
    }
}

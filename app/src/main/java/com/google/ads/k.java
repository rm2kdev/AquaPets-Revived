package com.google.ads;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final String f472a;
    private final String b;
    private final List<String> c;
    private final List<String> d;
    private final HashMap<String, String> e;

    public k(String str, String str2, List<String> list, List<String> list2, HashMap<String, String> hashMap) {
        com.google.ads.util.e.a(str2);
        if (str != null) {
            com.google.ads.util.e.a(str);
        }
        this.f472a = str;
        this.b = str2;
        this.c = list;
        this.e = hashMap;
        this.d = list2;
    }

    public String a() {
        return this.f472a;
    }

    public String b() {
        return this.b;
    }

    public List<String> c() {
        return this.c;
    }

    public List<String> d() {
        return this.d;
    }

    public HashMap<String, String> e() {
        return this.e;
    }
}

package com.bionicpanda.aquapets.game;

import java.util.Comparator;

/* loaded from: classes.dex */
public class n implements Comparable<n>, Comparator<n> {

    /* renamed from: a, reason: collision with root package name */
    private String f309a;
    private Long b;
    private String c;
    private String d;
    private String e;

    public n(String str, Long l, String str2, String str3, String str4) {
        d(str);
        a(l);
        a(str2);
        b(str3);
        a(l);
        c(str4);
    }

    public n(Long l, String str, String str2, String str3) {
        a(l);
        a(str);
        b(str2);
        a(l);
        c(str3);
    }

    public String a() {
        return this.c;
    }

    public void a(String str) {
        this.c = str;
    }

    public String b() {
        return this.d;
    }

    public void b(String str) {
        this.d = str;
    }

    public Long c() {
        return this.b;
    }

    public void a(Long l) {
        this.b = l;
    }

    public String d() {
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }

    public String e() {
        return this.f309a;
    }

    public void d(String str) {
        this.f309a = str;
    }

    public String toString() {
        return "postedDate: " + this.b.toString() + " | body: " + this.c + " | owner: " + this.d;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(n nVar) {
        return this.b.compareTo(nVar.b);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f309a.equalsIgnoreCase(((n) obj).e());
        }
        return false;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(n nVar, n nVar2) {
        return this.b.compareTo(nVar2.b);
    }
}

package com.bionicpanda.aquapets.game;

import java.util.Comparator;

/* loaded from: classes.dex */
public class TankWallComment implements Comparable<TankWallComment>, Comparator<TankWallComment> {

    /* renamed from: a, reason: collision with root package name */
    private String uuid;
    private Long b;
    private String c;
    private String d;
    private String e;

    public TankWallComment(String str, Long l, String str2, String str3, String str4) {
        d(str);
        a(l);
        a(str2);
        b(str3);
        a(l);
        c(str4);
    }

    public TankWallComment(Long l, String str, String str2, String str3) {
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
        return this.uuid;
    }

    public void d(String str) {
        this.uuid = str;
    }

    public String toString() {
        return "postedDate: " + this.b.toString() + " | body: " + this.c + " | owner: " + this.d;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(TankWallComment other) {
        return this.b.compareTo(other.b);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof TankWallComment) {
            return this.uuid.equalsIgnoreCase(((TankWallComment) obj).e());
        }
        return false;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(TankWallComment left, TankWallComment right) {
        return left.b.compareTo(right.b);
    }
}

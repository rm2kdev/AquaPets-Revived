package com.bionicpanda.aquapets.game;

import java.util.Comparator;

/* loaded from: classes.dex */
public class FriendProfile implements Comparable<FriendProfile>, Comparator<FriendProfile> {

    /* renamed from: a, reason: collision with root package name */
    private String f260a;
    private String b;
    private String c;
    private String d;
    private Long e;
    private boolean f;
    private String g;

    public String a() {
        return this.f260a;
    }

    public void a(String str) {
        this.f260a = str;
    }

    public String b() {
        return this.b;
    }

    public void b(String str) {
        this.b = str;
    }

    public String c() {
        return this.c;
    }

    public void c(String str) {
        this.c = str;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(FriendProfile adVar) {
        Integer num;
        int i;
        try {
            num = Integer.valueOf(Integer.parseInt(this.b));
        } catch (NumberFormatException e) {
            this.b = "1";
            num = 1;
        }
        try {
            i = Integer.valueOf(Integer.parseInt(adVar.b));
        } catch (NumberFormatException e2) {
            i = 1;
            adVar.b = "1";
        }
        return num.compareTo(i);
    }

    public String d() {
        return this.d;
    }

    public void d(String str) {
        this.d = str;
    }

    public String toString() {
        return "username: " + this.f260a + ", level: " + this.b + ", icon: " + this.c + ", fbID: " + this.d + ", lastChanged: " + this.e;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof FriendProfile) {
            return this.f260a.equalsIgnoreCase(((FriendProfile) obj).a());
        }
        return false;
    }

    public Long e() {
        return Long.valueOf(this.e == null ? 0L : this.e.longValue());
    }

    public void a(Long l) {
        this.e = l;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(FriendProfile friendProfileVar, FriendProfile adVar2) {
        return 0;
    }

    public boolean f() {
        return this.f;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public String g() {
        return this.g;
    }

    public void e(String str) {
        this.g = str;
    }
}

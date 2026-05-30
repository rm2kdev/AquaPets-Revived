package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class o implements Comparable<o> {

    /* renamed from: a, reason: collision with root package name */
    private String f310a;
    private String b;
    private String c;
    private String d;
    private boolean e;
    private boolean f;

    public o(String str, String str2, String str3, String str4, boolean z) {
        this.f310a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public String a() {
        return this.f310a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(o oVar) {
        return this.b.compareToIgnoreCase(oVar.b);
    }

    public String toString() {
        return "ID: " + this.f310a + " -- name: " + this.b + " -- phone number: " + this.c + " -- email: " + this.d + "-- facebook:" + this.e;
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    public void a(boolean z) {
        this.f = z;
    }
}

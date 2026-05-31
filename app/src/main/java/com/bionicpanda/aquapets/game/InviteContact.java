package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class InviteContact implements Comparable<InviteContact> {

    /* renamed from: a, reason: collision with root package name */
    private String contactId;
    private String b;
    private String c;
    private String d;
    private boolean e;
    private boolean f;

    public InviteContact(String str, String str2, String str3, String str4, boolean z) {
        this.contactId = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public String a() {
        return this.contactId;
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
    public int compareTo(InviteContact other) {
        return this.b.compareToIgnoreCase(other.b);
    }

    public String toString() {
        return "ID: " + this.contactId + " -- name: " + this.b + " -- phone number: " + this.c + " -- email: " + this.d + "-- facebook:" + this.e;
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

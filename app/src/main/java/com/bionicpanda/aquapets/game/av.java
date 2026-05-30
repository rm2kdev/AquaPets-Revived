package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class av implements Cloneable, Comparable<av> {

    /* renamed from: a, reason: collision with root package name */
    public String f277a;
    public String b;
    public String c;
    public String d;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(av avVar) {
        return this.f277a.compareToIgnoreCase(avVar.f277a);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public av clone() {
        av avVar = new av();
        avVar.f277a = this.f277a;
        avVar.b = this.b;
        avVar.c = this.c;
        avVar.d = this.d;
        return avVar;
    }
}

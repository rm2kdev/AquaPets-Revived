package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class DailyTipDefinition implements Cloneable, Comparable<DailyTipDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public String id;
    public String b;
    public String c;
    public String d;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(DailyTipDefinition other) {
        return this.id.compareToIgnoreCase(other.id);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DailyTipDefinition clone() {
        DailyTipDefinition clone = new DailyTipDefinition();
        clone.id = this.id;
        clone.b = this.b;
        clone.c = this.c;
        clone.d = this.d;
        return clone;
    }
}

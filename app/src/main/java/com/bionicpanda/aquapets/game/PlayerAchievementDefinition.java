package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class PlayerAchievementDefinition implements Cloneable, Comparable<PlayerAchievementDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public String id;
    public String b;
    public String c;
    public int d;
    public int e;
    public String f;
    public String g;
    public int h;
    public String i;
    public int j;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(PlayerAchievementDefinition other) {
        if (this.j < other.j) {
            return -1;
        }
        if (this.j > other.j) {
            return 1;
        }
        return 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PlayerAchievementDefinition clone() {
        PlayerAchievementDefinition clone = new PlayerAchievementDefinition();
        clone.id = this.id;
        clone.b = this.b;
        clone.c = this.c;
        clone.d = this.d;
        clone.e = this.e;
        clone.f = this.f;
        clone.g = this.g;
        clone.h = this.h;
        clone.i = this.i;
        return clone;
    }
}

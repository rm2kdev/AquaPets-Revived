package com.bionicpanda.aquapets.game;

import java.util.HashMap;

/* loaded from: classes.dex */
public class CategoryAchievementDefinition implements Cloneable, Comparable<CategoryAchievementDefinition> {

    /* renamed from: a, reason: collision with root package name */
    public String id;
    public String b;
    public String c;
    public int d;
    public int e;
    public String f;
    public int g;
    public String h;
    public String i;
    public int j;
    public String k;
    public int sortOrder;
    public String m;
    public HashMap<String, CategoryFishRequirement> fishRequirements = new HashMap<>();

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(CategoryAchievementDefinition other) {
        if (this.sortOrder < other.sortOrder) {
            return -1;
        }
        if (this.sortOrder > other.sortOrder) {
            return 1;
        }
        return 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CategoryAchievementDefinition clone() {
        CategoryAchievementDefinition clone = new CategoryAchievementDefinition();
        clone.id = this.id;
        clone.b = this.b;
        clone.c = this.c;
        clone.g = this.g;
        clone.f = this.f;
        clone.d = this.d;
        clone.e = this.e;
        clone.h = this.h;
        clone.i = this.i;
        clone.j = this.j;
        clone.k = this.k;
        clone.m = this.m;
        clone.fishRequirements = this.fishRequirements;
        return clone;
    }
}

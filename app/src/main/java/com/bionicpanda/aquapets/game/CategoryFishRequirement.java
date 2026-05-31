package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class CategoryFishRequirement implements Cloneable, Comparable<CategoryFishRequirement> {

    /* renamed from: a, reason: collision with root package name */
    public String fishId;
    public int b;

    public CategoryFishRequirement(String str) {
        this.fishId = str;
    }

    public String toString() {
        return "FishCategoryListReference [ID=" + this.fishId + ", count=" + this.b + "]";
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(CategoryFishRequirement other) {
        return 0;
    }
}

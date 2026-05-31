package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
class TankFishSlot {

    /* renamed from: a, reason: collision with root package name */
    FishDefinition fishDefinition;
    int count;
    int textureRegionIndex;
    final /* synthetic */ TankSceneController tankSceneController;

    TankFishSlot(TankSceneController lVar, FishDefinition vVar, int i, int i2) {
        this.tankSceneController = lVar;
        this.fishDefinition = vVar;
        this.count = i;
        this.textureRegionIndex = i2;
    }

    public void addCount(int i) {
        this.count += i;
    }
}

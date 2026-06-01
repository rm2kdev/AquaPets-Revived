package com.bionicpanda.aquapets.game;

/* loaded from: classes.dex */
public class FishFoodSprite extends org.anddev.andengine.d.e.a {

    private float pulsePhase;
    private float floatDistance;
    private org.anddev.andengine.d.a_.e onFloatDownFinished;
    private org.anddev.andengine.d.a_.e onFloatUpFinished;

    public FishFoodSprite(float f, float f2, org.anddev.andengine.f.c.d_.c fishingMinigameVar, float f3) {
        super(f, f2, cVar);
        this.pulsePhase = 0.0f;
        this.floatDistance = f3;
    }

    public void startBobbingCycle() {
        this.onFloatDownFinished = new org.anddev.andengine.d.a_.e() { // from class: com.bionicpanda.aquapets.game.FishFoodSprite.1
            @Override // org.anddev.andengine.g.a_.f
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void b(org.anddev.andengine.g.a_.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }

            @Override // org.anddev.andengine.g.a_.f
            /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void a(org.anddev.andengine.g.a_.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("BWAAAAAAAAAAAAAAAAAAAAA FLOAT DOWN IS FINISHED", new Object[0]);
                FishFoodSprite.this.animateFloatUp();
            }
        };
        this.onFloatUpFinished = new org.anddev.andengine.d.a_.e() { // from class: com.bionicpanda.aquapets.game.FishFoodSprite.2
            @Override // org.anddev.andengine.g.a_.f
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void b(org.anddev.andengine.g.a_.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }

            @Override // org.anddev.andengine.g.a_.f
            /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void a(org.anddev.andengine.g.a_.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("BWAAAAAAAAAAAAAAAAAAAAA FLOAT UP IS CALLED", new Object[0]);
                FishFoodSprite.this.animateFloatDown();
            }
        };
        animateFloatDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateFloatUp() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("FLOAT UP CALLED", new Object[0]);
        a(new org.anddev.andengine.d.a_.f(this.floatDistance / 5.0f, i(), i(), j(), j() - this.floatDistance, this.onFloatUpFinished, org.anddev.andengine.g.a_.a_.d.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateFloatDown() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("FLOAT DOWN CALLED", new Object[0]);
        a(new org.anddev.andengine.d.a_.f(this.floatDistance / 5.0f, i(), i(), j(), j() + this.floatDistance, this.onFloatDownFinished, org.anddev.andengine.g.a_.a_.d.a()));
    }

    @Override // org.anddev.andengine.d.e.a, org.anddev.andengine.d.a
    protected void a(float f) {
        super.a(f);
        this.pulsePhase += 0.7f * f;
        this.pulsePhase %= 3.0f;
        float abs = 0.5f + Math.abs(this.pulsePhase - 1.5f);
        b(abs, abs, abs);
        g(10.0f);
    }
}

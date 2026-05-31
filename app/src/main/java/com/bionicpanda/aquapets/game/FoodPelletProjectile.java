package com.bionicpanda.aquapets.game;

import java.util.Random;

/* loaded from: classes.dex */
public class FoodPelletProjectile extends TiledAnimatedSprite {

    /* renamed from: a, reason: collision with root package name */
    private org.anddev.andengine.d.a.e f328a;
    private org.anddev.andengine.d.a.e b;
    private boolean c;
    private float d;
    private float e;

    public FoodPelletProjectile(float f, float f2, float f3, org.anddev.andengine.f.c.d.FishingMinigame fishingMinigameVar, float f4, float f5, boolean z) {
        super(f, f2, cVar, f4, f5, z);
        this.f328a = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.FoodPelletProjectile.1
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                FoodPelletProjectile.this.a_(-100.0f, -100.0f);
                FoodPelletProjectile.this.setActive(false);
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        };
        this.b = new org.anddev.andengine.d.a.e() { // from class: com.bionicpanda.aquapets.game.FoodPelletProjectile.2
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                FoodPelletProjectile.this.a(new org.anddev.andengine.d.a.f(FoodPelletProjectile.this.e, FoodPelletProjectile.this.i(), FoodPelletProjectile.this.i(), FoodPelletProjectile.this.j(), FoodPelletProjectile.this.j(), FoodPelletProjectile.this.f328a, org.anddev.andengine.g.a.a.a.a()));
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        };
        this.d = f3;
    }

    public void setPosition(float f, float f2) {
        this.J = f;
        this.K = f2;
    }

    public boolean isActive() {
        return this.c;
    }

    public void setActive(boolean z) {
        this.c = z;
    }

    public void drop(float f) {
        setActive(true);
        float j = ((this.d - j()) - v()) / 10.0f;
        if (BaitDefinition < f) {
            this.e = f - j;
            k();
            Random random = new Random();
            float max = Math.max(f, (random.nextFloat() * 3.0f) + 0.5f);
            a(new org.anddev.andengine.d.a.i(this.b, new org.anddev.andengine.d.a.j(max, 0.0f, random.nextFloat() * 100.0f, org.anddev.andengine.g.a.a.b.a()), new org.anddev.andengine.d.a.a(max, 1.0f, 0.8f, org.anddev.andengine.g.a.a.a.a()), new org.anddev.andengine.d.a.k(max, 1.0f, 1.2f), new org.anddev.andengine.d.a.f(max, i(), i(), j(), this.d - v(), org.anddev.andengine.g.a.a.a.a())));
            return;
        }
        k();
        Random random2 = new Random();
        float max2 = Math.max(f, (random2.nextFloat() * 3.0f) + 0.5f);
        a(new org.anddev.andengine.d.a.i(this.f328a, new org.anddev.andengine.d.a.j(max2, 0.0f, random2.nextFloat() * 100.0f, org.anddev.andengine.g.a.a.b.a()), new org.anddev.andengine.d.a.a(max2, 1.0f, 0.8f, org.anddev.andengine.g.a.a.a.a()), new org.anddev.andengine.d.a.k(max2, 1.0f, 1.2f), new org.anddev.andengine.d.a.f(max2, i(), i(), j(), j() + (10.0f * max2), org.anddev.andengine.g.a.a.a.a())));
    }
}

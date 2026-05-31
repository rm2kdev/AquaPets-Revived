package com.bionicpanda.aquapets.game;

import java.util.ArrayList;
import java.util.Random;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class FishSprite extends TiledAnimatedSprite {
    private static final Random RANDOM = new Random();

    public float targetX;
    private org.anddev.andengine.d.a.e moveFinishedListener;
    private boolean isGlowingFlag;
    private float glowPulsePhase;
    private boolean isStartled;
    public float targetY;
    public float nextTargetX;
    public float nextTargetY;
    public float swimSpeed;
    public boolean facingRight;
    public boolean isFleeingFromTap;
    public float verticalZonePreference;
    public boolean prefersUpperZone;
    public float fleeMinX;
    public float fleeMaxX;
    public float wanderMinY;
    public float wanderMaxY;
    public float tankWidth;
    public float tankHeight;
    public float spriteWidth;
    public float scaleX;
    public float scaleY;
    public boolean isBusy;
    public int coinRewardMultiplier;
    public String fishId;
    public ArrayList<String> acceptedFoodIds;

    public FishSprite(float f, float f2, org.anddev.andengine.f.c.d.FishingMinigame fishingMinigameVar, float f3, float f4, float f5, boolean z, float f6, float f7, float f8, float f9, float f10, boolean z2, int i, String str, boolean z3, ArrayList<String> arrayList) {
        super(f, f2, cVar, f3, f8 / 2.0f, z2);
        this.swimSpeed = (1.0f + ((f3 - 1.0f) * 0.25f)) * f4;
        this.verticalZonePreference = f5;
        this.prefersUpperZone = z;
        this.tankWidth = f6;
        this.tankHeight = f7;
        this.spriteWidth = f8;
        this.scaleX = f9;
        this.scaleY = f10;
        this.coinRewardMultiplier = i;
        this.fishId = str;
        if (z3) {
            startGlowing();
        }
        this.acceptedFoodIds = new ArrayList<>(arrayList);
        resetMovementState();
    }

    public void resetMovementState() {
        this.facingRight = false;
        this.isFleeingFromTap = false;
        this.isBusy = false;
        this.isGlowingFlag = false;
        this.glowPulsePhase = 1.0f;
    }

    public void wanderToRandomPoint() {
        this.isFleeingFromTap = false;
        if (this.isStartled) {
            this.isStartled = false;
            if (!this.isGlowingFlag) {
                stopGlowing();
            }
        }
        this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
            @Override
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                FishSprite.this.wanderToRandomPoint();
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        };
        this.targetX = (RANDOM.nextFloat() * (this.spriteWidth - d_())) / this.scaleX;
        if (this.prefersUpperZone) {
            this.targetY = (RANDOM.nextFloat() * ((this.tankHeight * this.verticalZonePreference) - v())) / this.scaleY;
        } else {
            this.targetY = ((RANDOM.nextFloat() * ((this.tankHeight * (1.0f - this.verticalZonePreference)) - v())) + (this.tankHeight * this.verticalZonePreference)) / this.scaleY;
        }
        moveToTargetAtSpeed(1.0f);
    }

    public void reactToNearbyTap(float f, float f2, float f3) {
        this.isFleeingFromTap = false;
        if (this.isStartled) {
            this.isStartled = false;
            if (!this.isGlowingFlag) {
                stopGlowing();
            }
        }
        this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
            @Override
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                FishSprite.this.targetX = FishSprite.this.nextTargetX;
                FishSprite.this.targetY = FishSprite.this.nextTargetY;
                FishSprite.this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
                    @Override
                    public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                        FishSprite.this.wanderToRandomPoint();
                    }
                    @Override
                    public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                    }
                };
                FishSprite.this.moveToTargetAtSpeed(1.0f);
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        };
        float nextFloat = RANDOM.nextFloat();
        this.targetX = (((nextFloat * 0.25f) + 0.05f) * (this.targetX - i())) + i();
        this.targetY = (((nextFloat * 0.25f) + 0.05f) * (this.targetY - j())) + j();
        if (this.prefersUpperZone || this.verticalZonePreference < 0.85f) {
            if (ScreenshotHelper / this.scaleX > i() + (this.w * (f3 - this.x))) {
                this.nextTargetX = ((((ScreenshotHelper - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - d_()) - (this.w * (f3 - this.x));
            } else {
                this.nextTargetX = (((ScreenshotHelper - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - (this.w * (f3 - this.x));
            }
            this.nextTargetY = ((f2 - 4.0f) + (RANDOM.nextFloat() * 8.0f)) / this.scaleY;
            moveToTargetAtSpeed(1.0f);
            return;
        }
        if (f2 <= this.tankHeight * 0.85f) {
            wanderToRandomPoint();
            return;
        }
        if (ScreenshotHelper / this.scaleX > i() + (this.w * (f3 - this.x))) {
            this.nextTargetX = ((((ScreenshotHelper - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - d_()) - (this.w * (f3 - this.x));
        } else {
            this.nextTargetX = (((ScreenshotHelper - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - (this.w * (f3 - this.x));
        }
        this.nextTargetY = j();
        moveToTargetAtSpeed(1.0f);
    }

    public void fleeHorizontally(float f) {
        this.isFleeingFromTap = true;
        if (this.isStartled) {
            this.isStartled = false;
            if (!this.isGlowingFlag) {
                stopGlowing();
            }
        }
        this.moveFinishedListener = new AnonymousClass3();
        if (ScreenshotHelper < 0.0f) {
            this.fleeMaxX = Math.min((this.spriteWidth - d_()) / this.scaleX, i() + ((this.tankWidth * 0.375f) / this.scaleX));
            this.targetX = (RANDOM.nextFloat() * (this.fleeMaxX - i())) + i();
            this.fleeMinX = Math.max(0.0f, this.targetX - ((this.tankWidth * 0.375f) / this.scaleX));
            this.nextTargetX = this.targetX - (RANDOM.nextFloat() * (this.targetX - this.fleeMinX));
        } else {
            this.fleeMinX = Math.max(0.0f, i() - ((this.tankWidth * 0.375f) / this.scaleX));
            this.targetX = i() - (RANDOM.nextFloat() * (i() - this.fleeMinX));
            this.fleeMaxX = Math.min((this.spriteWidth - d_()) / this.scaleX, this.targetX + ((this.tankWidth * 0.375f) / this.scaleX));
            this.nextTargetX = (RANDOM.nextFloat() * (this.fleeMaxX - this.targetX)) + this.targetX;
        }
        if (!this.prefersUpperZone && this.verticalZonePreference >= 0.85f) {
            this.targetY = j();
            this.nextTargetY = j();
        } else {
            float max = Math.max(-j(), -((this.tankHeight * 0.25f) / this.scaleY));
            this.wanderMaxY = Math.min(((this.tankHeight * 0.25f) / this.scaleY) + j(), (this.tankHeight - v()) / this.scaleY);
            this.wanderMinY = Math.max(j() - ((this.tankHeight * 0.25f) / this.scaleY), 0.0f);
            this.targetY = max + (RANDOM.nextFloat() * (this.wanderMaxY - this.wanderMinY)) + j();
            float max2 = Math.max(-this.targetY, -((this.tankHeight * 0.25f) / this.scaleY));
            this.wanderMaxY = Math.min(((this.tankHeight * 0.25f) / this.scaleY) + this.targetY, (this.tankHeight - v()) / this.scaleY);
            this.wanderMinY = Math.max(this.targetY - ((this.tankHeight * 0.25f) / this.scaleY), 0.0f);
            this.nextTargetY = max2 + (RANDOM.nextFloat() * (this.wanderMaxY - this.wanderMinY)) + this.targetY;
        }
        moveToTargetAtSpeed(4.0f);
    }

    class AnonymousClass3 implements org.anddev.andengine.d.a.e {
        AnonymousClass3() {
        }
        @Override
        public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            FishSprite.this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
                @Override
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                    FishSprite.this.targetX = FishSprite.this.nextTargetX;
                    FishSprite.this.targetY = FishSprite.this.nextTargetY;
                    FishSprite.this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
                        @Override
                        public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar3, org.anddev.andengine.d.b bVar3) {
                            FishSprite.this.isFleeingFromTap = false;
                            FishSprite.this.wanderToRandomPoint();
                        }
                        @Override
                        public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar3, org.anddev.andengine.d.b bVar3) {
                        }
                    };
                    FishSprite.this.moveToTargetAtSpeed(4.0f);
                }
                @Override
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar2) {
                }
            };
            FishSprite.this.targetX = FishSprite.this.nextTargetX;
            FishSprite.this.targetY = FishSprite.this.nextTargetY;
            if (!FishSprite.this.facingRight) {
                FishSprite.this.fleeMinX = Math.max(0.0f, FishSprite.this.targetX - ((FishSprite.this.tankWidth * 0.375f) / FishSprite.this.scaleX));
                FishSprite.this.nextTargetX = FishSprite.this.targetX - (RANDOM.nextFloat() * (FishSprite.this.targetX - FishSprite.this.fleeMinX));
            } else {
                FishSprite.this.fleeMaxX = Math.min((FishSprite.this.spriteWidth - FishSprite.this.d_()) / FishSprite.this.scaleX, FishSprite.this.targetX + (FishSprite.this.tankWidth * 0.375f));
                FishSprite.this.nextTargetX = (RANDOM.nextFloat() * (FishSprite.this.fleeMaxX - FishSprite.this.targetX)) + FishSprite.this.targetX;
            }
            if (!FishSprite.this.prefersUpperZone && FishSprite.this.verticalZonePreference >= 0.85f) {
                FishSprite.this.nextTargetY = FishSprite.this.j();
            } else {
                float max = Math.max(-FishSprite.this.targetY, -(FishSprite.this.tankHeight * 0.25f));
                FishSprite.this.wanderMaxY = Math.min((FishSprite.this.tankHeight * 0.25f) + FishSprite.this.targetY, FishSprite.this.tankHeight - FishSprite.this.v());
                FishSprite.this.wanderMinY = Math.max(FishSprite.this.targetY - (FishSprite.this.tankHeight * 0.25f), 0.0f);
                FishSprite.this.nextTargetY = max + (RANDOM.nextFloat() * (FishSprite.this.wanderMaxY - FishSprite.this.wanderMinY)) + FishSprite.this.targetY;
            }
            FishSprite.this.moveToTargetAtSpeed(4.0f);
        }
        @Override
        public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
        }
    }

    public void moveToTargetAtSpeed(float f) {
        float sqrt = ((float) Math.sqrt(Math.pow(this.targetX - i(), 2.0d) + Math.pow(this.targetY - j(), 2.0d))) / (this.swimSpeed * f);
        if (this.targetX < i()) {
            this.facingRight = false;
            b(this.facingRight);
            a(new org.anddev.andengine.d.a.i(this.moveFinishedListener, new org.anddev.andengine.d.a.g(sqrt, i(), this.targetX, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.targetY, org.anddev.andengine.g.a.a.e.a())));
        } else if (this.targetX > i()) {
            this.facingRight = true;
            b(this.facingRight);
            a(new org.anddev.andengine.d.a.i(this.moveFinishedListener, new org.anddev.andengine.d.a.g(sqrt, i(), this.targetX, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.targetY, org.anddev.andengine.g.a.a.e.a())));
        }
    }

    public void swimToFoodPellet(float f, float f2, float f3, float f4, String str) {
        if (this.isStartled) {
            this.isStartled = false;
            if (!this.isGlowingFlag) {
                stopGlowing();
            }
        }
        this.isBusy = true;
        if (this.acceptedFoodIds.contains(str)) {
            this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
                @Override
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                    FishSprite.this.isBusy = false;
                    FishSprite.this.startleAndFlee();
                }
                @Override
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                }
            };
        } else {
            this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
                @Override
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                    FishSprite.this.isBusy = false;
                    FishSprite.this.wanderToRandomPoint();
                }
                @Override
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                }
            };
        }
        if (ScreenshotHelper > i()) {
            this.facingRight = true;
            b(this.facingRight);
            com.bionicpanda.aquapets.utilities.LogUtil.a("PDURATION A " + f3, new Object[0]);
            a(new org.anddev.andengine.d.a.i(this.moveFinishedListener, new org.anddev.andengine.d.a.g(f3, i(), (ScreenshotHelper - (d_() * 0.75f)) + (0.2f * f4), org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(f3, j(), f2, org.anddev.andengine.g.a.a.e.a())));
            return;
        }
        this.facingRight = false;
        b(this.facingRight);
        com.bionicpanda.aquapets.utilities.LogUtil.a("PDURATION A " + f3, new Object[0]);
        a(new org.anddev.andengine.d.a.i(this.moveFinishedListener, new org.anddev.andengine.d.a.g(f3, i(), (ScreenshotHelper - (d_() * 0.25f)) + (0.8f * f4), org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(f3, j(), f2, org.anddev.andengine.g.a.a.e.a())));
    }

    public void startleAndFlee() {
        org.anddev.andengine.d.a.TextureAtlas textureAtlasVar = new org.anddev.andengine.d.a.e() {
            @Override
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                FishSprite.this.isStartled = false;
                if (!FishSprite.this.isGlowingFlag) {
                    FishSprite.this.stopGlowing();
                }
                FishSprite.this.wanderToRandomPoint();
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        };
        this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
            @Override
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                FishSprite.this.wanderToRandomPoint();
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        };
        this.isStartled = true;
        this.targetX = (RANDOM.nextFloat() * (this.spriteWidth - d_())) / this.scaleX;
        if (this.prefersUpperZone) {
            this.targetY = (RANDOM.nextFloat() * ((this.tankHeight * this.verticalZonePreference) - v())) / this.scaleY;
        } else {
            this.targetY = ((RANDOM.nextFloat() * ((this.tankHeight * (1.0f - this.verticalZonePreference)) - v())) + (this.tankHeight * this.verticalZonePreference)) / this.scaleY;
        }
        float sqrt = ((float) Math.sqrt(Math.pow(this.targetX - i(), 2.0d) + Math.pow(this.targetY - j(), 2.0d))) / this.swimSpeed;
        if (this.targetX < i()) {
            this.facingRight = false;
            b(this.facingRight);
            a(new org.anddev.andengine.d.a.i(new org.anddev.andengine.d.a.a(Math.min(sqrt, 2.2f), 1.0f, 1.0f, eVar), new org.anddev.andengine.d.a.g(sqrt, i(), this.targetX, this.moveFinishedListener, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.targetY, this.moveFinishedListener, org.anddev.andengine.g.a.a.e.a())));
        } else if (this.targetX > i()) {
            this.facingRight = true;
            b(this.facingRight);
            a(new org.anddev.andengine.d.a.i(new org.anddev.andengine.d.a.a(Math.min(sqrt, 2.2f), 1.0f, 1.0f, eVar), new org.anddev.andengine.d.a.g(sqrt, i(), this.targetX, this.moveFinishedListener, org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(sqrt, j(), this.targetY, this.moveFinishedListener, org.anddev.andengine.g.a.a.e.a())));
        }
    }

    public void startGlowing() {
        this.isGlowingFlag = true;
    }

    public void stopGlowing() {
        this.isGlowingFlag = false;
        b(1.0f, 1.0f, 1.0f);
        g(1.0f);
    }

    public boolean isGlowing() {
        return this.isGlowingFlag;
    }

    @Override
    protected void a(GL10 gl10) {
        org.anddev.andengine.f.d.b.i(gl10);
        float f = this.L;
        if (ScreenshotHelper != 0.0f) {
            float f2 = this.M;
            float f3 = this.N;
            gl10.glTranslatef(f2, f3, 0.0f);
            gl10.glRotatef(f, 0.0f, 1.0f, 0.0f);
            gl10.glTranslatef(-f2, -f3, 0.0f);
        }
    }

    @Override
    protected void b(GL10 gl10, org.anddev.andengine.c.a.PlayerAchievementDefinition playerAchievementDefinitionVar) {
        super.b(gl10, aVar);
        org.anddev.andengine.f.d.b.h(gl10);
    }

    @Override
    protected void a(float f) {
        super.a(f);
        if (this.isGlowingFlag || this.isStartled) {
            this.glowPulsePhase += 1.4f * f;
            this.glowPulsePhase %= 3.0f;
            float abs = 0.5f + Math.abs(this.glowPulsePhase - 1.5f);
            b(abs, abs, abs);
            g(10.0f);
        }
    }
}

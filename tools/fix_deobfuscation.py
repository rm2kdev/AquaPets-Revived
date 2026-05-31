#!/usr/bin/env python3
"""Fix FishSprite.java and finish TankSceneController + BaseGameCanvas wiring."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
GAME = ROOT / "app/src/main/java/com/bionicpanda/aquapets/game"

# Rebuild FishSprite from logical structure (post batch-1 FishDefinition names in callers)
FISH_SPRITE = r'''package com.bionicpanda.aquapets.game;

import java.util.ArrayList;
import java.util.Random;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public class FishSprite extends am {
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

    public FishSprite(float f, float f2, org.anddev.andengine.f.c.d.c cVar, float f3, float f4, float f5, boolean z, float f6, float f7, float f8, float f9, float f10, boolean z2, int i, String str, boolean z3, ArrayList<String> arrayList) {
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
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                FishSprite.this.wanderToRandomPoint();
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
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
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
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
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }
        };
        float nextFloat = RANDOM.nextFloat();
        this.targetX = (((nextFloat * 0.25f) + 0.05f) * (this.targetX - i())) + i();
        this.targetY = (((nextFloat * 0.25f) + 0.05f) * (this.targetY - j())) + j();
        if (this.prefersUpperZone || this.verticalZonePreference < 0.85f) {
            if (f / this.scaleX > i() + (this.w * (f3 - this.x))) {
                this.nextTargetX = ((((f - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - d_()) - (this.w * (f3 - this.x));
            } else {
                this.nextTargetX = (((f - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - (this.w * (f3 - this.x));
            }
            this.nextTargetY = ((f2 - 4.0f) + (RANDOM.nextFloat() * 8.0f)) / this.scaleY;
            moveToTargetAtSpeed(1.0f);
            return;
        }
        if (f2 <= this.tankHeight * 0.85f) {
            wanderToRandomPoint();
            return;
        }
        if (f / this.scaleX > i() + (this.w * (f3 - this.x))) {
            this.nextTargetX = ((((f - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - d_()) - (this.w * (f3 - this.x));
        } else {
            this.nextTargetX = (((f - 8.0f) + (RANDOM.nextFloat() * 16.0f)) / this.scaleX) - (this.w * (f3 - this.x));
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
        if (f < 0.0f) {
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
        public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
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
        public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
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
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                    FishSprite.this.isBusy = false;
                    FishSprite.this.startleAndFlee();
                }
                @Override
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                }
            };
        } else {
            this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
                @Override
                public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                    FishSprite.this.isBusy = false;
                    FishSprite.this.wanderToRandomPoint();
                }
                @Override
                public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                }
            };
        }
        if (f > i()) {
            this.facingRight = true;
            b(this.facingRight);
            com.bionicpanda.aquapets.utilities.c.a("PDURATION A " + f3, new Object[0]);
            a(new org.anddev.andengine.d.a.i(this.moveFinishedListener, new org.anddev.andengine.d.a.g(f3, i(), (f - (d_() * 0.75f)) + (0.2f * f4), org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(f3, j(), f2, org.anddev.andengine.g.a.a.e.a())));
            return;
        }
        this.facingRight = false;
        b(this.facingRight);
        com.bionicpanda.aquapets.utilities.c.a("PDURATION A " + f3, new Object[0]);
        a(new org.anddev.andengine.d.a.i(this.moveFinishedListener, new org.anddev.andengine.d.a.g(f3, i(), (f - (d_() * 0.25f)) + (0.8f * f4), org.anddev.andengine.g.a.a.c.a()), new org.anddev.andengine.d.a.h(f3, j(), f2, org.anddev.andengine.g.a.a.e.a())));
    }

    public void startleAndFlee() {
        org.anddev.andengine.d.a.e eVar = new org.anddev.andengine.d.a.e() {
            @Override
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
                FishSprite.this.isStartled = false;
                if (!FishSprite.this.isGlowingFlag) {
                    FishSprite.this.stopGlowing();
                }
                FishSprite.this.wanderToRandomPoint();
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
            }
        };
        this.moveFinishedListener = new org.anddev.andengine.d.a.e() {
            @Override
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
                FishSprite.this.wanderToRandomPoint();
            }
            @Override
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar2, org.anddev.andengine.d.b bVar) {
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
        if (f != 0.0f) {
            float f2 = this.M;
            float f3 = this.N;
            gl10.glTranslatef(f2, f3, 0.0f);
            gl10.glRotatef(f, 0.0f, 1.0f, 0.0f);
            gl10.glTranslatef(-f2, -f3, 0.0f);
        }
    }

    @Override
    protected void b(GL10 gl10, org.anddev.andengine.c.a.a aVar) {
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
'''

BASE_CANVAS_METHOD_MAP = [
    (r"this\.tankSceneController\.a\(\(com\.bionicpanda\.aquapets\.utilities\.n\)", "this.tankSceneController.setTankEventListener((com.bionicpanda.aquapets.utilities.n)"),
    (r"this\.tankSceneController\.a\(\(com\.bionicpanda\.aquapets\.utilities\.m\)", "this.tankSceneController.setFinishListener((com.bionicpanda.aquapets.utilities.m)"),
    (r"this\.tankSceneController\.a\(\(com\.bionicpanda\.aquapets\.utilities\.au\)", "this.tankSceneController.setCoinListener((com.bionicpanda.aquapets.utilities.au)"),
    (r"this\.tankSceneController\.a\(displayMetrics\)", "this.tankSceneController.createEngine(displayMetrics)"),
    (r"this\.tankSceneController\.a\(false\)", "this.tankSceneController.setSceneActive(false)"),
    (r"this\.tankSceneController\.a\(true\)", "this.tankSceneController.setSceneActive(true)"),
    (r"this\.tankSceneController\.a\(this\.i\.h\(\)\)", "this.tankSceneController.loadFishTexturesFromEngine(this.i.h())"),
    (r"this\.tankSceneController\.d\(\)", "this.tankSceneController.buildGameFont()"),
    (r"this\.tankSceneController\.a\(c\.level, c\.coins, c\.pearls\)", "this.tankSceneController.updateHudCounters(c.level, c.coins, c.pearls)"),
    (r"this\.tankSceneController\.a\(sensorEvent\)", "this.tankSceneController.onAccelerometerShake(sensorEvent)"),
    (r"this\.tankSceneController\.a\(b2, c2, aVar\.g\(\)\.getX\(\)\)", "this.tankSceneController.onTouchFeed(b2, c2, aVar.g().getX())"),
    (r"this\.tankSceneController\.a\(aVar\.g\(\)\.getX\(\)\)", "this.tankSceneController.onTouchScroll(aVar.g().getX())"),
    (r"this\.tankSceneController\.a\(b2, c2, c\.getFoodLastFed\(\)\)", "this.tankSceneController.onTouchFeedFish(b2, c2, c.getFoodLastFed())"),
]

TANK_FIELD_DECL_FIXES = [
    (r"public org\.anddev\.andengine\.c\.a\.a f291a;", "public org.anddev.andengine.c.a.a camera;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b j;", "private org.anddev.andengine.f.c.d.b backgroundFar;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b k;", "private org.anddev.andengine.f.c.d.b backgroundMid;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b l;", "private org.anddev.andengine.f.c.d.b backgroundNear;"),
    (r"private ArrayList<org\.anddev\.andengine\.f\.c\.d\.c> g;", "private ArrayList<org.anddev.andengine.f.c.d.c> fishTextureRegions;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b Q;", "private org.anddev.andengine.f.c.d.b iconLevelStar;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b R;", "private org.anddev.andengine.f.c.d.b iconCoin;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b S;", "private org.anddev.andengine.f.c.d.b iconPearl;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b W;", "private org.anddev.andengine.f.c.d.b iconBackArrow;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b X;", "private org.anddev.andengine.f.c.d.b iconTankShop;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b Y;", "private org.anddev.andengine.f.c.d.b iconStorage;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b Z;", "private org.anddev.andengine.f.c.d.b iconMessage;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b aa;", "private org.anddev.andengine.f.c.d.b iconCamera;"),
    (r"private org\.anddev\.andengine\.f\.c\.d\.b ab;", "private org.anddev.andengine.f.c.d.b iconWallpaper;"),
    (r"private org\.anddev\.andengine\.d\.f\.a T;", "private org.anddev.andengine.d.f.a levelText;"),
    (r"private org\.anddev\.andengine\.d\.f\.a U;", "private org.anddev.andengine.d.f.a coinText;"),
    (r"private org\.anddev\.andengine\.d\.f\.a V;", "private org.anddev.andengine.d.f.a pearlText;"),
    (r"private org\.anddev\.andengine\.f\.b\.a ao;", "private org.anddev.andengine.f.b.a gameFont;"),
    (r"private WeakReference<com\.bionicpanda\.aquapets\.utilities\.m> aU;", "private WeakReference<com.bionicpanda.aquapets.utilities.m> finishListenerRef;"),
    (r"private WeakReference<com\.bionicpanda\.aquapets\.utilities\.n> aV;", "private WeakReference<com.bionicpanda.aquapets.utilities.n> tankEventListenerRef;"),
    (r"private WeakReference<com\.bionicpanda\.aquapets\.utilities\.au> aW;", "private WeakReference<com.bionicpanda.aquapets.utilities.au> coinListenerRef;"),
]


def fix_tank_controller(text):
    for old, new in TANK_FIELD_DECL_FIXES:
        text = text.replace(old, new)
    # remaining this. references for partially renamed fields
    repl = {
        "this.g.": "this.fishTextureRegions.",
        "this.j": "this.backgroundFar",
        "this.k": "this.backgroundMid",
        "this.l": "this.backgroundNear",
        "this.Q": "this.iconLevelStar",
        "this.R": "this.iconCoin",
        "this.S": "this.iconPearl",
        "this.W": "this.iconBackArrow",
        "this.X": "this.iconTankShop",
        "this.Y": "this.iconStorage",
        "this.Z": "this.iconMessage",
        "this.aa": "this.iconCamera",
        "this.ab": "this.iconWallpaper",
        "this.T": "this.levelText",
        "this.U": "this.coinText",
        "this.V": "this.pearlText",
        "this.ao": "this.gameFont",
        "this.aU": "this.finishListenerRef",
        "this.aV": "this.tankEventListenerRef",
        "this.aW": "this.coinListenerRef",
        "this.f291a": "this.camera",
    }
    # Apply longer tokens first
    for old, new in sorted(repl.items(), key=lambda x: -len(x[0])):
        text = text.replace(old, new)
    return text


def main():
    (GAME / "FishSprite.java").write_text(FISH_SPRITE.strip() + "\n", encoding="utf-8", newline="\n")
    print("Rewrote FishSprite.java")

    tank = (GAME / "TankSceneController.java").read_text(encoding="utf-8")
    tank = fix_tank_controller(tank)
    (GAME / "TankSceneController.java").write_text(tank, encoding="utf-8", newline="\n")
    print("Fixed TankSceneController.java field declarations")

    canvas_path = GAME / "BaseGameCanvas.java"
    canvas = canvas_path.read_text(encoding="utf-8")
    for pat, repl in BASE_CANVAS_METHOD_MAP:
        canvas = re.sub(pat, repl, canvas)
    canvas_path.write_text(canvas, encoding="utf-8", newline="\n")
    print("Fixed BaseGameCanvas.java method calls")


if __name__ == "__main__":
    main()

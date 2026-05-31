package com.bionicpanda.aquapets.game;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.hardware.SensorEvent;
import android.util.DisplayMetrics;
import android.widget.TextView;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.utilities.BPApplication;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public class TankSceneController {
    private static final Random b = new Random();
    private static boolean bg;
    private int A;
    private int B;
    private int C;
    private float D;
    private boolean isPortraitLayout;
    private boolean wasLandscapeAtStart;
    private float touchScaleX;
    private float touchScaleY;
    private boolean I;
    private float lastTouchX;
    private float lastTouchY;
    private ArrayList<Integer> fishToStartleIndices;
    private ArrayList<Integer> fishToWanderIndices;
    private EntityLayer fishEntityLayer;
    private RenderHelper renderHelper;
    private org.anddev.andengine.c.a.a.a hudSceneLayer;
    private org.anddev.andengine.f.c.d.b Q;
    private org.anddev.andengine.f.c.d.b R;
    private org.anddev.andengine.f.c.d.b S;
    private org.anddev.andengine.d.f.a T;
    private org.anddev.andengine.d.f.a U;
    private org.anddev.andengine.d.f.a V;
    private org.anddev.andengine.f.c.d.b W;
    private org.anddev.andengine.f.c.d.b X;
    private org.anddev.andengine.f.c.d.b Y;
    private org.anddev.andengine.f.c.d.b Z;

    /* renamed from: a, reason: collision with root package name */
    public org.anddev.andengine.c.a.a f291a;
    private float[] pelletTargetY;
    private float[] pelletDuration;
    private ArrayList<org.anddev.andengine.d.f.a> aC;
    private EntityLayer pelletEntityLayer;
    private ArrayList<org.anddev.andengine.d.b> aE;
    private boolean aF;
    private FishCatalog fishCatalog;
    private final WeakReference<Context> contextRef;
    private final WeakReference<BPApplication> applicationRef;
    private final WeakReference<Resources> resourcesRef;
    private float aK;
    private float aL;
    private boolean aM;
    private int aN;
    private long lastTapTime;
    private int hudLevel;
    private int hudCoins;
    private int hudPearls;
    private Map<String, Integer> aS;
    private boolean aT;
    private WeakReference<com.bionicpanda.aquapets.utilities.FinishListener> aU;
    private WeakReference<com.bionicpanda.aquapets.utilities.TankEventListener> aV;
    private WeakReference<com.bionicpanda.aquapets.utilities.CoinListener> aW;
    private FishFoodSprite fishFoodSprite;
    private boolean aY;
    private boolean aZ;
    private org.anddev.andengine.f.c.d.b FishCategoryComparator;
    private org.anddev.andengine.f.c.d.b FishFoodItem;
    private org.anddev.andengine.d.f.a FishFoodCatalog;
    private org.anddev.andengine.d.f.a FriendProfile;
    private org.anddev.andengine.d.f.a FriendList;
    private org.anddev.andengine.d.f.a FishingCatchState;
    private org.anddev.andengine.d.f.a FishingRodState;
    private TextureAtlas hudTexture;
    private TextureAtlas fontTexture;
    private int RodLootTableRegistry;
    private int RodLootEntry;
    private int TwitterOAuthRequestTask;
    private int TiledAnimatedSprite;
    private float AnimationFinishedListener;
    private org.anddev.andengine.f.b.a PlayerDataXmlHandler;
    private ParallaxScroller parallaxScroller;
    private FoodPelletProjectile[] foodPelletProjectiles;
    private org.anddev.andengine.f.c.d.c TankBackgroundDefinition;
    private FishFoodItem currentFoodItem;
    private int dailyPearlFishIndex;
    private ArrayList<Integer> ParallaxLayer;
    private int[] pelletFishIndex;
    private int[] pelletState;
    private float[] pelletX;
    private float[] pelletY;
    private float[] pelletTargetX;
    private boolean isSceneActive;
    private int bb;
    private boolean bc;
    private boolean bd;
    private org.anddev.andengine.d.e.d be;
    private boolean isScreenshotMode;
    private int screenWidth;
    private int screenHeight;
    private float virtualWorldWidth;
    private ArrayList<TankFishSlot>[] fishSlotsByLayer;
    private ArrayList<org.anddev.andengine.f.c.d.c> g;
    private ArrayList<FishSprite> fishSprites;
    private HashMap<String, Integer> i;
    private org.anddev.andengine.f.c.d.b j;
    private org.anddev.andengine.f.c.d.b k;
    private org.anddev.andengine.f.c.d.b l;
    private float m;
    private float n;
    private float o;
    private TextureAtlas backgroundTexture;
    private TextureAtlas fishSheetTexture;
    private long lastShakeTimeMs;
    private float magnetometerX;
    private float magnetometerY;
    private float magnetometerZ;
    private float prevMagnetometerX;
    private float prevMagnetometerY;
    private float prevMagnetometerZ;
    private int y;
    private int z;

    public TankSceneController(Context context, BPApplication bPApplication) {
        this.backgroundNearastShakeTimeMs = -1L;
        this.aF = false;
        this.aK = 0.0f;
        this.aL = 0.0f;
        this.lastTapTime = 0L;
        this.backgroundTexture = null;
        this.fishSheetTexture = null;
        this.fontTexture = null;
        this.hudTexture = null;
        this.contextRef = new WeakReference<>(context);
        this.applicationRef = new WeakReference<>(bPApplication);
        this.resourcesRef = new WeakReference<>(context.getResources());
        if (this.applicationRef.get().m() != null) {
            this.fishCatalog = this.applicationRef.get().m();
        } else {
            this.fishCatalog = new FishCatalog(this.resourcesRef.get());
        }
        this.aS = new HashMap();
        this.hudLevel = 0;
        this.hudCoins = 0;
        this.hudPearls = 0;
        this.backgroundNearastShakeTimeMs = System.currentTimeMillis();
        this.isSceneActive = false;
        this.bc = false;
        this.isScreenshotMode = false;
        bg = false;
    }

    public TankSceneController(Context context, BPApplication bPApplication, PlayerData playerData) {
        this(context, bPApplication);
        a(playerData);
    }

    public void setSceneActive(boolean z) {
        this.isSceneActive = z;
    }

    public void updateHudFromPlayerData(PlayerData playerData) {
        this.hudLevel = playerData.level;
        this.hudCoins = playerData.coins;
        this.hudPearls = playerData.pearls;
        setFriendTreasureMap(playerData.getGlowingFish());
        this.aT = playerData.dailyPearlClaim;
    }

    public void setFinishListener(com.bionicpanda.aquapets.utilities.FinishListener mVar) {
        this.finishListenerRef = new WeakReference<>(mVar);
    }

    public void setTankEventListener(com.bionicpanda.aquapets.utilities.TankEventListener nVar) {
        this.tankEventListenerRef = new WeakReference<>(nVar);
    }

    public void setCoinListener(com.bionicpanda.aquapets.utilities.CoinListener auVar) {
        this.coinListenerRef = new WeakReference<>(auVar);
    }

    public void setFriendTreasureMap(Map<String, Integer> map) {
        this.aS = new HashMap(map);
    }

    public org.anddev.andengine.c.a createEngine(DisplayMetrics displayMetrics) {
        org.anddev.andengine.c.c.PlayerAchievementDefinition playerAchievementDefinitionVar;
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        this.I = displayMetrics.densityDpi > 320;
        this.screenWidth = i;
        this.screenHeight = i2;
        this.virtualWorldWidth = Math.max(this.screenWidth, this.screenHeight);
        if (this.screenHeight > this.screenWidth) {
            this.virtualWorldWidth *= this.screenHeight;
            this.virtualWorldWidth /= this.screenWidth;
        }
        this.camera = new org.anddev.andengine.c.a.a((this.virtualWorldWidth / 2.0f) - (this.screenWidth / 2), 0.0f, this.screenWidth, this.screenHeight);
        if (this.screenHeight > this.screenWidth) {
            aVar = new org.anddev.andengine.c.c.a(true, org.anddev.andengine.c.c.b.PORTRAIT, new org.anddev.andengine.c.c.a.c(this.screenWidth, this.screenHeight), this.camera);
            this.isPortraitLayout = true;
            this.wasLandscapeAtStart = true;
        } else {
            aVar = new org.anddev.andengine.c.c.a(true, org.anddev.andengine.c.c.b.LANDSCAPE, new org.anddev.andengine.c.c.a.c(this.screenWidth, this.screenHeight), this.camera);
            this.isPortraitLayout = false;
            this.wasLandscapeAtStart = false;
        }
        aVar.b().b();
        return new org.anddev.andengine.c.a(aVar);
    }

    public void setScreenshotMode(boolean z) {
        this.isScreenshotMode = z;
    }

    public void loadFishTexturesFromEngine(org.anddev.andengine.f.c.TextureAtlas textureAtlasVar) {
        b(eVar);
        k();
    }

    public void loadTankBackground(TankBackgroundDefinition tankBackgroundDefinitionVar) {
        this.backgroundTexture = new TextureAtlas(this.B, this.C, org.anddev.andengine.f.c.f.i);
        TextureLoader.load("gfx/backgrounds/");
        this.backgroundNear = TextureLoader.load(this.backgroundTexture, this.contextRef.get(), arVar.n);
        this.backgroundMid = TextureLoader.load(this.backgroundTexture, this.contextRef.get(), arVar.m);
        this.backgroundFar = TextureLoader.load(this.backgroundTexture, this.contextRef.get(), arVar.l);
        this.m = Integer.parseInt(arVar.o.substring(0, 2), 16) / 255.0f;
        this.n = Integer.parseInt(arVar.o.substring(2, 4), 16) / 255.0f;
        this.o = Integer.parseInt(arVar.o.substring(4, 6), 16) / 255.0f;
    }

    private void loadBaseHudTextures() {
        this.hudTexture = new TextureAtlas(this.RodLootTableRegistry, this.RodLootEntry, org.anddev.andengine.f.c.f.f637a);
        TextureLoader.load("gfx/HUD/");
        this.iconBackArrow = TextureLoader.load(this.hudTexture, this.contextRef.get(), "button_back_arrow.png");
        this.iconLevelStar = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_level_star.png");
        this.iconPearl = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_pearl.png");
        this.iconCoin = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_coin.png");
    }

    public void loadOwnTankHudIcons() {
        j();
        this.iconTankShop = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_tank_shop.png");
        this.iconStorage = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_storage.png");
        this.iconMessage = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_message.png");
        this.iconCamera = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_camera.png");
        this.iconWallpaper = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_wallpaper.png");
    }

    public void enterFishFoodMode(FishFoodItem foodItem) {
        a();
        this.currentFoodItem = foodItem;
        if (this.currentFoodItem != null) {
            TextureLoader.load("gfx/fish_food/");
            this.TankBackgroundDefinition = TextureLoader.load(this.hudTexture, this.contextRef.get(), this.currentFoodItem.m, 1, 1);
        }
    }

    public void loadFriendTankHudIcons() {
        this.aZ = true;
    }

    public void loadGiftTankHudIcons() {
        this.bc = false;
        this.bd = false;
        j();
        this.iconCamera = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_send_gift.png");
        this.iconMessage = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_message.png");
        if (this.aY) {
            this.TankBackgroundDefinition = TextureLoader.load(this.hudTexture, this.contextRef.get(), "gift_chest.png", 1, 1);
        }
    }

    public void setInvitedFriendMode(boolean z) {
        this.bc = z;
        this.bd = true;
        j();
        this.iconCamera = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_add_as_friend.png");
        this.iconMessage = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_message.png");
        if (this.bc) {
            this.iconWallpaper = TextureLoader.load(this.hudTexture, this.contextRef.get(), "icon_next_tank.png");
        }
        if (this.aY) {
            this.TankBackgroundDefinition = TextureLoader.load(this.hudTexture, this.contextRef.get(), "gift_chest.png", 1, 1);
        }
    }

    public void buildGameFont() {
        Typeface a2 = BPApplication.a();
        this.fontTexture = new TextureAtlas(this.TwitterOAuthRequestTask, this.TiledAnimatedSprite, org.anddev.andengine.f.c.f.f637a);
        this.gameFont = new org.anddev.andengine.f.b.a(this.fontTexture, a2, this.y, true, -1);
    }

    public boolean loadFishIntoTank(Map<String, Integer> map) {
        FishDefinition a2;
        boolean z;
        this.i = new HashMap<>(map);
        this.bb = -1;
        if (this.i.size() <= 0) {
            return false;
        }
        TextureLoader.load("gfx/fish/");
        this.fishTextureRegions = new ArrayList<>();
        this.fishSheetTexture = new TextureAtlas(this.z, this.A, org.anddev.andengine.f.c.f.i);
        this.fishSlotsByLayer = new ArrayList[5];
        for (int i = 0; i < 5; i++) {
            this.fishSlotsByLayer[i] = new ArrayList<>();
        }
        boolean z2 = false;
        for (String str : this.i.keySet()) {
            if (this.fishCatalog != null) {
                a2 = this.fishCatalog.a(str);
            } else {
                this.fishCatalog = new FishCatalog(this.contextRef.get().getResources());
                a2 = this.fishCatalog.a(str);
            }
            int size = this.fishTextureRegions.size();
            if (a2 != null) {
                this.fishTextureRegions.add(size, TextureLoader.load(this.fishSheetTexture, this.contextRef.get(), a2.graphicPath, 3, 1));
                this.fishSlotsByLayer[a2.parallaxLayer].add(new TankFishSlot(this, a2, this.i.get(str).intValue(), size));
                z = z2;
            } else {
                if (this.bb == -1) {
                    FishDefinition a3 = this.fishCatalog.a("anthias01");
                    a3.graphicPath = "silhouette.png";
                    a3.parallaxLayer = 0;
                    this.bb = this.fishSlotsByLayer[0].size();
                    this.fishTextureRegions.add(size, TextureLoader.load(this.fishSheetTexture, this.contextRef.get(), a3.graphicPath, 3, 1));
                    this.fishSlotsByLayer[a3.parallaxLayer].add(new TankFishSlot(this, a3, 1, size));
                } else {
                    this.fishSlotsByLayer[0].get(this.bb).addCount(1);
                }
                z = true;
            }
            z2 = z;
        }
        return z2;
    }

    public void a(org.anddev.andengine.f.c.TextureAtlas textureAtlasVar, org.anddev.andengine.f.b.FishingMinigame fishingMinigameVar) {
        try {
            if (this.backgroundTexture != null) {
                this.backgroundTexture.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.backgroundTexture);
            }
            if (this.hudTexture != null) {
                this.hudTexture.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.hudTexture);
            }
            if (this.fontTexture != null) {
                this.fontTexture.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.fontTexture);
                cVar.a(this.gameFont);
            }
            if (this.i.size() > 0 && this.fishSheetTexture != null) {
                this.fishSheetTexture.a(new org.anddev.andengine.f.c.a.b.a.a(1));
                eVar.a(this.fishSheetTexture);
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD TEXTURE: " + e.toString(), new Object[0]);
        }
    }

    private void k() {
        int min = Math.min(this.screenHeight, this.screenWidth);
        this.C = 512;
        this.B = 512;
        this.z = 1024;
        this.RodLootEntry = 256;
        if (min >= 480) {
            this.y = 24;
            this.A = 1024;
            this.RodLootTableRegistry = 512;
            this.D = 5.0f;
            this.AnimationFinishedListener = 25.0f;
            if (min >= 600) {
                this.TwitterOAuthRequestTask = 512;
                this.TiledAnimatedSprite = 512;
                return;
            } else {
                this.TwitterOAuthRequestTask = 256;
                this.TiledAnimatedSprite = 256;
                return;
            }
        }
        if (min >= 320) {
            this.y = 16;
            this.A = 512;
            this.RodLootTableRegistry = 256;
            this.D = 3.3333333f;
            this.AnimationFinishedListener = 16.0f;
            this.TwitterOAuthRequestTask = 128;
            this.TiledAnimatedSprite = 128;
            return;
        }
        this.y = 16;
        this.A = 512;
        this.RodLootTableRegistry = 256;
        this.D = 3.3333333f;
        this.AnimationFinishedListener = 15.0f;
        this.TwitterOAuthRequestTask = 128;
        this.TiledAnimatedSprite = 128;
        com.bionicpanda.aquapets.utilities.LogUtil.a("Attempting to load on a phone with width less than 320!", new Object[0]);
    }

    private void b(org.anddev.andengine.f.c.TextureAtlas textureAtlasVar) {
        if (this.backgroundTexture != null) {
            this.backgroundTexture.g();
            eVar.b(this.backgroundTexture);
        }
        if (this.fishSheetTexture != null) {
            this.fishSheetTexture.isFleeingFromTap();
            eVar.b(this.fishSheetTexture);
        }
        if (this.fontTexture != null) {
            this.fontTexture.g();
            eVar.b(this.fontTexture);
        }
        if (this.hudTexture != null) {
            this.hudTexture.g();
            eVar.b(this.hudTexture);
        }
        this.backgroundTexture = null;
        this.fishSheetTexture = null;
        this.fontTexture = null;
        this.hudTexture = null;
    }

    public void a(Configuration configuration) {
        if (this.isPortraitLayout && configuration.orientation == 2) {
            this.virtualWorldWidth = Math.max(this.screenWidth, this.screenHeight);
            if (this.wasLandscapeAtStart) {
                this.virtualWorldWidth *= this.screenWidth / this.screenHeight;
            }
            this.isPortraitLayout = false;
        }
        if (!this.isPortraitLayout && configuration.orientation == 1) {
            this.virtualWorldWidth = Math.max(this.screenWidth, this.screenHeight);
            if (this.screenHeight > this.screenWidth) {
                this.virtualWorldWidth *= this.screenHeight;
                this.virtualWorldWidth /= this.screenWidth;
            } else {
                this.virtualWorldWidth *= this.screenWidth;
                this.virtualWorldWidth /= this.screenHeight;
            }
            this.isPortraitLayout = true;
        }
    }

    public void onTouchFeed(float f, float f2, float f3) {
        if (System.currentTimeMillis() - this.lastTapTime < 500 && this.currentFoodItem != null) {
            b(f, f2);
        } else {
            c(f, f2);
        }
        this.aK = f3;
        this.aM = false;
        this.aN = 0;
        if (this.coinListenerRef.get() != null) {
            this.coinListenerRef.get().c(6);
        }
    }

    private void b(float f, float f2) {
        int i;
        boolean z;
        FishSprite qVar;
        float f3;
        int i2;
        this.lastTapTime = 0L;
        float f4 = 60.0f;
        int i3 = -1;
        float f5 = Float.MAX_VALUE;
        int i4 = 0;
        while (i4 < this.fishSprites.size()) {
            FishSprite qVar2 = this.fishSprites.get(i4);
            if (!qVar2.isBusy) {
                float sqrt = (float) Math.sqrt(Math.pow(((ScreenshotHelper - (qVar2.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f)))) / this.touchScaleX) - qVar2.i(), 2.0d) + Math.pow((f2 / this.touchScaleY) - qVar2.j(), 2.0d));
                if (sqrt < f5) {
                    float f6 = sqrt / (qVar2.swimSpeed * 2.0f);
                    if (qVar2.prefersUpperZone || qVar2.verticalZonePreference < 0.85d) {
                        f5 = sqrt;
                        i2 = i4;
                        f3 = f6;
                    } else {
                        if (Math.min((this.screenHeight - (qVar2.v() / 2.0f)) / this.touchScaleY, ((f2 - (qVar2.v() / 2.0f)) / this.touchScaleY) + (10.0f * f6)) >= qVar2.verticalZonePreference * (this.screenHeight / this.touchScaleY)) {
                            i3 = i4;
                        }
                        f5 = sqrt;
                        i2 = i3;
                        f3 = f6;
                    }
                    i4++;
                    f4 = f3;
                    i3 = i2;
                }
            }
            f3 = f4;
            i2 = i3;
            i4++;
            f4 = f3;
            i3 = i2;
        }
        float f7 = 0.0f;
        if (i3 > -1 && i3 < this.fishSprites.size() && this.fishSprites.get(i3) != null) {
            f7 = this.fishSprites.get(i3).parallaxDepth;
        }
        int i5 = 0;
        while (true) {
            if (i5 >= 5) {
                i = -1;
                z = false;
                break;
            }
            float h = (ScreenshotHelper - ((this.camera.h() - (this.virtualWorldWidth / 2.0f)) * f7)) / this.touchScaleX;
            if (this.foodPelletProjectiles[i5] != null) {
                if (this.foodPelletProjectiles[i5].isActive()) {
                    i5++;
                } else {
                    this.foodPelletProjectiles[i5].parallaxDepth = f7;
                    this.pelletState[i5] = 1;
                    this.pelletX[i5] = h;
                    this.pelletY[i5] = f2 / this.touchScaleY;
                    this.pelletDuration[i5] = f4;
                    z = true;
                    i = i5;
                    break;
                }
            } else {
                this.foodPelletProjectiles[i5] = new FoodPelletProjectile(h, f2 / this.touchScaleY, this.screenHeight / this.touchScaleY, this.TankBackgroundDefinition, f7, this.virtualWorldWidth / 2.0f, this.isPortraitLayout);
                this.pelletState[i5] = 2;
                this.pelletDuration[i5] = f4;
                z = true;
                i = i5;
                break;
            }
        }
        if (i3 > -1 && i3 < this.fishSprites.size() && z && i >= 0 && (qVar = this.fishSprites.get(i3)) != null) {
            this.pelletTargetX[i] = (ScreenshotHelper - (qVar.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f)))) / this.touchScaleX;
            this.pelletTargetY[i] = Math.min((this.screenHeight - (qVar.v() / 2.0f)) / this.touchScaleY, ((f2 - (qVar.v() / 2.0f)) / this.touchScaleY) + (10.0f * f4));
            this.pelletFishIndex[i] = i3;
        }
    }

    private void c(float f, float f2) {
        this.lastTapTime = System.currentTimeMillis();
        this.lastTouchX = f;
        this.lastTouchY = f2;
        synchronized (this.fishToStartleIndices) {
            for (int i = 0; i < this.fishSprites.size(); i++) {
                if (!this.fishSprites.get(i).isBusy) {
                    this.fishToStartleIndices.add(Integer.valueOf(i));
                }
            }
        }
    }

    public void onTouchScroll(float f) {
        this.aL = f - this.aK;
        if (this.aN >= 6 || Math.abs(this.aL) > 10.0f) {
            this.aM = true;
        }
        float h = this.camera.h() - this.aL;
        this.aK = f;
        if (GlScreenshotCapture > this.virtualWorldWidth - (this.screenWidth / 2) || h < this.screenWidth / 2) {
            h = this.camera.h();
        }
        this.camera.a(h, this.camera.i());
        if (Math.abs(this.aL) >= 1.0f) {
            this.aN++;
        }
    }

    public void centerCamera() {
        this.camera.a(this.virtualWorldWidth / 2.0f, this.camera.i());
    }

    public void onTouchFeedFish(float f, float f2, List<String> list) {
        float f3;
        int nextInt;
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.aM) {
            if (this.isPortraitLayout) {
                f3 = this.camera.h() - (this.virtualWorldWidth / 2.0f);
            } else {
                f3 = 0.0f;
            }
            if (this.fishFoodSprite != null && this.fishFoodSprite.b(f, f2) && this.aY) {
                int nextInt2 = b.nextInt(10) + 1;
                if (this.tankEventListenerRef.get() != null) {
                    this.tankEventListenerRef.get().a(nextInt2);
                    ((com.bionicpanda.aquapets.utilities.FriendTankEventListener) this.tankEventListenerRef.get()).d();
                }
                a(this.fishFoodSprite.i(), this.fishFoodSprite.j(), nextInt2, true);
                this.hudCoins += nextInt2;
                this.coinText.a(PlayerData.csf + this.hudCoins);
                this.aE.add(this.fishFoodSprite);
                this.aY = false;
            }
            synchronized (this.fishToWanderIndices) {
                for (int i5 = 0; i5 < this.fishSprites.size(); i5++) {
                    FishSprite qVar = this.fishSprites.get(i5);
                    if (qVar.b(ScreenshotHelper - ((qVar.parallaxDepth * f3) * this.touchScaleX), f2) && !qVar.isBusy) {
                        if (qVar.isGlowing()) {
                            qVar.stopGlowing();
                            int i6 = -1;
                            int i7 = -1;
                            int i8 = 0;
                            while (i8 < list.size()) {
                                if (this.applicationRef.get().u().a(list.get(i8)).c > i7) {
                                    i3 = this.applicationRef.get().u().a(list.get(i8)).c;
                                    i4 = i8;
                                } else {
                                    i3 = i7;
                                    i4 = i6;
                                }
                                i8++;
                                i6 = i4;
                                i7 = i3;
                            }
                            if (i5 == this.dailyPearlFishIndex) {
                                int i9 = this.applicationRef.get().u().a(list.get(i6)).o;
                                this.hudPearls += i9;
                                this.pearlText.a(PlayerData.csf + this.hudPearls);
                                ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) this.tankEventListenerRef.get()).b(i9);
                                ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) this.tankEventListenerRef.get()).a(false);
                                a(qVar.i() + (qVar.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (qVar.d_() / 2.0f), qVar.j() - 10.0f, i9, false);
                            } else {
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < list.size()) {
                                    if (this.applicationRef.get().u().a(list.get(i10)).c <= i11 || !this.fishSprites.get(i5).acceptedFoodIds.contains(list.get(i10))) {
                                        i = i11;
                                        i2 = i12;
                                    } else {
                                        i = this.applicationRef.get().u().a(list.get(i10)).c;
                                        i2 = i10;
                                    }
                                    i10++;
                                    i12 = i2;
                                    i11 = i;
                                }
                                if (i12 > -1) {
                                    FishFoodItem a2 = this.applicationRef.get().getFoodCatalog().getFood(list.get(i12));
                                    nextInt = b.nextInt((a2.tankZonePreferred - a2.isStationary) + 1) + a2.isStationary;
                                } else {
                                    FishFoodItem a3 = this.applicationRef.get().getFoodCatalog().getFood(list.get(i6));
                                    nextInt = b.nextInt((a3.acceleration - a3.maxSpeed) + 1) + a3.maxSpeed;
                                }
                                int i13 = nextInt * this.fishSprites.get(i5).coinRewardMultiplier;
                                this.hudCoins += i13;
                                this.coinText.a(PlayerData.csf + this.hudCoins);
                                if (this.tankEventListenerRef.get() != null) {
                                    this.tankEventListenerRef.get().a(i13);
                                }
                                a(this.fishSprites.get(i5).i() + (this.fishSprites.get(i5).parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (this.fishSprites.get(i5).d_() / 2.0f), this.fishSprites.get(i5).j() - 10.0f, i13, true);
                            }
                            if (this.tankEventListenerRef.get() != null) {
                                ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) this.tankEventListenerRef.get()).a(this.fishSprites.get(i5).fishId);
                                ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) this.tankEventListenerRef.get()).b(true);
                            }
                            if (this.coinListenerRef.get() != null) {
                                this.coinListenerRef.get().c(11);
                            }
                        } else {
                            this.fishToWanderIndices.add(Integer.valueOf(i5));
                        }
                    }
                }
            }
        }
    }

    public void onTouchDown(float f, float f2) {
        float f3;
        boolean z;
        boolean z2 = false;
        if (this.isPortraitLayout) {
            f3 = this.camera.h() - (this.virtualWorldWidth / 2.0f);
        } else {
            f3 = 0.0f;
        }
        synchronized (this.fishToWanderIndices) {
            int i = 0;
            while (ScreenshotCaptureCallback < this.fishSprites.size()) {
                if (this.fishSprites.get(i).b(ScreenshotHelper - (this.touchScaleX * (this.fishSprites.get(i).parallaxDepth * f3)), f2)) {
                    this.fishToWanderIndices.add(Integer.valueOf(i));
                    z = true;
                } else {
                    z = z2;
                }
                i++;
                z2 = z;
            }
        }
        if (!z2) {
            c(f, f2);
        }
    }

    public void setCameraScrollRatio(float f) {
        int i = this.screenWidth;
        if (this.isPortraitLayout != this.wasLandscapeAtStart) {
            i = this.screenHeight;
        }
        if (this.camera != null && this.isPortraitLayout) {
            this.camera.a((ScreenshotCaptureCallback / 2) + ((this.virtualWorldWidth - i) * f), this.camera.i());
        }
    }

    private void showFloatingRewardText(float f, float f2, int i, boolean z) {
        String format;
        Resources resources = this.resourcesRef.get();
        if (z) {
            if (ScreenshotCaptureCallback == 1) {
                format = resources.getString(R.string.basetank_add_coin);
            } else {
                format = String.format(resources.getString(R.string.basetank_add_coins), Integer.valueOf(i));
            }
        } else if (ScreenshotCaptureCallback == 1) {
            format = resources.getString(R.string.basetank_add_pearl);
        } else {
            format = String.format(resources.getString(R.string.basetank_add_pearls), Integer.valueOf(i));
        }
        org.anddev.andengine.d.f.PlayerAchievementDefinition playerAchievementDefinitionVar = new org.anddev.andengine.d.f.a(f, f2, this.gameFont, format, org.anddev.andengine.g.e.CENTER, format.length());
        aVar.b(PlatformUtil.IS_HONEYCOMB_OR_NEWER ? 1.0f : 0.853f, PlatformUtil.IS_HONEYCOMB_OR_NEWER ? 0.843f : 0.853f, PlatformUtil.IS_HONEYCOMB_OR_NEWER ? 0.0f : 0.853f);
        org.anddev.andengine.d.a.TextureLoader[] dVarArr = new org.anddev.andengine.d.a.d[3];
        dVarArr[0] = new org.anddev.andengine.d.a.k(3.0f, PlatformUtil.IS_HONEYCOMB_OR_NEWER ? 0.8f : 1.0f, PlatformUtil.IS_HONEYCOMB_OR_NEWER ? 1.0f : 1.2f);
        dVarArr[1] = new org.anddev.andengine.d.a.a(3.0f, 1.0f, 0.0f);
        dVarArr[2] = new org.anddev.andengine.d.a.h(3.0f, f2, f2 - 8.0f);
        org.anddev.andengine.d.a.ScreenshotCaptureCallback screenshotCaptureCallbackVar = new org.anddev.andengine.d.a.i(dVarArr);
        iVar.a(new org.anddev.andengine.g.a.f<org.anddev.andengine.d.b>() { // from class: com.bionicpanda.aquapets.game.TankSceneController.1
            @Override // org.anddev.andengine.g.a.f
            public void a(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
                synchronized (TankSceneController.this.aE) {
                    TankSceneController.this.aE.add(bVar);
                }
            }

            @Override // org.anddev.andengine.g.a.f
            public void b(org.anddev.andengine.g.a.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.PlayerAchievementCatalog playerAchievementCatalogVar) {
            }
        });
        aVar.a(770, 771);
        aVar.a(iVar);
        synchronized (this.aC) {
            this.aC.add(aVar);
        }
    }

    public org.anddev.andengine.d.c.b createScene(int i) {
        return a(i, PlayerData.csf, 0, 0, 0);
    }

    public org.anddev.andengine.d.c.b createSceneWithFriend(int i, String str) {
        return a(i, str, 0, 0, 0);
    }

    public org.anddev.andengine.d.c.b createSceneWithParams(int i, String str, int i2, int i3, int i4) {
        l();
        final org.anddev.andengine.d.c.PlayerAchievementCatalog playerAchievementCatalogVar = new org.anddev.andengine.d.c.b();
        bVar.e(this.touchScaleX);
        bVar.f(this.touchScaleY);
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.9
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (TankSceneController.this.isSceneActive) {
                    synchronized (TankSceneController.this.aE) {
                        Iterator it = TankSceneController.this.aE.iterator();
                        while (it.hasNext()) {
                            TankSceneController.this.pelletEntityLayer.c((org.anddev.andengine.d.b) it.next());
                        }
                        TankSceneController.this.aE.clear();
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.10
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (TankSceneController.this.isSceneActive && TankSceneController.this.aF) {
                    bVar.c(TankSceneController.this.renderHelper);
                    TankSceneController.this.renderHelper = null;
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.11
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (TankSceneController.this.isSceneActive) {
                    synchronized (TankSceneController.this.aC) {
                        Iterator it = TankSceneController.this.aC.iterator();
                        while (it.hasNext()) {
                            TankSceneController.this.pelletEntityLayer.b((org.anddev.andengine.d.f.a) it.next());
                        }
                        TankSceneController.this.aC.clear();
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.12
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (TankSceneController.this.isSceneActive) {
                    int i5 = 0;
                    while (true) {
                        int i6 = i5;
                        if (i6 < 5) {
                            if (TankSceneController.this.pelletDuration[i6] > 0.0f) {
                                if (TankSceneController.this.pelletState[i6] == 1) {
                                    TankSceneController.this.foodPelletProjectiles[i6].a_(TankSceneController.this.pelletX[i6], TankSceneController.this.pelletY[i6]);
                                    TankSceneController.this.foodPelletProjectiles[i6].drop(TankSceneController.this.pelletDuration[i6]);
                                    TankSceneController.this.pelletState[i6] = -1;
                                } else if (TankSceneController.this.pelletState[i6] == 2) {
                                    TankSceneController.this.pelletEntityLayer.b(TankSceneController.this.foodPelletProjectiles[i6]);
                                    TankSceneController.this.foodPelletProjectiles[i6].drop(TankSceneController.this.pelletDuration[i6]);
                                    TankSceneController.this.pelletState[i6] = -1;
                                }
                                if (TankSceneController.this.pelletFishIndex[i6] >= 0) {
                                    ((FishSprite) TankSceneController.this.fishSprites.get(TankSceneController.this.pelletFishIndex[i6])).k();
                                    ((FishSprite) TankSceneController.this.fishSprites.get(TankSceneController.this.pelletFishIndex[i6])).swimToFoodPellet(TankSceneController.this.pelletTargetX[i6], TankSceneController.this.pelletTargetY[i6], TankSceneController.this.pelletDuration[i6], TankSceneController.this.TankBackgroundDefinition.b(), TankSceneController.this.currentFoodItem.id);
                                    ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) TankSceneController.this.tankEventListenerRef.get()).b(TankSceneController.this.currentFoodItem.id);
                                    TankSceneController.this.pelletFishIndex[i6] = -1;
                                }
                                TankSceneController.this.pelletDuration[i6] = -1.0f;
                            }
                            i5 = i6 + 1;
                        } else {
                            return;
                        }
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.13
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                if (TankSceneController.this.isSceneActive) {
                    synchronized (TankSceneController.this.fishToStartleIndices) {
                        Iterator it = TankSceneController.this.fishToStartleIndices.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ((FishSprite) TankSceneController.this.fishSprites.get(intValue)).k();
                            ((FishSprite) TankSceneController.this.fishSprites.get(intValue)).reactToNearbyTap(TankSceneController.this.lastTouchX, TankSceneController.this.lastTouchY, TankSceneController.this.camera.h());
                        }
                        TankSceneController.this.fishToStartleIndices.clear();
                    }
                }
            }
        });
        bVar.a(new org.anddev.andengine.c.b.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.14
            @Override // org.anddev.andengine.c.b.a
            public void a_(float f) {
                synchronized (TankSceneController.this.fishToWanderIndices) {
                    Iterator it = TankSceneController.this.fishToWanderIndices.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ((FishSprite) TankSceneController.this.fishSprites.get(intValue)).k();
                        ((FishSprite) TankSceneController.this.fishSprites.get(intValue)).fleeHorizontally(TankSceneController.b.nextFloat() - 0.5f);
                        ((FishSprite) TankSceneController.this.fishSprites.get(intValue)).a((long) (320.0f + (TankSceneController.b.nextFloat() * 60.0f)));
                    }
                    TankSceneController.this.fishToWanderIndices.clear();
                }
            }
        });
        m();
        n();
        bVar.a(this.finishListenerRef.get());
        bVar.a((org.anddev.andengine.d.c.a.c) this.parallaxScroller);
        b(i, str);
        if (this.i.size() > 0) {
            int i5 = 0;
            while (true) {
                int i6 = i5;
                if (i6 >= this.fishSprites.size()) {
                    break;
                }
                this.fishSprites.get(i6).a((long) ((60.0f * b.nextFloat()) + 320.0f));
                this.fishEntityLayer.b(this.fishSprites.get(i6));
                i5 = i6 + 1;
            }
        }
        this.pelletEntityLayer.b(this.renderHelper);
        if (this.aZ) {
            b(i2, i3, i4);
        }
        if (this.aY) {
            o();
        }
        bVar.b(this.fishEntityLayer);
        bVar.b(this.pelletEntityLayer);
        e();
        return bVar;
    }

    private void l() {
        this.backgroundNearastShakeTimeMs = System.currentTimeMillis();
        this.fishSprites = new ArrayList<>();
        this.renderHelper = new RenderHelper();
        this.aF = false;
        if (this.I && this.isPortraitLayout) {
            this.touchScaleX = 2.0f;
            this.touchScaleY = 2.0f;
        } else if (this.isPortraitLayout) {
            this.touchScaleX = 1.0f;
            this.touchScaleY = 1.0f;
        } else {
            this.touchScaleX = 0.75f;
            this.touchScaleY = 0.75f;
        }
        if (this.isPortraitLayout != this.wasLandscapeAtStart) {
            this.touchScaleX *= this.screenWidth / this.screenHeight;
            this.touchScaleY *= this.screenHeight / this.screenWidth;
        }
        this.foodPelletProjectiles = new FoodPelletProjectile[5];
        this.pelletEntityLayer = new EntityLayer();
        this.fishEntityLayer = new EntityLayer();
        this.aE = new ArrayList<>();
        this.fishToStartleIndices = new ArrayList<>();
        this.fishToWanderIndices = new ArrayList<>();
        this.aC = new ArrayList<>();
        this.pelletX = new float[5];
        this.pelletY = new float[5];
        this.pelletTargetX = new float[5];
        this.pelletTargetY = new float[5];
        this.pelletDuration = new float[5];
        this.pelletFishIndex = new int[5];
        this.pelletState = new int[5];
        for (int i = 0; i < 5; i++) {
            this.pelletFishIndex[i] = -1;
            this.pelletState[i] = -1;
        }
        a(this.tankEventListenerRef.get().c_());
    }

    private void m() {
        this.parallaxScroller = new ParallaxScroller(this.m, this.n, this.o, this.virtualWorldWidth / 2.0f, this.touchScaleX, this.isPortraitLayout);
        float c = this.screenHeight - (this.backgroundMid.c() * (1.0f - ((1.0f - this.touchScaleY) / 2.0f)));
        float c2 = this.screenHeight - (this.backgroundNear.c() * (1.0f - ((1.0f - this.touchScaleY) / 2.0f)));
        ParallaxLayer parallaxLayerVar = new ParallaxLayer(0.0f, new org.anddev.andengine.d.e.d(0.0f, -(this.backgroundFar.c() * ((1.0f - this.touchScaleY) / 2.0f)), this.backgroundFar));
        ParallaxLayer parallaxLayerVar2 = new ParallaxLayer(0.16666667f, new org.anddev.andengine.d.e.d(0.0f, c, this.backgroundMid));
        ParallaxLayer auVar3 = new ParallaxLayer(0.33333334f, new org.anddev.andengine.d.e.d(0.0f, c2, this.backgroundNear));
        auVar2.a(this.touchScaleX);
        auVar3.a(this.touchScaleX);
        auVar.a(this.touchScaleX);
        auVar2.b(this.touchScaleY);
        auVar3.b(this.touchScaleY);
        auVar.b(this.touchScaleY);
        this.parallaxScroller.a(auVar);
        this.parallaxScroller.a(auVar2);
        this.parallaxScroller.a(auVar3);
        this.parallaxScroller.b(3.0f);
    }

    private void n() {
        float f;
        float nextFloat;
        this.ParallaxLayer = new ArrayList<>();
        if (this.i != null && this.i.size() > 0) {
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= 5) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    int i4 = i3;
                    if (i4 < this.fishSlotsByLayer[i2].size()) {
                        TankFishSlot slot = this.fishSlotsByLayer[i2].get(i4);
                        float f2 = slot.f308a.tankZonePreferred;
                        boolean z = slot.f308a.prefersUpperTankZone;
                        if (f2 >= 0.85f && !z) {
                            f = 0.0f;
                        } else {
                            f = (slot.f308a.parallaxLayer * 0.4f) + 1.0f;
                        }
                        int i5 = slot.b;
                        float b2 = this.fishTextureRegions.get(slot.c).b();
                        float c = this.fishTextureRegions.get(slot.c).c();
                        int i6 = 0;
                        while (true) {
                            int i7 = i6;
                            if (i7 < i5) {
                                float nextFloat2 = ((b.nextFloat() * (this.screenWidth - (b2 / 10.0f))) + (this.virtualWorldWidth / 2.0f)) - (this.screenWidth / 2);
                                if (z) {
                                    nextFloat = b.nextFloat() * ((this.screenHeight * f2) - c);
                                } else {
                                    nextFloat = (b.nextFloat() * ((this.screenHeight * (1.0f - f2)) - c)) + (this.screenHeight * f2);
                                }
                                boolean z2 = false;
                                if (this.aS.containsKey(slot.f308a.id)) {
                                    z2 = i7 < this.aS.get(slot.f308a.id).intValue();
                                }
                                float f3 = this.virtualWorldWidth;
                                if (this.wasLandscapeAtStart && !this.isPortraitLayout) {
                                    f3 = this.screenWidth;
                                }
                                this.fishSprites.add(new FishSprite(nextFloat2 / this.touchScaleX, nextFloat / this.touchScaleY, this.fishTextureRegions.get(slot.c).r(), f, slot.f308a.maxSpeed * this.D, f2, z, this.screenWidth, this.screenHeight, f3, this.touchScaleX, this.touchScaleY, this.isPortraitLayout, slot.f308a.displaySize, slot.f308a.id, z2, slot.f308a.acceptedFoodIds));
                                if (z2) {
                                    com.bionicpanda.aquapets.utilities.LogUtil.a("SPAM SET GLOW!", new Object[0]);
                                    this.fishSprites.get(this.fishSprites.size() - 1).startGlowing();
                                }
                                if (this.aT && z2) {
                                    this.ParallaxLayer.add(Integer.valueOf(this.fishSprites.size() - 1));
                                }
                                i6 = i7 + 1;
                            }
                        }
                        i3 = i4 + 1;
                    }
                }
                i = i2 + 1;
            }
            if (this.ParallaxLayer.size() > 0) {
                this.dailyPearlFishIndex = this.ParallaxLayer.get(b.nextInt(this.ParallaxLayer.size())).intValue();
            } else {
                this.dailyPearlFishIndex = -1;
            }
            int i8 = 0;
            while (true) {
                int i9 = i8;
                if (i9 < this.fishSprites.size()) {
                    this.fishSprites.get(i9).wanderToRandomPoint();
                    i8 = i9 + 1;
                } else {
                    return;
                }
            }
        }
    }

    private void b(int i, String str) {
        if (ScreenshotCaptureCallback != 0) {
            this.hudSceneLayer = new org.anddev.andengine.c.a.a.a();
            p();
            switch (i) {
                case 1:
                    e(!this.contextRef.get().getResources().getBoolean(R.bool.is_device_kindle));
                    break;
                case 2:
                    e(false);
                    break;
                case 3:
                    a(str);
                    break;
            }
            this.camera.a(this.hudSceneLayer);
        }
    }

    private void e(boolean z) {
        org.anddev.andengine.d.e.TextureLoader textureLoaderVar = new org.anddev.andengine.d.e.d(14.0f, (this.screenHeight - this.iconStorage.c()) - 14, this.iconTankShop) { // from class: com.bionicpanda.aquapets.game.TankSceneController.15
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("STORE SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).d();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d(((this.screenWidth - this.iconStorage.b()) - 14) - 8, (this.screenHeight - this.iconStorage.c()) - 14, this.iconStorage) { // from class: com.bionicpanda.aquapets.game.TankSceneController.16
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("STORAGE SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).e();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar3 = new org.anddev.andengine.d.e.d(14.0f, this.iconBackArrow.c() + 29, this.iconCamera) { // from class: com.bionicpanda.aquapets.game.TankSceneController.2
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("CAMERA SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).a(TankSceneController.this.renderHelper, TankSceneController.this.fishEntityLayer);
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar4 = new org.anddev.andengine.d.e.d((this.screenWidth - this.iconStorage.b()) / 2, dVar3.j(), this.iconWallpaper) { // from class: com.bionicpanda.aquapets.game.TankSceneController.3
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                Toast toast = new Toast((Context) TankSceneController.this.contextRef.get());
                TextView textView = new TextView((Context) TankSceneController.this.contextRef.get());
                textView.setText(((Resources) TankSceneController.this.resourcesRef.get()).getString(R.string.basetank_tap_warning));
                textView.setBackgroundColor(-9653792);
                textView.setPadding(10, 15, 10, 15);
                textView.setTextSize(18.0f);
                textView.setTextColor(-1);
                textView.setTypeface(BPApplication.a());
                toast.setView(textView);
                toast.setGravity(17, 0, 0);
                toast.setDuration(1);
                toast.show();
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).f();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar5 = new org.anddev.andengine.d.e.d(((this.screenWidth - this.iconStorage.b()) - 14) - 8, dVar3.j(), this.iconMessage) { // from class: com.bionicpanda.aquapets.game.TankSceneController.4
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).a(true, false);
                return true;
            }
        };
        Resources resources = this.resourcesRef.get();
        this.storageLabel = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar2.j() + dVar2.v()) - this.AnimationFinishedListener, this.gameFont, resources.getString(R.string.basetank_storage), org.anddev.andengine.g.e.LEFT, 7);
        this.storageLabel.a_((dVar2.i() - (this.storageLabel.d_() / 2.0f)) + (dVar2.d_() / 2.0f), this.storageLabel.j());
        this.shareLabel = new org.anddev.andengine.d.f.a(dVar.i(), (dVar.j() + dVar.v()) - this.AnimationFinishedListener, this.gameFont, resources.getString(R.string.basetank_store), org.anddev.andengine.g.e.LEFT, 5);
        this.shareLabel.a_((dVar.i() - (this.shareLabel.d_() / 2.0f)) + (dVar.d_() / 2.0f), this.shareLabel.j());
        this.messageLabel = new org.anddev.andengine.d.f.a(dVar3.i(), (dVar3.j() + dVar3.v()) - this.AnimationFinishedListener, this.gameFont, resources.getString(R.string.basetank_share), org.anddev.andengine.g.e.LEFT, 5);
        this.messageLabel.a_((dVar3.i() - (this.messageLabel.d_() / 2.0f)) + (dVar3.d_() / 2.0f), this.messageLabel.j());
        this.shopLabel = new org.anddev.andengine.d.f.a(dVar5.i(), (dVar4.j() + dVar4.v()) - this.AnimationFinishedListener, this.gameFont, resources.getString(R.string.basetank_message), org.anddev.andengine.g.e.LEFT, 9);
        this.shopLabel.a_((dVar5.i() - (this.shopLabel.d_() / 2.0f)) + (dVar4.d_() / 2.0f), this.shopLabel.j());
        this.wallpaperLabel = new org.anddev.andengine.d.f.a(dVar4.i(), (dVar4.j() + dVar4.v()) - this.AnimationFinishedListener, this.gameFont, resources.getString(R.string.basetank_wallpaper), org.anddev.andengine.g.e.LEFT, 9);
        this.wallpaperLabel.a_((dVar4.i() - (this.wallpaperLabel.d_() / 2.0f)) + (dVar4.d_() / 2.0f), this.wallpaperLabel.j());
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar);
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar2);
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar3);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar2);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar3);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.storageLabel);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.shareLabel);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.messageLabel);
        if (z) {
            this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar4);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.wallpaperLabel);
            this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar4);
        }
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar5);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar5);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.shopLabel);
    }

    private void a(String str) {
        String format;
        float f = 14.0f;
        Resources resources = this.resourcesRef.get();
        if (str.length() > 16) {
            format = String.format(resources.getString(R.string.basetank_tank_label), str.substring(0, 16), "...");
        } else {
            format = String.format(resources.getString(R.string.basetank_tank_label), str, PlayerData.csf);
        }
        org.anddev.andengine.d.f.PlayerAchievementDefinition playerAchievementDefinitionVar = new org.anddev.andengine.d.f.a(this.screenWidth / 2, this.coinText.j() + this.coinText.v() + 8.0f, this.gameFont, format, org.anddev.andengine.g.e.CENTER, 26);
        aVar.a_((this.screenWidth - aVar.d_()) - 14.0f, aVar.j());
        this.hudSceneLayer.b((org.anddev.andengine.d.b) aVar);
        if (!this.bd || !this.isScreenshotMode) {
            this.be = new org.anddev.andengine.d.e.d(f, aVar.j() + aVar.v() + 8.0f, this.iconCamera) { // from class: com.bionicpanda.aquapets.game.TankSceneController.5
                @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
                public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("CAMERA SPRITE TOUCHED", new Object[0]);
                    if (!TankSceneController.this.bd) {
                        ((com.bionicpanda.aquapets.utilities.FriendTankSceneListener) TankSceneController.this.finishListenerRef.get()).a_();
                        return true;
                    }
                    ((com.bionicpanda.aquapets.utilities.FriendTankSceneListener) TankSceneController.this.finishListenerRef.get()).f();
                    TankSceneController.this.hudSceneLayer.b((org.anddev.andengine.d.c.e) TankSceneController.this.be);
                    return true;
                }
            };
            this.messageLabel = new org.anddev.andengine.d.f.a(this.be.i(), (this.be.j() + this.be.v()) - this.AnimationFinishedListener, this.gameFont, this.bd ? resources.getString(R.string.tankAddFrnd) : resources.getString(R.string.tankSendGift), org.anddev.andengine.g.e.CENTER, 20);
            this.messageLabel.a_(Math.max(0.0f, (this.be.i() - (this.messageLabel.d_() / 2.0f)) + (this.be.d_() / 2.0f)), this.messageLabel.j());
            this.hudSceneLayer.a((org.anddev.andengine.d.c.e) this.be);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.be);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.messageLabel);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("TANK TITLE POS = " + aVar.i() + "," + aVar.j(), new Object[0]);
        org.anddev.andengine.d.e.TextureLoader textureLoaderVar = new org.anddev.andengine.d.e.d((this.screenWidth - 14) - this.iconMessage.b(), aVar.j() + aVar.v(), this.iconMessage) { // from class: com.bionicpanda.aquapets.game.TankSceneController.6
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.FriendTankSceneListener) TankSceneController.this.finishListenerRef.get()).a(false, !TankSceneController.this.bc);
                return true;
            }
        };
        this.shopLabel = new org.anddev.andengine.d.f.a(dVar.i(), (dVar.j() + dVar.v()) - this.AnimationFinishedListener, this.gameFont, resources.getString(R.string.basetank_message), org.anddev.andengine.g.e.LEFT, 9);
        this.shopLabel.a_((dVar.i() - (this.shopLabel.d_() / 2.0f)) + (dVar.d_() / 2.0f), this.shopLabel.j());
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.shopLabel);
        if (this.bc) {
            org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d((this.screenWidth - this.iconWallpaper.b()) / 2, aVar.v() + aVar.j(), this.iconWallpaper) { // from class: com.bionicpanda.aquapets.game.TankSceneController.7
                @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
                public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                    if (!TankSceneController.this.bc) {
                        ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).f();
                    } else if (!l.bg) {
                        boolean unused = l.bg = true;
                        ((com.bionicpanda.aquapets.utilities.FriendTankSceneListener) TankSceneController.this.finishListenerRef.get()).e();
                    }
                    return true;
                }
            };
            this.wallpaperLabel = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar.j() + dVar.v()) - this.AnimationFinishedListener, this.gameFont, this.bc ? resources.getString(R.string.tankNextTank) : resources.getString(R.string.tankTrading), org.anddev.andengine.g.e.LEFT, 15);
            this.wallpaperLabel.a_((dVar2.i() - (this.wallpaperLabel.d_() / 2.0f)) + (dVar2.d_() / 2.0f), this.wallpaperLabel.j());
            this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar2);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar2);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.wallpaperLabel);
        }
    }

    private void b(int i, int i2, int i3) {
    }

    private void o() {
        this.fishFoodSprite = new FishFoodSprite((((b.nextFloat() * (this.screenWidth - this.TankBackgroundDefinition.b())) + (this.virtualWorldWidth / 2.0f)) - (this.screenWidth / 2)) / this.touchScaleX, ((b.nextFloat() * ((this.screenHeight * 0.5f) - this.TankBackgroundDefinition.c())) + (this.screenHeight * 0.2f)) / this.touchScaleY, this.TankBackgroundDefinition, (b.nextFloat() * 20.0f) + 5.0f);
        this.fishFoodSprite.startBobbingCycle();
        this.pelletEntityLayer.b(this.fishFoodSprite);
    }

    private void p() {
        org.anddev.andengine.d.e.TextureLoader textureLoaderVar = new org.anddev.andengine.d.e.d(22.0f, 19.0f, this.iconBackArrow) { // from class: com.bionicpanda.aquapets.game.TankSceneController.8
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.PlayerAchievementDefinition playerAchievementDefinitionVar, float f, float f2) {
                ((com.bionicpanda.aquapets.utilities.FinishListener) TankSceneController.this.finishListenerRef.get()).h();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d(14.0f + dVar.d_() + 10.0f, 6.0f, this.iconLevelStar);
        this.backgroundNearevelText = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar2.v() / 2.0f) + 6.0f, this.gameFont, PlayerData.csf + (this.hudLevel + 1), org.anddev.andengine.g.e.LEFT, 3);
        this.backgroundNearevelText.a_((dVar2.i() - (this.backgroundNearevelText.d_() / 2.0f)) + (dVar2.d_() / 2.0f), (dVar2.j() + (dVar2.v() / 2.0f)) - (this.backgroundNearevelText.v() / 2.0f));
        this.pearlText = new org.anddev.andengine.d.f.a(0.0f, 29.5f, this.gameFont, PlayerData.csf + this.hudPearls, org.anddev.andengine.g.e.LEFT, 6);
        org.anddev.andengine.d.e.d dVar3 = new org.anddev.andengine.d.e.d(((this.screenWidth - 14) - 100) - this.pearlText.d_(), 19.0f, this.iconPearl);
        this.pearlText.a_(dVar3.i() + dVar3.d_() + 5.0f, this.pearlText.j());
        this.coinText = new org.anddev.andengine.d.f.a(0.0f, 29.5f, this.gameFont, PlayerData.csf + this.hudCoins, org.anddev.andengine.g.e.LEFT, 6);
        org.anddev.andengine.d.e.d dVar4 = new org.anddev.andengine.d.e.d(((dVar3.i() - this.coinText.d_()) - this.iconCoin.b()) - 15.0f, 19.0f, this.iconCoin);
        this.coinText.a_(dVar4.i() + dVar4.d_() + 5.0f, this.coinText.j());
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar2);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar4);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar3);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.backgroundNearevelText);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.coinText);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.pearlText);
    }

    public void updateHudCounters(int i, int i2, int i3) {
        this.hudLevel = i;
        this.hudCoins = i2;
        this.hudPearls = i3;
        if (this.backgroundNearevelText != null) {
            this.backgroundNearevelText.a(PlayerData.csf + (this.hudLevel + 1));
        }
        if (this.coinText != null) {
            this.coinText.a(PlayerData.csf + this.hudCoins);
        }
        if (this.pearlText != null) {
            this.pearlText.a(PlayerData.csf + this.hudPearls);
        }
    }

    public void onAccelerometerShake(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 2) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.backgroundNearastShakeTimeMs > 100) {
                long j = currentTimeMillis - this.backgroundNearastShakeTimeMs;
                this.backgroundNearastShakeTimeMs = currentTimeMillis;
                this.magnetometerX = sensorEvent.values[0];
                this.magnetometerY = sensorEvent.values[1];
                this.magnetometerZ = sensorEvent.values[2];
                float abs = (Math.abs(((this.magnetometerX - this.prevMagnetometerX) + (this.magnetometerY - this.prevMagnetometerY)) + (this.magnetometerZ - this.prevMagnetometerZ)) / j) * 10000.0f;
                if (abs > 1000.0f) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Shaking works? Speed = " + abs, new Object[0]);
                    if (this.fishSprites != null) {
                        synchronized (this.fishToWanderIndices) {
                            for (int i = 0; i < this.fishSprites.size(); i++) {
                                if (!this.fishSprites.get(i).isFleeingFromTap) {
                                    this.fishToWanderIndices.add(Integer.valueOf(i));
                                }
                            }
                        }
                    }
                }
                this.prevMagnetometerX = this.magnetometerX;
                this.prevMagnetometerY = this.magnetometerY;
                this.prevMagnetometerZ = this.magnetometerZ;
            }
        }
    }

    public void enableDailyPearlChest() {
        this.aY = true;
    }

    public void hideOffscreenHudButtons() {
        if (this.be != null) {
            this.be.a_(-100.0f, -100.0f);
        }
        if (this.messageLabel != null) {
            this.messageLabel.a_(-100.0f, -100.0f);
        }
    }
}

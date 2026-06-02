package com.bionicpanda.aquapets.game;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.hardware.SensorEvent;
import android.util.DisplayMetrics;
import android.util.Log;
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
    private static final String TAG = "TankSceneController";
    private static final String AQUAPETS_TAG = "com.bionicpanda.aquapets";
    private static final String DEFAULT_BG_COLOR = "2a6ab4";
    private static final String DEFAULT_BG_FAR = "tank01_top.png";
    private static final String DEFAULT_BG_MID = "tank01_mid.png";
    private static final String DEFAULT_BG_NEAR = "tank01_front.png";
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
    private org.anddev.andengine.c.a_.a_.a hudSceneLayer;
    private org.anddev.andengine.f.c.d_.b Q;
    private org.anddev.andengine.f.c.d_.b S;
    private org.anddev.andengine.d.f.a T;
    private org.anddev.andengine.d.f.a U;
    private org.anddev.andengine.d.f.a V;
    private org.anddev.andengine.f.c.d_.b W;
    private org.anddev.andengine.f.c.d_.b X;
    private org.anddev.andengine.f.c.d_.b Y;
    private org.anddev.andengine.f.c.d_.b Z;

    /* renamed from: a, reason: collision with root package name */
    public org.anddev.andengine.c.a_.a camera;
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
    private WeakReference<com.bionicpanda.aquapets.utilities.FinishListener> finishListenerRef;
    private WeakReference<com.bionicpanda.aquapets.utilities.TankEventListener> tankEventListenerRef;
    private WeakReference<com.bionicpanda.aquapets.utilities.CoinListener> coinListenerRef;
    private FishFoodSprite fishFoodSprite;
    private boolean aY;
    private boolean aZ;
    private org.anddev.andengine.f.c.d_.b aa;
    private org.anddev.andengine.f.c.d_.b ab;
    private org.anddev.andengine.d.f.a ac;
    private org.anddev.andengine.d.f.a ad;
    private org.anddev.andengine.d.f.a ae;
    private org.anddev.andengine.d.f.a af;
    private org.anddev.andengine.d.f.a ag;
    private TextureAtlas hudTexture;
    private TextureAtlas fontTexture;
    private int aj;
    private int ak;
    private int al;
    private int am;
    private float an;
    private org.anddev.andengine.f.b.a gameFont;
    private ParallaxScroller parallaxScroller;
    private FoodPelletProjectile[] foodPelletProjectiles;
    private org.anddev.andengine.f.c.d_.c ar;
    private FishFoodItem currentFoodItem;
    private int dailyPearlFishIndex;
    private ArrayList<Integer> au;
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
    private ArrayList<org.anddev.andengine.f.c.d_.c> g;
    private ArrayList<FishSprite> fishSprites;
    private HashMap<String, Integer> i;
    private org.anddev.andengine.f.c.d_.b j;
    private org.anddev.andengine.f.c.d_.b k;
    private org.anddev.andengine.f.c.d_.b l;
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

    private org.anddev.andengine.f.c.d_.b backgroundNear;
    private org.anddev.andengine.f.c.d_.b backgroundMid;
    private org.anddev.andengine.f.c.d_.b backgroundFar;
    private org.anddev.andengine.f.c.d_.b iconBackArrow;
    private org.anddev.andengine.f.c.d_.b iconLevelStar;
    private org.anddev.andengine.f.c.d_.b iconPearl;
    private org.anddev.andengine.f.c.d_.b iconCoin;
    private org.anddev.andengine.f.c.d_.b iconTankShop;
    private org.anddev.andengine.f.c.d_.b iconStorage;
    private org.anddev.andengine.f.c.d_.b iconMessage;
    private org.anddev.andengine.f.c.d_.b iconCamera;
    private org.anddev.andengine.f.c.d_.b iconWallpaper;
    private ArrayList<org.anddev.andengine.f.c.d_.c> fishTextureRegions;
    private org.anddev.andengine.d.f.a hudLevelText;
    private org.anddev.andengine.d.f.a pearlText;
    private org.anddev.andengine.d.f.a coinText;
    private org.anddev.andengine.d.f.a storageLabel;
    private org.anddev.andengine.d.f.a shareLabel;
    private org.anddev.andengine.d.f.a messageLabel;
    private org.anddev.andengine.d.f.a shopLabel;
    private org.anddev.andengine.d.f.a wallpaperLabel;

    public TankSceneController(Context context, BPApplication bPApplication) {
        this.lastShakeTimeMs = -1L;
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
        this.lastShakeTimeMs = System.currentTimeMillis();
        this.isSceneActive = false;
        this.bc = false;
        this.isScreenshotMode = false;
        bg = false;
    }

    public TankSceneController(Context context, BPApplication bPApplication, PlayerData playerData) {
        this(context, bPApplication);
        a(playerData);
    }


    private void a(PlayerData playerData) {
        updateHudFromPlayerData(playerData);
    }

    private void j() {
        if (this.hudTexture == null) {
            loadBaseHudTextures();
        }
    }

    private void a() {
        this.currentFoodItem = null;
        this.ar = null;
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
        Log.i(TAG, "createEngine");
        applyBackgroundColorComponents(DEFAULT_BG_COLOR);
        org.anddev.andengine.c.c_.a engineOptions;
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
        this.camera = new org.anddev.andengine.c.a_.a((this.virtualWorldWidth / 2.0f) - (this.screenWidth / 2), 0.0f, this.screenWidth, this.screenHeight);
        if (this.screenHeight > this.screenWidth) {
            engineOptions = new org.anddev.andengine.c.c_.a(true, org.anddev.andengine.c.c_.b.PORTRAIT, new org.anddev.andengine.c.c_.a_.c(this.screenWidth, this.screenHeight), this.camera);
            this.isPortraitLayout = true;
            this.wasLandscapeAtStart = true;
        } else {
            engineOptions = new org.anddev.andengine.c.c_.a(true, org.anddev.andengine.c.c_.b.LANDSCAPE, new org.anddev.andengine.c.c_.a_.c(this.screenWidth, this.screenHeight), this.camera);
            this.isPortraitLayout = false;
            this.wasLandscapeAtStart = false;
        }
        engineOptions.b().b();
        Log.i(TAG, "createEngine size=" + i + "x" + i2 + " portrait=" + this.isPortraitLayout
                + " clearColor=" + DEFAULT_BG_COLOR);
        return new org.anddev.andengine.c.a(engineOptions);
    }

    public void setScreenshotMode(boolean z) {
        this.isScreenshotMode = z;
    }

    public void loadFishTexturesFromEngine(org.anddev.andengine.f.c.e textureManager) {
        b(textureManager);
        k();
    }

    public static TankBackgroundDefinition resolveTankBackground(TankBackgroundCatalog catalog, String backgroundId) {
        if (catalog == null) {
            Log.w(TAG, "resolveTankBackground: catalog is null");
            return null;
        }
        String id = backgroundId != null ? backgroundId.trim() : null;
        TankBackgroundDefinition def = id != null ? catalog.a(id) : null;
        if (!isRenderableBackground(def)) {
            if (id != null && !id.equals(PlayerData.DEFAULT_TANK_BACKGROUND)) {
                Log.w(TAG, "resolveTankBackground: unusable id '" + id + "', falling back to default");
            }
            def = catalog.a(PlayerData.DEFAULT_TANK_BACKGROUND);
        }
        if (!isRenderableBackground(def)) {
            Log.w(TAG, "resolveTankBackground: default background missing or unusable in catalog");
        }
        return def;
    }

    public void loadTankBackground(TankBackgroundDefinition tankBackgroundDefinitionVar) {
        Log.i(TAG, "loadTankBackground id="
                + (tankBackgroundDefinitionVar != null ? tankBackgroundDefinitionVar.d : "null"));
        if (!isRenderableBackground(tankBackgroundDefinitionVar)) {
            Log.w(TAG, "loadTankBackground: invalid definition, using default tank01 assets");
            loadDefaultTankBackgroundAssets();
            return;
        }
        applyBackgroundColor(tankBackgroundDefinitionVar.o);
        loadBackgroundLayers(
                trimAssetPath(tankBackgroundDefinitionVar.l),
                trimAssetPath(tankBackgroundDefinitionVar.m),
                trimAssetPath(tankBackgroundDefinitionVar.n));
        if (!areBackgroundRegionsValid()) {
            Log.w(TAG, "loadTankBackground: texture load failed for id=" + tankBackgroundDefinitionVar.d + ", using default tank01 assets");
            loadDefaultTankBackgroundAssets();
        }
        logBackgroundRegionState("loadTankBackground done");
    }

    private void loadDefaultTankBackgroundAssets() {
        applyBackgroundColor(DEFAULT_BG_COLOR);
        loadBackgroundLayers(DEFAULT_BG_FAR, DEFAULT_BG_MID, DEFAULT_BG_NEAR);
        if (!areBackgroundRegionsValid()) {
            Log.e(TAG, "loadDefaultTankBackgroundAssets: failed to load gfx/backgrounds/tank01_*.png");
        } else {
            Log.i(TAG, "loadDefaultTankBackgroundAssets: tank01 layers loaded");
        }
        logBackgroundRegionState("loadDefaultTankBackgroundAssets");
    }

    private void loadBackgroundLayers(String farPath, String midPath, String nearPath) {
        Context context = this.contextRef.get();
        if (context == null) {
            Log.e(TAG, "loadBackgroundLayers: context is null");
            return;
        }
        this.backgroundTexture = new TextureAtlas(this.B, this.C, org.anddev.andengine.f.c.f.f637a);
        TextureLoader.load("gfx/backgrounds/");
        this.backgroundFar = loadBackgroundRegion(context, farPath);
        this.backgroundMid = loadBackgroundRegion(context, midPath);
        this.backgroundNear = loadBackgroundRegion(context, nearPath);
    }

    private org.anddev.andengine.f.c.d_.b loadBackgroundRegion(Context context, String assetName) {
        org.anddev.andengine.f.c.d_.b region = TextureLoader.load(this.backgroundTexture, context, assetName);
        if (!isBackgroundRegionValid(region)) {
            Log.w(TAG, "Missing tank background texture: gfx/backgrounds/" + assetName);
        } else {
            Log.i(TAG, "Loaded background asset gfx/backgrounds/" + assetName
                    + " " + region.b() + "x" + region.c());
        }
        return region;
    }

    public boolean hasValidBackgroundRegions() {
        return areBackgroundRegionsValid();
    }

    private void logBackgroundRegionState(String phase) {
        Log.i(TAG, phase + " far=" + regionSize(this.backgroundFar)
                + " mid=" + regionSize(this.backgroundMid)
                + " near=" + regionSize(this.backgroundNear)
                + " color=" + this.m + "," + this.n + "," + this.o);
    }

    private static String regionSize(org.anddev.andengine.f.c.d_.b region) {
        if (region == null) {
            return "null";
        }
        return region.b() + "x" + region.c();
    }

    private static String textureRegionUv(org.anddev.andengine.f.c.d_.b region) {
        if (region == null) {
            return "null";
        }
        return String.format("%.3f,%.3f-%.3f,%.3f", Float.valueOf(region.h()), Float.valueOf(region.i()),
                Float.valueOf(region.j()), Float.valueOf(region.k()));
    }

    private String hudIconDiagnostic() {
        return "back=" + regionSize(this.iconBackArrow)
                + " shop=" + regionSize(this.iconTankShop)
                + " storage=" + regionSize(this.iconStorage);
    }

    private void loadBaseHudTextures() {
        this.hudTexture = new TextureAtlas(this.aj, this.ak, org.anddev.andengine.f.c.f.f637a);
        TextureLoader.load("gfx/HUD/");
        this.iconBackArrow = loadHudIcon("button_back_arrow.png");
        this.iconLevelStar = loadHudIcon("icon_level_star.png");
        this.iconPearl = loadHudIcon("icon_pearl.png");
        this.iconCoin = loadHudIcon("icon_coin.png");
    }

    private static String trimAssetPath(String path) {
        if (path == null) {
            return "";
        }
        String trimmed = path.trim();
        if (trimmed.startsWith("gfx/backgrounds/")) {
            trimmed = trimmed.substring("gfx/backgrounds/".length());
        }
        int slash = trimmed.lastIndexOf('/');
        if (slash >= 0) {
            trimmed = trimmed.substring(slash + 1);
        }
        return trimmed;
    }

    private static boolean isRenderableBackground(TankBackgroundDefinition def) {
        if (def == null) {
            return false;
        }
        if (def.p != null && !def.p.equalsIgnoreCase(TankBackgroundDefinition.b)) {
            return false;
        }
        return hasAssetPath(def.l) && hasAssetPath(def.m) && hasAssetPath(def.n) && hasBgColor(def.o);
    }

    private static boolean hasAssetPath(String path) {
        return path != null && path.trim().length() > 0;
    }

    private static boolean hasBgColor(String color) {
        return color != null && color.trim().length() >= 6;
    }

    private void applyBackgroundColor(String bgColor) {
        String normalized = bgColor != null ? bgColor.trim() : "";
        if (normalized.startsWith("#")) {
            normalized = normalized.substring(1);
        }
        if (normalized.length() < 6) {
            normalized = DEFAULT_BG_COLOR;
        }
        try {
            applyBackgroundColorComponents(normalized);
        } catch (NumberFormatException e) {
            Log.w(TAG, "Invalid bgColor '" + bgColor + "', using default", e);
            applyBackgroundColorComponents(DEFAULT_BG_COLOR);
        }
    }

    private void applyBackgroundColorComponents(String hexColor) {
        this.m = Integer.parseInt(hexColor.substring(0, 2), 16) / 255.0f;
        this.n = Integer.parseInt(hexColor.substring(2, 4), 16) / 255.0f;
        this.o = Integer.parseInt(hexColor.substring(4, 6), 16) / 255.0f;
    }

    private boolean areBackgroundRegionsValid() {
        return isBackgroundRegionValid(this.backgroundFar)
                && isBackgroundRegionValid(this.backgroundMid)
                && isBackgroundRegionValid(this.backgroundNear);
    }

    private static boolean isBackgroundRegionValid(org.anddev.andengine.f.c.d_.b region) {
        return region != null && region.b() > 0 && region.c() > 0;
    }

    private org.anddev.andengine.f.c.d_.b loadHudIcon(String assetName) {
        org.anddev.andengine.f.c.d_.b region = TextureLoader.load(this.hudTexture, this.contextRef.get(), assetName);
        if (region == null) {
            Log.w(TAG, "Missing HUD texture: gfx/HUD/" + assetName);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Missing HUD texture: " + assetName, new Object[0]);
        } else if (!isBackgroundRegionValid(region)) {
            Log.w(TAG, "HUD icon has zero size: gfx/HUD/" + assetName);
        } else {
            Log.i(TAG, "Loaded HUD icon gfx/HUD/" + assetName + " " + region.b() + "x" + region.c());
        }
        return region;
    }

    public void loadOwnTankHudIcons() {
        j();
        this.iconTankShop = loadHudIcon("icon_tank_shop.png");
        this.iconStorage = loadHudIcon("icon_storage.png");
        this.iconMessage = loadHudIcon("icon_message.png");
        this.iconCamera = loadHudIcon("icon_camera.png");
        this.iconWallpaper = loadHudIcon("icon_wallpaper.png");
    }

    public void enterFishFoodMode(FishFoodItem foodItem) {
        a();
        this.currentFoodItem = foodItem;
        if (this.currentFoodItem != null) {
            TextureLoader.load("gfx/fish_food/");
            this.ar = TextureLoader.load(this.hudTexture, this.contextRef.get(), this.currentFoodItem.graphicPath, 1, 1);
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
            this.ar = TextureLoader.load(this.hudTexture, this.contextRef.get(), "gift_chest.png", 1, 1);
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
            this.ar = TextureLoader.load(this.hudTexture, this.contextRef.get(), "gift_chest.png", 1, 1);
        }
    }

    public void buildGameFont() {
        Typeface a2 = BPApplication.a();
        this.fontTexture = new TextureAtlas(this.al, this.am, org.anddev.andengine.f.c.f.f637a);
        this.gameFont = new org.anddev.andengine.f.b.a(this.fontTexture, a2, this.y, true, -1);
    }

    public boolean loadFishIntoTank(Map<String, Integer> map) {
        FishDefinition a2;
        boolean z;
        this.i = new HashMap<>(map != null ? map : new HashMap<String, Integer>());
        this.bb = -1;
        if (this.i.size() <= 0) {
            return false;
        }
        TextureLoader.load("gfx/fish/");
        this.fishTextureRegions = new ArrayList<>();
        this.fishSheetTexture = new TextureAtlas(this.z, this.A, org.anddev.andengine.f.c.f.f637a);
        this.fishSlotsByLayer = new ArrayList[5];
        for (int i = 0; i < 5; i++) {
            this.fishSlotsByLayer[i] = new ArrayList<>();
        }
        boolean z2 = false;
        for (String str : this.i.keySet()) {
            if (this.fishCatalog != null) {
                a2 = this.fishCatalog.getFish(str);
            } else {
                this.fishCatalog = new FishCatalog(this.contextRef.get().getResources());
                a2 = this.fishCatalog.getFish(str);
            }
            int size = this.fishTextureRegions.size();
            if (a2 != null) {
                this.fishTextureRegions.add(size, TextureLoader.load(this.fishSheetTexture, this.contextRef.get(), a2.graphicPath, 3, 1));
                this.fishSlotsByLayer[a2.parallaxLayer].add(new TankFishSlot(this, a2, this.i.get(str).intValue(), size));
                z = z2;
            } else {
                if (this.bb == -1) {
                    FishDefinition a3 = this.fishCatalog.getFish("anthias01");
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

    public void a(org.anddev.andengine.f.c.e textureManager, org.anddev.andengine.f.b.c fontManager) {
        uploadTexturesToGpu(textureManager, fontManager);
    }

    public void uploadTexturesToGpu(org.anddev.andengine.f.c.e textureManager, org.anddev.andengine.f.b.c fontManager) {
        Log.i(AQUAPETS_TAG, "uploadTexturesToGpu start validBg=" + areBackgroundRegionsValid());
        packAllSceneAtlases();
        uploadTextureAtlas(textureManager, this.backgroundTexture, "background");
        uploadTextureAtlas(textureManager, this.hudTexture, "hud");
        if (this.fontTexture != null) {
            try {
                this.fontTexture.a(new org.anddev.andengine.f.c.a_.b_.a_.a(1));
                textureManager.a(this.fontTexture);
                fontManager.a(this.gameFont);
                Log.i(TAG, "uploadTexturesToGpu: font OK");
            } catch (Exception e) {
                Log.e(TAG, "FAILED TO LOAD font texture: " + e, e);
                com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD TEXTURE: " + e.toString(), new Object[0]);
            }
        }
        if (this.i != null && this.i.size() > 0 && this.fishSheetTexture != null) {
            uploadTextureAtlas(textureManager, this.fishSheetTexture, "fish");
        }
        refreshAllTextureRegionBuffers();
        Log.i(AQUAPETS_TAG, "uploadTexturesToGpu done validBg=" + areBackgroundRegionsValid()
                + " bgUv=" + textureRegionUv(this.backgroundFar));
    }

    private void packTextureAtlasIfNeeded(TextureAtlas textureAtlas, String label) {
        if (textureAtlas == null) {
            return;
        }
        int pending = textureAtlas.pendingSourceCount();
        int packed = textureAtlas.packedSourceCount();
        if (pending == 0) {
            if (packed == 0) {
                Log.w(TAG, "packTextureAtlas: skip " + label + " (no pending or packed sources)");
            } else {
                Log.i(AQUAPETS_TAG, "packTextureAtlas: already packed " + label + " sources=" + packed);
            }
            return;
        }
        if (packed > 0) {
            textureAtlas.clearPackedSources();
            Log.i(TAG, "packTextureAtlas: cleared prior packed sources for " + label);
        }
        textureAtlas.a(new org.anddev.andengine.f.c.a_.b_.a_.a(1));
        Log.i(AQUAPETS_TAG, "packTextureAtlas: packed " + label + " pending=" + pending
                + " packedNow=" + textureAtlas.packedSourceCount()
                + " size=" + textureAtlas.a() + "x" + textureAtlas.b());
    }

    private void packAllSceneAtlases() {
        Log.i(AQUAPETS_TAG, "packAllSceneAtlases start");
        packTextureAtlasIfNeeded(this.backgroundTexture, "background");
        packTextureAtlasIfNeeded(this.hudTexture, "hud");
        if (this.fishSheetTexture != null && this.i != null && this.i.size() > 0) {
            packTextureAtlasIfNeeded(this.fishSheetTexture, "fish");
        }
        refreshAllTextureRegionBuffers();
        Log.i(AQUAPETS_TAG, "packAllSceneAtlases done validBg=" + areBackgroundRegionsValid()
                + " hudIcons=" + hudIconDiagnostic()
                + " bgUv=" + textureRegionUv(this.backgroundFar));
    }

    private void refreshTextureRegionBuffer(org.anddev.andengine.f.c.d_.a region) {
        if (region != null && region.g() != null) {
            region.g().g();
        }
    }

    private void refreshAllTextureRegionBuffers() {
        refreshTextureRegionBuffer(this.backgroundFar);
        refreshTextureRegionBuffer(this.backgroundMid);
        refreshTextureRegionBuffer(this.backgroundNear);
        refreshTextureRegionBuffer(this.iconBackArrow);
        refreshTextureRegionBuffer(this.iconTankShop);
        refreshTextureRegionBuffer(this.iconStorage);
        refreshTextureRegionBuffer(this.iconMessage);
        refreshTextureRegionBuffer(this.iconCamera);
        refreshTextureRegionBuffer(this.iconWallpaper);
        refreshTextureRegionBuffer(this.iconLevelStar);
        refreshTextureRegionBuffer(this.iconPearl);
        refreshTextureRegionBuffer(this.iconCoin);
        refreshTextureRegionBuffer(this.ar);
        refreshTextureRegionBuffer(this.j);
        refreshTextureRegionBuffer(this.k);
        refreshTextureRegionBuffer(this.l);
        if (this.fishTextureRegions != null) {
            for (int i = 0; i < this.fishTextureRegions.size(); i++) {
                refreshTextureRegionBuffer(this.fishTextureRegions.get(i));
            }
        }
        if (this.g != null) {
            for (int i = 0; i < this.g.size(); i++) {
                refreshTextureRegionBuffer(this.g.get(i));
            }
        }
    }

    private void uploadTextureAtlas(org.anddev.andengine.f.c.e textureManager, TextureAtlas textureAtlas, String label) {
        if (textureAtlas == null) {
            Log.w(TAG, "uploadTexturesToGpu: skip null " + label + " atlas");
            return;
        }
        int packed = textureAtlas.packedSourceCount();
        if (packed == 0) {
            Log.e(TAG, "uploadTexturesToGpu: skip GPU queue for " + label
                    + " (no packed sources; pending=" + textureAtlas.pendingSourceCount() + ")");
            return;
        }
        try {
            if (textureManager.a(textureAtlas)) {
                Log.i(TAG, "uploadTexturesToGpu: queued " + label + " atlas sources=" + packed);
                return;
            }
            if (textureAtlas.c()) {
                textureAtlas.b(true);
                Log.i(TAG, "uploadTexturesToGpu: marked " + label + " atlas for GL reload (already on GPU)");
                return;
            }
            textureManager.b(textureAtlas);
            textureManager.a(textureAtlas);
            Log.i(TAG, "uploadTexturesToGpu: re-queued " + label + " atlas sources=" + packed);
        } catch (Exception e) {
            Log.e(TAG, "FAILED TO LOAD " + label + " texture: " + e, e);
            com.bionicpanda.aquapets.utilities.LogUtil.a("FAILED TO LOAD TEXTURE: " + e.toString(), new Object[0]);
        }
    }

    private void k() {
        int min = Math.min(this.screenHeight, this.screenWidth);
        this.C = 512;
        this.B = 512;
        this.z = 1024;
        this.ak = 256;
        if (min >= 480) {
            this.y = 24;
            this.A = 1024;
            this.aj = 512;
            this.D = 5.0f;
            this.an = 25.0f;
            if (min >= 600) {
                this.al = 512;
                this.am = 512;
                return;
            } else {
                this.al = 256;
                this.am = 256;
                return;
            }
        }
        if (min >= 320) {
            this.y = 16;
            this.A = 512;
            this.aj = 256;
            this.D = 3.3333333f;
            this.an = 16.0f;
            this.al = 128;
            this.am = 128;
            return;
        }
        this.y = 16;
        this.A = 512;
        this.aj = 256;
        this.D = 3.3333333f;
        this.an = 15.0f;
        this.al = 128;
        this.am = 128;
        com.bionicpanda.aquapets.utilities.LogUtil.a("Attempting to load on a phone with width less than 320!", new Object[0]);
    }

    private void b(org.anddev.andengine.f.c.e textureManager) {
        if (this.backgroundTexture != null) {
            this.backgroundTexture.g();
            textureManager.b(this.backgroundTexture);
        }
        if (this.fishSheetTexture != null) {
            this.fishSheetTexture.g();
            textureManager.b(this.fishSheetTexture);
        }
        if (this.fontTexture != null) {
            this.fontTexture.g();
            textureManager.b(this.fontTexture);
        }
        if (this.hudTexture != null) {
            this.hudTexture.g();
            textureManager.b(this.hudTexture);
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
                float sqrt = (float) Math.sqrt(Math.pow(((f - (qVar2.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f)))) / this.touchScaleX) - qVar2.i(), 2.0d) + Math.pow((f2 / this.touchScaleY) - qVar2.j(), 2.0d));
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
            float h = (f - ((this.camera.h() - (this.virtualWorldWidth / 2.0f)) * f7)) / this.touchScaleX;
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
                this.foodPelletProjectiles[i5] = new FoodPelletProjectile(h, f2 / this.touchScaleY, this.screenHeight / this.touchScaleY, this.ar, f7, this.virtualWorldWidth / 2.0f, this.isPortraitLayout);
                this.pelletState[i5] = 2;
                this.pelletDuration[i5] = f4;
                z = true;
                i = i5;
                break;
            }
        }
        if (i3 > -1 && i3 < this.fishSprites.size() && z && i >= 0 && (qVar = this.fishSprites.get(i3)) != null) {
            this.pelletTargetX[i] = (f - (qVar.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f)))) / this.touchScaleX;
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
        if (h > this.virtualWorldWidth - (this.screenWidth / 2) || h < this.screenWidth / 2) {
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
                showFloatingRewardText(this.fishFoodSprite.i(), this.fishFoodSprite.j(), nextInt2, true);
                this.hudCoins += nextInt2;
                this.coinText.a(PlayerData.csf + this.hudCoins);
                this.aE.add(this.fishFoodSprite);
                this.aY = false;
            }
            synchronized (this.fishToWanderIndices) {
                for (int i5 = 0; i5 < this.fishSprites.size(); i5++) {
                    FishSprite qVar = this.fishSprites.get(i5);
                    if (qVar.b(f - ((qVar.parallaxDepth * f3) * this.touchScaleX), f2) && !qVar.isBusy) {
                        if (qVar.isGlowing()) {
                            qVar.stopGlowing();
                            int i6 = -1;
                            int i7 = -1;
                            int i8 = 0;
                            while (i8 < list.size()) {
                                if (this.applicationRef.get().u().getFood(list.get(i8)).coinCost > i7) {
                                    i3 = this.applicationRef.get().u().getFood(list.get(i8)).coinCost;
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
                                int i9 = this.applicationRef.get().u().getFood(list.get(i6)).dailyPearlAmount;
                                this.hudPearls += i9;
                                this.pearlText.a(PlayerData.csf + this.hudPearls);
                                ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) this.tankEventListenerRef.get()).b(i9);
                                ((com.bionicpanda.aquapets.utilities.OwnTankSceneListener) this.tankEventListenerRef.get()).a(false);
                                showFloatingRewardText(qVar.i() + (qVar.parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (qVar.d_() / 2.0f), qVar.j() - 10.0f, i9, false);
                            } else {
                                int i10 = 0;
                                int i11 = -1;
                                int i12 = -1;
                                while (i10 < list.size()) {
                                    if (this.applicationRef.get().u().getFood(list.get(i10)).coinCost <= i11 || !this.fishSprites.get(i5).acceptedFoodIds.contains(list.get(i10))) {
                                        i = i11;
                                        i2 = i12;
                                    } else {
                                        i = this.applicationRef.get().u().getFood(list.get(i10)).coinCost;
                                        i2 = i10;
                                    }
                                    i10++;
                                    i12 = i2;
                                    i11 = i;
                                }
                                if (i12 > -1) {
                                    FishFoodItem a2 = this.applicationRef.get().u().getFood(list.get(i12));
                                    nextInt = b.nextInt((a2.maxSpecialReturn - a2.minSpecialReturn) + 1) + a2.minSpecialReturn;
                                } else {
                                    FishFoodItem a3 = this.applicationRef.get().u().getFood(list.get(i6));
                                    nextInt = b.nextInt((a3.maxNormalReturn - a3.minNormalReturn) + 1) + a3.minNormalReturn;
                                }
                                int i13 = nextInt * this.fishSprites.get(i5).coinRewardMultiplier;
                                this.hudCoins += i13;
                                this.coinText.a(PlayerData.csf + this.hudCoins);
                                if (this.tankEventListenerRef.get() != null) {
                                    this.tankEventListenerRef.get().a(i13);
                                }
                                showFloatingRewardText(this.fishSprites.get(i5).i() + (this.fishSprites.get(i5).parallaxDepth * (this.camera.h() - (this.virtualWorldWidth / 2.0f))) + (this.fishSprites.get(i5).d_() / 2.0f), this.fishSprites.get(i5).j() - 10.0f, i13, true);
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
            while (i < this.fishSprites.size()) {
                if (this.fishSprites.get(i).b(f - (this.touchScaleX * (this.fishSprites.get(i).parallaxDepth * f3)), f2)) {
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
            this.camera.a((i / 2) + ((this.virtualWorldWidth - i) * f), this.camera.i());
        }
    }

    private void showFloatingRewardText(float f, float f2, int i, boolean z) {
        String format;
        Resources resources = this.resourcesRef.get();
        if (z) {
            if (i == 1) {
                format = resources.getString(com.bionicpanda.aquapets.R.string.basetank_add_coin);
            } else {
                format = String.format(resources.getString(com.bionicpanda.aquapets.R.string.basetank_add_coins), Integer.valueOf(i));
            }
        } else if (i == 1) {
            format = resources.getString(com.bionicpanda.aquapets.R.string.basetank_add_pearl);
        } else {
            format = String.format(resources.getString(com.bionicpanda.aquapets.R.string.basetank_add_pearls), Integer.valueOf(i));
        }
        org.anddev.andengine.d.f.a aVar = new org.anddev.andengine.d.f.a(f, f2, this.gameFont, format, org.anddev.andengine.g.e.CENTER, format.length());
        aVar.b(z ? 1.0f : 0.853f, z ? 0.843f : 0.853f, z ? 0.0f : 0.853f);
        org.anddev.andengine.d.a_.d[] dVarArr = new org.anddev.andengine.d.a_.d[3];
        dVarArr[0] = new org.anddev.andengine.d.a_.k(3.0f, z ? 0.8f : 1.0f, z ? 1.0f : 1.2f);
        dVarArr[1] = new org.anddev.andengine.d.a_.a(3.0f, 1.0f, 0.0f);
        dVarArr[2] = new org.anddev.andengine.d.a_.h(3.0f, f2, f2 - 8.0f);
        org.anddev.andengine.d.a_.i iVar = new org.anddev.andengine.d.a_.i(dVarArr);
        iVar.a(new org.anddev.andengine.g.a_.f<org.anddev.andengine.d.b>() { // from class: com.bionicpanda.aquapets.game.TankSceneController.1
            @Override // org.anddev.andengine.g.a_.f
            public void a(org.anddev.andengine.g.a_.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
                synchronized (TankSceneController.this.aE) {
                    TankSceneController.this.aE.add(bVar);
                }
            }

            @Override // org.anddev.andengine.g.a_.f
            public void b(org.anddev.andengine.g.a_.e<org.anddev.andengine.d.b> eVar, org.anddev.andengine.d.b bVar) {
            }
        });
        aVar.a(770, 771);
        aVar.a(iVar);
        synchronized (this.aC) {
            this.aC.add(aVar);
        }
    }

    public org.anddev.andengine.d.c.b createScene(int i) {
        return createSceneWithParams(i, PlayerData.csf, 0, 0, 0);
    }

    public org.anddev.andengine.d.c.b createSceneWithFriend(int i, String str) {
        return createSceneWithParams(i, str, 0, 0, 0);
    }

    public org.anddev.andengine.d.c.b createSceneWithParams(int i, String str, int i2, int i3, int i4) {
        ParallaxScroller.resetDrawDiagnostics();
        ParallaxLayer.resetDrawDiagnostics();
        org.anddev.andengine.d.e.c.resetDrawDiagnostics();
        Log.i(AQUAPETS_TAG, "createScene start hudMode=" + i + " validBg=" + areBackgroundRegionsValid()
                + " hudIcons=" + hudIconDiagnostic());
        packAllSceneAtlases();
        initializeSceneRuntime();
        final org.anddev.andengine.d.c.b scene = new org.anddev.andengine.d.c.b();
        scene.e(this.touchScaleX);
        scene.f(this.touchScaleY);
        scene.a(new org.anddev.andengine.c.b_.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.9
            @Override // org.anddev.andengine.c.b_.a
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
        scene.a(new org.anddev.andengine.c.b_.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.10
            @Override // org.anddev.andengine.c.b_.a
            public void a_(float f) {
                if (TankSceneController.this.isSceneActive && TankSceneController.this.aF) {
                    scene.c(TankSceneController.this.renderHelper);
                    TankSceneController.this.renderHelper = null;
                }
            }
        });
        scene.a(new org.anddev.andengine.c.b_.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.11
            @Override // org.anddev.andengine.c.b_.a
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
        scene.a(new org.anddev.andengine.c.b_.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.12
            @Override // org.anddev.andengine.c.b_.a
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
                                    ((FishSprite) TankSceneController.this.fishSprites.get(TankSceneController.this.pelletFishIndex[i6])).swimToFoodPellet(TankSceneController.this.pelletTargetX[i6], TankSceneController.this.pelletTargetY[i6], TankSceneController.this.pelletDuration[i6], TankSceneController.this.ar.b(), TankSceneController.this.currentFoodItem.id);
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
        scene.a(new org.anddev.andengine.c.b_.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.13
            @Override // org.anddev.andengine.c.b_.a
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
        scene.a(new org.anddev.andengine.c.b_.a() { // from class: com.bionicpanda.aquapets.game.TankSceneController.14
            @Override // org.anddev.andengine.c.b_.a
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
        int parallaxLayerCount = setupParallaxLayers();
        Log.i(AQUAPETS_TAG, "createScene setupParallaxLayers layers=" + parallaxLayerCount);
        int fishSpawnCount = spawnFishFromSlots();
        scene.a(this.finishListenerRef.get());
        scene.a((org.anddev.andengine.d.c.a_.c) this.parallaxScroller);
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
        scene.b(this.fishEntityLayer);
        scene.b(this.pelletEntityLayer);
        centerCamera();
        Log.i(AQUAPETS_TAG, "createScene done parallaxLayers=" + parallaxLayerCount
                + " fishSpawned=" + fishSpawnCount
                + " hudAttached=" + (this.hudSceneLayer != null)
                + " hudIcons=" + hudIconDiagnostic()
                + " bgColor=" + this.m + "," + this.n + "," + this.o);
        return scene;
    }

    private void initializeSceneRuntime() {
        this.lastShakeTimeMs = System.currentTimeMillis();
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
        setFriendTreasureMap(this.tankEventListenerRef.get().c_());
    }

    private int setupParallaxLayers() {
        if (this.m <= 0.0f && this.n <= 0.0f && this.o <= 0.0f) {
            applyBackgroundColor(DEFAULT_BG_COLOR);
        }
        if (!areBackgroundRegionsValid()) {
            Log.e(TAG, "setupParallaxLayers: no background textures (color-only clear)");
            logBackgroundRegionState("setupParallaxLayers");
            this.parallaxScroller = new ParallaxScroller(this.m, this.n, this.o, this.virtualWorldWidth / 2.0f, this.touchScaleX, this.isPortraitLayout);
            this.parallaxScroller.b(3.0f);
            return 0;
        }
        Log.i(AQUAPETS_TAG, "setupParallaxLayers: attaching 3 background layers uvFar="
                + textureRegionUv(this.backgroundFar));
        this.parallaxScroller = new ParallaxScroller(this.m, this.n, this.o, this.virtualWorldWidth / 2.0f, this.touchScaleX, this.isPortraitLayout);
        float c = this.screenHeight - (this.backgroundMid.c() * (1.0f - ((1.0f - this.touchScaleY) / 2.0f)));
        float c2 = this.screenHeight - (this.backgroundNear.c() * (1.0f - ((1.0f - this.touchScaleY) / 2.0f)));
        ParallaxLayer parallaxLayerVar = new ParallaxLayer(0.0f, new org.anddev.andengine.d.e.d(0.0f, -(this.backgroundFar.c() * ((1.0f - this.touchScaleY) / 2.0f)), this.backgroundFar));
        ParallaxLayer parallaxLayerVar2 = new ParallaxLayer(0.16666667f, new org.anddev.andengine.d.e.d(0.0f, c, this.backgroundMid));
        ParallaxLayer parallaxLayerVar3 = new ParallaxLayer(0.33333334f, new org.anddev.andengine.d.e.d(0.0f, c2, this.backgroundNear));
        parallaxLayerVar2.a(this.touchScaleX);
        parallaxLayerVar3.a(this.touchScaleX);
        parallaxLayerVar.a(this.touchScaleX);
        parallaxLayerVar2.b(this.touchScaleY);
        parallaxLayerVar3.b(this.touchScaleY);
        parallaxLayerVar.b(this.touchScaleY);
        this.parallaxScroller.a(parallaxLayerVar);
        this.parallaxScroller.a(parallaxLayerVar2);
        this.parallaxScroller.a(parallaxLayerVar3);
        this.parallaxScroller.b(3.0f);
        return 3;
    }

    private int spawnFishFromSlots() {
        float f;
        float nextFloat;
        this.au = new ArrayList<>();
        if (this.i != null && this.i.size() > 0) {
            for (int i2 = 0; i2 < 5; i2++) {
                for (int i4 = 0; i4 < this.fishSlotsByLayer[i2].size(); i4++) {
                    TankFishSlot slot = this.fishSlotsByLayer[i2].get(i4);
                    float f2 = slot.fishDefinition.tankZonePreferred;
                    boolean z = slot.fishDefinition.prefersUpperTankZone;
                    if (f2 >= 0.85f && !z) {
                        f = 0.0f;
                    } else {
                        f = (slot.fishDefinition.parallaxLayer * 0.4f) + 1.0f;
                    }
                    int i5 = slot.count;
                    float b2 = this.fishTextureRegions.get(slot.textureRegionIndex).b();
                    float c = this.fishTextureRegions.get(slot.textureRegionIndex).c();
                    for (int i7 = 0; i7 < i5; i7++) {
                        float nextFloat2 = ((b.nextFloat() * (this.screenWidth - (b2 / 10.0f))) + (this.virtualWorldWidth / 2.0f)) - (this.screenWidth / 2);
                        if (z) {
                            nextFloat = b.nextFloat() * ((this.screenHeight * f2) - c);
                        } else {
                            nextFloat = (b.nextFloat() * ((this.screenHeight * (1.0f - f2)) - c)) + (this.screenHeight * f2);
                        }
                        boolean z2 = false;
                        if (this.aS.containsKey(slot.fishDefinition.id)) {
                            z2 = i7 < this.aS.get(slot.fishDefinition.id).intValue();
                        }
                        float f3 = this.virtualWorldWidth;
                        if (this.wasLandscapeAtStart && !this.isPortraitLayout) {
                            f3 = this.screenWidth;
                        }
                        this.fishSprites.add(new FishSprite(nextFloat2 / this.touchScaleX, nextFloat / this.touchScaleY, this.fishTextureRegions.get(slot.textureRegionIndex).r(), f, slot.fishDefinition.maxSpeed * this.D, f2, z, this.screenWidth, this.screenHeight, f3, this.touchScaleX, this.touchScaleY, this.isPortraitLayout, slot.fishDefinition.displaySize, slot.fishDefinition.id, z2, slot.fishDefinition.acceptedFoodIds));
                        if (z2) {
                            com.bionicpanda.aquapets.utilities.LogUtil.a("SPAM SET GLOW!", new Object[0]);
                            this.fishSprites.get(this.fishSprites.size() - 1).startGlowing();
                        }
                        if (this.aT && z2) {
                            this.au.add(Integer.valueOf(this.fishSprites.size() - 1));
                        }
                    }
                }
            }
            if (this.au.size() > 0) {
                this.dailyPearlFishIndex = this.au.get(b.nextInt(this.au.size())).intValue();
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
                    return this.fishSprites.size();
                }
            }
        }
        return 0;
    }

    private void b(int i, String str) {
        if (i != 0) {
            this.hudSceneLayer = new org.anddev.andengine.c.a_.a_.a();
            p();
            switch (i) {
                case 1:
                    e(!this.contextRef.get().getResources().getBoolean(com.bionicpanda.aquapets.R.bool.is_device_kindle));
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
        if (this.iconTankShop == null || this.iconStorage == null || this.iconCamera == null || this.iconMessage == null || this.iconBackArrow == null) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Skipping own-tank HUD buttons: icons not loaded", new Object[0]);
            return;
        }
        org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d(14.0f, (this.screenHeight - this.iconStorage.c()) - 14, this.iconTankShop) { // from class: com.bionicpanda.aquapets.game.TankSceneController.15
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a touchArea, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("STORE SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).d();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d(((this.screenWidth - this.iconStorage.b()) - 14) - 8, (this.screenHeight - this.iconStorage.c()) - 14, this.iconStorage) { // from class: com.bionicpanda.aquapets.game.TankSceneController.16
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a touchArea, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("STORAGE SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).e();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar3 = new org.anddev.andengine.d.e.d(14.0f, this.iconBackArrow.c() + 29, this.iconCamera) { // from class: com.bionicpanda.aquapets.game.TankSceneController.2
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a touchArea, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("CAMERA SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).a(TankSceneController.this.renderHelper, TankSceneController.this.fishEntityLayer);
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar4 = new org.anddev.andengine.d.e.d((this.screenWidth - this.iconStorage.b()) / 2, dVar3.j(), this.iconWallpaper) { // from class: com.bionicpanda.aquapets.game.TankSceneController.3
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a touchArea, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                Toast toast = new Toast((Context) TankSceneController.this.contextRef.get());
                TextView textView = new TextView((Context) TankSceneController.this.contextRef.get());
                textView.setText(((Resources) TankSceneController.this.resourcesRef.get()).getString(com.bionicpanda.aquapets.R.string.basetank_tap_warning));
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
            public boolean a(org.anddev.andengine.e.a.a touchArea, float f, float f2) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).a(true, false);
                return true;
            }
        };
        Resources resources = this.resourcesRef.get();
        this.storageLabel = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar2.j() + dVar2.v()) - this.an, this.gameFont, resources.getString(com.bionicpanda.aquapets.R.string.basetank_storage), org.anddev.andengine.g.e.LEFT, 7);
        this.storageLabel.a_((dVar2.i() - (this.storageLabel.d_() / 2.0f)) + (dVar2.d_() / 2.0f), this.storageLabel.j());
        this.shareLabel = new org.anddev.andengine.d.f.a(dVar.i(), (dVar.j() + dVar.v()) - this.an, this.gameFont, resources.getString(com.bionicpanda.aquapets.R.string.basetank_store), org.anddev.andengine.g.e.LEFT, 5);
        this.shareLabel.a_((dVar.i() - (this.shareLabel.d_() / 2.0f)) + (dVar.d_() / 2.0f), this.shareLabel.j());
        this.messageLabel = new org.anddev.andengine.d.f.a(dVar3.i(), (dVar3.j() + dVar3.v()) - this.an, this.gameFont, resources.getString(com.bionicpanda.aquapets.R.string.basetank_share), org.anddev.andengine.g.e.LEFT, 5);
        this.messageLabel.a_((dVar3.i() - (this.messageLabel.d_() / 2.0f)) + (dVar3.d_() / 2.0f), this.messageLabel.j());
        this.shopLabel = new org.anddev.andengine.d.f.a(dVar5.i(), (dVar4.j() + dVar4.v()) - this.an, this.gameFont, resources.getString(com.bionicpanda.aquapets.R.string.basetank_message), org.anddev.andengine.g.e.LEFT, 9);
        this.shopLabel.a_((dVar5.i() - (this.shopLabel.d_() / 2.0f)) + (dVar4.d_() / 2.0f), this.shopLabel.j());
        this.wallpaperLabel = new org.anddev.andengine.d.f.a(dVar4.i(), (dVar4.j() + dVar4.v()) - this.an, this.gameFont, resources.getString(com.bionicpanda.aquapets.R.string.basetank_wallpaper), org.anddev.andengine.g.e.LEFT, 9);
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
            format = String.format(resources.getString(com.bionicpanda.aquapets.R.string.basetank_tank_label), str.substring(0, 16), "...");
        } else {
            format = String.format(resources.getString(com.bionicpanda.aquapets.R.string.basetank_tank_label), str, PlayerData.csf);
        }
        org.anddev.andengine.d.f.a textEntity = new org.anddev.andengine.d.f.a(this.screenWidth / 2, this.coinText.j() + this.coinText.v() + 8.0f, this.gameFont, format, org.anddev.andengine.g.e.CENTER, 26);
        textEntity.a_((this.screenWidth - textEntity.d_()) - 14.0f, textEntity.j());
        this.hudSceneLayer.b((org.anddev.andengine.d.b) textEntity);
        if (!this.bd || !this.isScreenshotMode) {
            this.be = new org.anddev.andengine.d.e.d(f, textEntity.j() + textEntity.v() + 8.0f, this.iconCamera) { // from class: com.bionicpanda.aquapets.game.TankSceneController.5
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
            this.messageLabel = new org.anddev.andengine.d.f.a(this.be.i(), (this.be.j() + this.be.v()) - this.an, this.gameFont, this.bd ? resources.getString(com.bionicpanda.aquapets.R.string.tankAddFrnd) : resources.getString(com.bionicpanda.aquapets.R.string.tankSendGift), org.anddev.andengine.g.e.CENTER, 20);
            this.messageLabel.a_(Math.max(0.0f, (this.be.i() - (this.messageLabel.d_() / 2.0f)) + (this.be.d_() / 2.0f)), this.messageLabel.j());
            this.hudSceneLayer.a((org.anddev.andengine.d.c.e) this.be);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.be);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.messageLabel);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("TANK TITLE POS = " + textEntity.i() + "," + textEntity.j(), new Object[0]);
        org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d((this.screenWidth - 14) - this.iconMessage.b(), textEntity.j() + textEntity.v(), this.iconMessage) { // from class: com.bionicpanda.aquapets.game.TankSceneController.6
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("WALLPAPER SPRITE TOUCHED", new Object[0]);
                ((com.bionicpanda.aquapets.utilities.FriendTankSceneListener) TankSceneController.this.finishListenerRef.get()).a(false, !TankSceneController.this.bc);
                return true;
            }
        };
        this.shopLabel = new org.anddev.andengine.d.f.a(dVar.i(), (dVar.j() + dVar.v()) - this.an, this.gameFont, resources.getString(com.bionicpanda.aquapets.R.string.basetank_message), org.anddev.andengine.g.e.LEFT, 9);
        this.shopLabel.a_((dVar.i() - (this.shopLabel.d_() / 2.0f)) + (dVar.d_() / 2.0f), this.shopLabel.j());
        this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.shopLabel);
        if (this.bc) {
            org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d((this.screenWidth - this.iconWallpaper.b()) / 2, textEntity.v() + textEntity.j(), this.iconWallpaper) { // from class: com.bionicpanda.aquapets.game.TankSceneController.7
                @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
                public boolean a(org.anddev.andengine.e.a.a aVar2, float f2, float f3) {
                    if (!TankSceneController.this.bc) {
                        ((com.bionicpanda.aquapets.utilities.GameCanvasListener) TankSceneController.this.finishListenerRef.get()).f();
                    } else if (!TankSceneController.bg) {
                        boolean unused = TankSceneController.bg = true;
                        ((com.bionicpanda.aquapets.utilities.FriendTankSceneListener) TankSceneController.this.finishListenerRef.get()).e();
                    }
                    return true;
                }
            };
            this.wallpaperLabel = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar.j() + dVar.v()) - this.an, this.gameFont, this.bc ? resources.getString(com.bionicpanda.aquapets.R.string.tankNextTank) : resources.getString(com.bionicpanda.aquapets.R.string.tankTrading), org.anddev.andengine.g.e.LEFT, 15);
            this.wallpaperLabel.a_((dVar2.i() - (this.wallpaperLabel.d_() / 2.0f)) + (dVar2.d_() / 2.0f), this.wallpaperLabel.j());
            this.hudSceneLayer.a((org.anddev.andengine.d.c.e) dVar2);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) dVar2);
            this.hudSceneLayer.b((org.anddev.andengine.d.b) this.wallpaperLabel);
        }
    }

    private void b(int i, int i2, int i3) {
    }

    private void o() {
        this.fishFoodSprite = new FishFoodSprite((((b.nextFloat() * (this.screenWidth - this.ar.b())) + (this.virtualWorldWidth / 2.0f)) - (this.screenWidth / 2)) / this.touchScaleX, ((b.nextFloat() * ((this.screenHeight * 0.5f) - this.ar.c())) + (this.screenHeight * 0.2f)) / this.touchScaleY, this.ar, (b.nextFloat() * 20.0f) + 5.0f);
        this.fishFoodSprite.startBobbingCycle();
        this.pelletEntityLayer.b(this.fishFoodSprite);
    }

    private void p() {
        Log.i(TAG, "setupHudBar start");
        if (this.iconBackArrow == null || this.iconLevelStar == null || this.iconPearl == null || this.iconCoin == null) {
            Log.w(TAG, "setupHudBar: base icons not loaded " + hudIconDiagnostic());
            com.bionicpanda.aquapets.utilities.LogUtil.a("Skipping tank HUD bar: base icons not loaded", new Object[0]);
            return;
        }
        org.anddev.andengine.d.e.d dVar = new org.anddev.andengine.d.e.d(22.0f, 19.0f, this.iconBackArrow) { // from class: com.bionicpanda.aquapets.game.TankSceneController.8
            @Override // org.anddev.andengine.d.d.c, org.anddev.andengine.d.c.e
            public boolean a(org.anddev.andengine.e.a.a touchArea, float f, float f2) {
                ((com.bionicpanda.aquapets.utilities.FinishListener) TankSceneController.this.finishListenerRef.get()).h();
                return true;
            }
        };
        org.anddev.andengine.d.e.d dVar2 = new org.anddev.andengine.d.e.d(14.0f + dVar.d_() + 10.0f, 6.0f, this.iconLevelStar);
        this.hudLevelText = new org.anddev.andengine.d.f.a(dVar2.i(), (dVar2.v() / 2.0f) + 6.0f, this.gameFont, PlayerData.csf + (this.hudLevel + 1), org.anddev.andengine.g.e.LEFT, 3);
        this.hudLevelText.a_((dVar2.i() - (this.hudLevelText.d_() / 2.0f)) + (dVar2.d_() / 2.0f), (dVar2.j() + (dVar2.v() / 2.0f)) - (this.hudLevelText.v() / 2.0f));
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
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.hudLevelText);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.coinText);
        this.hudSceneLayer.b((org.anddev.andengine.d.b) this.pearlText);
        Log.i(TAG, "setupHudBar sprites attached back=" + regionSize(this.iconBackArrow)
                + " level=" + regionSize(this.iconLevelStar));
    }

    public void updateHudCounters(int i, int i2, int i3) {
        this.hudLevel = i;
        this.hudCoins = i2;
        this.hudPearls = i3;
        if (this.hudLevelText != null) {
            this.hudLevelText.a(PlayerData.csf + (this.hudLevel + 1));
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
            if (currentTimeMillis - this.lastShakeTimeMs > 100) {
                long j = currentTimeMillis - this.lastShakeTimeMs;
                this.lastShakeTimeMs = currentTimeMillis;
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

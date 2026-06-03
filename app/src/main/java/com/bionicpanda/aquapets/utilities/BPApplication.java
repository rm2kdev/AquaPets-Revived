package com.bionicpanda.aquapets.utilities;

import android.app.Application;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.telephony.TelephonyManager;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.BaitDefinition;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.RodDefinition;
import com.bionicpanda.aquapets.game.RodCatalog;
import com.bionicpanda.aquapets.game.RodLootEntry;
import com.bionicpanda.aquapets.game.TankBackgroundCatalog;
import com.bionicpanda.aquapets.game.DailyTipCatalog;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes.dex */
public class BPApplication extends Application {
    private static Typeface F;

    /* renamed from: a, reason: collision with root package name */
    public static com.bionicpanda.aquapets.game.FishDefinition f338a;
    public static com.bionicpanda.aquapets.game.BaitDefinition b;
    public static com.bionicpanda.aquapets.game.RodDefinition currentRod;
    public static com.bionicpanda.aquapets.game.PlayerAchievementDefinition pendingPlayerAchievement;
    public static com.bionicpanda.aquapets.game.CategoryAchievementDefinition pendingCategoryAchievement;
    public static com.bionicpanda.aquapets.game.FishDefinition f;
    public static boolean g = false;
    public static boolean h = false;
    public static boolean i = false;
    public static double m;
    public static String n;
    public static Date o;
    public static boolean p;
    private static PlayerDataSaveHelper s;
    private static com.bionicpanda.aquapets.servercommunication.TransactionLogWriter t;
    private static PlayerData u;
    private com.bionicpanda.aquapets.game.RodLootTableRegistry rodLootTableRegistry;
    private com.bionicpanda.aquapets.game.TankBackgroundCatalog tankBackgroundCatalog;
    private DailyTipCatalog dailyTipCatalog;
    private com.bionicpanda.aquapets.game.FishFoodCatalog D;
    private com.bionicpanda.aquapets.game.FishingIconResolver fishingIconResolver;
    private com.bionicpanda.aquapets.utilities.IabSetupFinishedListener billingSetupListener;
    private int G;
    private int H;
    private int I;
    private int J;
    public SoundEffectPlayer j;
    public com.bionicpanda.aquapets.game.ScreenshotHelper k;
    public SoundLoaderTask l;
    public long q;
    public boolean r;
    private com.bionicpanda.aquapets.game.PlayerAchievementCatalog achievementCatalog;
    private com.bionicpanda.aquapets.game.CategoryAchievementCatalog categoryCatalog;
    private com.bionicpanda.aquapets.game.FishCatalog x;
    private com.bionicpanda.aquapets.game.RodCatalog rodCatalog;
    private com.bionicpanda.aquapets.game.BaitCatalog z;

    @Override // android.app.Application
    public void onCreate() {
        o = null;
        if (F == null) {
            try {
                F = Typeface.createFromAsset(getApplicationContext().getAssets(), "fonts/wonkers.ttf");
            } catch (Exception e2) {
                LogUtil.a("COULD NOT LOAD FONT ", new Object[0]);
                LogUtil.a("1" + e2.toString(), new Object[0]);
                e2.printStackTrace(new PrintWriter(new StringWriter()));
            }
        }
        n = PlayerData.csf;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) getSystemService("phone");
            String deviceId = telephonyManager.getDeviceId();
            if (deviceId != null) {
                n = deviceId;
            } else {
                String subscriberId = telephonyManager.getSubscriberId();
                if (subscriberId != null) {
                    n = subscriberId;
                }
            }
        } catch (SecurityException unused) {
        }
        try {
            m = Double.parseDouble(getApplicationContext().getPackageManager().getPackageInfo(getApplicationContext().getPackageName(), 0).versionName.replace(".", PlayerData.csf));
            LogUtil.a("VERSION NAME: " + m, new Object[0]);
        } catch (PackageManager.NameNotFoundException e3) {
            e3.printStackTrace();
        }
        s = new PlayerDataSaveHelper();
        t = new com.bionicpanda.aquapets.servercommunication.TransactionLogWriter();
        u = s.a(this);
        if (u.firstSessionEverRecorded > 0) {
            o = new Date(u.firstSessionEverRecorded);
        }
        if (u.getDeviceInfo() == null || u.getDeviceInfo().equalsIgnoreCase(DataFileConstants.NULL_CODEC) || u.getDeviceInfo().equalsIgnoreCase("e30=")) {
            u.setDeviceInfo(DeviceRegistrationJsonBuilder.b((TelephonyManager) getSystemService("phone"), getContentResolver(), true, u.getUUID()));
        }
        p = getResources().getBoolean(R.bool.is_device_kindle);
        this.j = new SoundEffectPlayer(u.soundOn);
        this.l = new SoundLoaderTask(this);
        this.l.execute(new Object[0]);
        this.k = new com.bionicpanda.aquapets.game.ScreenshotHelper();
        LogUtil.a("DEVICE INFO = " + u.getDeviceInfo(), new Object[0]);
        f();
        g();
        j();
        k();
        this.q = 0L;
        this.r = false;
        Resources resources = getApplicationContext().getResources();
        setAchievementCatalog(new com.bionicpanda.aquapets.game.PlayerAchievementCatalog(resources));
        setCategoryCatalog(new com.bionicpanda.aquapets.game.CategoryAchievementCatalog(resources));
        a(new com.bionicpanda.aquapets.game.FishCatalog(resources));
        setRodCatalog(new com.bionicpanda.aquapets.game.RodCatalog(resources));
        a(new com.bionicpanda.aquapets.game.BaitCatalog(resources));
        setRodLootTableRegistry(new com.bionicpanda.aquapets.game.RodLootTableRegistry(resources));
        setTankBackgroundCatalog(new com.bionicpanda.aquapets.game.TankBackgroundCatalog(resources));
        setDailyTipCatalog(new DailyTipCatalog(resources));
        a(new com.bionicpanda.aquapets.game.FishFoodCatalog(resources));
        this.fishingIconResolver = new com.bionicpanda.aquapets.game.FishingIconResolver(this, resources);
    }

    public static Typeface a() {
        return F;
    }

    public static PlayerData b() {
        w();
        return u;
    }

    public void a(PlayerData playerData) {
        u = playerData;
        this.j.a(u.soundOn);
        u.tankChanged = true;
    }

    private static void w() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - u.lastBaitAwarded;
        int i2 = (int) (j / 300000);
        LogUtil.b("BAIT TO ADD:  " + j + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i2);
        if (i2 > 0) {
            u.addBaitToInventory(PlayerData.DEFAULT_BAIT, i2);
            u.lastBaitAwarded = currentTimeMillis;
        }
    }

    public void b(PlayerData playerData) {
        u = playerData;
        w();
        playerData.apkVersion = m;
        synchronized (this) {
            s.a(this, u);
        }
    }

    public void a(String str) {
        synchronized (this) {
            Sha1HashUtil.a(this, str);
        }
    }

    public void c() {
        synchronized (this) {
            Sha1HashUtil.a(this);
        }
    }

    public String d() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            return PlayerData.csf;
        }
    }

    public boolean e() {
        return this.G >= this.H;
    }

    public void f() {
        this.G = 0;
    }

    public void g() {
        this.H = 1;
    }

    public void a(int i2) {
        this.G += i2;
    }

    public void h() {
        if (this.H < 16) {
            this.H *= 2;
        }
    }

    public boolean i() {
        return this.I >= this.J;
    }

    public void j() {
        this.I = 0;
    }

    public void k() {
        this.J = 1;
    }

    public void b(int i2) {
        this.I += i2;
    }

    public void l() {
        if (this.J < 16) {
            this.J *= 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
    }

    public com.bionicpanda.aquapets.game.FishCatalog m() {
        return this.x;
    }

    public void a(com.bionicpanda.aquapets.game.FishCatalog wVar) {
        this.x = wVar;
    }

    public com.bionicpanda.aquapets.game.PlayerAchievementCatalog getAchievementCatalog() {
        return this.achievementCatalog;
    }

    public void setAchievementCatalog(com.bionicpanda.aquapets.game.PlayerAchievementCatalog catalog) {
        this.achievementCatalog = catalog;
    }

    public void setCategoryCatalog(com.bionicpanda.aquapets.game.CategoryAchievementCatalog catalog) {
        this.categoryCatalog = catalog;
    }

    public com.bionicpanda.aquapets.game.CategoryAchievementCatalog getCategoryCatalog() {
        return this.categoryCatalog;
    }

    public com.bionicpanda.aquapets.game.RodCatalog getRodCatalog() {
        return this.rodCatalog;
    }

    public com.bionicpanda.aquapets.game.RodCatalog p() {
        return this.rodCatalog;
    }

    public void setRodCatalog(com.bionicpanda.aquapets.game.RodCatalog rodCatalog) {
        this.rodCatalog = rodCatalog;
    }

    public com.bionicpanda.aquapets.game.BaitCatalog q() {
        return this.z;
    }

    public void a(com.bionicpanda.aquapets.game.BaitCatalog kVar) {
        this.z = kVar;
    }

    public com.bionicpanda.aquapets.game.RodLootTableRegistry getRodLootTableRegistry() {
        return this.rodLootTableRegistry;
    }

    public void setRodLootTableRegistry(com.bionicpanda.aquapets.game.RodLootTableRegistry registry) {
        this.rodLootTableRegistry = registry;
    }

    public com.bionicpanda.aquapets.game.TankBackgroundCatalog getTankBackgroundCatalog() {
        return this.tankBackgroundCatalog;
    }

    public com.bionicpanda.aquapets.game.TankBackgroundCatalog s() {
        return this.tankBackgroundCatalog;
    }

    public void setTankBackgroundCatalog(com.bionicpanda.aquapets.game.TankBackgroundCatalog catalog) {
        this.tankBackgroundCatalog = catalog;
    }

    public DailyTipCatalog getDailyTipCatalog() {
        return this.dailyTipCatalog;
    }

    public void setDailyTipCatalog(DailyTipCatalog catalog) {
        this.dailyTipCatalog = catalog;
    }

    public com.bionicpanda.aquapets.game.FishFoodCatalog u() {
        return this.D;
    }

    public com.bionicpanda.aquapets.game.FishFoodCatalog getFoodCatalog() {
        return this.D;
    }

    public void a(com.bionicpanda.aquapets.game.FishFoodCatalog acVar) {
        this.D = acVar;
    }

    public com.bionicpanda.aquapets.game.FishingIconResolver v() {
        return this.fishingIconResolver;
    }

    public void setFishingIconResolver(com.bionicpanda.aquapets.game.FishingIconResolver fishingIconResolver) {
        this.fishingIconResolver = fishingIconResolver;
    }

    public com.bionicpanda.aquapets.utilities.IabSetupFinishedListener getBillingSetupListener() {
        return this.billingSetupListener;
    }

    public void setBillingSetupListener(com.bionicpanda.aquapets.utilities.IabSetupFinishedListener listener) {
        this.billingSetupListener = listener;
    }

    public RodDefinition resolveCurrentRod(PlayerData playerData) {
        RodDefinition rodDefinition = null;
        if (this.rodCatalog != null && playerData != null && playerData.currentRod != null) {
            rodDefinition = this.rodCatalog.a(playerData.currentRod);
        }
        if (rodDefinition == null && this.rodCatalog != null) {
            if (playerData != null && !PlayerData.DEFAULT_ROD.equals(playerData.currentRod)) {
                LogUtil.a("Unknown rod " + playerData.currentRod + ", falling back to " + PlayerData.DEFAULT_ROD, new Object[0]);
                playerData.currentRod = PlayerData.DEFAULT_ROD;
            }
            rodDefinition = this.rodCatalog.a(PlayerData.DEFAULT_ROD);
        }
        if (rodDefinition == null) {
            LogUtil.a("Rod catalog missing " + PlayerData.DEFAULT_ROD + ", using synthetic fallback", new Object[0]);
            rodDefinition = createFallbackRodDefinition();
        }
        currentRod = rodDefinition;
        return rodDefinition;
    }

    private static RodDefinition createFallbackRodDefinition() {
        RodDefinition rod = new RodDefinition();
        rod.f271a = PlayerData.DEFAULT_ROD;
        rod.c = PlayerData.DEFAULT_ROD;
        rod.b = "wooden stick";
        rod.h = 2000;
        rod.i = 200;
        rod.j = 1;
        rod.k = 0;
        rod.m = 0;
        rod.n = "coins";
        RodLootEntry defaultLoot = new RodLootEntry();
        defaultLoot.f267a = "loot_rod_01";
        defaultLoot.b = 1;
        rod.d.add(defaultLoot);
        return rod;
    }

    public BaitDefinition resolveCurrentBait(PlayerData playerData) {
        BaitDefinition baitDefinition = null;
        if (this.z != null && playerData != null && playerData.currentBait != null) {
            baitDefinition = this.z.a(playerData.currentBait);
        }
        if (baitDefinition == null && this.z != null) {
            if (playerData != null && !PlayerData.DEFAULT_BAIT.equals(playerData.currentBait)) {
                LogUtil.a("Unknown bait " + playerData.currentBait + ", falling back to " + PlayerData.DEFAULT_BAIT, new Object[0]);
                playerData.currentBait = PlayerData.DEFAULT_BAIT;
            }
            baitDefinition = this.z.a(PlayerData.DEFAULT_BAIT);
        }
        b = baitDefinition;
        return baitDefinition;
    }

    public void reloadLootTableForCurrentRod(Resources resources) {
        reloadLootTableForCurrentRod(resources, "morning");
    }

    public void reloadLootTableForCurrentRod(Resources resources, String timeOfDay) {
        if (currentRod == null) {
            return;
        }
        ArrayList<RodLootEntry> lootEntries = selectLootEntriesForTimeOfDay(currentRod, timeOfDay);
        if (lootEntries == null || lootEntries.isEmpty()) {
            return;
        }
        RodLootEntry rodLootEntry = lootEntries.get(0);
        if (rodLootEntry == null || rodLootEntry.f267a == null) {
            return;
        }
        getRodLootTableRegistry().loadLootTableForRod(resources, rodLootEntry.f267a.trim());
    }

    private static ArrayList<RodLootEntry> selectLootEntriesForTimeOfDay(RodDefinition rod, String timeOfDay) {
        if (timeOfDay != null) {
            if (timeOfDay.equalsIgnoreCase("day") && rod.e != null && !rod.e.isEmpty()) {
                return rod.e;
            }
            if (timeOfDay.equalsIgnoreCase("evening") && rod.f != null && !rod.f.isEmpty()) {
                return rod.f;
            }
            if (timeOfDay.equalsIgnoreCase("night") && rod.g != null && !rod.g.isEmpty()) {
                return rod.g;
            }
        }
        if (rod.d != null && !rod.d.isEmpty()) {
            return rod.d;
        }
        if (rod.e != null && !rod.e.isEmpty()) {
            return rod.e;
        }
        if (rod.f != null && !rod.f.isEmpty()) {
            return rod.f;
        }
        if (rod.g != null && !rod.g.isEmpty()) {
            return rod.g;
        }
        return null;
    }
}

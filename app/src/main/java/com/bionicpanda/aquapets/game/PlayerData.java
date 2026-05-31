package com.bionicpanda.aquapets.game;

import android.util.Xml;
import com.facebook.android.R;
import com.flurry.org.apache.avro.file.DataFileConstants;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes.dex */
public final class PlayerData {
    private static final String ACHIEVEMENT_UNLOCKED_TAG = "achievementUnlocked";
    private static final String ASK_FOR_FB_LIKE_TAG = "askForFBLike";
    private static final String ASK_FOR_RATE_TAG = "askForRate";
    private static final String ASK_FOR_REVIEW_TAG = "askForReview";
    public static final int BAIT_AWARDED_INCREMENT = 300000;
    public static final int BAIT_AWARDED_MINUTES = 5;
    private static final String BAIT_OWNED_TAG = "baitOwned";
    private static final String BRAG_ALBUM_ID_TAG = "bragAlbumID";
    private static final String CATEGORY_UNLOCKED_TAG = "categoriesUnlocked";
    private static final String CLAIMABLE_EVENT_TAG = "claimableEvent";
    private static final String COINS_TAG = "coins";
    private static final String COLLECTION_TUTORIAL = "isCollectionTutorialEnabled";
    private static final String CURRENT_BAIT_TAG = "currentBait";
    private static final String CURRENT_FISH_FOOD_TAG = "currentFishFood";
    private static final String CURRENT_ROD_TAG = "currentRod";
    private static final String CURRENT_TANK_BACKGROUND_TAG = "currentTankBackground";
    public static final String DEFAULT_BAIT = "bait_icon_bug01";
    public static final String DEFAULT_ROD = "rod_icon_wood";
    public static final String DEFAULT_TANK_BACKGROUND = "tank_background01";
    private static final String DEFAULT_TANK_INDEX_TAG = "defaultTankIndex";
    private static final String DEVICE_INFO_TAG = "deviceInfo";
    private static final String EMAIL_IS_CONFIRMED = "confirmedEmail";
    private static final String EMAIL_LINK_TAG = "emailLink";
    private static final String EMAIL_PASSWORD_TAG = "emailPassword";
    public static final int ENERGY_AWARDED_INCREMENT = 300000;
    public static final int ENERGY_AWARDED_MINUTES = 5;
    public static final int ENERGY_AWARD_STEP = 1;
    public static final int ENERGY_START = 30;
    private static final String ENERGY_TAG = "energy";
    private static final String EVENT_UUID_TAG = "eventUUID";
    private static final String EXPERIENCE_TAG = "experience";
    private static final String FACEBOOK_ID = "fbid";
    private static final String FACEBOOK_POSTS_TAG = "facebookPosts";
    private static final String FIRST_SESSION_EVER_RECORDED_TAG = "firstSessionEverRecorded";
    private static final String FISH_IN_TANK_TAG = "fishInTank";
    private static final String FISH_OWNED_TAG = "fishOwned";
    private static final String FISH_UNLOCKED_TAG = "fishUnlocked";
    private static final String FOOD_CHECK_TAG = "foodCheck";
    private static final String FOOD_CURRENT_FED_TAG = "foodCurrentFed";
    private static final String FOOD_LAST_FED_TAG = "foodLastFed";
    private static final String FOOD_PURCHASED_TAG = "foodPurchased";
    private static final String FRIENDS_LAST_VISIT_TIME_TAG = "friendsLastVisitedTime";
    private static final long FRIEND_REWARD_CULL_CUTOFF = 86400000;
    private static final String FRIEND_TREASURE_COLLECTED_TAG = "friendTreasureCollected";
    private static final String GAME_SIG_TAG = "gameSig";
    private static final String GIFT_TAG = "giftId";
    private static final String GLOWING_FISH_TAG = "glowingFish";
    private static final String LAST_BAIT_AWARDED_TAG = "lastBaitAwarded";
    private static final String LAST_BRAG_TIME_TAG = "lastBragTime";
    private static final String LAST_DATE_SESSION_RECORDED_TAG = "lastDateSessionRecorded";
    private static final String LAST_ENERGY_AWARDED_TAG = "lastEnergyAwarded";
    private static final String LAST_NOTIFICATION_CHECK_TAG = "lastNotificationCheck";
    private static final String LAST_SESSION_RECORDED_TAG = "lastSessionRecorded";
    private static final String LAST_WALL_VISITED_TAG = "lastWallVisitTime";
    private static final String LEVEL_TAG = "level";
    private static final String LIFETIME_COMMON_FISH_CAUGHT_TAG = "lifetimeCommonFishCaught";
    private static final String LIFETIME_FISH_CAUGHT_TAG = "lifetimeFishCaught";
    private static final String LIFETIME_FISH_SOLD_TAG = "lifetimeFishSold";
    private static final String LIFETIME_LEGENDARY_FISH_CAUGHT_TAG = "lifetimeLegendaryFishCaught";
    private static final String LIFETIME_RARE_FISH_CAUGHT_TAG = "lifetimeRareFishCaught";
    private static final String LIFETIME_UN_COMMON_FISH_CAUGHT_TAG = "lifetimeUnCommonFishCaught";
    private static final String LOCAL_FOOD_CHECK_TAG = "localFoodCheck";
    private static final String LUCKY_CASTS_LEFT_TAG = "luckyCastsLeft";
    public static final int LUCKY_CASTS_MAX = 10;
    private static final String LUCK_TAG = "luck";
    private static final String LUCK_TIME_CUTOFF_TAG = "luckTimeCutoff";
    public static final int MAX_DEFAULT_BAIT = 10;
    public static final int MAX_NUM_TANK = 5;
    public static final int MAX_TANK_EVER = 50;
    public static final int MAX_TANK_START = 20;
    private static final String MUSIC_ON_TAG = "musicOn";
    private static final String NOTIFY_CURRENCY_RECEIVED_TAG = "notifyCurrencyReceived";
    private static final String NOTIFY_FRIEND_ACCEPT_TAG = "notifyFriendAccept";
    private static final String NOTIFY_FRIEND_REQUEST_TAG = "notifyFriendRequests";
    private static final String NOTIFY_GIFT_REFUND_TAG = "notifyGiftsAndRefunds";
    private static final String NOTIFY_HAPPY_FISH_TAG = "notifyHappyFish";
    private static final String NOTIFY_NEW_MESSAGE_TAG = "notifyMessages";
    private static final String NOTIFY_TIMER_MINUTES_TAG = "notifyTimerMinutes";
    private static final String NUMBER_TAG = "number";
    private static final String PEARLS_TAG = "pearls";
    private static final String PEARL_CLAIM_TAG = "pearlClaim";
    public static final int PLAYER_ABSOLUTE_MAX_LEVEL = 999;
    public static final int PLAYER_MAX_LEVEL = 100;
    private static final String PLAYER_TAG = "player";
    private static final String PURCHASED_PEARLS = "purchased";
    private static final String REFERRER_ID = "referrer";
    private static final String ROD_UNLOCKED_TAG = "rodUnlocked";
    public static final double SAVE_VERSION = 1.0319d;
    public static final int SESSION_INCREMENT = 1200000;
    public static final int SESSION_MINUTES = 20;
    private static final String SHOW_NOTIFICATION_AT_START = "showNotifications";
    private static final String SOUND_ON_TAG = "soundOn";
    private static final String TANK_BACKGROUNDS_BOUGHT_TAG = "tankBackgroundsBought";
    private static final String TANK_CHANGED_TAG = "tankChanged";
    private static final String TANK_CONTENTS_TAG = "tankContents";
    private static final String TANK_DATA_TAG = "tankData";
    private static final String TANK_INDEX_TAG = "currentTankIndex";
    private static final String TANK_SIZE_TAG = "tankSize";
    private static final String TANK_UPGRADES_BOUGHT_TAG = "tankUpgradesBought";
    private static final String TANK_UPGRADE_TAG = "tankUpgrade";
    private static final String TIP_DISPLAYED_TAG = "tipDisplayed";
    public static final int TUTORIAL_FIRST_CATCH = 8;
    public static final int TUTORIAL_FIRST_OPEN = 1;
    public static final int TUTORIAL_FIRST_STORAGE = 2;
    public static final int TUTORIAL_FIRST_STORAGE_VISIT = 4;
    public static final int TUTORIAL_FOOD_SHOWN = 16;
    private static final String TUTORIAL_STATE_TAG = "tutorialState";
    private static final String TWITTER_TOKEN_SECRET_TAG = "twitterTokenSecret";
    private static final String TWITTER_TOKEN_TAG = "twitterToken";
    private static final String USER_ICON_TAG = "userIcon";
    private static final String USER_NICKNAME_TAG = "userNickname";
    private static final String UUID_TAG = "uuid";
    private static final String VIBRATION_ON_TAG = "vibrationOn";
    private static final String WALLPAPER_CHANGED_TAG = "wallpaperChanged";
    public static final int[] XP_TO_NEXT_LEVEL = new int[100];
    private static String checkString = null;
    public static final String csa = "DSaJa3kj5*1^^3hdas@#";
    public static final String csb = "#@sadw#@27((22das";
    public static final String csc = "fGJGASUsjm*&^55sa";
    public static final String csd = "Fdsfsdcvxc#@434sda";
    public static final String cse = "ldksl*^(&AEas7sdbmnc";
    public static final String csf = "";
    public static final String csg = "kAS&SYC&YHhcaush8s7a";
    public static final String csh = "dasASa&D^SA5a5sdsa9D*S)";
    public static final String csi = "$#3qawasa44wsdsadzczda";
    public static final String csj = "DAS^&%sat78^S*DA&^AS&*";
    public static final String csk = "^AS&^Sd5a76sd5^D%&%AD^&";
    public static final String csl = "MSDdxjd8sa97(*D&SA*Ssd8";

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private List<String> achievementsUnlocked;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0201d)
    public double apkVersion;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0306d)
    public int askForFBLike;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0302d)
    public int askForRate;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0302d)
    public int askForReview;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, Integer> baitOwned;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0304d)
    public String bragAlbumID;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0318d)
    private List<String> categoriesUnlocked;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, String> claimableEventRegistry;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int coins;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public String currentBait;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private String currentFishFood;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private List<String> currentPurchasedFood;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public String currentRod;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private int currentTankIndex;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean dailyPearlClaim;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private int defaultTankIndex;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private String deviceInfo;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, Integer> distinctFishOfType;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0202d)
    public int energy;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int experience;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long facebookLastPost;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int facebookNumPosts;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    public String fbId;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long firstSessionEverRecorded;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, Integer> fishGlowing;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, Integer> fishOfType;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, Integer> fishOwned;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private Map<String, Integer> fishUnlocked;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private List<String> foodCurrentFed;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private List<String> foodLastFed;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private TankViewData friendsTanksViewed;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0305d)
    public String giftId;

    @com.google.b.a.c(PlayerAchievementDefinition = SAVE_VERSION)
    public boolean isCollectionTutorialEnabled;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long lastBaitAwarded;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0304d)
    public long lastBraggedTime;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long lastDateSessionRecorded;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0202d)
    public long lastEnergyAwarded;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long lastFeedCheckTime;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0201d)
    public long lastLocalFeedCheckTime;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0202d)
    public long lastNotificationCheckTime;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long lastSessionRecorded;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0307d)
    public long lastWallVisitedTime;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int level;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int lifetimeCommonFishCaught;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int lifetimeFishCaught;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int lifetimeFishSold;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int lifetimeLegendaryFishCaught;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int lifetimeRareFishCaught;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int lifetimeUncommonFishCaught;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0202d)
    public int luck;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0202d)
    public long luckTimeCutoff;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0202d)
    public int luckyCastsLeft;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int maxTank;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean musicOn;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean notifyCurrencyReceived;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0305d)
    public boolean notifyFriendRequests;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0305d)
    public boolean notifyGiftsReceived;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean notifyHappyFish;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0307d)
    public boolean notifyMessageReceived;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0305d)
    public boolean notifyRequestsAccepted;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int notifyScheduleTimeMinutes;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int pearls;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    private List<TankData> playerTanks;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int playerTutorialState;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0317d)
    public boolean purchased;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0302d)
    public String referrerCampaign;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    public String referrerId;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    public String referrerMedium;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0204d)
    public String referrerSource;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private List<String> rodsUnlocked;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.0309d)
    public boolean showNotificationsAtStartup;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean soundOn;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int tankBackgroundsBought;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean tankChanged;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public int tankUpgradesBought;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private List<String> tankUpgradesUnlocked;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public long tipLastDisplayed;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private String twitter_oauthToken;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private String twitter_oauthToken_secret;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.03d)
    public String userIcon;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    private String uuid;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean vibrationOn;

    @com.google.b.a.c(PlayerAchievementDefinition = 1.02d)
    public boolean wallpaperChanged;

    static {
        for (int i = 0; i < 100; i++) {
            switch (i) {
                case 0:
                case 1:
                    XP_TO_NEXT_LEVEL[i] = 5;
                    break;
                case 2:
                    XP_TO_NEXT_LEVEL[i] = 15;
                    break;
                case 3:
                case 4:
                case 5:
                    XP_TO_NEXT_LEVEL[i] = 25;
                    break;
                case R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                case 7:
                    XP_TO_NEXT_LEVEL[i] = 30;
                    break;
                case 8:
                    XP_TO_NEXT_LEVEL[i] = 40;
                    break;
                case 9:
                    XP_TO_NEXT_LEVEL[i] = 100;
                    break;
                default:
                    XP_TO_NEXT_LEVEL[i] = (ScreenshotCaptureCallback / 10) * 100;
                    break;
            }
        }
        checkString = "#@sadw#@27((22dasdasASa&D^SA5a5sdsa9D*S)^AS&^Sd5a76sd5^D%&%AD^&DSaJa3kj5*1^^3hdas@#";
    }

    private void initializeDataStructures() {
        this.fishOwned = new HashMap();
        this.baitOwned = new HashMap();
        this.fishUnlocked = new HashMap();
        this.rodsUnlocked = new ArrayList();
        this.achievementsUnlocked = new ArrayList();
        this.categoriesUnlocked = new ArrayList();
        this.tankUpgradesUnlocked = new ArrayList();
        this.foodLastFed = new ArrayList();
        this.currentPurchasedFood = new ArrayList();
        this.foodCurrentFed = new ArrayList();
        this.fishGlowing = new HashMap();
        this.claimableEventRegistry = new ConcurrentHashMap();
        this.playerTanks = new ArrayList();
        this.friendsTanksViewed = new TankViewData();
    }

    private void postProcessSave() {
        unlockRod(DEFAULT_ROD);
        long currentTimeMillis = System.currentTimeMillis();
        int i = (int) ((currentTimeMillis - this.lastBaitAwarded) / 300000);
        int i2 = ((int) ((currentTimeMillis - this.lastEnergyAwarded) / 300000)) * 1;
        if (ScreenshotCaptureCallback > 0) {
            addBaitToInventory(DEFAULT_BAIT, i);
            this.lastBaitAwarded = currentTimeMillis;
        }
        if (i2 > 0) {
            addEnergy(i2);
            this.lastEnergyAwarded = currentTimeMillis;
        }
    }

    public void addEnergy(int i) {
        this.energy = Math.min(this.energy + i, maxEnergy());
    }

    public boolean energyIsMax() {
        return this.energy >= maxEnergy();
    }

    public void fillEnergy() {
        this.energy = maxEnergy();
    }

    public int maxEnergy() {
        return this.level + 30;
    }

    public PlayerData(FileInputStream fileInputStream) {
        this.lastFeedCheckTime = 0L;
        this.lastLocalFeedCheckTime = 0L;
        this.lastNotificationCheckTime = 0L;
        this.isCollectionTutorialEnabled = true;
        this.musicOn = true;
        this.soundOn = true;
        this.vibrationOn = true;
        this.tankChanged = true;
        this.notifyHappyFish = true;
        this.notifyCurrencyReceived = true;
        this.notifyFriendRequests = true;
        this.notifyRequestsAccepted = true;
        this.notifyGiftsReceived = true;
        this.notifyScheduleTimeMinutes = 60;
        this.wallpaperChanged = true;
        this.playerTutorialState = 0;
        this.currentRod = DEFAULT_ROD;
        this.currentBait = DEFAULT_BAIT;
        this.currentFishFood = csf;
        this.maxTank = 20;
        this.lastDateSessionRecorded = 0L;
        this.firstSessionEverRecorded = 0L;
        this.lastSessionRecorded = 0L;
        this.energy = this.level + 30;
        this.referrerSource = "unknown";
        this.referrerMedium = "unknown";
        this.referrerCampaign = "unknown";
        this.showNotificationsAtStartup = false;
        this.purchased = false;
        SAXParserFactory newInstance = SAXParserFactory.newInstance();
        initializeDataStructures();
        com.bionicpanda.aquapets.utilities.LogUtil.b("GETTING SAVE GAME FROM FILE");
        try {
            XMLReader xMLReader = newInstance.newSAXParser().getXMLReader();
            xMLReader.setContentHandler(new PlayerDataXmlHandler(this));
            InputSource inputSource = new InputSource(fileInputStream);
            com.bionicpanda.aquapets.utilities.LogUtil.a(csf + inputSource, new Object[0]);
            xMLReader.parse(inputSource);
            com.bionicpanda.aquapets.utilities.LogUtil.b("DONE GETTING SAVE GAME");
            postProcessSave();
        } catch (IOException e) {
            throw e;
        } catch (ParserConfigurationException e2) {
            throw e2;
        } catch (SAXException e3) {
            throw e3;
        } catch (Exception e4) {
            throw e4;
        }
    }

    public PlayerData() {
        this.lastFeedCheckTime = 0L;
        this.lastLocalFeedCheckTime = 0L;
        this.lastNotificationCheckTime = 0L;
        this.isCollectionTutorialEnabled = true;
        this.musicOn = true;
        this.soundOn = true;
        this.vibrationOn = true;
        this.tankChanged = true;
        this.notifyHappyFish = true;
        this.notifyCurrencyReceived = true;
        this.notifyFriendRequests = true;
        this.notifyRequestsAccepted = true;
        this.notifyGiftsReceived = true;
        this.notifyScheduleTimeMinutes = 60;
        this.wallpaperChanged = true;
        this.playerTutorialState = 0;
        this.currentRod = DEFAULT_ROD;
        this.currentBait = DEFAULT_BAIT;
        this.currentFishFood = csf;
        this.maxTank = 20;
        this.lastDateSessionRecorded = 0L;
        this.firstSessionEverRecorded = 0L;
        this.lastSessionRecorded = 0L;
        this.energy = this.level + 30;
        this.referrerSource = "unknown";
        this.referrerMedium = "unknown";
        this.referrerCampaign = "unknown";
        this.showNotificationsAtStartup = false;
        this.purchased = false;
        this.fishOwned = new HashMap();
        this.baitOwned = new HashMap();
        this.fishUnlocked = new HashMap();
        this.rodsUnlocked = new ArrayList();
        this.achievementsUnlocked = new ArrayList();
        this.categoriesUnlocked = new ArrayList();
        this.tankUpgradesUnlocked = new ArrayList();
        this.lastSessionRecorded = 0L;
        this.lastDateSessionRecorded = 0L;
        this.firstSessionEverRecorded = 0L;
        this.foodLastFed = new ArrayList();
        this.foodCurrentFed = new ArrayList();
        this.currentPurchasedFood = new ArrayList();
        this.fishGlowing = new HashMap();
        this.playerTanks = new ArrayList();
        TankData tankData = new TankData();
        tankData.setBackground(DEFAULT_TANK_BACKGROUND);
        addTank(tankData);
        this.currentTankIndex = 0;
        this.defaultTankIndex = 0;
        this.claimableEventRegistry = new ConcurrentHashMap();
        this.friendsTanksViewed = new TankViewData();
        this.lastFeedCheckTime = 0L;
        this.lastLocalFeedCheckTime = 0L;
        this.lastBraggedTime = 0L;
        this.bragAlbumID = csf;
        this.lastWallVisitedTime = 0L;
        this.showNotificationsAtStartup = false;
        setDefaults();
    }

    public void setDefaults() {
        long currentTimeMillis = System.currentTimeMillis();
        this.coins = 0;
        this.pearls = 5;
        this.currentRod = DEFAULT_ROD;
        this.currentBait = DEFAULT_BAIT;
        this.currentFishFood = csf;
        unlockRod(DEFAULT_ROD);
        this.maxTank = 20;
        setCurrentTankBackground(DEFAULT_TANK_BACKGROUND);
        unlockTankUpgrade(DEFAULT_TANK_BACKGROUND);
        this.facebookNumPosts = 0;
        this.facebookLastPost = 0L;
        this.tipLastDisplayed = 0L;
        addBaitToInventory(DEFAULT_BAIT, 10);
        this.lastBaitAwarded = currentTimeMillis;
        this.musicOn = true;
        this.isCollectionTutorialEnabled = true;
        this.soundOn = true;
        this.vibrationOn = true;
        this.tankChanged = true;
        this.wallpaperChanged = true;
        this.twitter_oauthToken = DataFileConstants.NULL_CODEC;
        this.twitter_oauthToken_secret = DataFileConstants.NULL_CODEC;
        this.level = 0;
        this.dailyPearlClaim = false;
        this.uuid = null;
        this.deviceInfo = "e30=";
        this.luck = 0;
        this.energy = 30;
        this.lastEnergyAwarded = currentTimeMillis;
        this.luckTimeCutoff = 0L;
        this.lastBraggedTime = 0L;
        this.bragAlbumID = csf;
        this.lastWallVisitedTime = 0L;
        this.showNotificationsAtStartup = false;
    }

    public boolean needRunOneTimeTutorial(int i) {
        return (this.playerTutorialState & i) == 0;
    }

    public void setTutorialState(int i) {
        this.playerTutorialState |= i;
    }

    public CategoryAchievementDefinition checkForCategoryAchievements(CategoryAchievementCatalog categoryCatalog, FishCatalog fishCatalog, String str) {
        HashMap<String, CategoryAchievementDefinition> categories = categoryCatalog.getAllCategories();
        String str2 = fishCatalog.getFish(str).c;
        if (isCategoryUnlocked(str2)) {
            return null;
        }
        if (categories.containsKey(str2)) {
            CategoryAchievementDefinition category = categories.get(str2);
            Iterator<Map.Entry<String, CategoryFishRequirement>> it = category.fishRequirements.entrySet().iterator();
            int i = 0;
            while (true) {
                int i2 = i;
                if (it.hasNext()) {
                    CategoryFishRequirement requirement = it.next().getValue();
                    if (getFishFromInventory(requirement.fishId) + getFishFromTank(requirement.fishId) < requirement.b) {
                        return null;
                    }
                    i = i2 + 1;
                } else if (i2 >= category.fishRequirements.size()) {
                    unlockCategory(str2);
                    return category;
                }
            }
        }
        return null;
    }

    public PlayerAchievementDefinition checkForPlayerAchievements(PlayerAchievementCatalog achievementCatalog, FishCatalog fishCatalog) {
        return checkForPlayerAchievements(achievementCatalog, fishCatalog, null);
    }

    public PlayerAchievementDefinition checkForPlayerAchievements(PlayerAchievementCatalog achievementCatalog, FishCatalog fishCatalog, String str) {
        Iterator<Map.Entry<String, PlayerAchievementDefinition>> it = achievementCatalog.getAllAchievements().entrySet().iterator();
        while (it.hasNext()) {
            PlayerAchievementDefinition achievement = it.next().getValue();
            if (!isAchievementUnlocked(achievement.id)) {
                if (achievement.g.equalsIgnoreCase("buy_tank_upgrade")) {
                    if (achievement.h <= this.tankUpgradesBought) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("buy_tank_background")) {
                    if (achievement.h <= this.tankBackgroundsBought) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("sell_any_fish")) {
                    if (achievement.h <= this.lifetimeFishSold) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("catch_different_fish")) {
                    if (achievement.h <= this.fishUnlocked.size()) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (str != null && achievement.g.equalsIgnoreCase("catch_fish_type_total")) {
                    if (achievement.i != null && this.fishOfType.get(achievement.i) != null && this.fishOfType.get(achievement.i).intValue() >= achievement.h) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (str != null && achievement.g.equalsIgnoreCase("catch_fish_type_distinct")) {
                    if (achievement.i != null && this.distinctFishOfType.get(achievement.i) != null && this.distinctFishOfType.get(achievement.i).intValue() >= achievement.h) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("buy_rod")) {
                    if (achievement.h <= this.rodsUnlocked.size()) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("catch_common_fish")) {
                    if (achievement.h <= this.lifetimeCommonFishCaught) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("catch_uncommon_fish")) {
                    if (achievement.h <= this.lifetimeUncommonFishCaught) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("catch_rare_fish")) {
                    if (achievement.h <= this.lifetimeRareFishCaught) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("catch_legendary_fish")) {
                    if (achievement.h <= this.lifetimeLegendaryFishCaught) {
                        unlockAchievement(achievement.id);
                        return achievement;
                    }
                } else if (achievement.g.equalsIgnoreCase("share_tank_facebook") && achievement.h <= this.facebookNumPosts) {
                    unlockAchievement(achievement.id);
                    return achievement;
                }
            }
        }
        return null;
    }

    public Map<String, Integer> getTank() {
        return this.playerTanks.get(this.currentTankIndex).getFishInTank();
    }

    public Map<String, Integer> getGlowingFish() {
        return this.fishGlowing;
    }

    public void removeGlowingFish(String str) {
        if (this.fishGlowing.get(str) != null) {
            Integer valueOf = Integer.valueOf(this.fishGlowing.get(str).intValue() - 1);
            this.fishGlowing.remove(str);
            if (valueOf.intValue() >= 1) {
                this.fishGlowing.put(str, valueOf);
            }
        }
    }

    public void markGlowingFish() {
        this.fishGlowing = new HashMap(getTank());
    }

    public void clearTank() {
        this.playerTanks.get(this.currentTankIndex).clearTank();
        this.fishGlowing.clear();
        this.tankChanged = true;
        this.wallpaperChanged = true;
    }

    public Map<String, Integer> getFishInventory() {
        return this.fishOwned;
    }

    public Map<String, Integer> getBaitInventory() {
        return this.baitOwned;
    }

    public Map<String, Integer> getUnlockedFish() {
        return this.fishUnlocked;
    }

    public List<String> getUnlockedAchievements() {
        return this.achievementsUnlocked;
    }

    public List<String> getUnlockedCategories() {
        return this.categoriesUnlocked;
    }

    public List<String> getUnlockedRods() {
        return this.rodsUnlocked;
    }

    public List<String> getUnlockedTankUpgrades() {
        return this.tankUpgradesUnlocked;
    }

    public List<String> getFoodLastFed() {
        return this.foodLastFed;
    }

    public void setLastFed() {
        this.foodLastFed = new ArrayList(this.foodCurrentFed);
        this.foodCurrentFed = new ArrayList();
    }

    public List<String> getFoodCurrentFed() {
        return this.foodCurrentFed;
    }

    public List<String> getCurrentPurchasedFood() {
        return this.currentPurchasedFood;
    }

    public boolean purchasedFoodContains(String str) {
        return this.currentPurchasedFood.contains(str);
    }

    public void clearCurrentFood() {
        this.currentPurchasedFood = new ArrayList();
        this.currentFishFood = null;
    }

    public void incrementFishRarity(String str) {
        if (str.equalsIgnoreCase("common")) {
            this.lifetimeCommonFishCaught++;
        } else if (str.equalsIgnoreCase("uncommon")) {
            this.lifetimeUncommonFishCaught++;
        } else if (str.equalsIgnoreCase("rare")) {
            this.lifetimeRareFishCaught++;
        } else if (str.equalsIgnoreCase("legendary")) {
            this.lifetimeLegendaryFishCaught++;
        }
        this.lifetimeFishCaught++;
    }

    public void incrementFishTypes(ArrayList<String> arrayList) {
        if (arrayList != null) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (this.fishOfType.get(next) != null) {
                    Integer valueOf = Integer.valueOf(this.fishOfType.get(next).intValue() + 1);
                    this.fishOfType.remove(next);
                    this.fishOfType.put(next, valueOf);
                } else {
                    this.fishOfType.put(next, 1);
                }
            }
        }
    }

    public void unlockFish(String str, ArrayList<String> arrayList) {
        if (this.fishUnlocked.get(str) != null) {
            this.fishUnlocked.put(str, Integer.valueOf(this.fishUnlocked.get(str).intValue() + 1));
            return;
        }
        this.fishUnlocked.put(str, 1);
        if (arrayList != null) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (this.distinctFishOfType.get(next) != null) {
                    this.distinctFishOfType.put(next, Integer.valueOf(this.distinctFishOfType.get(next).intValue() + 1));
                } else {
                    this.distinctFishOfType.put(next, 1);
                }
            }
        }
    }

    public boolean isFishUnlocked(String str) {
        return this.fishUnlocked.get(str) != null;
    }

    public int getFishCaught(String str) {
        if (this.fishUnlocked.get(str) == null || this.fishUnlocked.get(str).intValue() <= 0) {
            return 0;
        }
        return this.fishUnlocked.get(str).intValue();
    }

    public void unlockRod(String str) {
        if (!this.rodsUnlocked.contains(str)) {
            this.rodsUnlocked.add(str);
        }
    }

    public void unlockAchievement(String str) {
        if (!this.achievementsUnlocked.contains(str)) {
            this.achievementsUnlocked.add(str);
        }
    }

    public void unlockCategory(String str) {
        if (!this.categoriesUnlocked.contains(str)) {
            this.categoriesUnlocked.add(str);
        }
    }

    public boolean isAchievementUnlocked(String str) {
        return this.achievementsUnlocked.contains(str);
    }

    public boolean isCategoryUnlocked(String str) {
        return this.categoriesUnlocked.contains(str);
    }

    public void unlockTankUpgrade(String str) {
        if (!this.tankUpgradesUnlocked.contains(str)) {
            this.tankUpgradesUnlocked.add(str);
        }
    }

    public boolean isRodUnlocked(String str) {
        return this.rodsUnlocked.contains(str);
    }

    public boolean isTankUpgradeUnlocked(String str) {
        return this.tankUpgradesUnlocked.contains(str);
    }

    public void addBaitToInventory(String str, int i) {
        if (this.baitOwned.get(str) != null) {
            Integer valueOf = Integer.valueOf(this.baitOwned.get(str).intValue() + i);
            if (str.equalsIgnoreCase(DEFAULT_BAIT)) {
                valueOf = Integer.valueOf(Math.min(valueOf.intValue(), 10));
            }
            this.baitOwned.remove(str);
            this.baitOwned.put(str, valueOf);
            return;
        }
        if (str.equalsIgnoreCase(DEFAULT_BAIT)) {
            i = Math.min(i, 10);
        }
        this.baitOwned.put(str, new Integer(i));
    }

    public void addFoodLastFed(String str) {
        if (!this.foodLastFed.contains(str)) {
            this.foodLastFed.add(str);
        }
    }

    public void addFoodFed(String str) {
        if (!this.foodCurrentFed.contains(str)) {
            this.foodCurrentFed.add(str);
        }
    }

    public void addPurchasedFood(String str) {
        if (!this.currentPurchasedFood.contains(str)) {
            this.currentPurchasedFood.add(str);
        }
    }

    public boolean isBaitUnlocked(String str) {
        if (str.equalsIgnoreCase(DEFAULT_BAIT)) {
            return true;
        }
        return this.baitOwned.get(str) != null && this.baitOwned.get(str).intValue() > 0;
    }

    public int getBaitQuantity(String str) {
        if (this.baitOwned.get(str) != null) {
            return this.baitOwned.get(str).intValue();
        }
        return 0;
    }

    public int getTankContentsSize() {
        return this.playerTanks.get(this.currentTankIndex).getContentsSize();
    }

    public void modifyTankContentsSize(int i) {
        this.playerTanks.get(this.currentTankIndex).modifyContentSize(i);
    }

    public void setTankContentsSize(int i) {
        this.playerTanks.get(this.currentTankIndex).setContentsSize(i);
    }

    public boolean addFishToTank(String str, int i, int i2) {
        if (getTankContentsSize() + i2 > this.maxTank) {
            return false;
        }
        modifyTankContentsSize(i2);
        if (getTank().get(str) != null) {
            Integer num = getTank().get(str);
            getTank().remove(str);
            getTank().put(str, new Integer(num.intValue() + i));
        } else {
            getTank().put(str, new Integer(i));
        }
        this.tankChanged = true;
        this.wallpaperChanged = true;
        return true;
    }

    public int getMaxTank() {
        return Math.min(this.maxTank, 50);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFishToTankFromSave(String str, int i) {
        if (getTank().get(str) != null) {
            getTank().remove(str);
            getTank().put(str, new Integer(i));
        } else {
            getTank().put(str, new Integer(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFishToGlowingFromSave(String str, int i) {
        if (this.fishGlowing.get(str) != null) {
            this.fishGlowing.remove(str);
            this.fishGlowing.put(str, new Integer(i));
        } else {
            this.fishGlowing.put(str, new Integer(i));
        }
    }

    public int getFishFromTank(String str) {
        if (getTank().get(str) != null) {
            return getTank().get(str).intValue();
        }
        return 0;
    }

    public boolean isFishInTank(String str) {
        return getTank().get(str) != null;
    }

    public int getFishFromInventory(String str) {
        if (this.fishOwned.get(str) != null) {
            return this.fishOwned.get(str).intValue();
        }
        return 0;
    }

    public boolean playerHasFish(String str) {
        return this.fishOwned.get(str) != null;
    }

    public void addFishToInventory(String str, ArrayList<String> arrayList) {
        if (str.length() <= 1) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("ATTEMPTING TO ADD SINGLE CHARACTER FISH! " + str);
        }
        if (this.fishOwned.get(str) != null) {
            Integer valueOf = Integer.valueOf(this.fishOwned.get(str).intValue() + 1);
            this.fishOwned.remove(str);
            this.fishOwned.put(str, valueOf);
        } else {
            this.fishOwned.put(str, new Integer(1));
        }
        incrementFishTypes(arrayList);
        unlockFish(str, arrayList);
    }

    public void setFishInInventory(String str, int i) {
        this.fishOwned.put(str, Integer.valueOf(i));
    }

    public void addFishToInventory(String str, int i) {
        if (this.fishOwned.containsKey(str)) {
            i += this.fishOwned.get(str).intValue();
        }
        this.fishOwned.put(str, Integer.valueOf(i));
    }

    public void addFishToUnlocks(String str, int i) {
        if (this.fishUnlocked.get(str) != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("ERROR UNLOCKING FISH " + str);
        } else {
            this.fishUnlocked.put(str, new Integer(i));
        }
    }

    public int getFishFromUnlocks(String str) {
        if (this.fishUnlocked.get(str) != null) {
            return this.fishUnlocked.get(str).intValue();
        }
        return 0;
    }

    public boolean achievementUnlocked(String str) {
        return this.achievementsUnlocked.contains(str);
    }

    public void removeFishFromInventory(String str) {
        if (this.fishOwned.get(str) != null) {
            Integer valueOf = Integer.valueOf(this.fishOwned.get(str).intValue() - 1);
            this.fishOwned.remove(str);
            if (valueOf.intValue() >= 1) {
                this.fishOwned.put(str, valueOf);
            }
            this.lifetimeFishSold++;
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.b("ATTEMPTED TO REMOVE NON EXISTENT FISH FROM INVENTORY");
    }

    public void removeBaitFromInventory(String str, int i) {
        if (this.baitOwned.get(str) != null) {
            Integer valueOf = Integer.valueOf(this.baitOwned.get(str).intValue() - 1);
            this.baitOwned.remove(str);
            if (valueOf.intValue() >= 1) {
                this.baitOwned.put(str, valueOf);
                return;
            }
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.b("ATTEMPTED TO REMOVE NON EXISTENT BAIT");
    }

    public void removeFishFromTank(String str, int i) {
        if (getTank().get(str) != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("FISH IN TANK RIGHT NOW " + getTank().get(str));
            Integer valueOf = Integer.valueOf(r0.intValue() - 1);
            getTank().remove(str);
            modifyTankContentsSize(-i);
            com.bionicpanda.aquapets.utilities.LogUtil.b("REMOVING FISH FROM TANK, FISH LEFT " + valueOf);
            if (valueOf.intValue() > 0) {
                getTank().put(str, valueOf);
                com.bionicpanda.aquapets.utilities.LogUtil.b("REPLACING FISH");
            }
            removeGlowingFish(str);
            this.tankChanged = true;
            this.wallpaperChanged = true;
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.b("ATTEMPTED TO REMOVE NON EXISTENT FISH FROM TANK");
    }

    public void setCurrentTankBackground(String str) {
        this.tankChanged = true;
        this.wallpaperChanged = true;
        this.playerTanks.get(this.currentTankIndex).setBackground(str);
    }

    public void setFishInTank(Map<String, Integer> map) {
        this.playerTanks.get(this.currentTankIndex).setTank(map);
    }

    public String getCurrentTankBackground() {
        return this.playerTanks.get(this.currentTankIndex).getBackground();
    }

    public void setCurrentFood(String str) {
        this.tankChanged = true;
        this.currentFishFood = str;
    }

    public int getDistinctFishOfType(String str) {
        if (this.distinctFishOfType.get(str) != null) {
            return this.distinctFishOfType.get(str).intValue();
        }
        return 0;
    }

    public int getTotalFishOfType(String str) {
        if (this.fishOfType.get(str) != null) {
            return this.fishOfType.get(str).intValue();
        }
        return 0;
    }

    public String getCurrentFood() {
        return this.currentFishFood;
    }

    public String getTwitterToken() {
        return this.twitter_oauthToken;
    }

    public String getTwitterTokenSecret() {
        return this.twitter_oauthToken_secret;
    }

    public void setTwitterToken(String str) {
        this.twitter_oauthToken = str;
    }

    public void setTwitterTokenSecret(String str) {
        this.twitter_oauthToken_secret = str;
    }

    public String getDeviceInfo() {
        return this.deviceInfo;
    }

    public void setDeviceInfo(String str) {
        this.deviceInfo = str;
    }

    public String getUUID() {
        return this.uuid;
    }

    public void setUUID(String str) {
        this.uuid = str;
    }

    public int numFishUnlocked() {
        return this.fishUnlocked.size();
    }

    public int numRodsUnlocked() {
        return this.rodsUnlocked.size();
    }

    public void addClaimableToRegistry(com.bionicpanda.aquapets.servercommunication.ServerEvent aVar) {
        this.claimableEventRegistry.put(aVar.f331a, aVar.toString());
    }

    public void removeClaimableFromRegistry(String str) {
        this.claimableEventRegistry.remove(str);
    }

    public ConcurrentHashMap<String, String> getClaimableEventRegistry() {
        return new ConcurrentHashMap<>(this.claimableEventRegistry);
    }

    public void setClaimableEventRegistry(Map<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> map) {
        this.claimableEventRegistry = new ConcurrentHashMap();
        for (com.bionicpanda.aquapets.servercommunication.ServerEvent aVar : map.values()) {
            this.claimableEventRegistry.put(aVar.f331a, aVar.toString());
        }
    }

    public List<TankData> getTanks() {
        return this.playerTanks;
    }

    public int getNumTanks() {
        return this.playerTanks.size();
    }

    public int getCurrentTankIndex() {
        return this.currentTankIndex;
    }

    public void nextTank() {
        this.currentTankIndex = (this.currentTankIndex + 1) % getNumTanks();
    }

    public void previousTank() {
        this.currentTankIndex = ((getNumTanks() + this.currentTankIndex) - 1) % getNumTanks();
    }

    public void addTank(TankData tankData) {
        this.playerTanks.add(tankData);
    }

    public void setCurrentTank(TankData tankData) {
        this.playerTanks.set(this.currentTankIndex, tankData);
    }

    public void setTank(int i, TankData tankData) {
        this.playerTanks.set(i, tankData);
    }

    public void collectTreasureFromFriend(String str) {
        this.friendsTanksViewed.collectTreasureFromFriend(str);
    }

    public boolean friendsTreasureCollected(String str) {
        return this.friendsTanksViewed.isFriendsTreasureCollected(str);
    }

    public void checkNewVisit(long j) {
        this.friendsTanksViewed.checkNewVisit(j);
    }

    public void initializeFishMetaData(FishCatalog fishCatalogVar) {
        this.fishOfType = new HashMap();
        this.distinctFishOfType = new HashMap();
        for (String str : this.fishUnlocked.keySet()) {
            ArrayList<String> arrayList = wVar.a(str).u;
            if (arrayList != null) {
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (this.fishOfType.get(next) != null) {
                        Integer num = this.fishOfType.get(next);
                        this.fishOfType.remove(next);
                        this.fishOfType.put(next, Integer.valueOf(this.fishUnlocked.get(str).intValue() + num.intValue()));
                    } else {
                        this.fishOfType.put(next, this.fishUnlocked.get(str));
                    }
                    if (this.distinctFishOfType.get(next) != null) {
                        Integer num2 = this.distinctFishOfType.get(next);
                        this.distinctFishOfType.remove(next);
                        this.distinctFishOfType.put(next, Integer.valueOf(num2.intValue() + 1));
                    } else {
                        this.distinctFishOfType.put(next, 1);
                    }
                }
            }
        }
    }

    private void dataError() {
        com.bionicpanda.aquapets.utilities.PlayerDataSaveHelper.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkData() {
        String encodedPlayer = encodedPlayer();
        com.bionicpanda.aquapets.utilities.LogUtil.b("PLAYER DATA SIGNING");
        com.bionicpanda.aquapets.utilities.LogUtil.b("CheckString = " + checkString);
        com.bionicpanda.aquapets.utilities.LogUtil.b("PDEncoding1 = " + encodedPlayer);
        if (!checkString.equalsIgnoreCase(encodedPlayer) && !checkString.equalsIgnoreCase("#@sadw#@27((22dasdasASa&D^SA5a5sdsa9D*S)^AS&^Sd5a76sd5^D%&%AD^&DSaJa3kj5*1^^3hdas@#")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("********************");
            com.bionicpanda.aquapets.utilities.LogUtil.b("*** KAMEHAMEHA!! ***");
            com.bionicpanda.aquapets.utilities.LogUtil.b("********************");
            dataError();
            return;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.b("******************");
        com.bionicpanda.aquapets.utilities.LogUtil.b("*** GOT HERE!! ***");
        com.bionicpanda.aquapets.utilities.LogUtil.b("******************");
    }

    public XmlSerializer getXMLFileSerializer(FileOutputStream fileOutputStream) {
        XmlSerializer newSerializer = Xml.newSerializer();
        try {
            newSerializer.setOutput(fileOutputStream, "UTF-8");
            newSerializer.startDocument(null, true);
            newSerializer.startTag(null, PLAYER_TAG);
            newSerializer.startTag(null, COINS_TAG);
            newSerializer.text(String.valueOf(this.coins));
            newSerializer.endTag(null, COINS_TAG);
            newSerializer.startTag(null, PEARLS_TAG);
            newSerializer.text(String.valueOf(this.pearls));
            newSerializer.endTag(null, PEARLS_TAG);
            newSerializer.startTag(null, TANK_SIZE_TAG);
            newSerializer.text(String.valueOf(this.maxTank));
            newSerializer.endTag(null, TANK_SIZE_TAG);
            newSerializer.startTag(null, LIFETIME_COMMON_FISH_CAUGHT_TAG);
            newSerializer.text(String.valueOf(this.lifetimeCommonFishCaught));
            newSerializer.endTag(null, LIFETIME_COMMON_FISH_CAUGHT_TAG);
            newSerializer.startTag(null, LIFETIME_UN_COMMON_FISH_CAUGHT_TAG);
            newSerializer.text(String.valueOf(this.lifetimeUncommonFishCaught));
            newSerializer.endTag(null, LIFETIME_UN_COMMON_FISH_CAUGHT_TAG);
            newSerializer.startTag(null, LIFETIME_RARE_FISH_CAUGHT_TAG);
            newSerializer.text(String.valueOf(this.lifetimeRareFishCaught));
            newSerializer.endTag(null, LIFETIME_RARE_FISH_CAUGHT_TAG);
            newSerializer.startTag(null, LIFETIME_LEGENDARY_FISH_CAUGHT_TAG);
            newSerializer.text(String.valueOf(this.lifetimeLegendaryFishCaught));
            newSerializer.endTag(null, LIFETIME_LEGENDARY_FISH_CAUGHT_TAG);
            newSerializer.startTag(null, LIFETIME_FISH_CAUGHT_TAG);
            newSerializer.text(String.valueOf(this.lifetimeFishCaught));
            newSerializer.endTag(null, LIFETIME_FISH_CAUGHT_TAG);
            newSerializer.startTag(null, LIFETIME_FISH_SOLD_TAG);
            newSerializer.text(String.valueOf(this.lifetimeFishSold));
            newSerializer.endTag(null, LIFETIME_FISH_SOLD_TAG);
            newSerializer.startTag(null, TUTORIAL_STATE_TAG);
            newSerializer.text(String.valueOf(this.playerTutorialState));
            newSerializer.endTag(null, TUTORIAL_STATE_TAG);
            newSerializer.startTag(null, TANK_UPGRADES_BOUGHT_TAG);
            newSerializer.text(String.valueOf(this.tankUpgradesBought));
            newSerializer.endTag(null, TANK_UPGRADES_BOUGHT_TAG);
            newSerializer.startTag(null, TANK_BACKGROUNDS_BOUGHT_TAG);
            newSerializer.text(String.valueOf(this.tankBackgroundsBought));
            newSerializer.endTag(null, TANK_BACKGROUNDS_BOUGHT_TAG);
            newSerializer.startTag(null, CURRENT_ROD_TAG);
            newSerializer.text(String.valueOf(this.currentRod));
            newSerializer.endTag(null, CURRENT_ROD_TAG);
            newSerializer.startTag(null, CURRENT_BAIT_TAG);
            newSerializer.text(String.valueOf(this.currentBait));
            newSerializer.endTag(null, CURRENT_BAIT_TAG);
            newSerializer.startTag(null, CURRENT_FISH_FOOD_TAG);
            newSerializer.text(String.valueOf(getCurrentFood()));
            newSerializer.endTag(null, CURRENT_FISH_FOOD_TAG);
            newSerializer.startTag(null, LEVEL_TAG);
            newSerializer.text(String.valueOf(this.level));
            newSerializer.endTag(null, LEVEL_TAG);
            newSerializer.startTag(null, EXPERIENCE_TAG);
            newSerializer.text(String.valueOf(this.experience));
            newSerializer.endTag(null, EXPERIENCE_TAG);
            newSerializer.startTag(null, SOUND_ON_TAG);
            newSerializer.text(String.valueOf(this.soundOn ? "1" : "0"));
            newSerializer.endTag(null, SOUND_ON_TAG);
            newSerializer.startTag(null, MUSIC_ON_TAG);
            newSerializer.text(String.valueOf(this.musicOn ? "1" : "0"));
            newSerializer.endTag(null, MUSIC_ON_TAG);
            newSerializer.startTag(null, COLLECTION_TUTORIAL);
            newSerializer.text(String.valueOf(this.isCollectionTutorialEnabled ? "1" : "0"));
            newSerializer.endTag(null, COLLECTION_TUTORIAL);
            newSerializer.startTag(null, VIBRATION_ON_TAG);
            newSerializer.text(String.valueOf(this.vibrationOn ? "1" : "0"));
            newSerializer.endTag(null, VIBRATION_ON_TAG);
            newSerializer.startTag(null, NOTIFY_CURRENCY_RECEIVED_TAG);
            newSerializer.text(String.valueOf(this.notifyCurrencyReceived ? "1" : "0"));
            newSerializer.endTag(null, NOTIFY_CURRENCY_RECEIVED_TAG);
            newSerializer.startTag(null, NOTIFY_HAPPY_FISH_TAG);
            newSerializer.text(String.valueOf(this.notifyHappyFish ? "1" : "0"));
            newSerializer.endTag(null, NOTIFY_HAPPY_FISH_TAG);
            newSerializer.startTag(null, NOTIFY_TIMER_MINUTES_TAG);
            newSerializer.text(String.valueOf(this.notifyScheduleTimeMinutes));
            newSerializer.endTag(null, NOTIFY_TIMER_MINUTES_TAG);
            newSerializer.startTag(null, TANK_CHANGED_TAG);
            newSerializer.text(String.valueOf(this.tankChanged ? "1" : "0"));
            newSerializer.endTag(null, TANK_CHANGED_TAG);
            newSerializer.startTag(null, WALLPAPER_CHANGED_TAG);
            newSerializer.text(String.valueOf(this.wallpaperChanged ? "1" : "0"));
            newSerializer.endTag(null, WALLPAPER_CHANGED_TAG);
            newSerializer.startTag(null, LAST_BAIT_AWARDED_TAG);
            newSerializer.text(String.valueOf(this.lastBaitAwarded));
            newSerializer.endTag(null, LAST_BAIT_AWARDED_TAG);
            newSerializer.startTag(null, FACEBOOK_POSTS_TAG);
            newSerializer.attribute(null, NUMBER_TAG, String.valueOf(this.facebookNumPosts));
            newSerializer.text(String.valueOf(this.facebookLastPost));
            newSerializer.endTag(null, FACEBOOK_POSTS_TAG);
            newSerializer.startTag(null, TIP_DISPLAYED_TAG);
            newSerializer.text(String.valueOf(this.tipLastDisplayed));
            newSerializer.endTag(null, TIP_DISPLAYED_TAG);
            newSerializer.startTag(null, TWITTER_TOKEN_TAG);
            newSerializer.text(String.valueOf(getTwitterToken()));
            newSerializer.endTag(null, TWITTER_TOKEN_TAG);
            newSerializer.startTag(null, TWITTER_TOKEN_SECRET_TAG);
            newSerializer.text(String.valueOf(getTwitterTokenSecret()));
            newSerializer.endTag(null, TWITTER_TOKEN_SECRET_TAG);
            newSerializer.startTag(null, UUID_TAG);
            newSerializer.text(String.valueOf(getUUID()));
            newSerializer.endTag(null, UUID_TAG);
            newSerializer.startTag(null, DEVICE_INFO_TAG);
            newSerializer.text(String.valueOf(getDeviceInfo()));
            newSerializer.endTag(null, DEVICE_INFO_TAG);
            newSerializer.startTag(null, LAST_SESSION_RECORDED_TAG);
            newSerializer.text(String.valueOf(this.lastSessionRecorded));
            newSerializer.endTag(null, LAST_SESSION_RECORDED_TAG);
            newSerializer.startTag(null, LAST_DATE_SESSION_RECORDED_TAG);
            newSerializer.text(String.valueOf(this.lastDateSessionRecorded));
            newSerializer.endTag(null, LAST_DATE_SESSION_RECORDED_TAG);
            newSerializer.startTag(null, FIRST_SESSION_EVER_RECORDED_TAG);
            newSerializer.text(String.valueOf(this.firstSessionEverRecorded));
            newSerializer.endTag(null, FIRST_SESSION_EVER_RECORDED_TAG);
            newSerializer.startTag(null, FOOD_CHECK_TAG);
            newSerializer.text(String.valueOf(this.lastFeedCheckTime));
            newSerializer.endTag(null, FOOD_CHECK_TAG);
            newSerializer.startTag(null, LOCAL_FOOD_CHECK_TAG);
            newSerializer.text(String.valueOf(this.lastLocalFeedCheckTime));
            newSerializer.endTag(null, LOCAL_FOOD_CHECK_TAG);
            newSerializer.startTag(null, PEARL_CLAIM_TAG);
            newSerializer.text(String.valueOf(this.dailyPearlClaim ? "1" : "0"));
            newSerializer.endTag(null, PEARL_CLAIM_TAG);
            newSerializer.startTag(null, EMAIL_LINK_TAG);
            newSerializer.text(String.valueOf(com.bionicpanda.aquapets.servercommunication.SessionState.a()));
            newSerializer.endTag(null, EMAIL_LINK_TAG);
            newSerializer.startTag(null, EMAIL_PASSWORD_TAG);
            newSerializer.text(String.valueOf(com.bionicpanda.aquapets.servercommunication.SessionState.b()));
            newSerializer.endTag(null, EMAIL_PASSWORD_TAG);
            newSerializer.startTag(null, EMAIL_IS_CONFIRMED);
            newSerializer.text(String.valueOf(com.bionicpanda.aquapets.servercommunication.SessionState.g()));
            newSerializer.endTag(null, EMAIL_IS_CONFIRMED);
            newSerializer.startTag(null, PURCHASED_PEARLS);
            newSerializer.text(String.valueOf(this.purchased ? "1" : "0"));
            newSerializer.endTag(null, PURCHASED_PEARLS);
            newSerializer.startTag(null, LAST_NOTIFICATION_CHECK_TAG);
            newSerializer.text(String.valueOf(this.lastNotificationCheckTime));
            newSerializer.endTag(null, LAST_NOTIFICATION_CHECK_TAG);
            newSerializer.startTag(null, ENERGY_TAG);
            newSerializer.text(String.valueOf(this.energy));
            newSerializer.endTag(null, ENERGY_TAG);
            newSerializer.startTag(null, LUCK_TAG);
            newSerializer.text(String.valueOf(this.luck));
            newSerializer.endTag(null, LUCK_TAG);
            newSerializer.startTag(null, LAST_ENERGY_AWARDED_TAG);
            newSerializer.text(String.valueOf(this.lastEnergyAwarded));
            newSerializer.endTag(null, LAST_ENERGY_AWARDED_TAG);
            newSerializer.startTag(null, LUCK_TIME_CUTOFF_TAG);
            newSerializer.text(String.valueOf(this.luckTimeCutoff));
            newSerializer.endTag(null, LUCK_TIME_CUTOFF_TAG);
            newSerializer.startTag(null, LUCKY_CASTS_LEFT_TAG);
            newSerializer.text(String.valueOf(this.luckyCastsLeft));
            newSerializer.endTag(null, LUCKY_CASTS_LEFT_TAG);
            newSerializer.startTag(null, TANK_INDEX_TAG);
            newSerializer.text(String.valueOf(this.currentTankIndex));
            newSerializer.endTag(null, TANK_INDEX_TAG);
            newSerializer.startTag(null, DEFAULT_TANK_INDEX_TAG);
            newSerializer.text(String.valueOf(this.defaultTankIndex));
            newSerializer.endTag(null, DEFAULT_TANK_INDEX_TAG);
            newSerializer.startTag(null, USER_NICKNAME_TAG);
            newSerializer.text(String.valueOf(com.bionicpanda.aquapets.servercommunication.SessionState.d()));
            newSerializer.endTag(null, USER_NICKNAME_TAG);
            newSerializer.startTag(null, USER_ICON_TAG);
            newSerializer.text(String.valueOf(com.bionicpanda.aquapets.servercommunication.SessionState.e()));
            newSerializer.endTag(null, USER_ICON_TAG);
            newSerializer.startTag(null, REFERRER_ID);
            newSerializer.text(String.valueOf(this.referrerId));
            newSerializer.endTag(null, REFERRER_ID);
            newSerializer.startTag(null, FACEBOOK_ID);
            newSerializer.text(String.valueOf(this.fbId));
            newSerializer.endTag(null, FACEBOOK_ID);
            newSerializer.startTag(null, FRIENDS_LAST_VISIT_TIME_TAG);
            newSerializer.text(String.valueOf(this.friendsTanksViewed.getTimeLastVisited()));
            newSerializer.endTag(null, FRIENDS_LAST_VISIT_TIME_TAG);
            newSerializer.startTag(null, ASK_FOR_RATE_TAG);
            newSerializer.text(String.valueOf(this.askForRate));
            newSerializer.endTag(null, ASK_FOR_RATE_TAG);
            newSerializer.startTag(null, ASK_FOR_REVIEW_TAG);
            newSerializer.text(String.valueOf(this.askForReview));
            newSerializer.endTag(null, ASK_FOR_REVIEW_TAG);
            newSerializer.startTag(null, ASK_FOR_FB_LIKE_TAG);
            newSerializer.text(String.valueOf(this.askForFBLike));
            newSerializer.endTag(null, ASK_FOR_FB_LIKE_TAG);
            newSerializer.startTag(null, NOTIFY_FRIEND_REQUEST_TAG);
            newSerializer.text(String.valueOf(this.notifyFriendRequests ? "1" : "0"));
            newSerializer.endTag(null, NOTIFY_FRIEND_REQUEST_TAG);
            newSerializer.startTag(null, NOTIFY_FRIEND_ACCEPT_TAG);
            newSerializer.text(String.valueOf(this.notifyRequestsAccepted ? "1" : "0"));
            newSerializer.endTag(null, NOTIFY_FRIEND_ACCEPT_TAG);
            newSerializer.startTag(null, NOTIFY_GIFT_REFUND_TAG);
            newSerializer.text(String.valueOf(this.notifyGiftsReceived ? "1" : "0"));
            newSerializer.endTag(null, NOTIFY_GIFT_REFUND_TAG);
            newSerializer.startTag(null, NOTIFY_NEW_MESSAGE_TAG);
            newSerializer.text(String.valueOf(this.notifyMessageReceived ? "1" : "0"));
            newSerializer.endTag(null, NOTIFY_NEW_MESSAGE_TAG);
            newSerializer.startTag(null, SHOW_NOTIFICATION_AT_START);
            newSerializer.text(String.valueOf(this.showNotificationsAtStartup ? "1" : "0"));
            newSerializer.endTag(null, SHOW_NOTIFICATION_AT_START);
            newSerializer.startTag(null, GIFT_TAG);
            newSerializer.text(String.valueOf(this.giftId));
            newSerializer.endTag(null, GIFT_TAG);
            newSerializer.startTag(null, LAST_BRAG_TIME_TAG);
            newSerializer.text(String.valueOf(this.lastBraggedTime));
            newSerializer.endTag(null, LAST_BRAG_TIME_TAG);
            newSerializer.startTag(null, BRAG_ALBUM_ID_TAG);
            newSerializer.text(String.valueOf(this.bragAlbumID));
            newSerializer.endTag(null, BRAG_ALBUM_ID_TAG);
            newSerializer.startTag(null, LAST_WALL_VISITED_TAG);
            newSerializer.text(String.valueOf(this.lastWallVisitedTime));
            newSerializer.endTag(null, LAST_WALL_VISITED_TAG);
            if (this.fishUnlocked != null) {
                for (Map.Entry<String, Integer> entry : this.fishUnlocked.entrySet()) {
                    newSerializer.startTag(null, FISH_UNLOCKED_TAG);
                    newSerializer.attribute(null, NUMBER_TAG, entry.getValue().toString());
                    newSerializer.text(entry.getKey());
                    newSerializer.endTag(null, FISH_UNLOCKED_TAG);
                }
            }
            for (int i = 0; i < this.rodsUnlocked.size(); i++) {
                newSerializer.startTag(null, ROD_UNLOCKED_TAG);
                newSerializer.text(this.rodsUnlocked.get(i));
                newSerializer.endTag(null, ROD_UNLOCKED_TAG);
            }
            for (int i2 = 0; i2 < this.achievementsUnlocked.size(); i2++) {
                newSerializer.startTag(null, ACHIEVEMENT_UNLOCKED_TAG);
                newSerializer.text(this.achievementsUnlocked.get(i2));
                newSerializer.endTag(null, ACHIEVEMENT_UNLOCKED_TAG);
            }
            for (int i3 = 0; i3 < this.categoriesUnlocked.size(); i3++) {
                newSerializer.startTag(null, CATEGORY_UNLOCKED_TAG);
                newSerializer.text(this.categoriesUnlocked.get(i3));
                newSerializer.endTag(null, CATEGORY_UNLOCKED_TAG);
            }
            for (int i4 = 0; i4 < this.tankUpgradesUnlocked.size(); i4++) {
                newSerializer.startTag(null, TANK_UPGRADE_TAG);
                newSerializer.text(this.tankUpgradesUnlocked.get(i4));
                newSerializer.endTag(null, TANK_UPGRADE_TAG);
            }
            for (int i5 = 0; i5 < this.foodLastFed.size(); i5++) {
                newSerializer.startTag(null, FOOD_LAST_FED_TAG);
                newSerializer.text(this.foodLastFed.get(i5));
                newSerializer.endTag(null, FOOD_LAST_FED_TAG);
            }
            for (int i6 = 0; i6 < this.foodCurrentFed.size(); i6++) {
                newSerializer.startTag(null, FOOD_CURRENT_FED_TAG);
                newSerializer.text(this.foodCurrentFed.get(i6));
                newSerializer.endTag(null, FOOD_CURRENT_FED_TAG);
            }
            for (int i7 = 0; i7 < this.currentPurchasedFood.size(); i7++) {
                newSerializer.startTag(null, FOOD_PURCHASED_TAG);
                newSerializer.text(this.currentPurchasedFood.get(i7));
                newSerializer.endTag(null, FOOD_PURCHASED_TAG);
            }
            if (this.fishOwned != null) {
                for (Map.Entry<String, Integer> entry2 : this.fishOwned.entrySet()) {
                    newSerializer.startTag(null, FISH_OWNED_TAG);
                    newSerializer.attribute(null, NUMBER_TAG, entry2.getValue().toString());
                    newSerializer.text(entry2.getKey());
                    newSerializer.endTag(null, FISH_OWNED_TAG);
                }
            }
            if (this.fishGlowing != null) {
                for (Map.Entry<String, Integer> entry3 : this.fishGlowing.entrySet()) {
                    newSerializer.startTag(null, GLOWING_FISH_TAG);
                    newSerializer.attribute(null, NUMBER_TAG, entry3.getValue().toString());
                    newSerializer.text(entry3.getKey());
                    newSerializer.endTag(null, GLOWING_FISH_TAG);
                }
            }
            if (this.baitOwned != null) {
                for (Map.Entry<String, Integer> entry4 : this.baitOwned.entrySet()) {
                    newSerializer.startTag(null, BAIT_OWNED_TAG);
                    newSerializer.attribute(null, NUMBER_TAG, entry4.getValue().toString());
                    newSerializer.text(entry4.getKey());
                    newSerializer.endTag(null, BAIT_OWNED_TAG);
                }
            }
            if (this.claimableEventRegistry != null) {
                for (Map.Entry<String, String> entry5 : this.claimableEventRegistry.entrySet()) {
                    newSerializer.startTag(null, CLAIMABLE_EVENT_TAG);
                    newSerializer.attribute(null, EVENT_UUID_TAG, entry5.getKey());
                    newSerializer.text(entry5.getValue());
                    newSerializer.endTag(null, CLAIMABLE_EVENT_TAG);
                }
            }
            for (int i8 = 0; i8 < this.playerTanks.size(); i8++) {
                newSerializer.startTag(null, TANK_DATA_TAG);
                TankData tankData = this.playerTanks.get(i8);
                newSerializer.text(tankData.toJson());
                com.bionicpanda.aquapets.utilities.LogUtil.b("SAVING TANK " + i8 + ": " + tankData.toJson());
                newSerializer.endTag(null, TANK_DATA_TAG);
            }
            if (this.friendsTanksViewed != null) {
                ArrayList arrayList = new ArrayList(this.friendsTanksViewed.getFriendsTreasureCollected());
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    newSerializer.startTag(null, FRIEND_TREASURE_COLLECTED_TAG);
                    newSerializer.text((String) arrayList.get(i9));
                    newSerializer.endTag(null, FRIEND_TREASURE_COLLECTED_TAG);
                }
            }
            com.bionicpanda.aquapets.utilities.LogUtil.b("PERSISTENCE MANAGER SIGNING");
            String encodedPlayer = encodedPlayer();
            com.bionicpanda.aquapets.utilities.LogUtil.b("PMEncoding1 = " + encodedPlayer);
            newSerializer.startTag(null, GAME_SIG_TAG);
            newSerializer.text(encodedPlayer);
            newSerializer.endTag(null, GAME_SIG_TAG);
            newSerializer.endTag(null, PLAYER_TAG);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (IllegalStateException e3) {
            e3.printStackTrace();
        }
        return newSerializer;
    }

    public String encodedPlayer() {
        com.google.b.RodCatalog a2 = new com.google.b.TankBackgroundDefinition().a(1.0319d).a();
        PlayerData playerData = (PlayerData) a2.a(a2.b(this, PlayerData.class), PlayerData.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(playerData.coins));
        arrayList.add(String.valueOf(playerData.pearls));
        arrayList.add(String.valueOf(playerData.maxTank));
        arrayList.add(String.valueOf(playerData.lifetimeCommonFishCaught));
        arrayList.add(String.valueOf(playerData.lifetimeUncommonFishCaught));
        arrayList.add(String.valueOf(playerData.lifetimeRareFishCaught));
        arrayList.add(String.valueOf(playerData.lifetimeLegendaryFishCaught));
        arrayList.add(String.valueOf(playerData.lifetimeFishCaught));
        arrayList.add(String.valueOf(playerData.lifetimeFishSold));
        arrayList.add(String.valueOf(playerData.tankUpgradesBought));
        arrayList.add(String.valueOf(playerData.tankBackgroundsBought));
        arrayList.add(String.valueOf(playerData.currentRod));
        arrayList.add(String.valueOf(playerData.currentBait));
        arrayList.add(String.valueOf(playerData.getCurrentFood()));
        arrayList.add(String.valueOf(playerData.getCurrentTankBackground()));
        arrayList.add(String.valueOf(playerData.level));
        arrayList.add(String.valueOf(playerData.experience));
        arrayList.add(String.valueOf(playerData.facebookNumPosts));
        arrayList.add(String.valueOf(playerData.facebookLastPost));
        arrayList.add(String.valueOf(playerData.getTwitterToken()));
        arrayList.add(String.valueOf(playerData.getTwitterTokenSecret()));
        arrayList.add(String.valueOf(playerData.getUUID()));
        arrayList.add(String.valueOf(playerData.getDeviceInfo()));
        arrayList.add(String.valueOf(playerData.lastSessionRecorded));
        arrayList.add(String.valueOf(playerData.lastDateSessionRecorded));
        arrayList.add(String.valueOf(playerData.firstSessionEverRecorded));
        arrayList.add(String.valueOf(playerData.lastFeedCheckTime));
        arrayList.add(String.valueOf(playerData.dailyPearlClaim ? "1" : "0"));
        arrayList.add(String.valueOf(playerData.lastNotificationCheckTime));
        if (playerData.getUnlockedFish() != null) {
            ArrayList<String> arrayList2 = new ArrayList(playerData.getUnlockedFish().keySet());
            Collections.sort(arrayList2);
            for (String str : arrayList2) {
                arrayList.add(playerData.getUnlockedFish().get(str).toString());
                arrayList.add(str);
            }
        }
        for (int i = 0; i < playerData.getUnlockedRods().size(); i++) {
            arrayList.add(playerData.getUnlockedRods().get(i));
        }
        for (int i2 = 0; i2 < playerData.getUnlockedAchievements().size(); i2++) {
            arrayList.add(playerData.getUnlockedAchievements().get(i2));
        }
        for (int i3 = 0; i3 < playerData.getUnlockedTankUpgrades().size(); i3++) {
            arrayList.add(playerData.getUnlockedTankUpgrades().get(i3));
        }
        for (int i4 = 0; i4 < playerData.getFoodLastFed().size(); i4++) {
            arrayList.add(playerData.getFoodLastFed().get(i4));
        }
        for (int i5 = 0; i5 < playerData.getFoodCurrentFed().size(); i5++) {
            arrayList.add(playerData.getFoodCurrentFed().get(i5));
        }
        for (int i6 = 0; i6 < playerData.getCurrentPurchasedFood().size(); i6++) {
            arrayList.add(playerData.getCurrentPurchasedFood().get(i6));
        }
        if (playerData.getFishInventory() != null) {
            ArrayList<String> arrayList3 = new ArrayList(playerData.getFishInventory().keySet());
            Collections.sort(arrayList3);
            for (String str2 : arrayList3) {
                arrayList.add(playerData.getFishInventory().get(str2).toString());
                arrayList.add(str2);
            }
        }
        if (playerData.getTank() != null) {
            ArrayList<String> arrayList4 = new ArrayList(playerData.getTank().keySet());
            Collections.sort(arrayList4);
            for (String str3 : arrayList4) {
                arrayList.add(playerData.getTank().get(str3).toString());
                arrayList.add(str3);
            }
        }
        if (playerData.getGlowingFish() != null) {
            ArrayList<String> arrayList5 = new ArrayList(playerData.getGlowingFish().keySet());
            Collections.sort(arrayList5);
            for (String str4 : arrayList5) {
                arrayList.add(playerData.getGlowingFish().get(str4).toString());
                arrayList.add(str4);
            }
        }
        if (playerData.getBaitInventory() != null) {
            ArrayList<String> arrayList6 = new ArrayList(playerData.getBaitInventory().keySet());
            Collections.sort(arrayList6);
            for (String str5 : arrayList6) {
                arrayList.add(playerData.getBaitInventory().get(str5).toString());
                arrayList.add(str5);
            }
        }
        if (getClaimableEventRegistry() != null) {
            ArrayList<String> arrayList7 = new ArrayList(playerData.getClaimableEventRegistry().keySet());
            Collections.sort(arrayList7);
            for (String str6 : arrayList7) {
                arrayList.add(playerData.getClaimableEventRegistry().get(str6).toString());
                arrayList.add(str6);
            }
        }
        return com.bionicpanda.aquapets.utilities.Sha1HashUtil.a(arrayList.toArray(), "AsP0ds&776DS+_ND");
    }

    public String toJson() {
        return new com.google.b.TankBackgroundDefinition().a(1.0319d).a().b(this, PlayerData.class);
    }

    public void setTankToDefault() {
        this.currentTankIndex = this.defaultTankIndex;
    }

    public Map<String, Integer> getDefaultTank() {
        return this.playerTanks.get(this.defaultTankIndex).getFishInTank();
    }

    public void markDefaultGlowingFish() {
        this.fishGlowing = new HashMap(getDefaultTank());
    }

    public String getDefaultTankBackground() {
        return this.playerTanks.get(this.defaultTankIndex).getBackground();
    }

    public void setCurrentTankToDefault() {
        this.defaultTankIndex = this.currentTankIndex;
    }

    public String getDefaultTankJson() {
        return this.playerTanks.get(this.defaultTankIndex).toJson();
    }

    public boolean fishOfTypePresent() {
        return this.fishOfType != null;
    }
}

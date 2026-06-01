package com.bionicpanda.aquapets.game;

import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.google.gson.GsonBuilder;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes.dex */
class PlayerDataXmlHandler extends DefaultHandler {

    /* renamed from: a, reason: collision with root package name */
    String f270a;
    Attributes b;
    com.google.gson.Gson c;
    boolean d;
    String e;
    final /* synthetic */ PlayerData f;

    PlayerDataXmlHandler(PlayerData playerData) {
        this.f = playerData;
        this.f270a = null;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() {
        this.c = new GsonBuilder().setVersion(1.0319).create();
        this.d = true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() {
        this.f.checkData();
    }

    public void a() {
        List list;
        if (this.d) {
            list = this.f.playerTanks;
            list.add(new TankData());
            this.f.currentTankIndex = 0;
            this.f.defaultTankIndex = 0;
            this.d = false;
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        this.f270a = PlayerData.csf;
        this.b = attributes;
        if (!str2.equalsIgnoreCase("coins") && !str2.equalsIgnoreCase("experience") && !str2.equalsIgnoreCase("musicOn") && !str2.equalsIgnoreCase("lastBaitAwarded") && !str2.equalsIgnoreCase("soundOn") && !str2.equalsIgnoreCase("notifyCurrencyReceived") && !str2.equalsIgnoreCase("notifyHappyFish") && !str2.equalsIgnoreCase("notifyTimerMinutes") && !str2.equalsIgnoreCase("vibrationOn") && !str2.equalsIgnoreCase("tankChanged") && !str2.equalsIgnoreCase("wallpaperChanged") && !str2.equalsIgnoreCase("tutorialState") && !str2.equalsIgnoreCase("currentRod") && !str2.equalsIgnoreCase("currentBait") && !str2.equalsIgnoreCase("currentFishFood") && !str2.equalsIgnoreCase("pearls") && !str2.equalsIgnoreCase("rodUnlocked") && !str2.equalsIgnoreCase("achievementUnlocked") && !str2.equalsIgnoreCase("categoriesUnlocked") && !str2.equalsIgnoreCase("tankSize") && !str2.equalsIgnoreCase("lifetimeCommonFishCaught") && !str2.equalsIgnoreCase("lifetimeUnCommonFishCaught") && !str2.equalsIgnoreCase("lifetimeRareFishCaught") && !str2.equalsIgnoreCase("lifetimeLegendaryFishCaught") && !str2.equalsIgnoreCase("lifetimeFishCaught") && !str2.equalsIgnoreCase("lifetimeFishSold") && !str2.equalsIgnoreCase("tankUpgradesBought") && !str2.equalsIgnoreCase("tankBackgroundsBought")) {
            if (str2.equalsIgnoreCase("tankContents")) {
                com.bionicpanda.aquapets.utilities.LogUtil.b("Old save game, Tank Contents");
                a();
                return;
            }
            if (!str2.equalsIgnoreCase("level")) {
                if (str2.equalsIgnoreCase("fishOwned")) {
                    this.e = this.b.getValue("number");
                    return;
                }
                if (str2.equalsIgnoreCase("currentTankBackground")) {
                    com.bionicpanda.aquapets.utilities.LogUtil.b("Old save game, Tank Background");
                    a();
                    return;
                }
                if (str2.equalsIgnoreCase("fishInTank")) {
                    com.bionicpanda.aquapets.utilities.LogUtil.b("Old save game, Fish Tank");
                    a();
                    this.e = this.b.getValue("number");
                    return;
                }
                if (str2.equalsIgnoreCase("baitOwned")) {
                    this.e = this.b.getValue("number");
                    return;
                }
                if (str2.equalsIgnoreCase("fishUnlocked")) {
                    this.e = this.b.getValue("number");
                    return;
                }
                if (!str2.equalsIgnoreCase("tankUpgrade")) {
                    if (str2.equalsIgnoreCase("facebookPosts")) {
                        this.e = this.b.getValue("number");
                        return;
                    }
                    if (!str2.equalsIgnoreCase("twitterToken") && !str2.equalsIgnoreCase("twitterTokenSecret") && !str2.equalsIgnoreCase("deviceInfo") && !str2.equalsIgnoreCase("uuid") && !str2.equalsIgnoreCase("tipDisplayed") && !str2.equalsIgnoreCase("lastDateSessionRecorded") && !str2.equalsIgnoreCase("firstSessionEverRecorded") && !str2.equalsIgnoreCase("lastSessionRecorded") && !str2.equalsIgnoreCase("foodCheck") && !str2.equalsIgnoreCase("localFoodCheck") && !str2.equalsIgnoreCase("foodCurrentFed") && !str2.equalsIgnoreCase("pearlClaim")) {
                        if (str2.equalsIgnoreCase("glowingFish")) {
                            this.e = this.b.getValue("number");
                            return;
                        }
                        if (str2.equalsIgnoreCase("claimableEvent")) {
                            this.e = this.b.getValue("eventUUID");
                            return;
                        }
                        if (str2.equalsIgnoreCase("emailLink") || str2.equalsIgnoreCase("emailPassword") || str2.equalsIgnoreCase("energy") || str2.equalsIgnoreCase("luck") || str2.equalsIgnoreCase("lastEnergyAwarded") || str2.equalsIgnoreCase("luckTimeCutoff") || str2.equalsIgnoreCase("luckyCastsLeft") || str2.equalsIgnoreCase("gameSig") || str2.equalsIgnoreCase("lastNotificationCheck") || str2.equalsIgnoreCase("tankData") || str2.equalsIgnoreCase("currentTankIndex") || str2.equalsIgnoreCase("userNickname") || str2.equalsIgnoreCase("userIcon") || str2.equalsIgnoreCase("referrer") || str2.equalsIgnoreCase("fbid") || str2.equalsIgnoreCase("friendsLastVisitedTime") || str2.equalsIgnoreCase("askForRate") || str2.equalsIgnoreCase("askForReview") || str2.equalsIgnoreCase("askForFBLike") || str2.equalsIgnoreCase("notifyFriendRequests") || str2.equalsIgnoreCase("notifyFriendAccept") || str2.equalsIgnoreCase("notifyGiftsAndRefunds") || str2.equalsIgnoreCase("notifyMessages") || str2.equalsIgnoreCase("giftId") || str2.equalsIgnoreCase("bragAlbumID") || str2.equalsIgnoreCase("showNotifications") || str2.equalsIgnoreCase("confirmedEmail")) {
                        }
                    }
                }
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) {
        this.f270a += new String(cArr, i, i2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        TankViewData tankViewData;
        TankViewData tankViewData2;
        List list;
        if (str2.equalsIgnoreCase("coins")) {
            this.f.coins = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("experience")) {
            this.f.experience = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("musicOn")) {
            this.f.musicOn = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("isCollectionTutorialEnabled")) {
            this.f.isCollectionTutorialEnabled = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("soundOn")) {
            this.f.soundOn = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("vibrationOn")) {
            this.f.vibrationOn = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("notifyCurrencyReceived")) {
            this.f.notifyCurrencyReceived = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("notifyHappyFish")) {
            this.f.notifyHappyFish = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("notifyTimerMinutes")) {
            this.f.notifyScheduleTimeMinutes = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tankChanged")) {
            this.f.tankChanged = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("wallpaperChanged")) {
            this.f.wallpaperChanged = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("lastBaitAwarded")) {
            this.f.lastBaitAwarded = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("currentRod")) {
            this.f.currentRod = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("tutorialState")) {
            this.f.playerTutorialState = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("currentTankBackground")) {
            this.f.setCurrentTankBackground(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("currentBait")) {
            this.f.currentBait = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("currentFishFood")) {
            this.f.setCurrentFood(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("pearls")) {
            this.f.pearls = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lifetimeCommonFishCaught")) {
            this.f.lifetimeCommonFishCaught = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lifetimeUnCommonFishCaught")) {
            this.f.lifetimeUncommonFishCaught = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lifetimeRareFishCaught")) {
            this.f.lifetimeRareFishCaught = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lifetimeLegendaryFishCaught")) {
            this.f.lifetimeLegendaryFishCaught = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lifetimeFishCaught")) {
            this.f.lifetimeFishCaught = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lifetimeFishSold")) {
            this.f.lifetimeFishSold = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tankUpgradesBought")) {
            this.f.tankUpgradesBought = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tankBackgroundsBought")) {
            this.f.tankBackgroundsBought = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("fishUnlocked")) {
            this.f.addFishToUnlocks(this.f270a, Integer.parseInt(this.e));
            return;
        }
        if (str2.equalsIgnoreCase("rodUnlocked")) {
            this.f.unlockRod(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("achievementUnlocked")) {
            this.f.unlockAchievement(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("categoriesUnlocked")) {
            this.f.unlockCategory(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("foodLastFed")) {
            this.f.addFoodLastFed(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("foodCurrentFed")) {
            this.f.addFoodFed(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("foodPurchased")) {
            this.f.addPurchasedFood(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tankSize")) {
            this.f.maxTank = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tankContents")) {
            this.f.setTankContentsSize(Integer.parseInt(this.f270a));
            return;
        }
        if (str2.equalsIgnoreCase("level")) {
            this.f.level = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("fishOwned")) {
            this.f.setFishInInventory(this.f270a, Integer.parseInt(this.e));
            return;
        }
        if (str2.equalsIgnoreCase("fishInTank")) {
            this.f.addFishToTankFromSave(this.f270a, Integer.parseInt(this.e));
            return;
        }
        if (str2.equalsIgnoreCase("baitOwned")) {
            String str4 = this.f270a;
            com.bionicpanda.aquapets.utilities.LogUtil.b("ADDING BAIT: " + str4 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.e);
            this.f.addBaitToInventory(str4, new Integer(this.e).intValue());
            return;
        }
        if (str2.equalsIgnoreCase("tankUpgrade")) {
            this.f.unlockTankUpgrade(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("facebookPosts")) {
            this.f.facebookLastPost = Long.parseLong(this.f270a);
            this.f.facebookNumPosts = Integer.parseInt(this.e);
            return;
        }
        if (str2.equalsIgnoreCase("twitterToken")) {
            this.f.setTwitterToken(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("twitterTokenSecret")) {
            this.f.setTwitterTokenSecret(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("deviceInfo")) {
            this.f.setDeviceInfo(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("uuid")) {
            this.f.setUUID(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tipDisplayed")) {
            this.f.tipLastDisplayed = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lastDateSessionRecorded")) {
            this.f.lastDateSessionRecorded = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("firstSessionEverRecorded")) {
            this.f.firstSessionEverRecorded = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lastSessionRecorded")) {
            this.f.lastSessionRecorded = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("foodCheck")) {
            this.f.lastFeedCheckTime = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("localFoodCheck")) {
            this.f.lastLocalFeedCheckTime = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("pearlClaim")) {
            this.f.dailyPearlClaim = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("glowingFish")) {
            this.f.addFishToGlowingFromSave(this.f270a, Integer.parseInt(this.e));
            return;
        }
        if (str2.equalsIgnoreCase("claimableEvent")) {
            this.f.addClaimableToRegistry(com.bionicpanda.aquapets.servercommunication.ServerEvent.a(this.f270a));
            return;
        }
        if (str2.equalsIgnoreCase("emailLink")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("EMAIL LINK = " + this.f270a);
            com.bionicpanda.aquapets.servercommunication.SessionState.a(this.f270a);
            com.bionicpanda.aquapets.utilities.LogUtil.b("EMAIL LINK = " + com.bionicpanda.aquapets.servercommunication.SessionState.a());
            return;
        }
        if (str2.equalsIgnoreCase("emailPassword")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("EMAIL PASSWORD = " + this.f270a);
            com.bionicpanda.aquapets.servercommunication.SessionState.b(this.f270a);
            com.bionicpanda.aquapets.utilities.LogUtil.b("EMAIL PASSWORD = " + com.bionicpanda.aquapets.servercommunication.SessionState.b());
            return;
        }
        if (str2.equalsIgnoreCase("lastNotificationCheck")) {
            this.f.lastNotificationCheckTime = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("energy")) {
            this.f.energy = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("luck")) {
            this.f.luck = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lastEnergyAwarded")) {
            this.f.lastEnergyAwarded = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("luckTimeCutoff")) {
            this.f.luckTimeCutoff = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("luckyCastsLeft")) {
            this.f.luckyCastsLeft = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("tankData")) {
            StringBuilder append = new StringBuilder().append("GETTING TANK DATA ");
            list = this.f.playerTanks;
            com.bionicpanda.aquapets.utilities.LogUtil.b(append.append(list.size()).append(": ").append(this.f270a).toString());
            TankData tankData = (TankData) this.c.fromJson(this.f270a, TankData.class);
            com.bionicpanda.aquapets.utilities.LogUtil.b("NEW TANK: " + tankData);
            this.f.addTank(tankData);
            return;
        }
        if (str2.equalsIgnoreCase("currentTankIndex")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("Tank Index = " + this.f270a);
            this.f.currentTankIndex = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("defaultTankIndex")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("Tank Index = " + this.f270a);
            this.f.defaultTankIndex = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("friendsLastVisitedTime")) {
            tankViewData2 = this.f.friendsTanksViewed;
            tankViewData2.setTimeVisited(Long.parseLong(this.f270a));
            return;
        }
        if (str2.equalsIgnoreCase("friendTreasureCollected")) {
            tankViewData = this.f.friendsTanksViewed;
            tankViewData.collectTreasureFromFriend(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("userNickname")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("USER NICKNAME = " + this.f270a);
            com.bionicpanda.aquapets.servercommunication.SessionState.c(this.f270a);
            com.bionicpanda.aquapets.utilities.LogUtil.b("USER NICKNAME = " + com.bionicpanda.aquapets.servercommunication.SessionState.c());
            return;
        }
        if (str2.equalsIgnoreCase("userIcon")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("USER ICON = " + this.f270a);
            com.bionicpanda.aquapets.servercommunication.SessionState.d(this.f270a);
            this.f.userIcon = this.f270a;
            com.bionicpanda.aquapets.utilities.LogUtil.b("USER ICON = " + com.bionicpanda.aquapets.servercommunication.SessionState.e());
            return;
        }
        if (str2.equalsIgnoreCase("gameSig")) {
            String unused = PlayerData.checkString = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("referrer")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("REFERRER ID = " + this.f270a);
            this.f.referrerId = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("fbid")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("FACEBOOK ID = " + this.f270a);
            this.f.fbId = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("askForRate")) {
            this.f.askForRate = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("askForReview")) {
            this.f.askForReview = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("askForFBLike")) {
            this.f.askForFBLike = Integer.parseInt(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("notifyFriendRequests")) {
            this.f.notifyFriendRequests = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("notifyFriendAccept")) {
            this.f.notifyRequestsAccepted = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("giftId")) {
            this.f.giftId = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("lastBragTime")) {
            this.f.lastBraggedTime = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("lastWallVisitTime")) {
            this.f.lastWallVisitedTime = Long.parseLong(this.f270a);
            return;
        }
        if (str2.equalsIgnoreCase("bragAlbumID")) {
            this.f.bragAlbumID = this.f270a;
            return;
        }
        if (str2.equalsIgnoreCase("notifyGiftsAndRefunds")) {
            this.f.notifyGiftsReceived = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("notifyMessages")) {
            this.f.notifyMessageReceived = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("showNotifications")) {
            this.f.showNotificationsAtStartup = Integer.parseInt(this.f270a) > 0;
            return;
        }
        if (str2.equalsIgnoreCase("confirmedEmail")) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("EMAIL confirmed = " + this.f270a);
            com.bionicpanda.aquapets.servercommunication.SessionState.b(Boolean.valueOf(this.f270a).booleanValue());
            com.bionicpanda.aquapets.utilities.LogUtil.b("EMAIL confirmed = " + com.bionicpanda.aquapets.servercommunication.SessionState.g());
        } else if (str2.equalsIgnoreCase("purchased")) {
            this.f.purchased = Integer.parseInt(this.f270a) > 0;
        }
    }
}

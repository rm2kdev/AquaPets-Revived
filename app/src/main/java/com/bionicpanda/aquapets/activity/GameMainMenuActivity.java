package com.bionicpanda.aquapets.activity;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.Vibrator;
import android.util.Log;
import android.text.format.Time;
import android.view.WindowManager;
import android.view.View;
import android.view.View;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.DailyTipDefinition;
import com.bionicpanda.aquapets.game.FishingCatchState;
import com.bionicpanda.aquapets.game.FishingIconResolver;
import com.bionicpanda.aquapets.game.FishingRodState;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.NotificationService;
import com.bionicpanda.aquapets.widgets.TextProgressBar;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.tapjoy.TapjoyConnect;
import com.tapjoy.TapjoyConstants;
import com.tinidream.ngage.nGage;
import com.tinidream.ngage.nGageListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;
import twitter4j.auth.AccessToken;
import twitter4j.conf.Configuration;
import twitter4j.conf.ConfigurationBuilder;
import com.bionicpanda.aquapets.utilities.HttpResponseCode;
import twitter4j.media.ImageUpload;
import twitter4j.media.ImageUploadFactory;
import twitter4j.media.MediaProvider;

/* loaded from: classes.dex */
public class GameMainMenuActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, Animation.AnimationListener, com.bionicpanda.aquapets.servercommunication.ServerEventListener, nGageListener {
    public static boolean Q;
    public static boolean pendingRodPurchase;
    public static boolean S;
    private static Time aJ;
    private static boolean aN;
    private static boolean aQ;
    private static Random as;
    private static int bf;
    View mainMenuRoot;
    ImageView throwMeterIndicator;
    com.bionicpanda.aquapets.animation.PausableRotateAnimation C;
    TextView maxLevelText;
    ProgressBar energyBar;
    ProgressBar luckBar;
    TextView energyCounter;
    TextView energyTimer;
    TextView luckAmount;
    TextView luckTimer;
    ImageView luckIcon;
    ImageView pullMeterIndicator;
    com.bionicpanda.aquapets.animation.PausableRotateAnimation M;
    Messenger O;
    boolean P;
    byte[] T;
    boolean U;
    AlphaAnimation X;
    AlphaAnimation Y;
    AlphaAnimation Z;

    /* renamed from: a, reason: collision with root package name */
    RelativeLayout mainMenuLayout;
    private BPApplication aK;
    private com.bionicpanda.aquapets.utilities.GameMainMenuFacebookHelper aM;
    private com.bionicpanda.aquapets.game.FishDefinition aO;
    private String aP;
    ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> aR;
    private ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> aS;
    private ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> aT;
    private ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> aU;
    private ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> aV;
    private ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> aW;
    private ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> aX;
    private com.bionicpanda.aquapets.servercommunication.ServerErrorEvent aY;
    private ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> aZ;
    AlphaAnimation aa;
    AlphaAnimation ab;
    AlphaAnimation ac;
    private ImageView fishermanImg;
    com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[] aq;
    Handler ar;
    private Vibrator at;
    RelativeLayout currencyBar;
    private GameMainMenuAnimationSetupTask animationSetupTask;
    private GameMainMenuServerEventsLoadTask serverEventsLoadTask;
    private int br;
    private int bu;
    private int bv;
    RelativeLayout tankButtonContainer;
    RelativeLayout rodButtonContainer;
    RelativeLayout baitButtonContainer;
    RelativeLayout achievementButtonContainer;
    LinearLayout notificationContainer;
    LinearLayout sideIconsContainer;
    ImageView rodButtonImg;
    ImageView baitButtonImg;
    ImageView helpButton;
    ImageView pearlIcon;
    ImageView settingsIcon;
    ImageView socialIcon;
    ImageView giftingIcon;
    ImageView messagingIcon;
    ProgressBar levelProgress;
    TextProgressBar gameBar;
    TextView coinText;
    TextView pearlText;
    TextView levelText;
    TextView mainBaitQuantity;
    TextView mainTankQuantity;
    TextView mainBaitTimer;
    View throwMeter;
    View pullMeter;
    private static Boolean ao = false;
    private static long au = 500;
    private static int av = 0;
    private static boolean aw = false;
    private static boolean ax = false;
    private static int ay = 0;
    private static boolean aA = false;
    private static boolean aG = false;
    private static String aH = "morning";
    private static int bj = 0;
    private static int bk = 0;
    private static int bl = 0;
    public static int W = 0;
    private static boolean bw = false;
    private static boolean bx = false;
    private static boolean by = false;
    private static boolean bz = false;
    private static boolean bA = false;
    private boolean az = false;
    private boolean aB = false;
    private boolean aC = false;
    private boolean aD = false;
    private boolean aE = false;
    private boolean aF = false;
    private static final String FISHING_LOG_TAG = "GameMainMenuFishing";

    void setFoodNotificationPending(boolean value) {
        this.aF = value;
    }
    private boolean aI = false;
    private String aL = "0";
    Messenger N = null;
    private boolean ba = false;
    private boolean bb = false;
    private boolean bc = false;
    private boolean bd = false;
    private boolean be = false;
    private final ServiceConnection bg = new ServiceConnection() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.71
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            GameMainMenuActivity.this.N = new Messenger(iBinder);
            try {
                Message obtain = Message.obtain((Handler) null, 1);
                obtain.replyTo = GameMainMenuActivity.this.O;
                GameMainMenuActivity.this.N.send(obtain);
                GameMainMenuActivity.this.h(3);
                com.bionicpanda.aquapets.utilities.LogUtil.b("MAIN MENU!", new Object[0]);
                GameMainMenuActivity.this.aK.a(1);
                if (GameMainMenuActivity.this.aK.e() || GameMainMenuActivity.playerData.showNotificationsAtStartup) {
                    com.bionicpanda.aquapets.servercommunication.ApiClient.g(GameMainMenuActivity.this.aK, GameMainMenuActivity.this, GameMainMenuActivity.playerData.getUUID());
                    GameMainMenuActivity.this.aK.f();
                    GameMainMenuActivity.this.aK.h();
                    GameMainMenuActivity.this.aB = true;
                    GameMainMenuActivity.this.aC = true;
                    GameMainMenuActivity.this.aD = true;
                    GameMainMenuActivity.this.aE = true;
                    boolean unused = GameMainMenuActivity.aQ = true;
                    if (!GameMainMenuActivity.this.getResources().getBoolean(R.bool.is_device_kindle)) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.b(GameMainMenuActivity.this.aK, GameMainMenuActivity.this);
                    }
                    com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) GameMainMenuActivity.this.getApplication(), GameMainMenuActivity.this);
                    com.bionicpanda.aquapets.servercommunication.ApiClient.d((BPApplication) GameMainMenuActivity.this.getApplication(), GameMainMenuActivity.this);
                    com.bionicpanda.aquapets.servercommunication.ApiClient.f((BPApplication) GameMainMenuActivity.this.getApplication(), GameMainMenuActivity.this);
                    com.bionicpanda.aquapets.servercommunication.ApiClient.k((BPApplication) GameMainMenuActivity.this.getApplication(), GameMainMenuActivity.this, com.bionicpanda.aquapets.servercommunication.SessionState.d());
                    GameMainMenuActivity.playerData.showNotificationsAtStartup = false;
                }
            } catch (RemoteException e) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            GameMainMenuActivity.this.N = null;
        }
    };
    Runnable V = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.3
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.ay();
        }
    };
    private final Runnable bm = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.4
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.q();
            if (GameMainMenuActivity.bj >= 300) {
                GameMainMenuActivity.playerData.addBaitToInventory(PlayerData.DEFAULT_BAIT, 1);
                GameMainMenuActivity.playerData.lastBaitAwarded = System.currentTimeMillis();
                GameMainMenuActivity.b(HttpResponseCode.MULTIPLE_CHOICES);
                if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT)) {
                    GameMainMenuActivity.this.mainBaitQuantity.setText(PlayerData.csf + GameMainMenuActivity.playerData.getBaitQuantity(BPApplication.b.f289a));
                    if (GameMainMenuActivity.playerData.getBaitQuantity(BPApplication.b.f289a) >= 10) {
                        GameMainMenuActivity.this.mainBaitTimer.setVisibility(4);
                        return;
                    }
                }
            }
            GameMainMenuActivity.this.mainBaitTimer.setText(String.format(GameMainMenuActivity.this.am.getString(R.string.mainmenu_baittimer), Integer.valueOf(4 - (GameMainMenuActivity.bj / 60)), Integer.valueOf(59 - (GameMainMenuActivity.bj % 60))));
            GameMainMenuActivity.this.ar.postDelayed(this, 1000L);
        }
    };
    private final Runnable bn = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.5
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.w();
            if (GameMainMenuActivity.bk >= 300) {
                GameMainMenuActivity.playerData.addEnergy(1);
                GameMainMenuActivity.playerData.lastEnergyAwarded = System.currentTimeMillis();
                GameMainMenuActivity.this.energyCounter.setText(GameMainMenuActivity.playerData.energy + "/" + GameMainMenuActivity.playerData.maxEnergy());
                GameMainMenuActivity.this.energyBar.setProgress(GameMainMenuActivity.playerData.energy);
                GameMainMenuActivity.c(HttpResponseCode.MULTIPLE_CHOICES);
                if (GameMainMenuActivity.playerData.energyIsMax()) {
                    GameMainMenuActivity.this.energyTimer.setVisibility(4);
                    return;
                }
            }
            GameMainMenuActivity.this.energyTimer.setText(String.format(GameMainMenuActivity.this.am.getString(R.string.mainmenu_energytimer), Integer.valueOf(4 - (GameMainMenuActivity.bk / 60)), Integer.valueOf(59 - (GameMainMenuActivity.bk % 60))));
            GameMainMenuActivity.this.ar.postDelayed(this, 1000L);
        }
    };
    private final Runnable bo = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.6
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.E();
            if (GameMainMenuActivity.bl <= 0 || GameMainMenuActivity.playerData.luckyCastsLeft < 0) {
                GameMainMenuActivity.this.luckTimer.setVisibility(4);
                GameMainMenuActivity.this.luckAmount.setVisibility(4);
                int unused = GameMainMenuActivity.bl = 0;
                GameMainMenuActivity.playerData.luckyCastsLeft = 0;
                GameMainMenuActivity.this.luckIcon.setBackgroundDrawable(GameMainMenuActivity.this.am.getDrawable(R.drawable.icon_luck));
                return;
            }
            GameMainMenuActivity.this.luckTimer.setText(String.format(GameMainMenuActivity.this.am.getString(R.string.mainmenu_lucktimer), Integer.valueOf(GameMainMenuActivity.bl / 60), Integer.valueOf(GameMainMenuActivity.bl % 60)));
            GameMainMenuActivity.this.ar.postDelayed(this, 1000L);
        }
    };
    private final Runnable bp = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.7
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.a(3);
            GameMainMenuActivity.this.playSoundEffect(26);
        }
    };
    private final Runnable bq = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.8
        @Override // java.lang.Runnable
        public void run() {
            int unused = GameMainMenuActivity.ay = 5;
            GameMainMenuActivity.this.playSoundEffect(25);
            GameMainMenuActivity.this.a(4);
            GameMainMenuActivity.this.gameBar.setText("TAP TO HOOK THE FISH!");
            if (GameMainMenuActivity.playerData.vibrationOn) {
                GameMainMenuActivity.this.at.vibrate(GameMainMenuActivity.au);
            }
        }
    };
    private final Runnable bs = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.9
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j(GameMainMenuActivity.this.br);
        }
    };
    private final Runnable bt = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.10
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.aD();
        }
    };
    private boolean bB = false;
    final Runnable ad = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.49
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(22);
        }
    };
    final Runnable ae = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.50
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(23);
        }
    };
    final Runnable tutorialAnimRunnable24 = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.51
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(24);
        }
    };
    final Runnable tutorialAnimRunnable25 = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.52
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(25);
        }
    };
    final Runnable ah = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.53
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(26);
        }
    };
    final Runnable ai = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.54
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(27);
        }
    };

    static /* synthetic */ int E() {
        int i = bl;
        bl = i - 1;
        return i;
    }

    static /* synthetic */ int b(int i) {
        int i2 = bj - i;
        bj = i2;
        return i2;
    }

    static /* synthetic */ int c(int i) {
        int i2 = bk - i;
        bk = i2;
        return i2;
    }

    static /* synthetic */ int q() {
        int i = bj;
        bj = i + 1;
        return i;
    }

    static /* synthetic */ int w() {
        int i = bk;
        bk = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> concurrentHashMap) {
        this.serverEventsLoadTask = new GameMainMenuServerEventsLoadTask();
        this.serverEventsLoadTask.a(getApplicationContext(), this, concurrentHashMap);
        this.serverEventsLoadTask.execute(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay() {
        int i;
        com.bionicpanda.aquapets.utilities.LogUtil.a("*******************", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("SETTING UP EVENT UI", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("*******************", new Object[0]);
        this.aS = new ConcurrentHashMap<>();
        this.aT = new ConcurrentHashMap<>();
        for (String str : playerData.getClaimableEventRegistry().values()) {
            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("GameMainMenuActivity.setupEventUI() -- Parsing Event: %s", str));
            com.bionicpanda.aquapets.servercommunication.ServerEvent a2 = com.bionicpanda.aquapets.servercommunication.ServerEvent.a(str);
            this.aS.put(a2.f331a, a2);
        }
        this.aT.putAll(this.aS);
        this.aT.putAll(this.aR);
        this.notificationContainer.removeAllViews();
        this.notificationContainer.clearDisappearingChildren();
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.servercommunication.ServerEvent>> it = this.aT.entrySet().iterator();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent value = it.next().getValue();
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(Integer.valueOf(value.d));
            if (arrayList == null) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("NEW EVENT OF PRIORITY " + value, new Object[0]);
                arrayList = new ArrayList();
            }
            arrayList.add(value);
            concurrentHashMap.put(Integer.valueOf(value.d), arrayList);
        }
        if (concurrentHashMap.size() > 0) {
            int i2 = 1000;
            int i3 = 0;
            while (i2 < 1008 && i3 < 3) {
                ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList2 = (ArrayList) concurrentHashMap.get(Integer.valueOf(i2));
                if (arrayList2 != null) {
                    int i4 = i3 + 1;
                    com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("Events of Priority %d not null! (Type = %d)", Integer.valueOf(i2), Integer.valueOf(arrayList2.get(0).b)), new Object[0]);
                    switch (arrayList2.get(0).b) {
                        case 100:
                            h(arrayList2, i4);
                            i = i4;
                            continue;
                        case HttpResponseCode.OK /* 200 */:
                            i = i4;
                            continue;
                        case HttpResponseCode.MULTIPLE_CHOICES /* 300 */:
                            i = i4;
                            continue;
                        case HttpResponseCode.BAD_REQUEST /* 400 */:
                        case HttpResponseCode.UNAUTHORIZED /* 401 */:
                            b(arrayList2, i4);
                            i = i4;
                            continue;
                        case HttpResponseCode.INTERNAL_SERVER_ERROR /* 500 */:
                            a(arrayList2, i4);
                            i = i4;
                            continue;
                        case 600:
                            c(arrayList2, i4);
                            i = i4;
                            continue;
                        case 700:
                            g(arrayList2, i4);
                            i = i4;
                            continue;
                        case 800:
                            i = i4;
                            continue;
                        case 900:
                            f(arrayList2, i4);
                            i = i4;
                            continue;
                        case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                            ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList3 = new ArrayList<>();
                            ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList4 = new ArrayList<>();
                            while (arrayList2.size() > 0) {
                                com.bionicpanda.aquapets.servercommunication.GiftEvent hVar = (com.bionicpanda.aquapets.servercommunication.GiftEvent) arrayList2.get(0);
                                if (hVar.f) {
                                    arrayList3.add(hVar);
                                } else {
                                    arrayList4.add(hVar);
                                }
                                arrayList2.remove(0);
                            }
                            if (arrayList3.size() > 0) {
                                d(arrayList3, i4);
                            }
                            if (arrayList4.size() > 0) {
                                e(arrayList4, i4);
                                break;
                            }
                            break;
                    }
                    i = i4;
                } else {
                    i = i3;
                }
                i2++;
                i3 = i;
            }
        }
        if (this.notificationContainer.getChildCount() < 3 && this.aF) {
            ImageView imageView = new ImageView(getApplicationContext());
            imageView.setPadding(0, 0, 0, 5);
            imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_food_icon));
            this.notificationContainer.addView(imageView);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
            alphaAnimation.setDuration(700L);
            alphaAnimation.setRepeatMode(2);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setRepeatCount(-1);
            imageView.startAnimation(alphaAnimation);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    GameMainMenuActivity.this.showDialog(10);
                }
            });
            com.bionicpanda.aquapets.utilities.LogUtil.b("ADDING FOOD", new Object[0]);
        }
    }

    private void a(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("Setting Up Pending Gift Notification UI at " + i, new Object[0]);
        Context applicationContext = getApplicationContext();
        RelativeLayout relativeLayout = new RelativeLayout(applicationContext);
        this.aY = (com.bionicpanda.aquapets.servercommunication.ServerErrorEvent) arrayList.get(0);
        ImageView imageView = new ImageView(applicationContext);
        imageView.setPadding(0, 0, 0, 5);
        imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_giftreceived_icon));
        imageView.setId(R.drawable.notification_giftreceived_icon);
        relativeLayout.addView(imageView);
        this.notificationContainer.addView(relativeLayout);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
        alphaAnimation.setDuration(700L);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setRepeatCount(-1);
        relativeLayout.startAnimation(alphaAnimation);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GameMainMenuActivity.this.f(30);
            }
        });
    }

    private void b(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("SETTING UP FRIEND REQUEST EVENT UI x %d", Integer.valueOf(arrayList.size())));
        Context applicationContext = getApplicationContext();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) arrayList.get(i2);
            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Finding duplicates for Invite[%d]: %s", Integer.valueOf(i2), cVar));
            int i3 = i2 + 1;
            while (true) {
                int i4 = i3;
                if (i4 < arrayList.size()) {
                    com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar2 = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) arrayList.get(i4);
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("\tChecking Invite[%d]: %s", Integer.valueOf(i4), cVar2));
                    if (cVar2.equals(cVar)) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("\t!!!Duplicate Found!!!  Removing...");
                        b(cVar2);
                        arrayList.remove(i4);
                        i4--;
                    }
                    i3 = i4 + 1;
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList.size()) {
            com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar3 = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) arrayList.get(i5);
            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Checking validity of Invite[%d]: %s", Integer.valueOf(i5), cVar3));
            if (cVar3.f) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("\tIn progress!  Removing...");
                arrayList.remove(i5);
                i5--;
            } else if (cVar3.b != 401) {
                Iterator<com.bionicpanda.aquapets.game.FriendProfile> it = com.bionicpanda.aquapets.game.FriendList.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (cVar3.e.a().equalsIgnoreCase(it.next().a())) {
                        b(cVar3);
                        arrayList.remove(i5);
                        com.bionicpanda.aquapets.utilities.LogUtil.c("\tFriendship already found!  Removing...");
                        i5--;
                        break;
                    }
                }
            }
            i5++;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Final Invite Count: %d", Integer.valueOf(arrayList.size())));
        this.aV = arrayList;
        if (this.aV.size() != 0) {
            RelativeLayout relativeLayout = new RelativeLayout(applicationContext);
            ImageView imageView = new ImageView(applicationContext);
            imageView.setPadding(0, 0, 0, 5);
            imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_friends_request_icon));
            imageView.setId(R.drawable.notification_friends_request_icon);
            relativeLayout.addView(imageView);
            if (arrayList.size() > 1) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(8, imageView.getId());
                layoutParams.addRule(7, imageView.getId());
                TextView textView = new TextView(getApplicationContext());
                textView.setTypeface(BPApplication.a());
                textView.setLayoutParams(layoutParams);
                textView.setText(PlayerData.csf + arrayList.size());
                textView.setTextSize(this.am.getDimension(R.dimen.tank_quantity_font_size));
                textView.setTextColor(-16777216);
                relativeLayout.addView(textView, layoutParams);
            }
            this.notificationContainer.addView(relativeLayout);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
            alphaAnimation.setDuration(700L);
            alphaAnimation.setRepeatMode(2);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setRepeatCount(-1);
            relativeLayout.startAnimation(alphaAnimation);
            final boolean z = this.aV.get(0).b == 401;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.23
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO SHOW FRIEND REQUEST DIALOG", new Object[0]);
                    if (z) {
                        GameMainMenuActivity.this.f(18);
                    } else {
                        GameMainMenuActivity.this.f(17);
                    }
                }
            });
        }
    }

    private void c(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("SETTING UP MESSAGES EVENT UI x %d", Integer.valueOf(arrayList.size())));
        Context applicationContext = getApplicationContext();
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Final Invite Count: %d", Integer.valueOf(arrayList.size())));
        RelativeLayout relativeLayout = new RelativeLayout(applicationContext);
        ImageView imageView = new ImageView(applicationContext);
        imageView.setPadding(0, 0, 0, 5);
        imageView.setImageDrawable(this.am.getDrawable(R.drawable.icon_message_board));
        imageView.setId(R.drawable.icon_message_board);
        relativeLayout.addView(imageView);
        this.aZ = arrayList;
        if (this.aZ.size() != 0) {
            if (arrayList.size() > 1) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(8, imageView.getId());
                layoutParams.addRule(7, imageView.getId());
                TextView textView = new TextView(getApplicationContext());
                textView.setTypeface(BPApplication.a());
                textView.setLayoutParams(layoutParams);
                textView.setText(PlayerData.csf + arrayList.size());
                textView.setTextSize(this.am.getDimension(R.dimen.tank_quantity_font_size));
                textView.setTextColor(-16777216);
                relativeLayout.addView(textView, layoutParams);
            }
            this.notificationContainer.addView(relativeLayout);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
            alphaAnimation.setDuration(700L);
            alphaAnimation.setRepeatMode(2);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setRepeatCount(-1);
            relativeLayout.startAnimation(alphaAnimation);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.34
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO SHOW FRIEND REQUEST DIALOG", new Object[0]);
                    GameMainMenuActivity.this.f(34);
                }
            });
        }
    }

    private void d(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("SETTING UP FRIEND REQUEST EVENT UI x %d", Integer.valueOf(arrayList.size())));
        Context applicationContext = getApplicationContext();
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Final Invite Count: %d", Integer.valueOf(arrayList.size())));
        RelativeLayout relativeLayout = new RelativeLayout(applicationContext);
        ImageView imageView = new ImageView(applicationContext);
        imageView.setPadding(0, 0, 0, 5);
        imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_pearl_icon));
        imageView.setId(R.drawable.notification_pearl_icon);
        relativeLayout.addView(imageView);
        this.aW = arrayList;
        if (this.aW.size() != 0) {
            if (arrayList.size() > 1) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(8, imageView.getId());
                layoutParams.addRule(7, imageView.getId());
                TextView textView = new TextView(getApplicationContext());
                textView.setTypeface(BPApplication.a());
                textView.setLayoutParams(layoutParams);
                textView.setText(PlayerData.csf + arrayList.size());
                textView.setTextSize(this.am.getDimension(R.dimen.tank_quantity_font_size));
                textView.setTextColor(-16777216);
                relativeLayout.addView(textView, layoutParams);
            }
            this.notificationContainer.addView(relativeLayout);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
            alphaAnimation.setDuration(700L);
            alphaAnimation.setRepeatMode(2);
            alphaAnimation.setFillAfter(true);
            alphaAnimation.setRepeatCount(-1);
            relativeLayout.startAnimation(alphaAnimation);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.45
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO SHOW FRIEND REQUEST DIALOG", new Object[0]);
                    GameMainMenuActivity.this.f(28);
                }
            });
        }
    }

    private void e(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("SETTING UP GIFT REQUEST EVENT UI x %d", Integer.valueOf(arrayList.size())));
        Context applicationContext = getApplicationContext();
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Final Invite Count: %d", Integer.valueOf(arrayList.size())));
        RelativeLayout relativeLayout = new RelativeLayout(applicationContext);
        ImageView imageView = new ImageView(applicationContext);
        imageView.setPadding(0, 0, 0, 5);
        imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_giftreceived_icon));
        imageView.setId(R.drawable.notification_giftreceived_icon);
        relativeLayout.addView(imageView);
        this.aX = arrayList;
        if (arrayList.size() > 1) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(8, imageView.getId());
            layoutParams.addRule(7, imageView.getId());
            TextView textView = new TextView(getApplicationContext());
            textView.setTypeface(BPApplication.a());
            textView.setLayoutParams(layoutParams);
            textView.setText(PlayerData.csf + arrayList.size());
            textView.setTextSize(this.am.getDimension(R.dimen.tank_quantity_font_size));
            textView.setTextColor(-16777216);
            relativeLayout.addView(textView, layoutParams);
        }
        this.notificationContainer.addView(relativeLayout);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
        alphaAnimation.setDuration(700L);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setRepeatCount(-1);
        relativeLayout.startAnimation(alphaAnimation);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.56
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GameMainMenuActivity.this.f(29);
            }
        });
    }

    private void f(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        aJ();
    }

    private void g(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("SETTING UP NEWS EVENT UI " + arrayList.size(), new Object[0]);
        this.aU = arrayList;
        RelativeLayout relativeLayout = new RelativeLayout(getApplicationContext());
        ImageView imageView = new ImageView(getApplicationContext());
        imageView.setPadding(0, 0, 0, 5);
        imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_news_icon));
        imageView.setId(R.drawable.notification_news_icon);
        relativeLayout.addView(imageView);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(8, imageView.getId());
        layoutParams.addRule(7, imageView.getId());
        TextView textView = new TextView(getApplicationContext());
        textView.setTypeface(BPApplication.a());
        textView.setLayoutParams(layoutParams);
        textView.setText(PlayerData.csf + arrayList.size());
        textView.setTextSize(this.am.getDimension(R.dimen.tank_quantity_font_size));
        textView.setTextColor(-16777216);
        relativeLayout.addView(textView, layoutParams);
        this.notificationContainer.addView(relativeLayout);
        com.bionicpanda.aquapets.utilities.LogUtil.a("PUTTING NEWS EVENT IN AT: " + (i - 1), new Object[0]);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
        alphaAnimation.setDuration(700L);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setRepeatCount(-1);
        relativeLayout.startAnimation(alphaAnimation);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.67
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("ATTEMPTING TO SHOW NEWS DIALOG", new Object[0]);
                GameMainMenuActivity.this.f(15);
            }
        });
    }

    private void h(ArrayList<com.bionicpanda.aquapets.servercommunication.ServerEvent> arrayList, int i) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("SETTING UP TAPJOY EVENT UI", new Object[0]);
        ImageView imageView = new ImageView(getApplicationContext());
        imageView.setPadding(0, 0, 0, 5);
        imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_pearl_icon));
        this.notificationContainer.addView(imageView);
        com.bionicpanda.aquapets.utilities.LogUtil.a("PUTTING TAPJOY EVENT IN AT: " + (i - 1), new Object[0]);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.7f);
        alphaAnimation.setDuration(700L);
        alphaAnimation.setRepeatMode(2);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setRepeatCount(-1);
        imageView.startAnimation(alphaAnimation);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.70
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GameMainMenuActivity.this.az();
                GameMainMenuActivity.this.showDialog(11);
                GameMainMenuActivity.this.g(100);
                GameMainMenuActivity.this.ay();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az() {
        Iterator<String> it = playerData.getClaimableEventRegistry().values().iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent a2 = com.bionicpanda.aquapets.servercommunication.ServerEvent.a(it.next());
            if (a2.d == 100) {
                bf = ((com.bionicpanda.aquapets.servercommunication.TapjoyPearlEvent) a2).f + bf;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Pearls", ((com.bionicpanda.aquapets.servercommunication.TapjoyPearlEvent) a2).f);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Tapjoy", jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i) {
        Iterator<String> it = playerData.getClaimableEventRegistry().values().iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent a2 = com.bionicpanda.aquapets.servercommunication.ServerEvent.a(it.next());
            if (a2.b == i) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("SETTING EVENT MANAGER " + this, new Object[0]);
                a2.a((com.bionicpanda.aquapets.servercommunication.ServerEventListener) this);
                a2.a(getApplicationContext());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bionicpanda.aquapets.servercommunication.ServerEvent aVar) {
        aVar.a((com.bionicpanda.aquapets.servercommunication.ServerEventListener) this);
        aVar.b(getApplicationContext());
    }

    @Override // com.bionicpanda.aquapets.servercommunication.ServerEventListener
    public void a(com.bionicpanda.aquapets.servercommunication.ServerEvent aVar) {
        switch (aVar.b) {
            case 100:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                bf = 0;
                playerData.setClaimableEventRegistry(this.aS);
                break;
            case HttpResponseCode.BAD_REQUEST /* 400 */:
            case HttpResponseCode.UNAUTHORIZED /* 401 */:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                playerData.setClaimableEventRegistry(this.aS);
                break;
            case HttpResponseCode.INTERNAL_SERVER_ERROR /* 500 */:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                playerData.setClaimableEventRegistry(this.aS);
                break;
            case 600:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                Iterator<Map.Entry<String, com.bionicpanda.aquapets.servercommunication.ServerEvent>> it = this.aS.entrySet().iterator();
                while (it.hasNext()) {
                    com.bionicpanda.aquapets.servercommunication.ServerEvent value = it.next().getValue();
                    if (value.b == 600) {
                        it.remove();
                        a(value.f331a);
                    }
                }
                playerData.setClaimableEventRegistry(this.aS);
                break;
            case 700:
                com.bionicpanda.aquapets.utilities.LogUtil.a("HANDLING NEWS EVENT", new Object[0]);
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                playerData.setClaimableEventRegistry(this.aS);
                break;
            case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                playerData.setClaimableEventRegistry(this.aS);
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFormat(1);
        if (!this.az) {
            if (aA) {
                aP();
            }
            this.az = true;
        }
        this.aK = (BPApplication) getApplication();
        // Legacy main_game_menu_admob layout disabled — AdMob SDK (com.google.ads) removed.
        setContentView(R.layout.main_game_menu);
        nGage.getInstance().setRewardListener(this);
        this.mainMenuLayout = (RelativeLayout) findViewById(R.id.main_menu_layout);
        this.mainMenuRoot = findViewById(R.id.main_menu_layout);
        h();
        this.tankButtonContainer = (RelativeLayout) findViewById(R.id.tankButtonContainer);
        this.rodButtonContainer = (RelativeLayout) findViewById(R.id.rodButtonContainer);
        this.baitButtonContainer = (RelativeLayout) findViewById(R.id.baitButtonContainer);
        this.notificationContainer = (LinearLayout) findViewById(R.id.notificationContainer);
        this.sideIconsContainer = (LinearLayout) findViewById(R.id.sideIconsContainer);
        this.settingsIcon = (ImageView) findViewById(R.id.settings_icon);
        this.socialIcon = (ImageView) findViewById(R.id.social_icon);
        this.giftingIcon = (ImageView) findViewById(R.id.gifting_icon);
        this.messagingIcon = (ImageView) findViewById(R.id.messaging_icon);
        this.achievementButtonContainer = (RelativeLayout) findViewById(R.id.achievementButtonContainer);
        this.helpButton = (ImageView) findViewById(R.id.helpButton);
        this.rodButtonImg = (ImageView) findViewById(R.id.rodButtonImg);
        this.baitButtonImg = (ImageView) findViewById(R.id.baitButtonImg);
        this.currencyBar = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.currencyBar.setOnClickListener(this);
        this.tankButtonContainer.setOnClickListener(this);
        this.rodButtonContainer.setOnClickListener(this);
        this.baitButtonContainer.setOnClickListener(this);
        this.helpButton.setOnClickListener(this);
        this.achievementButtonContainer.setOnClickListener(this);
        this.mainMenuRoot.setOnClickListener(this);
        this.settingsIcon.setOnClickListener(this);
        this.socialIcon.setOnClickListener(this);
        this.giftingIcon.setOnClickListener(this);
        this.messagingIcon.setOnClickListener(this);
        this.coinText = (TextView) findViewById(R.id.cointext);
        this.coinText.setTypeface(BPApplication.a());
        this.levelText = (TextView) findViewById(R.id.leveltext);
        this.levelText.setTextColor(-1);
        this.levelText.setTypeface(BPApplication.a());
        this.pearlText = (TextView) findViewById(R.id.pearltext);
        this.pearlText.setTypeface(BPApplication.a());
        this.pearlIcon = (ImageView) findViewById(R.id.pearl);
        this.throwMeter = findViewById(R.id.ThrowMeter);
        this.maxLevelText = (TextView) findViewById(R.id.maxLevel);
        this.maxLevelText.setTextColor(-1);
        this.maxLevelText.setTypeface(BPApplication.a());
        as = new Random();
        this.levelProgress = (ProgressBar) findViewById(R.id.LevelProgress);
        this.energyBar = (ProgressBar) findViewById(R.id.EnergyBar);
        this.luckBar = (ProgressBar) findViewById(R.id.LuckBar);
        com.bionicpanda.aquapets.utilities.LogUtil.a(playerData.level + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + playerData.coins + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + playerData.pearls, new Object[0]);
        BPApplication app = (BPApplication) getApplication();
        app.resolveCurrentRod(playerData);
        app.resolveCurrentBait(playerData);
        this.rodButtonImg.setImageResource(this.am.getIdentifier(BPApplication.currentRod.c, "drawable", getPackageName()));
        this.baitButtonImg.setImageResource(this.am.getIdentifier(BPApplication.b.b, "drawable", getPackageName()));
        this.mainBaitQuantity = (TextView) findViewById(R.id.mainBaitQuantity);
        this.mainBaitTimer = (TextView) findViewById(R.id.mainBaitTimer);
        this.mainBaitTimer.setTypeface(BPApplication.a());
        if (!BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) || playerData.getBaitQuantity(PlayerData.DEFAULT_BAIT) >= 10) {
            this.mainBaitTimer.setVisibility(4);
        }
        long currentTimeMillis = System.currentTimeMillis();
        bj = (int) ((currentTimeMillis - playerData.lastBaitAwarded) / 1000);
        this.mainBaitTimer.setText(String.format(this.am.getString(R.string.mainmenu_baittimer), Integer.valueOf(4 - (bj / 60)), Integer.valueOf(59 - (bj % 60))));
        this.mainBaitQuantity.setText(PlayerData.csf + playerData.getBaitQuantity(BPApplication.b.f289a));
        this.mainBaitQuantity.setTypeface(BPApplication.a());
        this.energyTimer = (TextView) findViewById(R.id.EnergyTimer);
        this.energyTimer.setTypeface(BPApplication.a());
        if (playerData.energyIsMax()) {
            bk = 0;
            this.energyTimer.setVisibility(4);
        }
        this.energyCounter = (TextView) findViewById(R.id.EnergyCounter);
        this.energyCounter.setTypeface(BPApplication.a());
        this.energyCounter.setText(playerData.energy + "/" + playerData.maxEnergy());
        bk = (int) ((currentTimeMillis - playerData.lastEnergyAwarded) / 1000);
        this.energyTimer.setText(String.format(this.am.getString(R.string.mainmenu_energytimer), Integer.valueOf(4 - (bk / 60)), Integer.valueOf(59 - (bk % 60))));
        this.luckAmount = (TextView) findViewById(R.id.LuckAmount);
        this.luckAmount.setTypeface(BPApplication.a());
        this.luckTimer = (TextView) findViewById(R.id.LuckTimer);
        this.luckTimer.setTypeface(BPApplication.a());
        this.luckAmount.setText(playerData.luckyCastsLeft + "/1");
        if (aw) {
            bl = (int) ((playerData.luckTimeCutoff - currentTimeMillis) / 1000);
            this.luckTimer.setText(String.format(this.am.getString(R.string.mainmenu_lucktimer), Integer.valueOf(bl / 60), Integer.valueOf(bl % 60)));
        }
        if ((bl > 0 || !aw) && playerData.luckyCastsLeft > 0) {
            if (ax) {
                this.luckAmount.setVisibility(0);
            }
            if (aw) {
                this.luckTimer.setVisibility(0);
            }
        }
        this.luckIcon = (ImageView) findViewById(R.id.LuckIcon);
        this.mainTankQuantity = (TextView) findViewById(R.id.mainTankQuantity);
        this.mainTankQuantity.setTypeface(BPApplication.a());
        this.mainTankQuantity.setText(playerData.getTankContentsSize() + "/" + playerData.maxTank);
        this.throwMeterIndicator = (ImageView) findViewById(R.id.throw_meter_indicator);
        this.C = new com.bionicpanda.aquapets.animation.PausableRotateAnimation(0.0f, 180.0f, 1, 1.0f, 1, 0.5f);
        com.bionicpanda.aquapets.utilities.LogUtil.a("A1 " + BPApplication.currentRod.h + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + as, new Object[0]);
        long j = BPApplication.currentRod.h >> 1;
        if (BPApplication.currentRod.i > 0) {
            j += as.nextInt(BPApplication.currentRod.i);
        }
        this.C.setDuration(j);
        this.C.setRepeatMode(2);
        this.C.setRepeatCount(-1);
        this.C.setAnimationListener(this);
        this.pullMeter = findViewById(R.id.PullMeter);
        this.pullMeterIndicator = (ImageView) findViewById(R.id.pull_meter_indicator);
        this.M = new com.bionicpanda.aquapets.animation.PausableRotateAnimation(0.0f, -180.0f, 1, 0.0f, 1, 0.5f);
        this.M.setRepeatMode(2);
        this.M.setRepeatCount(-1);
        this.M.setAnimationListener(this);
        if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length) {
            this.levelProgress.setMax(PlayerData.XP_TO_NEXT_LEVEL[playerData.level]);
        } else if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length + com.bionicpanda.aquapets.game.FriendList.b()) {
            this.levelProgress.setMax((playerData.level / 10) * 100);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR PLAYER ABOVE MAX LEVEL/FRIENDS LIST NOT LOADED", new Object[0]);
            this.levelProgress.setMax((playerData.level / 10) * 100);
        }
        this.levelProgress.setProgress(playerData.experience);
        this.energyBar.setMax(playerData.maxEnergy());
        this.energyBar.setProgress(playerData.energy);
        this.energyCounter.setText(playerData.energy + "/" + playerData.maxEnergy());
        this.luckBar.setMax(10);
        this.luckBar.setProgress(playerData.luck);
        this.gameBar = (TextProgressBar) findViewById(R.id.GameBar);
        this.gameBar.setTextColor(-1);
        this.gameBar.setTypeFace(BPApplication.a());
        this.gameBar.setText(this.am.getString(R.string.tap_to_start));
        this.gameBar.setTextSize(this.am.getDimension(R.dimen.game_bar_font_size));
        this.gameBar.setMax(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        this.gameBar.setProgress(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        this.gameBar.setOnClickListener(this);
        this.fishermanImg = (ImageView) findViewById(R.id.fishermanImg);
        this.fishermanImg.bringToFront();
        this.aq = new com.bionicpanda.aquapets.animation.LoopingAnimationDrawable[6];
        for (int i = 0; i < this.aq.length; i++) {
            this.aq[i] = new com.bionicpanda.aquapets.animation.LoopingAnimationDrawable();
        }
        this.fishermanImg.setOnClickListener(this);
        this.at = (Vibrator) getSystemService("vibrator");
        this.ar = new Handler();
        this.throwMeter.setVisibility(8);
        this.pullMeter.setVisibility(8);
        this.X = new AlphaAnimation(0.0f, 1.0f);
        this.X.setDuration(700L);
        this.X.setFillAfter(true);
        this.Y = new AlphaAnimation(1.0f, 0.0f);
        this.Y.setDuration(700L);
        this.Y.setFillAfter(true);
        this.Z = new AlphaAnimation(0.0f, 1.0f);
        this.Z.setDuration(700L);
        this.Z.setFillAfter(true);
        this.aa = new AlphaAnimation(1.0f, 0.0f);
        this.aa.setDuration(700L);
        this.aa.setFillAfter(true);
        this.ab = new AlphaAnimation(0.0f, 1.0f);
        this.ab.setDuration(700L);
        this.ab.setFillAfter(true);
        this.ab.setRepeatMode(2);
        this.ab.setRepeatCount(1);
        this.ac = new AlphaAnimation(0.0f, 1.0f);
        this.ac.setDuration(700L);
        this.ac.setFillAfter(true);
        this.ac.setRepeatMode(2);
        this.ac.setRepeatCount(1);
        this.X.setAnimationListener(this);
        this.Y.setAnimationListener(this);
        this.Z.setAnimationListener(this);
        this.aa.setAnimationListener(this);
        this.ab.setAnimationListener(this);
        this.ac.setAnimationListener(this);
        BPApplication.f338a = this.aK.m().getFish("anthias01").clone();
        BPApplication.pendingPlayerAchievement = this.aK.getAchievementCatalog().getAchievement("achievement01");
        this.animationSetupTask = new GameMainMenuAnimationSetupTask();
        this.animationSetupTask.a(getApplicationContext(), this);
        this.animationSetupTask.execute(new Object[0]);
        if (playerData.needRunOneTimeTutorial(1)) {
            TutorialTipState.a(0);
            playerData.setTutorialState(1);
            f(99);
        } else if (BPApplication.g) {
            f(8);
        }
        this.aR = new ConcurrentHashMap<>();
        this.aS = new ConcurrentHashMap<>();
        this.aU = new ArrayList<>();
        this.aV = new ArrayList<>();
        this.aW = new ArrayList<>();
        bf = 0;
        com.bionicpanda.aquapets.utilities.LogUtil.c("STARTING GET NOTIFICATIONS");
        if (playerData.level >= 9 && playerData.askForRate == 0) {
            playerData.askForRate = 1;
        }
        if (playerData.level >= 14 && playerData.askForReview == 0) {
            playerData.askForReview = 1;
        }
        if (playerData.level >= 2 && playerData.askForFBLike == 0) {
            playerData.askForFBLike = 1;
        }
        this.aM = new com.bionicpanda.aquapets.utilities.GameMainMenuFacebookHelper(this);
        aN = false;
        Q = false;
        pendingRodPurchase = false;
        S = false;
        this.U = false;
        if (!getResources().getBoolean(R.bool.is_device_kindle)) {
            aA();
        }
    }

    private void aA() {
        final Handler handler = new Handler();
        new Timer(false).schedule(new TimerTask() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                handler.post(new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        nGage.getInstance().showAchievements();
                    }
                });
            }
        }, 1000L);
    }

    private void aB() {
        if (NotificationService.b()) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("SERVICE IS RUNNING, BIND IT", new Object[0]);
            a();
        } else {
            getApplicationContext().startService(new Intent(getApplicationContext(), (Class<?>) NotificationService.class));
            a();
            com.bionicpanda.aquapets.utilities.LogUtil.b("SERVICE IS NOT RUNNING", new Object[0]);
        }
    }

    void a() {
        bindService(new Intent(getApplicationContext(), (Class<?>) NotificationService.class), this.bg, 1);
        this.P = true;
    }

    void b() {
        if (this.P) {
            if (this.N != null) {
                try {
                    Message obtain = Message.obtain((Handler) null, 2);
                    obtain.replyTo = this.O;
                    this.N.send(obtain);
                } catch (RemoteException e) {
                }
            }
            unbindService(this.bg);
            this.P = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i) {
        if (this.N != null) {
            try {
                Message obtain = Message.obtain((Handler) null, i);
                obtain.replyTo = this.O;
                this.N.send(obtain);
                com.bionicpanda.aquapets.utilities.LogUtil.b("SENT CHECK NOTIFICATION MESSAGE", new Object[0]);
            } catch (RemoteException e) {
            }
        }
    }

    private void a(String str) {
        if (this.N != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("remove", str);
                Message obtain = Message.obtain((Handler) null, 4);
                obtain.replyTo = this.O;
                obtain.setData(bundle);
                this.N.send(obtain);
            } catch (RemoteException e) {
            }
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.O = new Messenger(new GameMainMenuMessengerHandler(this));
        this.aF = false;
        aB();
        nGage.getInstance().getPendingRewards();
        this.gameBar.setText(this.am.getString(R.string.tap_to_start));
        if (!this.aB && !this.aC && !this.aD && !this.aE) {
            ay();
        }
        BPApplication app = (BPApplication) getApplication();
        app.resolveCurrentRod(playerData);
        app.resolveCurrentBait(playerData);
        h();
        app.reloadLootTableForCurrentRod(getResources(), aH);
        com.bionicpanda.aquapets.utilities.LogUtil.a("ON RESUME", new Object[0]);
        BPApplication.f338a = this.aK.m().getFish("anthias01").clone();
        BPApplication.pendingPlayerAchievement = this.aK.getAchievementCatalog().getAchievement("achievement01");
        h();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - playerData.tipLastDisplayed >= 21600000) {
            playerData.tipLastDisplayed = currentTimeMillis;
            f(9);
        }
        app.resolveCurrentRod(playerData);
        app.resolveCurrentBait(playerData);
        this.coinText.setText(PlayerData.csf + playerData.coins);
        this.levelText.setText(PlayerData.csf + (playerData.level + 1));
        this.pearlText.setText(PlayerData.csf + playerData.pearls);
        this.mainTankQuantity.setText(playerData.getTankContentsSize() + "/" + playerData.maxTank);
        if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length) {
            this.levelProgress.setMax(PlayerData.XP_TO_NEXT_LEVEL[playerData.level]);
        } else if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length + com.bionicpanda.aquapets.game.FriendList.b()) {
            this.levelProgress.setMax((playerData.level / 10) * 100);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR PLAYER ABOVE MAX LEVEL/FRIENDS LIST NOT LOADED", new Object[0]);
            this.levelProgress.setMax((playerData.level / 10) * 100);
        }
        this.levelProgress.setProgress(playerData.experience);
        this.luckBar.setMax(10);
        this.luckBar.setProgress(playerData.luck);
        this.rodButtonImg.setImageResource(this.am.getIdentifier(BPApplication.currentRod.c, "drawable", getPackageName()));
        this.baitButtonImg.setImageResource(this.am.getIdentifier(BPApplication.b.b, "drawable", getPackageName()));
        this.mainBaitQuantity.setText(PlayerData.csf + playerData.getBaitQuantity(BPApplication.b.f289a));
        long currentTimeMillis2 = System.currentTimeMillis();
        bj = (int) ((System.currentTimeMillis() - playerData.lastBaitAwarded) / 1000);
        if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) && playerData.getBaitQuantity(BPApplication.b.f289a) < 10) {
            this.mainBaitTimer.setVisibility(0);
            this.mainBaitTimer.setText(String.format(this.am.getString(R.string.mainmenu_baittimer), Integer.valueOf(4 - (bj / 60)), Integer.valueOf(59 - (bj % 60))));
            this.ar.postDelayed(this.bm, 1000L);
        } else {
            this.mainBaitTimer.setVisibility(4);
        }
        bk = (int) ((currentTimeMillis2 - playerData.lastEnergyAwarded) / 1000);
        int i = (bk / HttpResponseCode.MULTIPLE_CHOICES) * 1;
        if (i > 0) {
            playerData.addEnergy(i);
            playerData.lastEnergyAwarded = currentTimeMillis2;
            bk -= HttpResponseCode.MULTIPLE_CHOICES * i;
        }
        this.energyBar.setMax(playerData.maxEnergy());
        this.energyBar.setProgress(playerData.energy);
        this.energyCounter.setText(playerData.energy + "/" + playerData.maxEnergy());
        if (!playerData.energyIsMax()) {
            this.energyTimer.setText(String.format(this.am.getString(R.string.mainmenu_energytimer), Integer.valueOf(4 - (bk / 60)), Integer.valueOf(59 - (bk % 60))));
            this.energyTimer.setVisibility(0);
            this.ar.postDelayed(this.bn, 1000L);
        } else {
            bk = 0;
            this.energyTimer.setVisibility(4);
        }
        if (aw) {
            bl = (int) ((playerData.luckTimeCutoff - currentTimeMillis2) / 1000);
        }
        if (playerData.luckyCastsLeft > 0 && (bl > 0 || !aw)) {
            this.luckAmount.setText(playerData.luckyCastsLeft + "/1");
            if (ax) {
                this.luckAmount.setVisibility(0);
            }
            if (aw) {
                this.luckTimer.setText(String.format(this.am.getString(R.string.mainmenu_lucktimer), Integer.valueOf(bl / 60), Integer.valueOf(bl % 60)));
                this.luckTimer.setVisibility(0);
                this.ar.postDelayed(this.bo, 1000L);
            }
        } else {
            playerData.luckyCastsLeft = 0;
        }
        if (playerData.level >= (PlayerData.XP_TO_NEXT_LEVEL.length - 1) + com.bionicpanda.aquapets.game.FriendList.b() || playerData.level >= 998) {
            this.maxLevelText.setVisibility(0);
        }
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(getApplicationContext(), R.raw.aquapets1_v2);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("main menu resume - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
        if (playerData.luckyCastsLeft > 0) {
            this.luckIcon.setBackgroundDrawable(this.am.getDrawable(R.drawable.icon_luck_shining));
        }
        if (Q) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Twitter Success = " + pendingRodPurchase, new Object[0]);
            if (pendingRodPurchase) {
                aO();
            }
            if (S) {
                this.ar.post(this.tutorialAnimRunnable24);
            }
        }
        Q = false;
        aN = false;
        pendingRodPurchase = false;
        S = false;
        aG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aC() {
        this.ar.post(this.V);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aD() {
        this.ar.removeCallbacks(this.bt);
        Log.d(FISHING_LOG_TAG, "aD av=" + av + " ay=" + ay);
        switch (av) {
            case 1:
                this.throwMeter.setVisibility(4);
                a(2);
                this.gameBar.setText(this.am.getString(R.string.wait_for_a_bite));
                ay = 3;
                Log.d(FISHING_LOG_TAG, "cast complete, waiting for bite ay=" + ay);
                if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) && playerData.getBaitQuantity(BPApplication.b.f289a) >= 10) {
                    this.mainBaitTimer.setVisibility(0);
                    this.mainBaitTimer.setText(String.format(this.am.getString(R.string.mainmenu_baittimer), 4, 59));
                    playerData.lastBaitAwarded = System.currentTimeMillis();
                    this.ar.postDelayed(this.bm, 1000L);
                }
                playerData.removeBaitFromInventory(BPApplication.b.f289a, 1);
                playerData.energy--;
                this.energyBar.setProgress(playerData.energy);
                this.energyCounter.setText(playerData.energy + "/" + playerData.maxEnergy());
                if (this.energyTimer.getVisibility() == 4) {
                    this.energyTimer.setVisibility(0);
                    this.energyTimer.setText(String.format(this.am.getString(R.string.mainmenu_energytimer), 4, 59));
                    bk = 0;
                    playerData.lastEnergyAwarded = System.currentTimeMillis();
                    this.ar.postDelayed(this.bn, 1000L);
                }
                this.mainBaitQuantity.setText(PlayerData.csf + playerData.getBaitQuantity(BPApplication.b.f289a));
                int nextInt = as.nextInt(3);
                long j = 0;
                for (int i = 0; i < nextInt; i++) {
                    j += as.nextInt(1500) + PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
                    this.ar.postDelayed(this.bp, j);
                }
                this.ar.postDelayed(this.bq, as.nextInt(1500) + PlacePickerFragment.DEFAULT_RADIUS_IN_METERS + j);
                break;
            case 3:
                a(2);
                break;
            case 4:
                d();
                f(6);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aE() {
        for (int i = 0; i < this.aq.length; i++) {
            this.aq[i].a(this.bt);
        }
        this.fishermanImg.clearAnimation();
        this.fishermanImg.invalidate();
        av = 0;
        this.fishermanImg.setBackgroundDrawable(this.aq[av]);
        this.aq[av].start();
        this.animationSetupTask = null;
        ao = true;
    }

    public com.bionicpanda.aquapets.game.FishDefinition c() {
        String str;
        com.bionicpanda.aquapets.game.FishDefinition vVar = null;
        int i = BPApplication.b.j;
        int i2 = BPApplication.b.k + i;
        int i3 = BPApplication.b.l + i2;
        int i4 = BPApplication.b.m + i3;
        int nextInt = as.nextInt(i4) + W;
        if (nextInt < i) {
            str = "common";
        } else if (nextInt < i2 || BPApplication.b.l == 0) {
            str = "uncommon";
        } else if (nextInt < i3 || BPApplication.b.m == 0) {
            str = "rare";
        } else if (nextInt < W + i4) {
            str = "legendary";
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("APPRENTLY WE WANT A FISH OF NO RARITY " + nextInt, new Object[0]);
            str = "Fail";
        }
        if (str.equals("legendary") && BPApplication.b.m <= 0) {
            str = "rare";
        }
        if (str.equals("rare") && BPApplication.b.l <= 0) {
            str = "uncommon";
        }
        if (str.equals("uncommon") && BPApplication.b.k <= 0) {
            str = "common";
        }
        boolean z = false;
        ArrayList arrayList = null;
        String str2 = str;
        while (!z) {
            arrayList = new ArrayList();
            arrayList.add(b(str2));
            boolean z2 = ((ArrayList) arrayList.get(0)).size() > 0 ? true : z;
            if (!z2) {
                if (str2.equalsIgnoreCase("legendary")) {
                    str2 = "rare";
                    z = z2;
                } else if (str2.equalsIgnoreCase("rare")) {
                    str2 = "uncommon";
                    z = z2;
                } else if (str2.equalsIgnoreCase("uncommon")) {
                    str2 = "common";
                    z = z2;
                } else if (str2.equalsIgnoreCase("common")) {
                    break;
                } else {
                    Log.w(FISHING_LOG_TAG, "fish pick unknown rarity '" + str2 + "', falling back to common");
                    str2 = "common";
                    z = z2;
                }
            }
            z = z2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<?> candidates = (ArrayList<?>) arrayList.get(0);
            if (candidates != null && !candidates.isEmpty()) {
                vVar = ((com.bionicpanda.aquapets.game.FishDefinition) candidates.get(as.nextInt(candidates.size()))).clone();
            }
        }
        if (vVar == null) {
            vVar = selectFallbackFish();
        }
        return vVar;
    }

    private com.bionicpanda.aquapets.game.FishDefinition selectFallbackFish() {
        BPApplication app = (BPApplication) getApplication();
        com.bionicpanda.aquapets.game.FishDefinition fallback = app.m().getFish("anthias01");
        if (fallback != null) {
            return fallback.clone();
        }
        ArrayList<String> lootIds = app.getRodLootTableRegistry().getCurrentLootTable();
        if (lootIds != null) {
            Iterator<String> it = lootIds.iterator();
            while (it.hasNext()) {
                com.bionicpanda.aquapets.game.FishDefinition fish = app.m().getFish(it.next());
                if (fish != null) {
                    return fish.clone();
                }
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("Fish selection failed; no fallback fish found", new Object[0]);
        return null;
    }

    private static String stripDrawableResourceName(String name) {
        if (name == null) {
            return null;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        int dot = trimmed.lastIndexOf('.');
        return dot >= 0 ? trimmed.substring(0, dot) : trimmed;
    }

    private android.graphics.drawable.Drawable resolveFishCatchDrawable(com.bionicpanda.aquapets.game.FishDefinition fish) {
        if (fish == null) {
            return this.am.getDrawable(R.drawable.icon);
        }
        String[] candidates = {
                stripDrawableResourceName(fish.graphicPath),
                fish.iconName,
                stripDrawableResourceName(fish.iconName)
        };
        for (String candidate : candidates) {
            if (candidate == null || candidate.isEmpty()) {
                continue;
            }
            int drawableId = this.am.getIdentifier(candidate, "drawable", getPackageName());
            if (drawableId != 0) {
                try {
                    return this.am.getDrawable(drawableId);
                } catch (Resources.NotFoundException ignored) {
                }
            }
        }
        Log.w(FISHING_LOG_TAG, "catch dialog drawable missing for fish=" + fish.id);
        return this.am.getDrawable(R.drawable.icon);
    }

    private com.bionicpanda.aquapets.game.FishDefinition ensureCaughtFish() {
        if (BPApplication.f338a == null) {
            BPApplication.f338a = selectFallbackFish();
        }
        return BPApplication.f338a;
    }

    private void endPullPhase() {
        this.pullMeter.setVisibility(8);
        this.pullMeterIndicator.clearAnimation();
        this.ar.removeCallbacks(this.bt);
        if (av == 5 && this.aq[5] != null) {
            this.aq[5].stop();
        }
    }

    private void resetPullMeterAnimation() {
        this.M.b();
        this.M.reset();
    }

    private void showFishingResultDialog(int dialogId) {
        if (isFinishing()) {
            endPullPhase();
            j();
            return;
        }
        f(dialogId);
    }

    private ArrayList<com.bionicpanda.aquapets.game.FishDefinition> b(String str) {
        ArrayList<String> a2 = ((BPApplication) getApplication()).getRodLootTableRegistry().getCurrentLootTable();
        com.bionicpanda.aquapets.utilities.LogUtil.a("fishList = " + a2, new Object[0]);
        ArrayList<com.bionicpanda.aquapets.game.FishDefinition> arrayList = new ArrayList<>();
        if (a2 == null) {
            return arrayList;
        }
        Iterator<String> it = a2.iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.game.FishDefinition a3 = ((BPApplication) getApplication()).m().getFish(it.next());
            if (a3 != null && a3.rarity.equalsIgnoreCase(str)) {
                arrayList.add(a3);
            }
        }
        return arrayList;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        if (ao.booleanValue()) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("REMOVING NOTIFICATIONS FROM LAYOUT: " + this.notificationContainer.getChildCount(), new Object[0]);
            switch (ay) {
                case 0:
                    if (view == this.tankButtonContainer) {
                        this.playSoundEffect(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) GameCanvasActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.rodButtonContainer) {
                        this.playSoundEffect(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) RodShopActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.baitButtonContainer) {
                        this.playSoundEffect(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) BaitShopActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.achievementButtonContainer) {
                        this.playSoundEffect(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) FishAchievementActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.helpButton) {
                        this.playSoundEffect(5);
                        TutorialTipState.a(0);
                        f(99);
                        break;
                    } else if (view == this.currencyBar) {
                        startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.settingsIcon) {
                        startActivity(new Intent(getApplicationContext(), (Class<?>) SettingsActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.socialIcon) {
                        this.gameBar.setText(this.am.getString(R.string.loadingFriendsText));
                        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) SocialActivity.class).addFlags(65536));
                            break;
                        } else if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == 2) {
                            this.aP = "social_activity";
                            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, playerData);
                            break;
                        } else {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            break;
                        }
                    } else if (view == this.giftingIcon) {
                        this.gameBar.setText(this.am.getString(R.string.loadingGiftsText));
                        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
                            com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, "bpapi_success_get_time_check");
                            break;
                        } else if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == 2) {
                            this.aP = "gift_activity";
                            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, playerData);
                            break;
                        } else {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            break;
                        }
                    } else if (view == this.messagingIcon) {
                        this.gameBar.setText(this.am.getString(R.string.loadingMessagesText));
                        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
                            aQ = false;
                            com.bionicpanda.aquapets.servercommunication.ApiClient.k((BPApplication) getApplication(), this, com.bionicpanda.aquapets.servercommunication.SessionState.d());
                            break;
                        } else if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == 2) {
                            this.aP = "wall_activity";
                            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, playerData);
                            break;
                        } else {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            break;
                        }
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("CHANGE TO CAST", new Object[0]);
                        if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) && playerData.getBaitQuantity(BPApplication.b.f289a) <= 0) {
                            f(7);
                            break;
                        } else if (playerData.energy <= 0) {
                            f(12);
                            break;
                        } else {
                            ay = 1;
                            this.throwMeter.setVisibility(0);
                            this.C.reset();
                            this.throwMeterIndicator.clearAnimation();
                            long j = BPApplication.currentRod.h >> 1;
                            if (BPApplication.currentRod.i > 0) {
                                j -= as.nextInt(BPApplication.currentRod.i);
                            }
                            this.C.setDuration(j);
                            this.throwMeterIndicator.startAnimation(this.C);
                            this.gameBar.setText("HIT THE TARGET!");
                            break;
                        }
                    }
                case 1:
                    com.bionicpanda.aquapets.utilities.LogUtil.a("CASTING NOW", new Object[0]);
                    float a2 = this.C.a();
                    W = 0;
                    if (a2 >= 175.0f) {
                        this.playSoundEffect(24);
                        W += BPApplication.currentRod.m;
                        TextProgressBar textProgressBar = this.gameBar;
                        String string = this.am.getString(R.string.mainmenu_cast_perfect);
                        Object[] objArr = new Object[1];
                        objArr[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar.setText(String.format(string, objArr));
                    } else if (a2 > 160.0f) {
                        this.playSoundEffect(23);
                        W += (BPApplication.currentRod.m << 1) / 3;
                        TextProgressBar textProgressBar2 = this.gameBar;
                        String string2 = this.am.getString(R.string.mainmenu_cast_excellent);
                        Object[] objArr2 = new Object[1];
                        objArr2[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar2.setText(String.format(string2, objArr2));
                    } else if (a2 > 125.0f) {
                        this.playSoundEffect(22);
                        W += BPApplication.currentRod.m / 3;
                        TextProgressBar textProgressBar3 = this.gameBar;
                        String string3 = this.am.getString(R.string.mainmenu_cast_great);
                        Object[] objArr3 = new Object[1];
                        objArr3[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar3.setText(String.format(string3, objArr3));
                    } else {
                        this.playSoundEffect(21);
                        TextProgressBar textProgressBar4 = this.gameBar;
                        String string4 = this.am.getString(R.string.mainmenu_cast_good);
                        Object[] objArr4 = new Object[1];
                        objArr4[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar4.setText(String.format(string4, objArr4));
                    }
                    if (playerData.luckyCastsLeft > 0 && (bl > 0 || !aw)) {
                        W += BPApplication.b.n;
                        playerData.luckyCastsLeft--;
                        this.luckAmount.setText(playerData.luckyCastsLeft + "/1");
                        if (playerData.luckyCastsLeft <= 0) {
                            this.aI = true;
                        }
                    }
                    g();
                    this.playSoundEffect(28);
                    this.C.c();
                    ay = 2;
                    break;
                case 3:
                case 4:
                    this.ar.removeCallbacks(this.bp);
                    this.ar.removeCallbacks(this.bq);
                    com.bionicpanda.aquapets.utilities.LogUtil.a("BITE FAILED", new Object[0]);
                    d();
                    this.playSoundEffect(7);
                    f(0);
                    break;
                case 5:
                    if (ensureCaughtFish() == null) {
                        d();
                        f(0);
                        break;
                    }
                    g();
                    ay = 6;
                    this.pullMeter.setVisibility(0);
                    this.M.setAnimationListener(this);
                    this.pullMeterIndicator.clearAnimation();
                    long j2 = BPApplication.currentRod.h >> 1;
                    if (BPApplication.currentRod.i > 0) {
                        j2 -= as.nextInt(BPApplication.currentRod.i >> 1);
                    }
                    if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                        j2 -= 150;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                        j2 -= 100;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                        j2 -= 50;
                    }
                    this.M.setDuration(j2);
                    this.pullMeterIndicator.startAnimation(this.M);
                    if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                        this.gameBar.setText(this.am.getString(R.string.mainmenu_hook_legendary));
                        break;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                        this.gameBar.setText(this.am.getString(R.string.mainmenu_hook_rare));
                        break;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                        this.gameBar.setText(this.am.getString(R.string.mainmenu_hook_uncommon));
                        break;
                    } else {
                        this.gameBar.setText(this.am.getString(R.string.mainmenu_hook_common));
                        break;
                    }
                case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    com.bionicpanda.aquapets.utilities.LogUtil.a("PULL LEFT " + this.pullMeterIndicator.getLeft() + " PULL WIDTH:  " + this.pullMeterIndicator.getWidth() + " METER WIDTH " + this.pullMeter.getWidth(), new Object[0]);
                    float pullDegrees = this.M.a();
                    this.M.c();
                    this.playSoundEffect(27);
                    endPullPhase();
                    resetPullMeterAnimation();
                    ay = 2;
                    if (ensureCaughtFish() == null) {
                        d();
                        showFishingResultDialog(0);
                        break;
                    }
                    if (Math.abs(pullDegrees) >= 165.0f) {
                        if (pullDegrees >= 180.0f) {
                            this.playSoundEffect(16);
                        } else if (pullDegrees > 170.0f) {
                            this.playSoundEffect(15);
                        } else if (pullDegrees > 160.0f) {
                            this.playSoundEffect(14);
                        } else if (pullDegrees > 137.0f) {
                            this.playSoundEffect(13);
                        }
                        if (BPApplication.f338a.rarity.equalsIgnoreCase("common")) {
                            this.playSoundEffect(17);
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                            this.playSoundEffect(18);
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                            this.playSoundEffect(19);
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                            this.playSoundEffect(20);
                        }
                        Date date = new Date(System.currentTimeMillis());
                        Date date2 = new Date(playerData.lastBraggedTime);
                        if (date.getDate() > date2.getDate() && date.getMonth() >= date2.getMonth() && date.getYear() >= date2.getYear()) {
                            z = true;
                        } else if (date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) {
                            z = date.getYear() > date2.getYear();
                        } else {
                            z = true;
                        }
                        if (z) {
                            playerData.lastBraggedTime = System.currentTimeMillis();
                            this.U = true;
                        }
                        if (this.U && (BPApplication.f338a.rarity.equalsIgnoreCase("legendary") || BPApplication.f338a.rarity.equals("rare"))) {
                            showFishingResultDialog(21);
                        } else {
                            showFishingResultDialog(2);
                        }
                        nGage.getInstance().completeAction("play", 1L);
                        playerData.addFishToInventory(BPApplication.f338a.id, BPApplication.f338a.schoolMateIds);
                        playerData.incrementFishRarity(BPApplication.f338a.rarity);
                        if (BPApplication.f338a.rarity.equalsIgnoreCase("common")) {
                            playerData.experience++;
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                            playerData.experience += 2;
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                            playerData.experience += 3;
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                            playerData.experience += 4;
                        }
                        this.levelProgress.setProgress(playerData.experience);
                        if (playerData.getTankContentsSize() + BPApplication.f338a.displaySize <= playerData.maxTank) {
                            playerData.addFishToTank(BPApplication.f338a.id, 1, BPApplication.f338a.displaySize);
                            this.mainTankQuantity.setText(playerData.getTankContentsSize() + "/" + playerData.maxTank);
                        }
                        e();
                    } else {
                        System.gc();
                        this.playSoundEffect(7);
                        d();
                        showFishingResultDialog(1);
                    }
                    break;
            }
        }
    }

    public void d() {
        playerData.luck = 0;
        this.luckBar.setProgress(0);
    }

    public void e() {
        if (playerData.luckyCastsLeft <= 0 && !this.aI) {
            playerData.luck++;
            this.luckBar.setProgress(playerData.luck);
            if (playerData.luck >= 10) {
                f();
            }
        }
    }

    public void f() {
        if (ax) {
            this.luckAmount.setVisibility(0);
        }
        playerData.luckyCastsLeft = 1;
        this.luckAmount.setText(playerData.luckyCastsLeft + "/1");
        if (aw) {
            this.luckTimer.setText(String.format(this.am.getString(R.string.mainmenu_lucktimer), 15, 0));
            playerData.luckTimeCutoff = System.currentTimeMillis() + TapjoyConstants.PAID_APP_TIME;
            bl = 900;
            this.luckTimer.setVisibility(0);
            this.ar.postDelayed(this.bo, 1000L);
        }
        this.luckIcon.setBackgroundDrawable(this.am.getDrawable(R.drawable.icon_luck_shining));
        bz = true;
    }

    public void g() {
        Log.d(FISHING_LOG_TAG, "g av=" + av + " ay=" + ay);
        switch (av) {
            case 0:
                BPApplication.f338a = c();
                if (BPApplication.f338a == null) {
                    BPApplication.f338a = selectFallbackFish();
                }
                Log.d(FISHING_LOG_TAG, "picked fish=" + (BPApplication.f338a != null ? BPApplication.f338a.id : "null"));
                a(1);
                break;
            case 2:
                a(4);
                break;
            case 4:
                a(5);
                ay = 5;
                break;
            case 5:
                this.playSoundEffect(27);
                break;
        }
    }

    public void a(int i) {
        this.fishermanImg.clearAnimation();
        this.fishermanImg.invalidate();
        this.aq[av].stop();
        av = i;
        com.bionicpanda.aquapets.animation.LoopingAnimationDrawable anim = this.aq[av];
        anim.setCallback(this.fishermanImg);
        this.fishermanImg.setBackgroundDrawable(anim);
        anim.start();
        if (anim.isOneShot() && anim.getNumberOfFrames() > 0) {
            long totalMs = 0;
            for (int frame = 0; frame < anim.getNumberOfFrames(); frame++) {
                totalMs += anim.getDuration(frame);
            }
            this.ar.removeCallbacks(this.bt);
            this.ar.postDelayed(this.bt, totalMs + 50L);
            Log.d(FISHING_LOG_TAG, "one-shot anim av=" + av + " durationMs=" + totalMs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i) {
        this.bu = i;
        this.Y.reset();
        this.coinText.clearAnimation();
        this.coinText.startAnimation(this.Y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        this.bv = i;
        this.aa.reset();
        this.pearlText.clearAnimation();
        this.pearlText.startAnimation(this.aa);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation.equals(this.Y)) {
            this.coinText.clearAnimation();
            this.ab.reset();
            this.coinText.setText((this.bu > 0 ? "+" : PlayerData.csf) + this.bu);
            this.coinText.startAnimation(this.ab);
        }
        if (animation.equals(this.aa)) {
            this.pearlText.clearAnimation();
            this.ac.reset();
            this.pearlText.setText((this.bv > 0 ? "+" : PlayerData.csf) + this.bv);
            this.pearlText.startAnimation(this.ac);
        }
        if (animation.equals(this.ab)) {
            this.coinText.clearAnimation();
            this.X.reset();
            this.coinText.setText(PlayerData.csf + playerData.coins);
            this.coinText.startAnimation(this.X);
        }
        if (animation.equals(this.ac)) {
            this.pearlText.clearAnimation();
            this.Z.reset();
            this.pearlText.setText(PlayerData.csf + playerData.pearls);
            this.pearlText.startAnimation(this.Z);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    public void h() {
        aJ = new Time();
        aJ.set(System.currentTimeMillis());
        int i = aJ.hour;
        com.bionicpanda.aquapets.utilities.LogUtil.a("TIME CHECK " + i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + aH, new Object[0]);
        if (i >= 6 && i < 10) {
            if (!aH.equalsIgnoreCase("morning")) {
                aH = "morning";
                this.mainMenuRoot.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_morning));
                com.bionicpanda.aquapets.utilities.LogUtil.a("Set to morning", new Object[0]);
                return;
            }
            return;
        }
        if (i >= 10 && i < 17) {
            if (!aH.equalsIgnoreCase("day")) {
                aH = "day";
                this.mainMenuRoot.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_day));
                com.bionicpanda.aquapets.utilities.LogUtil.a("Set to Dat", new Object[0]);
                return;
            }
            return;
        }
        if (i >= 17 && i < 21) {
            if (!aH.equalsIgnoreCase("evening")) {
                aH = "evening";
                this.mainMenuRoot.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_evening));
                com.bionicpanda.aquapets.utilities.LogUtil.a("Set to Evening", new Object[0]);
                return;
            }
            return;
        }
        if (!aH.equalsIgnoreCase("night")) {
            aH = "night";
            this.mainMenuRoot.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_night));
            com.bionicpanda.aquapets.utilities.LogUtil.a("Set to Night", new Object[0]);
        }
    }

    public void i() {
        System.gc();
        ay = 0;
        a(0);
        h();
        this.pullMeter.setVisibility(8);
        this.throwMeter.setVisibility(8);
        this.M.reset();
        this.C.reset();
        this.M.b();
        this.C.b();
        this.throwMeterIndicator.clearAnimation();
        this.pullMeterIndicator.clearAnimation();
        this.mainBaitQuantity.setText(PlayerData.csf + playerData.getBaitQuantity(BPApplication.b.f289a));
    }

    public void j() {
        i();
        this.gameBar.setText(this.am.getString(R.string.tap_to_start));
    }

    private void aF() {
        playerData.experience = 0;
        playerData.level++;
        this.levelText.setText(PlayerData.csf + (playerData.level + 1));
        if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length - 1) {
            this.levelProgress.setMax(PlayerData.XP_TO_NEXT_LEVEL[playerData.level]);
        } else if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length + com.bionicpanda.aquapets.game.FriendList.b()) {
            this.levelProgress.setMax((playerData.level / 10) * 100);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR PLAYER ABOVE MAX LEVEL/FRIENDS LIST NOT LOADED", new Object[0]);
            this.levelProgress.setMax((playerData.level / 10) * 100);
        }
        if (playerData.level == 2) {
            if (TapjoyConnect.getTapjoyConnectInstance() == null) {
                TapjoyConnect.requestTapjoyConnect(getApplicationContext(), "86803a3f-2295-4c97-bb15-9a1a458ed8fd", "E4UWqnoW[paSVrY$~PaGc*m.=N,$5!y>");
            } else {
                TapjoyConnect.getTapjoyConnectInstance().actionComplete("16f7e43f-505f-4f5c-be17-dcd1053aea06");
            }
        }
        this.levelProgress.setProgress(0);
        this.playSoundEffect(12);
        aH();
        if (playerData.level >= 9 && playerData.askForRate == 0) {
            playerData.askForRate = 1;
        }
        if (playerData.level >= 14 && playerData.askForReview == 0) {
            playerData.askForReview = 1;
        }
        if (playerData.level >= 2 && playerData.askForFBLike == 0) {
            playerData.askForFBLike = 1;
        }
        nGage.getInstance().completeAction("levelUp", 1L);
        f(4);
        if (playerData.askForRate == 3) {
            playerData.askForRate = 1;
        }
        if (playerData.askForReview == 3) {
            playerData.askForReview = 1;
        }
        if (playerData.askForFBLike == 3) {
            playerData.askForFBLike = 1;
        }
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Level", playerData.level);
    }

    private void aG() {
        com.bionicpanda.aquapets.game.CategoryAchievementDefinition checkForCategoryAchievements = playerData.checkForCategoryAchievements(((BPApplication) getApplication()).getCategoryCatalog(), ((BPApplication) getApplication()).m(), BPApplication.f338a.id);
        BPApplication.pendingCategoryAchievement = checkForCategoryAchievements;
        if (checkForCategoryAchievements != null) {
            this.playSoundEffect(4);
            f(37);
            if (BPApplication.pendingCategoryAchievement.f.equalsIgnoreCase("pearls")) {
                playerData.pearls += BPApplication.pendingCategoryAchievement.g;
                j(BPApplication.pendingCategoryAchievement.g);
            } else if (BPApplication.pendingCategoryAchievement.f.equalsIgnoreCase("coins")) {
                playerData.coins += BPApplication.pendingCategoryAchievement.g;
                i(BPApplication.pendingCategoryAchievement.g);
            }
        } else if (playerData.level < PlayerData.XP_TO_NEXT_LEVEL.length - 1 && playerData.experience >= PlayerData.XP_TO_NEXT_LEVEL[playerData.level] && playerData.level < 100) {
            aF();
        } else if (playerData.level >= PlayerData.XP_TO_NEXT_LEVEL.length - 1 && playerData.level < (PlayerData.XP_TO_NEXT_LEVEL.length - 1) + com.bionicpanda.aquapets.game.FriendList.b() && playerData.level < 998 && playerData.experience >= (playerData.level / 10) * 100) {
            aF();
        } else {
            com.bionicpanda.aquapets.game.PlayerAchievementDefinition checkForPlayerAchievements = playerData.checkForPlayerAchievements(((BPApplication) getApplication()).getAchievementCatalog(), ((BPApplication) getApplication()).m(), BPApplication.f338a.id);
            BPApplication.pendingPlayerAchievement = checkForPlayerAchievements;
            if (checkForPlayerAchievements != null) {
                BPApplication.pendingPlayerAchievement = BPApplication.pendingPlayerAchievement.clone();
                this.playSoundEffect(4);
                f(3);
                if (BPApplication.pendingPlayerAchievement.f.equalsIgnoreCase("pearls")) {
                    playerData.pearls += BPApplication.pendingPlayerAchievement.e;
                    j(BPApplication.pendingPlayerAchievement.e);
                } else if (BPApplication.pendingPlayerAchievement.f.equalsIgnoreCase("coins")) {
                    playerData.coins += BPApplication.pendingPlayerAchievement.e;
                    i(BPApplication.pendingPlayerAchievement.e);
                }
            } else if (!playerData.isBaitUnlocked(BPApplication.b.f289a)) {
                this.playSoundEffect(7);
                f(5);
                playerData.currentBait = PlayerData.DEFAULT_BAIT;
            } else if (playerData.getUnlockedFish().size() == 1 && playerData.needRunOneTimeTutorial(8)) {
                TutorialTipState.a(8);
                playerData.setTutorialState(8);
                f(99);
            } else if (aG && playerData.needRunOneTimeTutorial(2)) {
                aG = false;
                playerData.setTutorialState(2);
                TutorialTipState.a(9);
                f(99);
            } else if (bx) {
                f(99);
                bx = false;
            } else if (by) {
                by = false;
                startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
            } else if (bz) {
                bz = false;
                this.playSoundEffect(4);
                f(13);
            } else if (bA) {
                bA = false;
                this.playSoundEffect(7);
                f(14);
            } else if (playerData.level >= (PlayerData.XP_TO_NEXT_LEVEL.length - 1) + com.bionicpanda.aquapets.game.FriendList.b() || playerData.level >= 998) {
                this.maxLevelText.setVisibility(0);
            } else if (playerData.askForRate == 1) {
                f(19);
            } else if (playerData.askForReview == 1) {
                f(20);
            } else if (playerData.askForFBLike == 1) {
                f(33);
            } else if (this.ba && this.aU.size() > 0) {
                f(15);
            } else if (this.bb && this.aV.size() > 0) {
                if (this.aV.get(0).b == 401) {
                    f(18);
                } else {
                    f(17);
                }
            } else if (this.bd && this.aW.size() > 0) {
                f(28);
            } else if (this.be && this.aZ.size() > 0) {
                f(34);
            } else if (this.bc && this.aX.size() > 0) {
                f(29);
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("DIALOG DISMISSED " + this.ba + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.aU.size(), new Object[0]);
        this.levelText.setText(PlayerData.csf + (playerData.level + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aH() {
        playerData.fillEnergy();
        this.energyBar.setMax(playerData.maxEnergy());
        this.energyBar.setProgress(playerData.energy);
        this.energyCounter.setText(playerData.energy + "/" + playerData.maxEnergy());
        this.energyTimer.setVisibility(4);
        this.ar.removeCallbacks(this.bn);
        bk = 0;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        aI();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        aI();
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("RUNNING NETWORK SUCCESS IN MAIN");
        if (str.equalsIgnoreCase("bpapi_success_get_notifications")) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("SUCCESFULLY GOT NOTIFICATIONS " + NotificationService.a().size());
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("SUCCESFULLY GOT NOTIFICATIONS " + NotificationService.a().size(), new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            a(NotificationService.a());
            this.aB = false;
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_get_friend_req")) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("SUCCESSFULLY GOT FRIEND REQUESTS " + NotificationService.a().size());
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("SUCCESSFULLY GOT FRIEND REQUESTS " + NotificationService.a().size(), new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            a(NotificationService.a());
            this.aC = false;
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_get_refundgifts")) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("SUCCESSFULLY GOT REFUND/GIFTS" + NotificationService.a().size());
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("SUCCESSFULLY GOT REFUND/GIFTS " + NotificationService.a().size(), new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            a(NotificationService.a());
            this.aD = false;
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_get_time_check")) {
            long j = 0;
            try {
                j = ((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000;
            } catch (JSONException e) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("timestamp value not available!", new Object[0]);
            }
            Intent intent = new Intent(getApplicationContext(), (Class<?>) GiftingActivity.class);
            intent.putExtra("receiver", "unknown");
            intent.putExtra(TapjoyConstants.TJC_TIMESTAMP, j);
            startActivity(intent.addFlags(65536));
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_get_token")) {
            if (this.aP.equalsIgnoreCase("gift_activity")) {
                com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, "bpapi_success_get_time_check");
                return;
            }
            if (this.aP.equalsIgnoreCase("social_activity")) {
                startActivity(new Intent(getApplicationContext(), (Class<?>) SocialActivity.class).addFlags(65536));
                return;
            }
            if (this.aP.equalsIgnoreCase("wall_activity")) {
                Intent intent2 = new Intent(getApplicationContext(), (Class<?>) TankWallActivity.class);
                intent2.addFlags(536870912);
                intent2.putExtra("isSelf", true);
                intent2.putExtra("isFriend", false);
                intent2.putExtra("owner", com.bionicpanda.aquapets.servercommunication.SessionState.d());
                startActivity(intent2.addFlags(65536));
                return;
            }
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_get_wall")) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("SUCCESFULLY GOT WALL " + NotificationService.a().size());
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("SUCCESFULLY GOT WALL " + NotificationService.a().size(), new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("******************************", new Object[0]);
            if (aQ) {
                a(NotificationService.a());
                this.aE = false;
                return;
            }
            Intent intent3 = new Intent(getApplicationContext(), (Class<?>) TankWallActivity.class);
            intent3.addFlags(536870912);
            intent3.putExtra("isSelf", true);
            intent3.putExtra("isFriend", true);
            intent3.putExtra("owner", com.bionicpanda.aquapets.servercommunication.SessionState.d());
            startActivity(intent3.addFlags(65536));
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_send_new_comment")) {
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.b("Gift Response");
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject, String str2) {
        if (str2.equalsIgnoreCase("bpapi_success_get_notifications")) {
            ay();
            this.aB = false;
        } else if (str2.equalsIgnoreCase("bpapi_success_get_friend_req")) {
            ay();
            this.aC = false;
        } else if (i == 50001) {
            f(32);
        }
    }

    private void aI() {
        this.bB = false;
        if (playerData.askForReview == 1) {
            playerData.askForReview = 3;
        }
        if (playerData.askForRate == 1) {
            playerData.askForRate = 3;
        }
        if (playerData.askForFBLike == 1) {
            playerData.askForFBLike = 3;
        }
        if (this.aI) {
            d();
            this.luckAmount.setVisibility(4);
            this.luckTimer.setVisibility(4);
            this.luckIcon.setBackgroundDrawable(this.am.getDrawable(R.drawable.icon_luck));
            this.aI = false;
        }
        if (bw) {
            bw = false;
            startActivity(new Intent(getApplicationContext(), (Class<?>) BaitShopActivity.class));
        } else {
            aG();
            j();
        }
    }

    private void aJ() {
        new AlertDialog.Builder(this).setTitle(this.am.getString(R.string.new_apk_title)).setMessage(this.am.getString(R.string.new_apk_body)).setPositiveButton(this.am.getString(R.string.button_getapk), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.11
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("GOING TO MARKET");
                GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://market.android.com/details?id=com.bionicpanda.aquapets")));
                dialogInterface.dismiss();
                GameMainMenuActivity.this.finish();
            }
        }).setCancelable(false).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x09d1 A[Catch: Exception -> 0x0276, TryCatch #0 {Exception -> 0x0276, blocks: (B:4:0x0011, B:6:0x002a, B:11:0x0039, B:12:0x0094, B:13:0x00d5, B:14:0x0113, B:15:0x0178, B:16:0x01b9, B:17:0x01e5, B:18:0x0235, B:20:0x027e, B:22:0x02ae, B:23:0x02bf, B:25:0x02c7, B:26:0x02d8, B:27:0x02de, B:29:0x0301, B:30:0x031c, B:31:0x037f, B:33:0x039c, B:34:0x03b7, B:35:0x0405, B:36:0x045e, B:38:0x0476, B:39:0x048b, B:43:0x049a, B:44:0x04c0, B:47:0x04d2, B:49:0x04ed, B:50:0x04f6, B:52:0x0534, B:54:0x053d, B:56:0x05cd, B:57:0x05b8, B:59:0x0543, B:61:0x054f, B:62:0x0569, B:64:0x0575, B:65:0x058f, B:67:0x059b, B:69:0x05d8, B:70:0x0631, B:71:0x068a, B:72:0x06ca, B:73:0x0701, B:74:0x0766, B:75:0x0792, B:76:0x07c1, B:77:0x0814, B:78:0x0864, B:79:0x08b4, B:80:0x0904, B:81:0x097a, B:83:0x098f, B:84:0x099a, B:86:0x09ab, B:89:0x09b5, B:91:0x09d1, B:92:0x0a57, B:93:0x0a5d, B:96:0x0a99, B:98:0x0b0d, B:100:0x0b13, B:102:0x0b1c, B:104:0x0b23, B:105:0x0b42, B:106:0x0b61, B:107:0x0b8d, B:108:0x0bac, B:109:0x0bcb, B:110:0x0bf7, B:111:0x0c35, B:112:0x0c61, B:113:0x0ca8, B:114:0x0ce5), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0a5d A[Catch: Exception -> 0x0276, TryCatch #0 {Exception -> 0x0276, blocks: (B:4:0x0011, B:6:0x002a, B:11:0x0039, B:12:0x0094, B:13:0x00d5, B:14:0x0113, B:15:0x0178, B:16:0x01b9, B:17:0x01e5, B:18:0x0235, B:20:0x027e, B:22:0x02ae, B:23:0x02bf, B:25:0x02c7, B:26:0x02d8, B:27:0x02de, B:29:0x0301, B:30:0x031c, B:31:0x037f, B:33:0x039c, B:34:0x03b7, B:35:0x0405, B:36:0x045e, B:38:0x0476, B:39:0x048b, B:43:0x049a, B:44:0x04c0, B:47:0x04d2, B:49:0x04ed, B:50:0x04f6, B:52:0x0534, B:54:0x053d, B:56:0x05cd, B:57:0x05b8, B:59:0x0543, B:61:0x054f, B:62:0x0569, B:64:0x0575, B:65:0x058f, B:67:0x059b, B:69:0x05d8, B:70:0x0631, B:71:0x068a, B:72:0x06ca, B:73:0x0701, B:74:0x0766, B:75:0x0792, B:76:0x07c1, B:77:0x0814, B:78:0x0864, B:79:0x08b4, B:80:0x0904, B:81:0x097a, B:83:0x098f, B:84:0x099a, B:86:0x09ab, B:89:0x09b5, B:91:0x09d1, B:92:0x0a57, B:93:0x0a5d, B:96:0x0a99, B:98:0x0b0d, B:100:0x0b13, B:102:0x0b1c, B:104:0x0b23, B:105:0x0b42, B:106:0x0b61, B:107:0x0b8d, B:108:0x0bac, B:109:0x0bcb, B:110:0x0bf7, B:111:0x0c35, B:112:0x0c61, B:113:0x0ca8, B:114:0x0ce5), top: B:2:0x000e }] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        FishingCatchState a3;
        String str;
        String str2;
        int i2;
        String format;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        com.bionicpanda.aquapets.utilities.LogUtil.a("CREATING DIALOG", new Object[0]);
        try {
            switch (i) {
                case 0:
                    a(0);
                    ay = 0;
                    this.throwMeter.setVisibility(8);
                    this.pullMeter.setVisibility(8);
                    cVar.b(this.am.getString(R.string.mainmenu_nobite_title)).a(this.am.getString(R.string.mainmenu_nobite_text)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                    a2 = cVar.a();
                    break;
                case 1:
                    cVar.b(this.am.getString(R.string.mainmenu_pullfail_title)).a(this.am.getString(R.string.mainmenu_pullfail_text)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                    a2 = cVar.a();
                    break;
                case 2:
                    com.bionicpanda.aquapets.game.FishDefinition caughtFish = ensureCaughtFish();
                    if (caughtFish == null) {
                        j();
                        cVar.b(this.am.getString(R.string.mainmenu_catch_common_title)).a(this.am.getString(R.string.mainmenu_fishcaught_first)).a(this.am.getDrawable(R.drawable.icon));
                        a2 = cVar.a();
                        break;
                    }
                    String string = this.am.getString(R.string.mainmenu_catch_common_title);
                    if (caughtFish.rarity.equalsIgnoreCase("common")) {
                        str = this.am.getString(R.string.mainmenu_catch_common_title);
                        str2 = this.am.getString(R.string.mainmenu_catch_common_label);
                        i2 = -1;
                    } else if (caughtFish.rarity.equalsIgnoreCase("uncommon")) {
                        str = this.am.getString(R.string.mainmenu_catch_uncommon_title);
                        str2 = this.am.getString(R.string.mainmenu_catch_uncommon_label);
                        i2 = -4925277;
                    } else if (caughtFish.rarity.equalsIgnoreCase("rare")) {
                        str = this.am.getString(R.string.mainmenu_catch_rare_title);
                        str2 = this.am.getString(R.string.mainmenu_catch_rare_label);
                        i2 = -9475921;
                    } else if (!caughtFish.rarity.equalsIgnoreCase("legendary")) {
                        str = string;
                        str2 = PlayerData.csf;
                        i2 = -1;
                    } else {
                        str = this.am.getString(R.string.mainmenu_catch_legendary_title);
                        str2 = this.am.getString(R.string.mainmenu_catch_legendary_label);
                        i2 = -1391804;
                    }
                    if (playerData.getFishCaught(caughtFish.id) > 0) {
                        format = String.format(this.am.getString(R.string.mainmenu_fishcaught_count), str2, Integer.valueOf(playerData.getFishCaught(caughtFish.id) + 1));
                    } else {
                        format = String.format(this.am.getString(R.string.mainmenu_fishcaught_first), str2);
                    }
                    int hasTankSpace = playerData.getTankContentsSize() + caughtFish.displaySize <= playerData.maxTank ? 1 : 0;
                    com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder c = cVar.b(str).d(i2).c(caughtFish.name);
                    Object[] objArr = new Object[2];
                    objArr[0] = format;
                    objArr[1] = hasTankSpace != 0 ? this.am.getString(R.string.mainmenu_fishcaught_hasspace) : this.am.getString(R.string.mainmenu_fishcaught_nospace);
                    c.a(String.format("%s\n%s", objArr)).a(resolveFishCatchDrawable(caughtFish));
                    com.bionicpanda.aquapets.widgets.AquaPetsDialog a4 = cVar.a();
                    a4.c(((WindowManager) getSystemService("window")).getDefaultDisplay().getWidth() >> 2);
                    if (hasTankSpace != 0 || !playerData.needRunOneTimeTutorial(2)) {
                        a2 = a4;
                        break;
                    } else {
                        aG = true;
                        a2 = a4;
                        break;
                    }
                case 3:
                    cVar.b(this.am.getString(R.string.achievement_goal_title)).a(String.format(this.am.getString(R.string.achievement_goal_text), BPApplication.pendingPlayerAchievement.c, Integer.valueOf(BPApplication.pendingPlayerAchievement.e), BPApplication.pendingPlayerAchievement.f)).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.pendingPlayerAchievement.b, "drawable", getPackageName())));
                    a2 = cVar.a();
                    break;
                case 4:
                    cVar.b(this.am.getString(R.string.mainmenu_levelup_title)).a(String.format(this.am.getString(R.string.mainmenu_levelup_text), Integer.valueOf(playerData.level + 1))).a(this.am.getDrawable(R.drawable.icon_level_star));
                    a2 = cVar.a();
                    break;
                case 5:
                    cVar.a(R.string.mainmenu_nobait_title).a(String.format(this.am.getString(R.string.mainmenu_nobait_defaultbait_text), BPApplication.b.c, ((BPApplication) getApplication()).q().a(PlayerData.DEFAULT_BAIT).c)).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.b.b, "drawable", getPackageName())));
                    bw = true;
                    a2 = cVar.a();
                    break;
                case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    a(0);
                    ay = 0;
                    this.throwMeter.setVisibility(8);
                    this.pullMeter.setVisibility(8);
                    cVar.b(this.am.getString(R.string.mainmenu_bitemiss_title)).a(this.am.getString(R.string.mainmenu_bitemiss_text)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                    a2 = cVar.a();
                    break;
                case 7:
                    a(0);
                    ay = 0;
                    this.throwMeter.setVisibility(8);
                    this.pullMeter.setVisibility(8);
                    cVar.b(this.am.getString(R.string.mainmenu_nobait_title)).a(this.am.getString(R.string.mainmenu_nobait_blackbugs_text)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.17
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.playSoundEffect(5);
                            GameMainMenuActivity.this.startActivity(new Intent(GameMainMenuActivity.this.getApplicationContext(), (Class<?>) BaitShopActivity.class));
                            dialogInterface.dismiss();
                        }
                    }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.16
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.playSoundEffect(6);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 8:
                    a(0);
                    ay = 0;
                    this.throwMeter.setVisibility(8);
                    this.pullMeter.setVisibility(8);
                    cVar.b(this.am.getString(R.string.new_apk_title)).a(this.am.getString(R.string.new_apk_body)).a(this.am.getDrawable(R.drawable.icon)).a(this.am.getString(R.string.button_getapk), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.28
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.playSoundEffect(5);
                            com.bionicpanda.aquapets.utilities.LogUtil.c("GOING TO MARKET");
                            GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://market.android.com/details?id=com.bionicpanda.aquapets")));
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.finish();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 9:
                    DailyTipDefinition a5 = ((BPApplication) getApplication()).getDailyTipCatalog().getRandomTip();
                    cVar.b(a5.c).a(a5.d).a(this.am.getDrawable(this.am.getIdentifier(a5.b, "drawable", getPackageName())));
                    a2 = cVar.a();
                    break;
                case 10:
                    cVar.b(this.am.getString(R.string.mainmenu_happyfish_title)).a(this.am.getString(R.string.mainmenu_happyfish_text)).a(this.am.getDrawable(R.drawable.notification_food_icon_big)).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.19
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.playSoundEffect(5);
                            GameMainMenuActivity.this.startActivity(new Intent(GameMainMenuActivity.this.getApplicationContext(), (Class<?>) GameCanvasActivity.class));
                            dialogInterface.dismiss();
                        }
                    }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.18
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.playSoundEffect(6);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 11:
                    cVar.b(this.am.getString(R.string.mainmenu_tapjoyreceived_title)).a(String.format(this.am.getString(R.string.mainmenu_tapjoyreceived_text), Integer.valueOf(bf))).a(this.am.getDrawable(R.drawable.notification_pearl_icon));
                    a2 = cVar.a();
                    j(bf);
                    break;
                case 12:
                    a(0);
                    ay = 0;
                    this.throwMeter.setVisibility(8);
                    this.pullMeter.setVisibility(8);
                    cVar.b(this.am.getString(R.string.out_of_energy_title)).a(this.am.getString(R.string.out_of_energy_message)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.27
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            if (!GameMainMenuActivity.this.bB) {
                                GameMainMenuActivity.this.bB = true;
                                GameMainMenuActivity.this.playSoundEffect(5);
                                if (GameMainMenuActivity.playerData.pearls >= 1) {
                                    PlayerData playerData = GameMainMenuActivity.playerData;
                                    playerData.pearls--;
                                    GameMainMenuActivity.this.j(-1);
                                    GameMainMenuActivity.this.aH();
                                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Energy Refill Purchase", "energy_purchase", "Pearls", 1);
                                } else {
                                    boolean unused = GameMainMenuActivity.bA = true;
                                }
                                dialogInterface.dismiss();
                            }
                        }
                    }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.26
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.playSoundEffect(6);
                            dialogInterface.dismiss();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 13:
                    cVar.b(this.am.getString(R.string.luck_bonus_title)).a(this.am.getString(R.string.luck_bonus_message)).a(this.am.getDrawable(R.drawable.icon_luck));
                    a2 = cVar.a();
                    break;
                case 14:
                    by = true;
                    cVar.b(this.am.getString(R.string.mainmenu_nopearls_title)).a(this.am.getString(R.string.mainmenu_nopearls_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                    a2 = cVar.a();
                    break;
                case 15:
                    this.ba = false;
                    cVar.b(((com.bionicpanda.aquapets.servercommunication.NewsEvent) this.aU.get(0)).e).a((Boolean) true).a(((com.bionicpanda.aquapets.servercommunication.NewsEvent) this.aU.get(0)).f);
                    if (this.aU.size() > 1) {
                        cVar.a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.20
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                GameMainMenuActivity.this.ba = true;
                                GameMainMenuActivity.this.playSoundEffect(5);
                                GameMainMenuActivity.this.b((com.bionicpanda.aquapets.servercommunication.ServerEvent) GameMainMenuActivity.this.aU.get(0));
                                dialogInterface.dismiss();
                                GameMainMenuActivity.this.ay();
                            }
                        });
                    }
                    if (this.aU.size() >= 1) {
                        cVar.b(this.am.getString(R.string.button_dismiss), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.21
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i3) {
                                dialogInterface.dismiss();
                                GameMainMenuActivity.this.ba = false;
                                GameMainMenuActivity.this.g(700);
                                GameMainMenuActivity.this.ay();
                                GameMainMenuActivity.this.playSoundEffect(6);
                            }
                        });
                    }
                    a2 = cVar.a();
                    break;
                case 16:
                    cVar.b(this.am.getString(R.string.new_apk_title)).a(this.am.getString(R.string.new_apk_body)).a(this.am.getDrawable(R.drawable.dialog_newversion)).a(this.am.getString(R.string.button_getapk), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.15
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            com.bionicpanda.aquapets.utilities.LogUtil.c("GOING TO MARKET");
                            GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://market.android.com/details?id=com.bionicpanda.aquapets")));
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.finish();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 17:
                    cVar.a(R.string.friendrequest_title);
                    final com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar2 = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) this.aV.get(0);
                    int identifier = this.am.getIdentifier(cVar2.e.c(), "drawable", getPackageName());
                    if (identifier == 0) {
                        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("COULD NOT FIND USER ICON '%s', DEFAULTING TO fish silhouette", cVar2.e.c()), new Object[0]);
                        identifier = R.drawable.fish_icon_silhouette;
                    }
                    cVar.a(this.am.getDrawable(identifier));
                    cVar.a(String.format("%s\n%s%s", cVar2.e.a(), this.am.getString(R.string.friendrequest_level), cVar2.e.b()));
                    cVar.a((Boolean) true);
                    cVar.a(this.am.getString(R.string.friendrequest_accept), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.22
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.playSoundEffect(5);
                            com.bionicpanda.aquapets.servercommunication.ApiClient.e(GameMainMenuActivity.this.aK, GameMainMenuActivity.this, cVar2.f331a);
                            if (GameMainMenuActivity.playerData.level < 998) {
                                GameMainMenuActivity.this.maxLevelText.setVisibility(4);
                            }
                            cVar2.f = true;
                            BPApplication.b().addClaimableToRegistry(cVar2);
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.aV.remove(0);
                            GameMainMenuActivity.this.ay();
                        }
                    });
                    cVar.b(this.am.getString(R.string.friendrequest_ignore), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.24
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.bb = true;
                            GameMainMenuActivity.this.playSoundEffect(5);
                            GameMainMenuActivity.this.b(cVar2);
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.aV.remove(0);
                            GameMainMenuActivity.this.ay();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 18:
                    final com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar3 = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) this.aV.get(0);
                    int identifier2 = this.am.getIdentifier(cVar3.e.c(), "drawable", getPackageName());
                    if (identifier2 == 0) {
                        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("COULD NOT FIND USER ICON '%s', DEFAULTING TO fish silhouette", cVar3.e.c()), new Object[0]);
                        identifier2 = R.drawable.fish_icon_silhouette;
                    }
                    cVar.a(R.string.friendrequest_accepted_title).a(String.format(this.am.getString(R.string.friendrequest_accepted_text), cVar3.e.a())).a(this.am.getDrawable(identifier2)).a((Boolean) false).a(this.am.getString(R.string.button_ok), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.25
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.bb = true;
                            GameMainMenuActivity.this.playSoundEffect(5);
                            cVar3.f = true;
                            BPApplication.b().addClaimableToRegistry(cVar3);
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.aV.remove(0);
                            GameMainMenuActivity.this.ay();
                            GameMainMenuActivity.this.aK.k();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 19:
                    cVar.b(this.am.getString(R.string.rate_title)).a(this.am.getString(R.string.rate_msg)).a(this.am.getDrawable(R.drawable.icon_level_star)).a(this.am.getString(R.string.rate_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.30
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.playerData.askForRate = 2;
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(GameMainMenuActivity.this.am.getString(R.string.market_URL))));
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" RATE CLICKED ", new Object[0]);
                        }
                    }).b(this.am.getString(R.string.later_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.29
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.playerData.askForRate = 3;
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 20:
                    cVar.b(this.am.getString(R.string.review_title)).a(this.am.getString(R.string.review_msg)).a(this.am.getDrawable(R.drawable.icon_level_star)).a(this.am.getString(R.string.review_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.32
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.playerData.askForReview = 2;
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(GameMainMenuActivity.this.am.getString(R.string.market_URL))));
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" REVIEW CLICKED ", new Object[0]);
                        }
                    }).b(this.am.getString(R.string.later_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.31
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.playerData.askForReview = 3;
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 21:
                    com.bionicpanda.aquapets.game.FishDefinition bragFish = ensureCaughtFish();
                    if (bragFish == null) {
                        j();
                        cVar.b(this.am.getString(R.string.mainmenu_catch_common_title)).a(this.am.getString(R.string.mainmenu_fishcaught_first)).a(this.am.getDrawable(R.drawable.icon));
                        a2 = cVar.a();
                        break;
                    }
                    cVar.b(2).b(String.format(this.am.getString(R.string.brag_title), bragFish.rarity, bragFish.name)).a(bragFish.description).a(resolveFishCatchDrawable(bragFish)).a((Boolean) true).a(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.42
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.aO = BPApplication.f338a;
                            GameMainMenuActivity.this.U = false;
                            GameMainMenuActivity.this.k();
                            dialogInterface.dismiss();
                        }
                    }).b(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.41
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.aO = BPApplication.f338a;
                            GameMainMenuActivity.this.U = false;
                            GameMainMenuActivity.this.aN();
                            dialogInterface.dismiss();
                        }
                    });
                    boolean z = playerData.getTankContentsSize() + bragFish.displaySize <= playerData.maxTank;
                    a2 = cVar.a();
                    if (!z && playerData.needRunOneTimeTutorial(2)) {
                        aG = true;
                        break;
                    }
                    break;
                case 22:
                    cVar.b(this.am.getString(R.string.brag_complete_twitter_success_title)).a(this.am.getString(R.string.brag_complete_twitter_success_text));
                    a2 = cVar.a();
                    break;
                case 23:
                    cVar.b(this.am.getString(R.string.brag_complete_twitter_fail_title)).a(this.am.getString(R.string.brag_complete_twitter_fail_text));
                    a2 = cVar.a();
                    break;
                case 24:
                    cVar.b(this.am.getString(R.string.brag_complete_twitter_error_title)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a(this.am.getString(R.string.brag_complete_twitter_error_text));
                    a2 = cVar.a();
                    break;
                case 25:
                    cVar.b(this.am.getString(R.string.brag_complete_facebook_success_title)).a(this.am.getString(R.string.brag_complete_facebook_success_text));
                    a2 = cVar.a();
                    break;
                case 26:
                    cVar.b(this.am.getString(R.string.brag_complete_facebook_fail_title)).a(this.am.getString(R.string.brag_complete_facebook_fail_text));
                    a2 = cVar.a();
                    break;
                case 27:
                    cVar.b(this.am.getString(R.string.brag_complete_facebook_error_title)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a(this.am.getString(R.string.brag_complete_facebook_error_text));
                    a2 = cVar.a();
                    break;
                case 28:
                    final com.bionicpanda.aquapets.servercommunication.GiftEvent hVar = (com.bionicpanda.aquapets.servercommunication.GiftEvent) this.aW.get(0);
                    String a6 = this.aK.v().a(hVar.g).a(this.aK);
                    cVar.b(String.format(this.am.getString(R.string.refund_title), a6)).a(String.format(this.am.getString(R.string.refund_msg), Integer.valueOf(hVar.h), a6)).a(this.am.getDrawable(R.drawable.icon_pearlcoin)).a(this.am.getString(R.string.refund_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.36
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.b(hVar);
                            GameMainMenuActivity.this.aW.remove(0);
                            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Refund Button Clicked: Entity=%s", hVar.g));
                            FishingCatchState a7 = GameMainMenuActivity.this.aK.v().a(hVar.g);
                            int f = a7.f() * hVar.h;
                            if (a7.c() == FishingRodState.FISH) {
                                GameMainMenuActivity.playerData.unlockFish(a7.b(), null);
                                GameMainMenuActivity.playerData.addFishToInventory(a7.b(), f);
                            } else if (a7.c() == FishingRodState.BAIT) {
                                GameMainMenuActivity.playerData.addBaitToInventory(a7.b(), f);
                            } else if (a7.c() == FishingRodState.PEARL) {
                                com.bionicpanda.aquapets.utilities.LogUtil.c("PEARL!");
                                GameMainMenuActivity.playerData.pearls += f;
                                GameMainMenuActivity.this.j(f);
                            } else if (a7.c() == FishingRodState.COIN) {
                                com.bionicpanda.aquapets.utilities.LogUtil.c("COIN!");
                                GameMainMenuActivity.playerData.coins += f;
                                GameMainMenuActivity.this.i(f);
                            }
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.bd = GameMainMenuActivity.this.aW.size() > 0;
                            GameMainMenuActivity.this.ay();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" REFUND CLICKED ", new Object[0]);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 29:
                    int giftSkipCount = 0;
                   FishingIconResolver giftCatalog = ((BPApplication) getApplication()).v();
                    com.bionicpanda.aquapets.servercommunication.GiftEvent hVar2 = (com.bionicpanda.aquapets.servercommunication.GiftEvent) this.aX.get(0);
                    do {
                        if (hVar2 != null) {
                            this.aX.add(hVar2);
                            this.aX.remove(0);
                        }
                        hVar2 = (com.bionicpanda.aquapets.servercommunication.GiftEvent) this.aX.get(0);
                        if (giftCatalog.a(hVar2.g) == null) {
                            giftSkipCount++;
                        }
                        a3 = giftCatalog.a(hVar2.g);
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Gift[%s]: %s", hVar2.g, a3));
                        if (a3 != null) {
                            final com.bionicpanda.aquapets.servercommunication.GiftEvent giftEvent = hVar2;
                            final FishingCatchState giftIcon = a3;
                            cVar.b(4).b(String.format(this.am.getString(R.string.gift_title), giftEvent.g)).a(String.format(this.am.getString(R.string.gift_msg), giftEvent.e)).a(this.am.getDrawable(giftIcon.e())).c(String.format(this.am.getString(R.string.thankyou_note_default), giftEvent.e), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.39
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                }
                            }).a(this.am.getString(R.string.thankyou_note_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.38
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                    FishingCatchState a7 = GameMainMenuActivity.this.aK.v().a(giftEvent.g);
                                    GameMainMenuActivity.this.a(a7, a7.f() * giftEvent.h);
                                    ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                                    GameMainMenuActivity.this.b(giftEvent);
                                    dialogInterface.dismiss();
                                    GameMainMenuActivity.this.aX.remove(0);
                                    GameMainMenuActivity.this.bc = GameMainMenuActivity.this.aX.size() > 0;
                                    GameMainMenuActivity.this.ay();
                                }
                            }).b(this.am.getString(R.string.accept_gift_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.37
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                    FishingCatchState a7 = GameMainMenuActivity.this.aK.v().a(giftEvent.g);
                                    GameMainMenuActivity.this.a(a7, a7.f() * giftEvent.h);
                                    ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                                    GameMainMenuActivity.this.b(giftEvent);
                                    dialogInterface.dismiss();
                                    GameMainMenuActivity.this.aX.remove(0);
                                    GameMainMenuActivity.this.bc = GameMainMenuActivity.this.aX.size() > 0;
                                    GameMainMenuActivity.this.ay();
                                }
                            });
                        } else {
                            this.bc = false;
                            cVar.b(this.am.getString(R.string.mainmenu_missinggift_title)).a(this.am.getDrawable(R.drawable.icon_popup_gift)).a(this.am.getString(R.string.mainmenu_missinggift_text)).a(this.am.getString(R.string.button_update), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.40
                                @Override // android.content.DialogInterface.OnClickListener
                                public void onClick(DialogInterface dialogInterface, int i3) {
                                    GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://market.android.com/details?id=com.bionicpanda.aquapets")));
                                    dialogInterface.dismiss();
                                    GameMainMenuActivity.this.finish();
                                }
                            });
                        }
                        a2 = cVar.a();
                        break;
                    } while (giftSkipCount < this.aX.size());
                    a3 = giftCatalog.a(hVar2.g);
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Gift[%s]: %s", hVar2.g, a3));
                    if (a3 == null) {
                    }
                    a2 = cVar.a();
                case PlayerData.ENERGY_START /* 30 */:
                    cVar.b(this.am.getString(R.string.mainmenu_pendinggift_title)).a(this.am.getDrawable(R.drawable.icon_sendgift)).a(this.am.getString(R.string.mainmenu_pendinggift_text)).a(this.am.getString(R.string.button_ok), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.43
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.startActivity(new Intent(GameMainMenuActivity.this.getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.b(GameMainMenuActivity.this.aY);
                            GameMainMenuActivity.this.aY = null;
                            GameMainMenuActivity.this.ay();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 32:
                    cVar.b(this.am.getString(R.string.bpapi_server_unavailable_title)).a(this.am.getString(R.string.bpapi_failure_server_not_available)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                    a2 = cVar.a();
                    break;
                case 33:
                    cVar.b(this.am.getString(R.string.fblike_title)).a(this.am.getString(R.string.fblike_msg)).a(this.am.getDrawable(R.drawable.icon_contact_facebook)).a(this.am.getString(R.string.fblike_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.35
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.playerData.askForFBLike = 2;
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(GameMainMenuActivity.this.am.getString(R.string.facebook_URL))));
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" RATE CLICKED ", new Object[0]);
                        }
                    }).b(this.am.getString(R.string.later_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.33
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.playerData.askForFBLike = 3;
                            dialogInterface.dismiss();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 34:
                    final com.bionicpanda.aquapets.servercommunication.MessageEvent dVar = (com.bionicpanda.aquapets.servercommunication.MessageEvent) this.aZ.get(0);
                    cVar.b(this.am.getString(R.string.new_message_title)).a(this.am.getString(R.string.new_message_body)).a(this.am.getDrawable(R.drawable.icon_message_board)).a(this.am.getString(R.string.new_message_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.44
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.b(dVar);
                            while (GameMainMenuActivity.this.aZ.size() > 0) {
                                GameMainMenuActivity.this.aZ.remove(0);
                            }
                            GameMainMenuActivity.this.aZ.clear();
                            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Message Button Clicked", new Object[0]));
                            ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.be = false;
                            GameMainMenuActivity.this.ay();
                            com.bionicpanda.aquapets.utilities.LogUtil.a(" REFUND CLICKED ", new Object[0]);
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 35:
                    com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar4 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                    cVar4.b(this.am.getString(R.string.reward_success)).a(String.format(this.am.getString(R.string.reward_received_amount), this.aL)).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                    a2 = cVar4.a();
                    break;
                case 36:
                    com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar5 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                    cVar5.b(this.am.getString(R.string.quit_title)).a(this.am.getString(R.string.quit_message)).a(this.am.getDrawable(R.drawable.icon_character_crying)).a("YES", new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.46
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            nGage.getInstance().onDestroy();
                            GameMainMenuActivity.this.finish();
                        }
                    }).a((Boolean) true);
                    a2 = cVar5.a();
                    break;
                case 37:
                    cVar.b(this.am.getString(R.string.category_unlocked_title)).a(String.format(this.am.getString(R.string.category_unlock_text), BPApplication.pendingCategoryAchievement.c, Integer.valueOf(BPApplication.pendingCategoryAchievement.g), BPApplication.pendingCategoryAchievement.f)).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.pendingCategoryAchievement.b, "drawable", getPackageName())));
                    a2 = cVar.a();
                    break;
                case 99:
                    cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.14
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            TutorialTipState.d();
                            boolean unused = GameMainMenuActivity.bx = true;
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.playSoundEffect(5);
                        }
                    }).b(this.am.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.13
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            TutorialTipState.e();
                            boolean unused = GameMainMenuActivity.bx = true;
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.playSoundEffect(6);
                        }
                    });
                    a2 = cVar.a();
                    break;
                default:
                    com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("WARNING: Dialog of type '%d' could not be created!", Integer.valueOf(i)), new Object[0]);
                    a2 = null;
                    break;
            }
            if (a2 != null) {
                a2.setCancelable(true);
                a2.setCanceledOnTouchOutside(true);
                a2.setOnDismissListener(this);
                a2.setOnCancelListener(this);
                return a2;
            }
            return a2;
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.b(e);
            if (i == 1 || i == 2 || i == 21) {
                j();
            }
            return null;
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("ON ACTIVITY RESULT! returning value = " + aN, new Object[0]);
        super.onActivityResult(i, i2, intent);
        if (aN) {
            this.aM.a(i, i2, intent);
        }
    }

    public void k() {
        this.ar.post(new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.47
            @Override // java.lang.Runnable
            public void run() {
                GameMainMenuActivity.this.aM();
            }
        });
        if (this.aM.c()) {
            if (playerData.bragAlbumID == null || com.bionicpanda.aquapets.utilities.StringUtil.a(playerData.bragAlbumID)) {
                this.aM.a(this.am.getString(R.string.ap_catch_album_name), new BragAlbumFacebookCallback(this));
                return;
            } else {
                aK();
                return;
            }
        }
        aN = true;
        this.aM.a();
    }

    public Bitmap a(Resources resources, int i) {
        Bitmap copy = BitmapFactory.decodeResource(resources, R.drawable.icon_blue_shop_square).copy(Bitmap.Config.ARGB_8888, true);
        Bitmap copy2 = BitmapFactory.decodeResource(resources, i).copy(Bitmap.Config.ARGB_8888, true);
        Bitmap createBitmap = Bitmap.createBitmap(copy.getWidth(), copy.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(copy, new Matrix(), null);
        canvas.drawBitmap(copy2, (copy.getWidth() - copy2.getWidth()) / 2, (copy.getHeight() - copy2.getHeight()) / 2, (Paint) null);
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aK() {
        this.ar.post(new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.48
            @Override // java.lang.Runnable
            public void run() {
                GameMainMenuActivity.this.aM();
            }
        });
        Bitmap a2 = a(this.am, this.am.getIdentifier(this.aO.iconName, "drawable", getPackageName()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        this.T = byteArrayOutputStream.toByteArray();
        this.aM.a(String.format(this.am.getString(R.string.brag_facebook_upload_message), this.aO.name, "http://bit.ly/ICWv9q"), this.T, playerData.bragAlbumID, new BragPostFacebookCallback(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aL() {
        this.gameBar.setText(this.am.getString(R.string.twitter_uploading_message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM() {
        this.gameBar.setText(this.am.getString(R.string.fb_uploading_message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aN() {
        new Thread() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.55
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String twitterToken = GameMainMenuActivity.playerData.getTwitterToken();
                String twitterTokenSecret = GameMainMenuActivity.playerData.getTwitterTokenSecret();
                com.bionicpanda.aquapets.utilities.LogUtil.a("TOKEN, SECRET: " + twitterToken + "," + twitterTokenSecret, new Object[0]);
                boolean verified = false;
                if (twitterToken != null && twitterTokenSecret != null && !twitterToken.equals("null") && !twitterTokenSecret.equals("null")) {
                    try {
                        AccessToken accessToken = new AccessToken(twitterToken, twitterTokenSecret);
                        Twitter twitter = new TwitterFactory().getInstance();
                        twitter.setOAuthConsumer("SkHu6LESTetaqdVv7MoZ9w", "ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao");
                        twitter.setOAuthAccessToken(accessToken);
                        twitter.getAccountSettings();
                        verified = true;
                    } catch (TwitterException e) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("TWITTER ERROR: " + e);
                    }
                }
                if (verified) {
                    GameMainMenuActivity.this.aO();
                    return;
                }
                com.bionicpanda.aquapets.utilities.LogUtil.a("GOT HERE! TWITTER AUTH FAIL TRY TO START ACTIVITY", new Object[0]);
                GameMainMenuActivity.pendingRodPurchase = false;
                GameMainMenuActivity.Q = true;
                Intent intent = new Intent(GameMainMenuActivity.this.getApplicationContext(), (Class<?>) PrepareTwitterOAuthActivity.class);
                intent.putExtra(PrepareTwitterOAuthActivity.f162a, PrepareTwitterOAuthActivity.b);
                GameMainMenuActivity.this.startActivity(intent.addFlags(65536));
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aO() {
        Bitmap a2 = a(this.am, this.am.getIdentifier(this.aO.iconName, "drawable", getPackageName()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        this.T = byteArrayOutputStream.toByteArray();
        new Thread() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.57
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                GameMainMenuActivity.this.ar.post(new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.57.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GameMainMenuActivity.this.aL();
                    }
                });
                ConfigurationBuilder configurationBuilder = new ConfigurationBuilder();
                configurationBuilder.setOAuthConsumerKey("SkHu6LESTetaqdVv7MoZ9w").setOAuthConsumerSecret("ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao").setOAuthAccessToken(GameMainMenuActivity.playerData.getTwitterToken()).setOAuthAccessTokenSecret(GameMainMenuActivity.playerData.getTwitterTokenSecret()).setMediaProvider(MediaProvider.TWITPIC.name()).setMediaProviderAPIKey("cb5cc197d749c6d25d14b729ac9d4fed");
                Configuration build = configurationBuilder.build();
                ImageUpload imageUploadFactory = new ImageUploadFactory(build).getInstance(MediaProvider.TWITPIC);
                try {
                    new TwitterFactory(build).getInstance().updateStatus(String.format(GameMainMenuActivity.this.am.getString(R.string.brag_twitter_upload_message), imageUploadFactory.upload("lala", new ByteArrayInputStream(GameMainMenuActivity.this.T), String.format(GameMainMenuActivity.this.am.getString(R.string.brag_twitpic_upload_message), GameMainMenuActivity.this.aO.name, "http://bit.ly/Ho7VN3")), "http://bit.ly/Ho7VN3"));
                    GameMainMenuActivity.this.ar.post(GameMainMenuActivity.this.ad);
                } catch (Exception e) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Verification Return from Twitter (with saved access token) FAIL: " + e.toString(), new Object[0]);
                    GameMainMenuActivity.this.ar.post(GameMainMenuActivity.this.ae);
                }
            }
        }.start();
    }

    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onPrepareDialog(int i, Dialog dialog) {
        FishingCatchState a2;
        String str;
        int i2;
        String format;
        switch (i) {
            case 2:
                com.bionicpanda.aquapets.game.FishDefinition caughtFish = ensureCaughtFish();
                if (caughtFish == null) {
                    break;
                }
                boolean z = playerData.getTankContentsSize() + caughtFish.displaySize <= playerData.maxTank;
                String string = this.am.getString(R.string.mainmenu_catch_common_title);
                if (caughtFish.rarity.equalsIgnoreCase("common")) {
                    string = this.am.getString(R.string.mainmenu_catch_common_title);
                    str = this.am.getString(R.string.mainmenu_catch_common_label);
                    i2 = -1;
                } else if (caughtFish.rarity.equalsIgnoreCase("uncommon")) {
                    string = this.am.getString(R.string.mainmenu_catch_uncommon_title);
                    str = this.am.getString(R.string.mainmenu_catch_uncommon_label);
                    i2 = -4925277;
                } else if (caughtFish.rarity.equalsIgnoreCase("rare")) {
                    string = this.am.getString(R.string.mainmenu_catch_rare_title);
                    str = this.am.getString(R.string.mainmenu_catch_rare_label);
                    i2 = -9475921;
                } else if (!caughtFish.rarity.equalsIgnoreCase("legendary")) {
                    str = PlayerData.csf;
                    i2 = -1;
                } else {
                    string = this.am.getString(R.string.mainmenu_catch_legendary_title);
                    str = this.am.getString(R.string.mainmenu_catch_legendary_label);
                    i2 = -1391804;
                }
                if (playerData.getFishCaught(caughtFish.id) > 0) {
                    format = String.format(this.am.getString(R.string.mainmenu_fishcaught_count), str, Integer.valueOf(playerData.getFishCaught(caughtFish.id) + 1));
                } else {
                    format = String.format(this.am.getString(R.string.mainmenu_fishcaught_first), str);
                }
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(string);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(Boolean.valueOf(caughtFish.isNew));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(i2);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(caughtFish.name);
                com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar = (com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog;
                Object[] objArr = new Object[2];
                objArr[0] = format;
                objArr[1] = z ? this.am.getString(R.string.mainmenu_fishcaught_hasspace) : this.am.getString(R.string.mainmenu_fishcaught_nospace);
                bVar.c(String.format("%s\n%s", objArr));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(resolveFishCatchDrawable(caughtFish));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(((WindowManager) getSystemService("window")).getDefaultDisplay().getWidth() >> 2);
                if (!z && playerData.needRunOneTimeTutorial(2)) {
                    aG = true;
                    break;
                }
                break;
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.achievement_goal_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.achievement_goal_text), BPApplication.pendingPlayerAchievement.c, Integer.valueOf(BPApplication.pendingPlayerAchievement.e), BPApplication.pendingPlayerAchievement.f));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.pendingPlayerAchievement.b, "drawable", getPackageName())));
                break;
            case 4:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.mainmenu_levelup_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.mainmenu_levelup_text), Integer.valueOf(playerData.level + 1)));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_level_star));
                break;
            case 5:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.mainmenu_nobait_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.mainmenu_nobait_defaultbait_text), BPApplication.b.c, ((BPApplication) getApplication()).q().a(PlayerData.DEFAULT_BAIT).c));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.b.b, "drawable", getPackageName())));
                bw = true;
                break;
            case 7:
            case 31:
            case 32:
                break;
            case 9:
                DailyTipDefinition a3 = ((BPApplication) getApplication()).getDailyTipCatalog().getRandomTip();
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(a3.c);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(a3.d);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(a3.b, "drawable", getPackageName())));
                break;
            case 10:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.mainmenu_happyfish_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.mainmenu_happyfish_text));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.notification_food_icon_big));
                break;
            case 11:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.mainmenu_tapjoyreceived_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.mainmenu_tapjoyreceived_text), Integer.valueOf(bf)));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.notification_pearl_icon));
                j(bf);
                break;
            case 12:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.out_of_energy_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.out_of_energy_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 13:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.luck_bonus_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.luck_bonus_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_luck));
                break;
            case 14:
                by = true;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.mainmenu_nopearls_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.mainmenu_nopearls_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 15:
                this.ba = false;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(((com.bionicpanda.aquapets.servercommunication.NewsEvent) this.aU.get(0)).e);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(((com.bionicpanda.aquapets.servercommunication.NewsEvent) this.aU.get(0)).f);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(true);
                if (this.aU.size() > 1) {
                    ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.58
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            GameMainMenuActivity.this.ba = true;
                            GameMainMenuActivity.this.playSoundEffect(5);
                            GameMainMenuActivity.this.b((com.bionicpanda.aquapets.servercommunication.ServerEvent) GameMainMenuActivity.this.aU.get(0));
                            dialogInterface.dismiss();
                            GameMainMenuActivity.this.ay();
                        }
                    });
                    break;
                } else {
                    ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b((String) null, (DialogInterface.OnClickListener) null);
                    break;
                }
            case 17:
                this.bb = false;
                com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar2 = (com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog;
                final com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) this.aV.get(0);
                int identifier = this.am.getIdentifier(cVar.e.c(), "drawable", getPackageName());
                if (identifier == 0) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("COULD NOT FIND USER ICON '%s', DEFAULTING TO QUESTION MARK", cVar.e.c()), new Object[0]);
                    identifier = R.drawable.fish_icon_silhouette;
                }
                bVar2.a(this.am.getDrawable(identifier));
                bVar2.c(String.format("%s\n%s%s", cVar.e.a(), this.am.getString(R.string.friendrequest_level), cVar.e.b()));
                bVar2.a(true);
                bVar2.b(this.am.getString(R.string.friendrequest_accept), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.59
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        GameMainMenuActivity.this.playSoundEffect(5);
                        com.bionicpanda.aquapets.servercommunication.ApiClient.e(GameMainMenuActivity.this.aK, GameMainMenuActivity.this, cVar.f331a);
                        if (GameMainMenuActivity.playerData.level < 998) {
                            GameMainMenuActivity.this.maxLevelText.setVisibility(4);
                        }
                        cVar.f = true;
                        BPApplication.b().addClaimableToRegistry(cVar);
                        dialogInterface.dismiss();
                        GameMainMenuActivity.this.aV.remove(0);
                        GameMainMenuActivity.this.ay();
                    }
                });
                bVar2.a(this.am.getString(R.string.friendrequest_ignore), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.60
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        GameMainMenuActivity.this.playSoundEffect(5);
                        GameMainMenuActivity.this.b(cVar);
                        dialogInterface.dismiss();
                        GameMainMenuActivity.this.aV.remove(0);
                        GameMainMenuActivity.this.ay();
                    }
                });
                break;
            case 18:
                this.bb = false;
                com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar3 = (com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog;
                final com.bionicpanda.aquapets.servercommunication.FriendRequestEvent cVar2 = (com.bionicpanda.aquapets.servercommunication.FriendRequestEvent) this.aV.get(0);
                int identifier2 = this.am.getIdentifier(cVar2.e.c(), "drawable", getPackageName());
                if (identifier2 == 0) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("COULD NOT FIND USER ICON '%s', DEFAULTING TO QUESTION MARK", cVar2.e.c()), new Object[0]);
                    identifier2 = R.drawable.fish_icon_silhouette;
                }
                bVar3.a(this.am.getDrawable(identifier2));
                bVar3.c(String.format(this.am.getString(R.string.friendrequest_accepted_text), cVar2.e.a()));
                bVar3.a(false);
                bVar3.b(this.am.getString(R.string.button_ok), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.61
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        GameMainMenuActivity.this.bb = true;
                        GameMainMenuActivity.this.playSoundEffect(5);
                        GameMainMenuActivity.this.b(cVar2);
                        dialogInterface.dismiss();
                        GameMainMenuActivity.this.aV.remove(0);
                        GameMainMenuActivity.this.ay();
                        GameMainMenuActivity.this.aK.k();
                    }
                });
                break;
            case 21:
                com.bionicpanda.aquapets.game.FishDefinition bragFish = ensureCaughtFish();
                if (bragFish == null) {
                    break;
                }
                boolean z2 = playerData.getTankContentsSize() + bragFish.displaySize <= playerData.maxTank;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format("You've caught a %s %s", bragFish.rarity, bragFish.name));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(Boolean.valueOf(bragFish.isNew));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(bragFish.description);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(resolveFishCatchDrawable(bragFish));
                if (!z2 && playerData.needRunOneTimeTutorial(2)) {
                    aG = true;
                    break;
                }
                break;
            case 28:
                final com.bionicpanda.aquapets.servercommunication.GiftEvent hVar = (com.bionicpanda.aquapets.servercommunication.GiftEvent) this.aW.get(0);
                String a4 = this.aK.v().a(hVar.g).a(this.aK);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.am.getString(R.string.refund_title), a4));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.refund_msg), Integer.valueOf(hVar.h), a4));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.refund_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.66
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        GameMainMenuActivity.this.b(hVar);
                        GameMainMenuActivity.this.aW.remove(0);
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Refund Button Clicked: Entity=%s", hVar.g));
                        FishingCatchState a5 = GameMainMenuActivity.this.aK.v().a(hVar.g);
                        int f = a5.f() * hVar.h;
                        if (a5.c() == FishingRodState.FISH) {
                            GameMainMenuActivity.playerData.unlockFish(a5.b(), null);
                            GameMainMenuActivity.playerData.addFishToInventory(a5.b(), f);
                        } else if (a5.c() == FishingRodState.BAIT) {
                            GameMainMenuActivity.playerData.addBaitToInventory(a5.b(), f);
                        } else if (a5.c() == FishingRodState.PEARL) {
                            com.bionicpanda.aquapets.utilities.LogUtil.c("PEARL!");
                            GameMainMenuActivity.playerData.pearls += f;
                            GameMainMenuActivity.this.j(f);
                        } else if (a5.c() == FishingRodState.COIN) {
                            com.bionicpanda.aquapets.utilities.LogUtil.c("COIN!");
                            GameMainMenuActivity.playerData.coins += f;
                            GameMainMenuActivity.this.i(f);
                        }
                        ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                        dialogInterface.dismiss();
                        GameMainMenuActivity.this.bd = GameMainMenuActivity.this.aW.size() > 0;
                        GameMainMenuActivity.this.ay();
                    }
                });
                break;
            case 29:
                final com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar4 = (com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog;
               FishingIconResolver giftCatalog = ((BPApplication) getApplication()).v();
                com.bionicpanda.aquapets.servercommunication.GiftEvent hVar2 = (com.bionicpanda.aquapets.servercommunication.GiftEvent) this.aX.get(0);
                int i3 = 0;
                do {
                    if (hVar2 != null) {
                        this.aX.add(hVar2);
                        this.aX.remove(0);
                    }
                    hVar2 = (com.bionicpanda.aquapets.servercommunication.GiftEvent) this.aX.get(0);
                    if (giftCatalog.a(hVar2.g) == null) {
                        i3++;
                    }
                    a2 = giftCatalog.a(hVar2.g);
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Gift[%s]: %s", hVar2.g, a2));
                    if (a2 != null) {
                        final com.bionicpanda.aquapets.servercommunication.GiftEvent giftEvent = hVar2;
                        final FishingCatchState giftIcon = a2;
                        bVar4.setTitle(this.am.getString(R.string.gift_title));
                        bVar4.c(String.format(this.am.getString(R.string.gift_msg), giftEvent.e));
                        bVar4.a(this.am.getDrawable(giftIcon.e()));
                        bVar4.c(String.format(this.am.getString(R.string.thankyou_note_default), giftEvent.e), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.62
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i4) {
                            }
                        });
                        bVar4.b(this.am.getString(R.string.thankyou_note_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.63
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i4) {
                                FishingCatchState a5 = GameMainMenuActivity.this.aK.v().a(giftEvent.g);
                                GameMainMenuActivity.this.a(a5, a5.f() * giftEvent.h);
                                ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                                GameMainMenuActivity.this.b(giftEvent);
                                dialogInterface.dismiss();
                                GameMainMenuActivity.this.aX.remove(0);
                                com.bionicpanda.aquapets.servercommunication.ApiClient.a(GameMainMenuActivity.this.aK, GameMainMenuActivity.this, giftEvent.e, bVar4.a());
                                GameMainMenuActivity.this.bc = GameMainMenuActivity.this.aX.size() > 0;
                                GameMainMenuActivity.this.ay();
                            }
                        });
                        bVar4.a(this.am.getString(R.string.accept_gift_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.64
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i4) {
                                FishingCatchState a5 = GameMainMenuActivity.this.aK.v().a(giftEvent.g);
                                GameMainMenuActivity.this.a(a5, a5.f() * giftEvent.h);
                                ((BPApplication) GameMainMenuActivity.this.getApplication()).b(GameMainMenuActivity.playerData);
                                GameMainMenuActivity.this.b(giftEvent);
                                dialogInterface.dismiss();
                                GameMainMenuActivity.this.aX.remove(0);
                                GameMainMenuActivity.this.bc = GameMainMenuActivity.this.aX.size() > 0;
                                GameMainMenuActivity.this.ay();
                            }
                        });
                        break;
                    } else {
                        this.bc = false;
                        bVar4.setTitle(this.am.getString(R.string.mainmenu_missinggift_title));
                        bVar4.c(this.am.getString(R.string.mainmenu_missinggift_text));
                        bVar4.a(this.am.getDrawable(R.drawable.icon_popup_gift));
                        bVar4.b(this.am.getString(R.string.button_update), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.65
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i4) {
                                GameMainMenuActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://market.android.com/details?id=com.bionicpanda.aquapets")));
                                dialogInterface.dismiss();
                                GameMainMenuActivity.this.finish();
                            }
                        });
                        break;
                    }
                } while (i3 < this.aX.size());
                a2 = giftCatalog.a(hVar2.g);
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Gift[%s]: %s", hVar2.g, a2));
                if (a2 == null) {
                }
            case 34:
                final com.bionicpanda.aquapets.servercommunication.MessageEvent dVar = (com.bionicpanda.aquapets.servercommunication.MessageEvent) this.aZ.get(0);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.new_message_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.new_message_body));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_message_board));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.new_message_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.68
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i4) {
                        GameMainMenuActivity.this.b(dVar);
                        while (GameMainMenuActivity.this.aZ.size() > 0) {
                            GameMainMenuActivity.this.aZ.remove(0);
                        }
                        GameMainMenuActivity.this.aZ.clear();
                        Intent intent = new Intent(GameMainMenuActivity.this.getApplicationContext(), (Class<?>) TankWallActivity.class);
                        intent.addFlags(536870912);
                        intent.putExtra("isSelf", true);
                        intent.putExtra("isFriend", false);
                        intent.putExtra("owner", com.bionicpanda.aquapets.servercommunication.SessionState.d());
                        GameMainMenuActivity.this.startActivity(intent.addFlags(65536));
                        dialogInterface.dismiss();
                        GameMainMenuActivity.this.be = false;
                        GameMainMenuActivity.this.ay();
                    }
                });
                break;
            case 35:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.reward_success));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.reward_received_amount), this.aL));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_pearlcoin));
                break;
            case 36:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.quit_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.quit_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 37:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.category_unlocked_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.category_unlock_text), BPApplication.pendingCategoryAchievement.c, Integer.valueOf(BPApplication.pendingCategoryAchievement.g), BPApplication.pendingCategoryAchievement.f));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(BPApplication.pendingCategoryAchievement.b, "drawable", getPackageName())));
                break;
            case 99:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(TutorialTipState.a());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(TutorialTipState.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
                break;
            default:
                dialog = null;
                break;
        }
        if (dialog != null) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(this);
            dialog.setOnCancelListener(this);
        }
    }

    private void playSoundEffect(int soundId) {
        super.ar.a(soundId);
    }

    private void aP() {
        com.bionicpanda.aquapets.utilities.LogUtil.b("SAVE GAME DISCREPENCY DETECTED, TRACKING A SAVE GAME SIGNATURE MISMATCH");
    }

    public static void l() {
        aA = true;
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.aB = false;
        this.aC = false;
        this.aD = false;
        this.aE = false;
        if (ao.booleanValue()) {
            i();
        }
        if (this.ar != null) {
            this.ar.removeCallbacks(this.bp);
            this.ar.removeCallbacks(this.bq);
            this.ar.removeCallbacks(this.bm);
            this.ar.removeCallbacks(this.bn);
            this.ar.removeCallbacks(this.bo);
        }
        if (this.P) {
            b();
        }
        if (this.notificationContainer != null) {
            this.notificationContainer.removeAllViews();
            this.notificationContainer.clearDisappearingChildren();
        }
        if (BPApplication.h) {
            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), null, playerData.toJson(), com.bionicpanda.aquapets.servercommunication.SessionState.a(), playerData.level, com.bionicpanda.aquapets.servercommunication.SessionState.e(), playerData.getDefaultTankJson());
        }
        this.mainBaitTimer.setVisibility(4);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("main menu pause - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = null;
        ((BPApplication) getApplication()).b(playerData);
        com.bionicpanda.aquapets.utilities.LogUtil.b("SAVING ON PAUSE");
        if (this.ar != null) {
            this.ar.removeCallbacks(this.bp);
            this.ar.removeCallbacks(this.bq);
            this.ar.removeCallbacks(this.bm);
            this.ar.removeCallbacks(this.bn);
            this.ar.removeCallbacks(this.bo);
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("main menu stop - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bionicpanda.aquapets.utilities.LogUtil.b("SAVING ON PAUSE");
        if (this.ar != null) {
            this.ar.removeCallbacks(this.bp);
            this.ar.removeCallbacks(this.bq);
            this.ar.removeCallbacks(this.bm);
            this.ar.removeCallbacks(this.bn);
            this.ar.removeCallbacks(this.bo);
        }
        a(this.mainMenuLayout);
        System.gc();
        System.runFinalization();
        System.gc();
    }

    private void a(View view) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("UNBINDING DRAWABLE MAIN");
        try {
            if (view.getBackground() != null) {
                view.getBackground().setCallback(null);
            }
            if ((view instanceof ImageView) && ((ImageView) view).getDrawable() != null) {
                ((ImageView) view).getDrawable().setCallback(null);
            }
            if ((view instanceof ViewGroup) && !(view instanceof AdapterView)) {
                for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                    a(((ViewGroup) view).getChildAt(i));
                }
                ((ViewGroup) view).removeAllViews();
            }
        } catch (Exception e) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("UNBIND FAILED" + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FishingCatchState fishingCatchState, int i) {
        if (fishingCatchState.c() == FishingRodState.FISH) {
            playerData.unlockFish(fishingCatchState.b(), null);
            playerData.addFishToInventory(fishingCatchState.b(), i);
            return;
        }
        if (fishingCatchState.c() == FishingRodState.BAIT) {
            playerData.addBaitToInventory(fishingCatchState.b(), i);
            return;
        }
        if (fishingCatchState.c() == FishingRodState.PEARL) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("PEARL!");
            playerData.pearls += i;
            j(i);
            return;
        }
        if (fishingCatchState.c() == FishingRodState.COIN) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("COIN!");
            playerData.coins += i;
            i(i);
        }
    }

    @Override // com.tinidream.ngage.nGageListener
    public void nGageReward(int i) {
        if (i > 0) {
            playerData.pearls += i;
            this.aL = PlayerData.csf + i;
            ((BPApplication) getApplication()).b(playerData);
            runOnUiThread(new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.69
                @Override // java.lang.Runnable
                public void run() {
                    GameMainMenuActivity.this.pearlText.setText(PlayerData.csf + GameMainMenuActivity.playerData.pearls);
                    GameMainMenuActivity.this.f(35);
                }
            });
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        f(36);
    }
}

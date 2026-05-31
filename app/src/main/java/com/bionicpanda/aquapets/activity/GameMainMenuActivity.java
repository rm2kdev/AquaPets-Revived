package com.bionicpanda.aquapets.activity;

import android.app.AlertDialog;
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
import android.text.format.Time;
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
import com.bionicpanda.aquapets.game.af;
import com.bionicpanda.aquapets.game.ag;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.NotificationService;
import com.bionicpanda.aquapets.utilities.at;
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
import twitter4j.TwitterFactory;
import twitter4j.conf.Configuration;
import twitter4j.conf.ConfigurationBuilder;
import twitter4j.internal.http.HttpResponseCode;
import twitter4j.media.ImageUpload;
import twitter4j.media.ImageUploadFactory;
import twitter4j.media.MediaProvider;

/* loaded from: classes.dex */
public class GameMainMenuActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, Animation.AnimationListener, com.bionicpanda.aquapets.servercommunication.ServerEventListener, nGageListener {
    public static boolean Q;
    public static boolean R;
    public static boolean S;
    private static Time aJ;
    private static boolean aN;
    private static boolean aQ;
    private static Random as;
    private static int bf;
    View A;
    ImageView B;
    com.bionicpanda.aquapets.a.b C;
    TextView D;
    ProgressBar E;
    ProgressBar F;
    TextView G;
    TextView H;
    TextView I;
    TextView J;
    ImageView K;
    ImageView L;
    com.bionicpanda.aquapets.a.b M;
    Messenger O;
    boolean P;
    byte[] T;
    boolean U;
    AlphaAnimation X;
    AlphaAnimation Y;
    AlphaAnimation Z;

    /* renamed from: a, reason: collision with root package name */
    RelativeLayout f74a;
    private BPApplication aK;
    private com.bionicpanda.aquapets.utilities.o aM;
    private com.bionicpanda.aquapets.game.FishDefinition aO;
    private String aP;
    private ConcurrentHashMap<String, com.bionicpanda.aquapets.servercommunication.ServerEvent> aR;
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
    private ImageView ap;
    private com.bionicpanda.aquapets.a.a[] aq;
    private Handler ar;
    private Vibrator at;
    RelativeLayout b;
    private n bh;
    private p bi;
    private int br;
    private int bu;
    private int bv;
    RelativeLayout c;
    RelativeLayout d;
    RelativeLayout e;
    RelativeLayout f;
    LinearLayout g;
    LinearLayout h;
    ImageView i;
    ImageView j;
    ImageView k;
    ImageView l;
    ImageView m;
    ImageView n;
    ImageView o;
    ImageView p;
    ProgressBar q;
    TextProgressBar r;
    TextView s;
    TextView t;
    TextView u;
    TextView v;
    TextView w;
    TextView x;
    View y;
    View z;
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
                if (GameMainMenuActivity.this.aK.e() || GameMainMenuActivity.al.showNotificationsAtStartup) {
                    com.bionicpanda.aquapets.servercommunication.ApiClient.g(GameMainMenuActivity.this.aK, GameMainMenuActivity.this, GameMainMenuActivity.al.getUUID());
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
                    GameMainMenuActivity.al.showNotificationsAtStartup = false;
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
                GameMainMenuActivity.al.addBaitToInventory(PlayerData.DEFAULT_BAIT, 1);
                GameMainMenuActivity.al.lastBaitAwarded = System.currentTimeMillis();
                GameMainMenuActivity.b(HttpResponseCode.MULTIPLE_CHOICES);
                if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT)) {
                    GameMainMenuActivity.this.v.setText(PlayerData.csf + GameMainMenuActivity.al.getBaitQuantity(BPApplication.b.f289a));
                    if (GameMainMenuActivity.al.getBaitQuantity(BPApplication.b.f289a) >= 10) {
                        GameMainMenuActivity.this.x.setVisibility(4);
                        return;
                    }
                }
            }
            GameMainMenuActivity.this.x.setText(String.format(GameMainMenuActivity.this.am.getString(R.string.mainmenu_baittimer), Integer.valueOf(4 - (GameMainMenuActivity.bj / 60)), Integer.valueOf(59 - (GameMainMenuActivity.bj % 60))));
            GameMainMenuActivity.this.ar.postDelayed(this, 1000L);
        }
    };
    private final Runnable bn = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.5
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.w();
            if (GameMainMenuActivity.bk >= 300) {
                GameMainMenuActivity.al.addEnergy(1);
                GameMainMenuActivity.al.lastEnergyAwarded = System.currentTimeMillis();
                GameMainMenuActivity.this.G.setText(GameMainMenuActivity.al.energy + "/" + GameMainMenuActivity.al.maxEnergy());
                GameMainMenuActivity.this.E.setProgress(GameMainMenuActivity.al.energy);
                GameMainMenuActivity.c(HttpResponseCode.MULTIPLE_CHOICES);
                if (GameMainMenuActivity.al.energyIsMax()) {
                    GameMainMenuActivity.this.H.setVisibility(4);
                    return;
                }
            }
            GameMainMenuActivity.this.H.setText(String.format(GameMainMenuActivity.this.am.getString(R.string.mainmenu_energytimer), Integer.valueOf(4 - (GameMainMenuActivity.bk / 60)), Integer.valueOf(59 - (GameMainMenuActivity.bk % 60))));
            GameMainMenuActivity.this.ar.postDelayed(this, 1000L);
        }
    };
    private final Runnable bo = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.6
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.E();
            if (GameMainMenuActivity.bl <= 0 || GameMainMenuActivity.al.luckyCastsLeft < 0) {
                GameMainMenuActivity.this.J.setVisibility(4);
                GameMainMenuActivity.this.I.setVisibility(4);
                int unused = GameMainMenuActivity.bl = 0;
                GameMainMenuActivity.al.luckyCastsLeft = 0;
                GameMainMenuActivity.this.K.setBackgroundDrawable(GameMainMenuActivity.this.am.getDrawable(R.drawable.icon_luck));
                return;
            }
            GameMainMenuActivity.this.J.setText(String.format(GameMainMenuActivity.this.am.getString(R.string.mainmenu_lucktimer), Integer.valueOf(GameMainMenuActivity.bl / 60), Integer.valueOf(GameMainMenuActivity.bl % 60)));
            GameMainMenuActivity.this.ar.postDelayed(this, 1000L);
        }
    };
    private final Runnable bp = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.7
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.a(3);
            GameMainMenuActivity.this.ak.a(26);
        }
    };
    private final Runnable bq = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.8
        @Override // java.lang.Runnable
        public void run() {
            int unused = GameMainMenuActivity.ay = 5;
            GameMainMenuActivity.this.ak.a(25);
            GameMainMenuActivity.this.a(4);
            GameMainMenuActivity.this.r.setText("TAP TO HOOK THE FISH!");
            if (GameMainMenuActivity.al.vibrationOn) {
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
    final Runnable af = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.51
        @Override // java.lang.Runnable
        public void run() {
            GameMainMenuActivity.this.j();
            GameMainMenuActivity.this.f(24);
        }
    };
    final Runnable ag = new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.52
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
        this.bi = new p();
        this.bi.a(getApplicationContext(), this, concurrentHashMap);
        this.bi.execute(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay() {
        int i;
        com.bionicpanda.aquapets.utilities.LogUtil.a("*******************", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("SETTING UP EVENT UI", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a("*******************", new Object[0]);
        this.aS = new ConcurrentHashMap<>();
        this.aT = new ConcurrentHashMap<>();
        for (String str : al.getClaimableEventRegistry().values()) {
            com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("GameMainMenuActivity.setupEventUI() -- Parsing Event: %s", str));
            com.bionicpanda.aquapets.servercommunication.ServerEvent a2 = com.bionicpanda.aquapets.servercommunication.ServerEvent.a(str);
            this.aS.put(a2.f331a, a2);
        }
        this.aT.putAll(this.aS);
        this.aT.putAll(this.aR);
        this.g.removeAllViews();
        this.g.clearDisappearingChildren();
        Iterator<Map.Entry<String, com.bionicpanda.aquapets.servercommunication.ServerEvent>> it = this.aT.entrySet().iterator();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent value = it.next().getValue();
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(Integer.valueOf(value.graphicPath));
            if (arrayList == null) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("NEW EVENT OF PRIORITY " + value, new Object[0]);
                arrayList = new ArrayList();
            }
            arrayList.add(value);
            concurrentHashMap.put(Integer.valueOf(value.graphicPath), arrayList);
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
        if (this.g.getChildCount() < 3 && this.aF) {
            ImageView imageView = new ImageView(getApplicationContext());
            imageView.setPadding(0, 0, 0, 5);
            imageView.setImageDrawable(this.am.getDrawable(R.drawable.notification_food_icon));
            this.g.addView(imageView);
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
        this.g.addView(relativeLayout);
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
                Iterator<com.bionicpanda.aquapets.game.ad> it = com.bionicpanda.aquapets.game.ae.a().iterator();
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
            this.g.addView(relativeLayout);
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
            this.g.addView(relativeLayout);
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
            this.g.addView(relativeLayout);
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
        this.g.addView(relativeLayout);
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
        this.g.addView(relativeLayout);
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
        this.g.addView(imageView);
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
        Iterator<String> it = al.getClaimableEventRegistry().values().iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent a2 = com.bionicpanda.aquapets.servercommunication.ServerEvent.a(it.next());
            if (a2.name == 100) {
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
        Iterator<String> it = al.getClaimableEventRegistry().values().iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.servercommunication.ServerEvent a2 = com.bionicpanda.aquapets.servercommunication.ServerEvent.a(it.next());
            if (a2.name == i) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("SETTING EVENT MANAGER " + this, new Object[0]);
                a2.a((com.bionicpanda.aquapets.servercommunication.ServerEventListener) this);
                a2.name(getApplicationContext());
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
                al.setClaimableEventRegistry(this.aS);
                break;
            case HttpResponseCode.BAD_REQUEST /* 400 */:
            case HttpResponseCode.UNAUTHORIZED /* 401 */:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                al.setClaimableEventRegistry(this.aS);
                break;
            case HttpResponseCode.INTERNAL_SERVER_ERROR /* 500 */:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                al.setClaimableEventRegistry(this.aS);
                break;
            case 600:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                Iterator<Map.Entry<String, com.bionicpanda.aquapets.servercommunication.ServerEvent>> it = this.aS.entrySet().iterator();
                while (it.hasNext()) {
                    com.bionicpanda.aquapets.servercommunication.ServerEvent value = it.next().getValue();
                    if (value.name == 600) {
                        it.remove();
                        a(value.f331a);
                    }
                }
                al.setClaimableEventRegistry(this.aS);
                break;
            case 700:
                com.bionicpanda.aquapets.utilities.LogUtil.a("HANDLING NEWS EVENT", new Object[0]);
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                al.setClaimableEventRegistry(this.aS);
                break;
            case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                a(aVar.f331a);
                this.aS.remove(aVar.f331a);
                al.setClaimableEventRegistry(this.aS);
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
        if (BPApplication.b().purchased) {
            setContentView(R.layout.main_game_menu);
        } else {
            setContentView(R.layout.main_game_menu_admob);
        }
        nGage.getInstance().setRewardListener(this);
        this.f74a = (RelativeLayout) findViewById(R.id.main_menu_layout);
        this.A = findViewById(R.id.main_menu_layout);
        h();
        this.c = (RelativeLayout) findViewById(R.id.tankButtonContainer);
        this.d = (RelativeLayout) findViewById(R.id.rodButtonContainer);
        this.e = (RelativeLayout) findViewById(R.id.baitButtonContainer);
        this.g = (LinearLayout) findViewById(R.id.notificationContainer);
        this.h = (LinearLayout) findViewById(R.id.sideIconsContainer);
        this.m = (ImageView) findViewById(R.id.settings_icon);
        this.n = (ImageView) findViewById(R.id.social_icon);
        this.o = (ImageView) findViewById(R.id.gifting_icon);
        this.p = (ImageView) findViewById(R.id.messaging_icon);
        this.f = (RelativeLayout) findViewById(R.id.achievementButtonContainer);
        this.k = (ImageView) findViewById(R.id.helpButton);
        this.i = (ImageView) findViewById(R.id.rodButtonImg);
        this.j = (ImageView) findViewById(R.id.baitButtonImg);
        this.b = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.s = (TextView) findViewById(R.id.cointext);
        this.s.setTypeface(BPApplication.a());
        this.u = (TextView) findViewById(R.id.leveltext);
        this.u.setTextColor(-1);
        this.u.setTypeface(BPApplication.a());
        this.t = (TextView) findViewById(R.id.pearltext);
        this.t.setTypeface(BPApplication.a());
        this.l = (ImageView) findViewById(R.id.pearl);
        this.y = findViewById(R.id.ThrowMeter);
        this.D = (TextView) findViewById(R.id.maxLevel);
        this.D.setTextColor(-1);
        this.D.setTypeface(BPApplication.a());
        as = new Random();
        this.q = (ProgressBar) findViewById(R.id.LevelProgress);
        this.E = (ProgressBar) findViewById(R.id.EnergyBar);
        this.F = (ProgressBar) findViewById(R.id.LuckBar);
        com.bionicpanda.aquapets.utilities.LogUtil.a(al.level + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + al.coins + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + al.pearls, new Object[0]);
        BPApplication.c = ((BPApplication) getApplication()).p().a(al.currentRod);
        BPApplication.b = ((BPApplication) getApplication()).q().a(al.currentBait);
        this.i.setImageResource(this.am.getIdentifier(BPApplication.c.c, "drawable", getPackageName()));
        this.j.setImageResource(this.am.getIdentifier(BPApplication.b.b, "drawable", getPackageName()));
        this.v = (TextView) findViewById(R.id.mainBaitQuantity);
        this.x = (TextView) findViewById(R.id.mainBaitTimer);
        this.x.setTypeface(BPApplication.a());
        if (!BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) || al.getBaitQuantity(PlayerData.DEFAULT_BAIT) >= 10) {
            this.x.setVisibility(4);
        }
        long currentTimeMillis = System.currentTimeMillis();
        bj = (int) ((currentTimeMillis - al.lastBaitAwarded) / 1000);
        this.x.setText(String.format(this.am.getString(R.string.mainmenu_baittimer), Integer.valueOf(4 - (bj / 60)), Integer.valueOf(59 - (bj % 60))));
        this.v.setText(PlayerData.csf + al.getBaitQuantity(BPApplication.b.f289a));
        this.v.setTypeface(BPApplication.a());
        this.H = (TextView) findViewById(R.id.EnergyTimer);
        this.H.setTypeface(BPApplication.a());
        if (al.energyIsMax()) {
            bk = 0;
            this.H.setVisibility(4);
        }
        this.G = (TextView) findViewById(R.id.EnergyCounter);
        this.G.setTypeface(BPApplication.a());
        this.G.setText(al.energy + "/" + al.maxEnergy());
        bk = (int) ((currentTimeMillis - al.lastEnergyAwarded) / 1000);
        this.H.setText(String.format(this.am.getString(R.string.mainmenu_energytimer), Integer.valueOf(4 - (bk / 60)), Integer.valueOf(59 - (bk % 60))));
        this.I = (TextView) findViewById(R.id.LuckAmount);
        this.I.setTypeface(BPApplication.a());
        this.J = (TextView) findViewById(R.id.LuckTimer);
        this.J.setTypeface(BPApplication.a());
        this.I.setText(al.luckyCastsLeft + "/1");
        if (aw) {
            bl = (int) ((al.luckTimeCutoff - currentTimeMillis) / 1000);
            this.J.setText(String.format(this.am.getString(R.string.mainmenu_lucktimer), Integer.valueOf(bl / 60), Integer.valueOf(bl % 60)));
        }
        if ((bl > 0 || !aw) && al.luckyCastsLeft > 0) {
            if (ax) {
                this.I.setVisibility(0);
            }
            if (aw) {
                this.J.setVisibility(0);
            }
        }
        this.K = (ImageView) findViewById(R.id.LuckIcon);
        this.w = (TextView) findViewById(R.id.mainTankQuantity);
        this.w.setTypeface(BPApplication.a());
        this.w.setText(al.getTankContentsSize() + "/" + al.maxTank);
        this.B = (ImageView) findViewById(R.id.throw_meter_indicator);
        this.C = new com.bionicpanda.aquapets.a.b(0.0f, 180.0f, 1, 1.0f, 1, 0.5f);
        com.bionicpanda.aquapets.utilities.LogUtil.a("A1 " + BPApplication.c.h + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + as, new Object[0]);
        long j = BPApplication.c.h >> 1;
        if (BPApplication.c.i > 0) {
            j += as.nextInt(BPApplication.c.i);
        }
        this.C.setDuration(j);
        this.C.setRepeatMode(2);
        this.C.setRepeatCount(-1);
        this.C.setAnimationListener(this);
        this.z = findViewById(R.id.PullMeter);
        this.L = (ImageView) findViewById(R.id.pull_meter_indicator);
        this.M = new com.bionicpanda.aquapets.a.b(0.0f, -180.0f, 1, 0.0f, 1, 0.5f);
        this.M.setRepeatMode(2);
        this.M.setRepeatCount(-1);
        this.M.setAnimationListener(this);
        if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length) {
            this.q.setMax(PlayerData.XP_TO_NEXT_LEVEL[al.level]);
        } else if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length + com.bionicpanda.aquapets.game.ae.b()) {
            this.q.setMax((al.level / 10) * 100);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR PLAYER ABOVE MAX LEVEL/FRIENDS LIST NOT LOADED", new Object[0]);
            this.q.setMax((al.level / 10) * 100);
        }
        this.q.setProgress(al.experience);
        this.E.setMax(al.maxEnergy());
        this.E.setProgress(al.energy);
        this.G.setText(al.energy + "/" + al.maxEnergy());
        this.F.setMax(10);
        this.F.setProgress(al.luck);
        this.r = (TextProgressBar) findViewById(R.id.GameBar);
        this.r.setTextColor(-1);
        this.r.setTypeFace(BPApplication.a());
        this.r.setText(this.am.getString(R.string.tap_to_start));
        this.r.setTextSize(this.am.getDimension(R.dimen.game_bar_font_size));
        this.r.setMax(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        this.r.setProgress(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS);
        this.r.setOnClickListener(this);
        this.ap = (ImageView) findViewById(R.id.fishermanImg);
        this.ap.bringToFront();
        this.aq = new com.bionicpanda.aquapets.a.a[6];
        for (int i = 0; i < this.aq.length; i++) {
            this.aq[i] = new com.bionicpanda.aquapets.a.a();
        }
        this.ap.setOnClickListener(this);
        this.at = (Vibrator) getSystemService("vibrator");
        this.ar = new Handler();
        this.y.setVisibility(8);
        this.z.setVisibility(8);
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
        BPApplication.f338a = this.aK.m().a("anthias01").clone();
        BPApplication.pendingPlayerAchievement = this.aK.getAchievementCatalog().getAchievement("achievement01");
        this.bh = new n();
        this.bh.a(getApplicationContext(), this);
        this.bh.execute(new Object[0]);
        if (al.needRunOneTimeTutorial(1)) {
            TutorialTipState.a(0);
            al.setTutorialState(1);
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
        if (al.level >= 9 && al.askForRate == 0) {
            al.askForRate = 1;
        }
        if (al.level >= 14 && al.askForReview == 0) {
            al.askForReview = 1;
        }
        if (al.level >= 2 && al.askForFBLike == 0) {
            al.askForFBLike = 1;
        }
        this.aM = new com.bionicpanda.aquapets.utilities.o(this);
        aN = false;
        Q = false;
        R = false;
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
        this.O = new Messenger(new m(this));
        this.aF = false;
        aB();
        nGage.getInstance().getPendingRewards();
        this.r.setText(this.am.getString(R.string.tap_to_start));
        if (!this.aB && !this.aC && !this.aD && !this.aE) {
            ay();
        }
        BPApplication.c = ((BPApplication) getApplication()).p().a(al.currentRod);
        BPApplication.b = ((BPApplication) getApplication()).q().a(al.currentBait);
        ((BPApplication) getApplication()).getRodLootTableRegistry().loadLootTableForRod(getResources(), BPApplication.c.d.get(0).f267a);
        aH = "morning";
        com.bionicpanda.aquapets.utilities.LogUtil.a("ON RESUME", new Object[0]);
        BPApplication.f338a = this.aK.m().a("anthias01").clone();
        BPApplication.pendingPlayerAchievement = this.aK.getAchievementCatalog().getAchievement("achievement01");
        h();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - al.tipLastDisplayed >= 21600000) {
            al.tipLastDisplayed = currentTimeMillis;
            f(9);
        }
        BPApplication.c = ((BPApplication) getApplication()).p().a(al.currentRod);
        BPApplication.b = ((BPApplication) getApplication()).q().a(al.currentBait);
        this.s.setText(PlayerData.csf + al.coins);
        this.u.setText(PlayerData.csf + (al.level + 1));
        this.t.setText(PlayerData.csf + al.pearls);
        this.w.setText(al.getTankContentsSize() + "/" + al.maxTank);
        if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length) {
            this.q.setMax(PlayerData.XP_TO_NEXT_LEVEL[al.level]);
        } else if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length + com.bionicpanda.aquapets.game.ae.b()) {
            this.q.setMax((al.level / 10) * 100);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR PLAYER ABOVE MAX LEVEL/FRIENDS LIST NOT LOADED", new Object[0]);
            this.q.setMax((al.level / 10) * 100);
        }
        this.q.setProgress(al.experience);
        this.F.setMax(10);
        this.F.setProgress(al.luck);
        this.i.setImageResource(this.am.getIdentifier(BPApplication.c.c, "drawable", getPackageName()));
        this.j.setImageResource(this.am.getIdentifier(BPApplication.b.b, "drawable", getPackageName()));
        this.v.setText(PlayerData.csf + al.getBaitQuantity(BPApplication.b.f289a));
        long currentTimeMillis2 = System.currentTimeMillis();
        bj = (int) ((System.currentTimeMillis() - al.lastBaitAwarded) / 1000);
        if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) && al.getBaitQuantity(BPApplication.b.f289a) < 10) {
            this.x.setVisibility(0);
            this.x.setText(String.format(this.am.getString(R.string.mainmenu_baittimer), Integer.valueOf(4 - (bj / 60)), Integer.valueOf(59 - (bj % 60))));
            this.ar.postDelayed(this.bm, 1000L);
        } else {
            this.x.setVisibility(4);
        }
        bk = (int) ((currentTimeMillis2 - al.lastEnergyAwarded) / 1000);
        int i = (bk / HttpResponseCode.MULTIPLE_CHOICES) * 1;
        if (i > 0) {
            al.addEnergy(i);
            al.lastEnergyAwarded = currentTimeMillis2;
            bk -= HttpResponseCode.MULTIPLE_CHOICES * i;
        }
        this.E.setMax(al.maxEnergy());
        this.E.setProgress(al.energy);
        this.G.setText(al.energy + "/" + al.maxEnergy());
        if (!al.energyIsMax()) {
            this.H.setText(String.format(this.am.getString(R.string.mainmenu_energytimer), Integer.valueOf(4 - (bk / 60)), Integer.valueOf(59 - (bk % 60))));
            this.H.setVisibility(0);
            this.ar.postDelayed(this.bn, 1000L);
        } else {
            bk = 0;
            this.H.setVisibility(4);
        }
        if (aw) {
            bl = (int) ((al.luckTimeCutoff - currentTimeMillis2) / 1000);
        }
        if (al.luckyCastsLeft > 0 && (bl > 0 || !aw)) {
            this.I.setText(al.luckyCastsLeft + "/1");
            if (ax) {
                this.I.setVisibility(0);
            }
            if (aw) {
                this.J.setText(String.format(this.am.getString(R.string.mainmenu_lucktimer), Integer.valueOf(bl / 60), Integer.valueOf(bl % 60)));
                this.J.setVisibility(0);
                this.ar.postDelayed(this.bo, 1000L);
            }
        } else {
            al.luckyCastsLeft = 0;
        }
        if (al.level >= (PlayerData.XP_TO_NEXT_LEVEL.length - 1) + com.bionicpanda.aquapets.game.ae.b() || al.level >= 998) {
            this.D.setVisibility(0);
        }
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(getApplicationContext(), R.raw.aquapets1_v2);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (al.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("main menu resume - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
        if (al.luckyCastsLeft > 0) {
            this.K.setBackgroundDrawable(this.am.getDrawable(R.drawable.icon_luck_shining));
        }
        if (Q) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("Twitter Success = " + R, new Object[0]);
            if (R) {
                aO();
            }
            if (S) {
                this.ar.post(this.af);
            }
        }
        Q = false;
        aN = false;
        R = false;
        S = false;
        aG();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aC() {
        this.ar.post(this.V);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aD() {
        switch (av) {
            case 1:
                this.y.setVisibility(4);
                a(2);
                this.r.setText(this.am.getString(R.string.wait_for_a_bite));
                ay = 3;
                if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) && al.getBaitQuantity(BPApplication.b.f289a) >= 10) {
                    this.x.setVisibility(0);
                    this.x.setText(String.format(this.am.getString(R.string.mainmenu_baittimer), 4, 59));
                    al.lastBaitAwarded = System.currentTimeMillis();
                    this.ar.postDelayed(this.bm, 1000L);
                }
                al.removeBaitFromInventory(BPApplication.b.f289a, 1);
                PlayerData playerData = al;
                playerData.energy--;
                this.E.setProgress(al.energy);
                this.G.setText(al.energy + "/" + al.maxEnergy());
                if (this.H.getVisibility() == 4) {
                    this.H.setVisibility(0);
                    this.H.setText(String.format(this.am.getString(R.string.mainmenu_energytimer), 4, 59));
                    bk = 0;
                    al.lastEnergyAwarded = System.currentTimeMillis();
                    this.ar.postDelayed(this.bn, 1000L);
                }
                this.v.setText(PlayerData.csf + al.getBaitQuantity(BPApplication.b.f289a));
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
        this.ap.clearAnimation();
        this.ap.invalidate();
        av = 0;
        this.ap.setBackgroundDrawable(this.aq[av]);
        this.aq[av].start();
        this.bh = null;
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
                    return null;
                }
            }
            z = z2;
        }
        while (vVar == null) {
            if (((ArrayList) arrayList.get(0)).size() > 0) {
                vVar = ((com.bionicpanda.aquapets.game.FishDefinition) ((ArrayList) arrayList.get(0)).get(as.nextInt(((ArrayList) arrayList.get(0)).size()))).clone();
            }
        }
        return vVar;
    }

    private ArrayList<com.bionicpanda.aquapets.game.FishDefinition> b(String str) {
        ArrayList<String> a2 = ((BPApplication) getApplication()).getRodLootTableRegistry().getCurrentLootTable();
        com.bionicpanda.aquapets.utilities.LogUtil.a("fishList = " + a2, new Object[0]);
        ArrayList<com.bionicpanda.aquapets.game.FishDefinition> arrayList = new ArrayList<>();
        Iterator<String> it = a2.iterator();
        while (it.hasNext()) {
            com.bionicpanda.aquapets.game.FishDefinition a3 = ((BPApplication) getApplication()).m().a(it.next());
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
            com.bionicpanda.aquapets.utilities.LogUtil.b("REMOVING NOTIFICATIONS FROM LAYOUT: " + this.g.getChildCount(), new Object[0]);
            switch (ay) {
                case 0:
                    if (view == this.c) {
                        this.ak.a(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) GameCanvasActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.d) {
                        this.ak.a(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) RodShopActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.e) {
                        this.ak.a(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) BaitShopActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.f) {
                        this.ak.a(5);
                        startActivity(new Intent(getApplicationContext(), (Class<?>) FishAchievementActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.k) {
                        this.ak.a(5);
                        TutorialTipState.a(0);
                        f(99);
                        break;
                    } else if (view == this.b) {
                        startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.m) {
                        startActivity(new Intent(getApplicationContext(), (Class<?>) SettingsActivity.class).addFlags(65536));
                        break;
                    } else if (view == this.n) {
                        this.r.setText(this.am.getString(R.string.loadingFriendsText));
                        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) SocialActivity.class).addFlags(65536));
                            break;
                        } else if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == 2) {
                            this.aP = "social_activity";
                            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, al);
                            break;
                        } else {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            break;
                        }
                    } else if (view == this.o) {
                        this.r.setText(this.am.getString(R.string.loadingGiftsText));
                        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
                            com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, "bpapi_success_get_time_check");
                            break;
                        } else if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == 2) {
                            this.aP = "gift_activity";
                            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, al);
                            break;
                        } else {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            break;
                        }
                    } else if (view == this.p) {
                        this.r.setText(this.am.getString(R.string.loadingMessagesText));
                        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
                            aQ = false;
                            com.bionicpanda.aquapets.servercommunication.ApiClient.k((BPApplication) getApplication(), this, com.bionicpanda.aquapets.servercommunication.SessionState.d());
                            break;
                        } else if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == 2) {
                            this.aP = "wall_activity";
                            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, al);
                            break;
                        } else {
                            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
                            break;
                        }
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("CHANGE TO CAST", new Object[0]);
                        if (BPApplication.b.f289a.equalsIgnoreCase(PlayerData.DEFAULT_BAIT) && al.getBaitQuantity(BPApplication.b.f289a) <= 0) {
                            f(7);
                            break;
                        } else if (al.energy <= 0) {
                            f(12);
                            break;
                        } else {
                            ay = 1;
                            this.y.setVisibility(0);
                            this.C.reset();
                            this.B.clearAnimation();
                            long j = BPApplication.c.h >> 1;
                            if (BPApplication.c.i > 0) {
                                j -= as.nextInt(BPApplication.c.i);
                            }
                            this.C.setDuration(j);
                            this.B.startAnimation(this.C);
                            this.r.setText("HIT THE TARGET!");
                            break;
                        }
                    }
                    break;
                case 1:
                    com.bionicpanda.aquapets.utilities.LogUtil.a("CASTING NOW", new Object[0]);
                    float a2 = this.C.a();
                    W = 0;
                    if (a2 >= 175.0f) {
                        this.ak.a(24);
                        W += BPApplication.c.m;
                        TextProgressBar textProgressBar = this.r;
                        String string = this.am.getString(R.string.mainmenu_cast_perfect);
                        Object[] objArr = new Object[1];
                        objArr[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar.setText(String.format(string, objArr));
                    } else if (a2 > 160.0f) {
                        this.ak.a(23);
                        W += (BPApplication.c.m << 1) / 3;
                        TextProgressBar textProgressBar2 = this.r;
                        String string2 = this.am.getString(R.string.mainmenu_cast_excellent);
                        Object[] objArr2 = new Object[1];
                        objArr2[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar2.setText(String.format(string2, objArr2));
                    } else if (a2 > 125.0f) {
                        this.ak.a(22);
                        W += BPApplication.c.m / 3;
                        TextProgressBar textProgressBar3 = this.r;
                        String string3 = this.am.getString(R.string.mainmenu_cast_great);
                        Object[] objArr3 = new Object[1];
                        objArr3[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar3.setText(String.format(string3, objArr3));
                    } else {
                        this.ak.a(21);
                        TextProgressBar textProgressBar4 = this.r;
                        String string4 = this.am.getString(R.string.mainmenu_cast_good);
                        Object[] objArr4 = new Object[1];
                        objArr4[0] = W > 0 ? String.format(this.am.getString(R.string.mainmenu_cast_bonus), PlayerData.csf + W) : PlayerData.csf;
                        textProgressBar4.setText(String.format(string4, objArr4));
                    }
                    if (al.luckyCastsLeft > 0 && (bl > 0 || !aw)) {
                        W += BPApplication.b.n;
                        PlayerData playerData = al;
                        playerData.luckyCastsLeft--;
                        this.I.setText(al.luckyCastsLeft + "/1");
                        if (al.luckyCastsLeft <= 0) {
                            this.aI = true;
                        }
                    }
                    g();
                    this.ak.a(28);
                    this.C.c();
                    ay = 2;
                    break;
                case 3:
                case 4:
                    this.ar.removeCallbacks(this.bp);
                    this.ar.removeCallbacks(this.bq);
                    com.bionicpanda.aquapets.utilities.LogUtil.a("BITE FAILED", new Object[0]);
                    d();
                    this.ak.a(7);
                    f(0);
                    break;
                case 5:
                    g();
                    ay = 6;
                    this.z.setVisibility(0);
                    this.M.setAnimationListener(this);
                    this.L.clearAnimation();
                    long j2 = BPApplication.c.h >> 1;
                    if (BPApplication.c.i > 0) {
                        j2 -= as.nextInt(BPApplication.c.i >> 1);
                    }
                    if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                        j2 -= 150;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                        j2 -= 100;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                        j2 -= 50;
                    }
                    this.M.setDuration(j2);
                    this.L.startAnimation(this.M);
                    if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                        this.r.setText(this.am.getString(R.string.mainmenu_hook_legendary));
                        break;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                        this.r.setText(this.am.getString(R.string.mainmenu_hook_rare));
                        break;
                    } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                        this.r.setText(this.am.getString(R.string.mainmenu_hook_uncommon));
                        break;
                    } else {
                        this.r.setText(this.am.getString(R.string.mainmenu_hook_common));
                        break;
                    }
                case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    com.bionicpanda.aquapets.utilities.LogUtil.a("PULL LEFT " + this.L.getLeft() + " PULL WIDTH:  " + this.L.getWidth() + " METER WIDTH " + this.z.getWidth(), new Object[0]);
                    ay = 2;
                    this.M.c();
                    this.ak.a(27);
                    if (Math.abs(this.M.a()) >= 165.0f) {
                        if (this.M.a() >= 180.0f) {
                            this.ak.a(16);
                        } else if (this.M.a() > 170.0f) {
                            this.ak.a(15);
                        } else if (this.M.a() > 160.0f) {
                            this.ak.a(14);
                        } else if (this.M.a() > 137.0f) {
                            this.ak.a(13);
                        }
                        if (BPApplication.f338a.rarity.equalsIgnoreCase("common")) {
                            this.ak.a(17);
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                            this.ak.a(18);
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                            this.ak.a(19);
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                            this.ak.a(20);
                        }
                        Date date = new Date(System.currentTimeMillis());
                        Date date2 = new Date(al.lastBraggedTime);
                        if (date.getDate() > date2.getDate() && date.getMonth() >= date2.getMonth() && date.getYear() >= date2.getYear()) {
                            z = true;
                        } else if (date.getMonth() <= date2.getMonth() || date.getYear() != date2.getYear()) {
                            z = date.getYear() > date2.getYear();
                        } else {
                            z = true;
                        }
                        if (z) {
                            al.lastBraggedTime = System.currentTimeMillis();
                            this.U = true;
                        }
                        if (this.U && (BPApplication.f338a.rarity.equalsIgnoreCase("legendary") || BPApplication.f338a.rarity.equals("rare"))) {
                            f(21);
                        } else {
                            f(2);
                        }
                        nGage.getInstance().completeAction("play", 1L);
                        al.addFishToInventory(BPApplication.f338a.id, BPApplication.f338a.schoolMateIds);
                        al.incrementFishRarity(BPApplication.f338a.rarity);
                        if (BPApplication.f338a.rarity.equalsIgnoreCase("common")) {
                            al.experience++;
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("uncommon")) {
                            al.experience += 2;
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("rare")) {
                            al.experience += 3;
                        } else if (BPApplication.f338a.rarity.equalsIgnoreCase("legendary")) {
                            al.experience += 4;
                        }
                        this.q.setProgress(al.experience);
                        if (al.getTankContentsSize() + BPApplication.f338a.displaySize <= al.maxTank) {
                            al.addFishToTank(BPApplication.f338a.id, 1, BPApplication.f338a.displaySize);
                            this.w.setText(al.getTankContentsSize() + "/" + al.maxTank);
                        }
                        e();
                    } else {
                        System.gc();
                        this.ak.a(7);
                        d();
                        f(1);
                    }
                    this.aq[5].stop();
                    break;
            }
        }
    }

    public void d() {
        al.luck = 0;
        this.F.setProgress(0);
    }

    public void e() {
        if (al.luckyCastsLeft <= 0 && !this.aI) {
            al.luck++;
            this.F.setProgress(al.luck);
            if (al.luck >= 10) {
                f();
            }
        }
    }

    public void f() {
        if (ax) {
            this.I.setVisibility(0);
        }
        al.luckyCastsLeft = 1;
        this.I.setText(al.luckyCastsLeft + "/1");
        if (aw) {
            this.J.setText(String.format(this.am.getString(R.string.mainmenu_lucktimer), 15, 0));
            al.luckTimeCutoff = System.currentTimeMillis() + TapjoyConstants.PAID_APP_TIME;
            bl = 900;
            this.J.setVisibility(0);
            this.ar.postDelayed(this.bo, 1000L);
        }
        this.K.setBackgroundDrawable(this.am.getDrawable(R.drawable.icon_luck_shining));
        bz = true;
    }

    public void g() {
        switch (av) {
            case 0:
                BPApplication.f338a = c();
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
                this.ak.a(27);
                break;
        }
    }

    public void a(int i) {
        this.ap.clearAnimation();
        this.ap.invalidate();
        this.aq[av].stop();
        av = i;
        this.ap.setBackgroundDrawable(this.aq[av]);
        this.aq[av].start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i) {
        this.bu = i;
        this.Y.reset();
        this.s.clearAnimation();
        this.s.startAnimation(this.Y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        this.bv = i;
        this.aa.reset();
        this.t.clearAnimation();
        this.t.startAnimation(this.aa);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        if (animation.equals(this.Y)) {
            this.s.clearAnimation();
            this.ab.reset();
            this.s.setText((this.bu > 0 ? "+" : PlayerData.csf) + this.bu);
            this.s.startAnimation(this.ab);
        }
        if (animation.equals(this.aa)) {
            this.t.clearAnimation();
            this.ac.reset();
            this.t.setText((this.bv > 0 ? "+" : PlayerData.csf) + this.bv);
            this.t.startAnimation(this.ac);
        }
        if (animation.equals(this.ab)) {
            this.s.clearAnimation();
            this.X.reset();
            this.s.setText(PlayerData.csf + al.coins);
            this.s.startAnimation(this.X);
        }
        if (animation.equals(this.ac)) {
            this.t.clearAnimation();
            this.Z.reset();
            this.t.setText(PlayerData.csf + al.pearls);
            this.t.startAnimation(this.Z);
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
                this.A.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_morning));
                com.bionicpanda.aquapets.utilities.LogUtil.a("Set to morning", new Object[0]);
                return;
            }
            return;
        }
        if (i >= 10 && i < 17) {
            if (!aH.equalsIgnoreCase("day")) {
                aH = "day";
                this.A.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_day));
                com.bionicpanda.aquapets.utilities.LogUtil.a("Set to Dat", new Object[0]);
                return;
            }
            return;
        }
        if (i >= 17 && i < 21) {
            if (!aH.equalsIgnoreCase("evening")) {
                aH = "evening";
                this.A.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_evening));
                com.bionicpanda.aquapets.utilities.LogUtil.a("Set to Evening", new Object[0]);
                return;
            }
            return;
        }
        if (!aH.equalsIgnoreCase("night")) {
            aH = "night";
            this.A.setBackgroundDrawable(this.am.getDrawable(R.drawable.background_main_night));
            com.bionicpanda.aquapets.utilities.LogUtil.a("Set to Night", new Object[0]);
        }
    }

    public void i() {
        System.gc();
        ay = 0;
        a(0);
        h();
        this.z.setVisibility(8);
        this.y.setVisibility(8);
        this.M.reset();
        this.C.reset();
        this.M.b();
        this.C.b();
        this.B.clearAnimation();
        this.L.clearAnimation();
        this.v.setText(PlayerData.csf + al.getBaitQuantity(BPApplication.b.f289a));
    }

    public void j() {
        i();
        this.r.setText(this.am.getString(R.string.tap_to_start));
    }

    private void aF() {
        al.experience = 0;
        al.level++;
        this.u.setText(PlayerData.csf + (al.level + 1));
        if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length - 1) {
            this.q.setMax(PlayerData.XP_TO_NEXT_LEVEL[al.level]);
        } else if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length + com.bionicpanda.aquapets.game.ae.b()) {
            this.q.setMax((al.level / 10) * 100);
        } else {
            com.bionicpanda.aquapets.utilities.LogUtil.a("ERROR PLAYER ABOVE MAX LEVEL/FRIENDS LIST NOT LOADED", new Object[0]);
            this.q.setMax((al.level / 10) * 100);
        }
        if (al.level == 2) {
            if (TapjoyConnect.getTapjoyConnectInstance() == null) {
                TapjoyConnect.requestTapjoyConnect(getApplicationContext(), "86803a3f-2295-4c97-bb15-9a1a458ed8fd", "E4UWqnoW[paSVrY$~PaGc*m.=N,$5!y>");
            } else {
                TapjoyConnect.getTapjoyConnectInstance().actionComplete("16f7e43f-505f-4f5c-be17-dcd1053aea06");
            }
        }
        this.q.setProgress(0);
        this.ak.a(12);
        aH();
        if (al.level >= 9 && al.askForRate == 0) {
            al.askForRate = 1;
        }
        if (al.level >= 14 && al.askForReview == 0) {
            al.askForReview = 1;
        }
        if (al.level >= 2 && al.askForFBLike == 0) {
            al.askForFBLike = 1;
        }
        nGage.getInstance().completeAction("levelUp", 1L);
        f(4);
        if (al.askForRate == 3) {
            al.askForRate = 1;
        }
        if (al.askForReview == 3) {
            al.askForReview = 1;
        }
        if (al.askForFBLike == 3) {
            al.askForFBLike = 1;
        }
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Level", al.level);
    }

    private void aG() {
        com.bionicpanda.aquapets.game.CategoryAchievementDefinition checkForCategoryAchievements = al.checkForCategoryAchievements(((BPApplication) getApplication()).getCategoryCatalog(), ((BPApplication) getApplication()).m(), BPApplication.f338a.id);
        BPApplication.pendingCategoryAchievement = checkForCategoryAchievements;
        if (checkForCategoryAchievements != null) {
            this.ak.a(4);
            f(37);
            if (BPApplication.pendingCategoryAchievement.f.equalsIgnoreCase("pearls")) {
                al.pearls += BPApplication.pendingCategoryAchievement.g;
                j(BPApplication.pendingCategoryAchievement.g);
            } else if (BPApplication.pendingCategoryAchievement.f.equalsIgnoreCase("coins")) {
                al.coins += BPApplication.pendingCategoryAchievement.g;
                i(BPApplication.pendingCategoryAchievement.g);
            }
        } else if (al.level < PlayerData.XP_TO_NEXT_LEVEL.length - 1 && al.experience >= PlayerData.XP_TO_NEXT_LEVEL[al.level] && al.level < 100) {
            aF();
        } else if (al.level >= PlayerData.XP_TO_NEXT_LEVEL.length - 1 && al.level < (PlayerData.XP_TO_NEXT_LEVEL.length - 1) + com.bionicpanda.aquapets.game.ae.b() && al.level < 998 && al.experience >= (al.level / 10) * 100) {
            aF();
        } else {
            com.bionicpanda.aquapets.game.PlayerAchievementDefinition checkForPlayerAchievements = al.checkForPlayerAchievements(((BPApplication) getApplication()).getAchievementCatalog(), ((BPApplication) getApplication()).m(), BPApplication.f338a.id);
            BPApplication.pendingPlayerAchievement = checkForPlayerAchievements;
            if (checkForPlayerAchievements != null) {
                BPApplication.pendingPlayerAchievement = BPApplication.pendingPlayerAchievement.clone();
                this.ak.a(4);
                f(3);
                if (BPApplication.pendingPlayerAchievement.f.equalsIgnoreCase("pearls")) {
                    al.pearls += BPApplication.pendingPlayerAchievement.e;
                    j(BPApplication.pendingPlayerAchievement.e);
                } else if (BPApplication.pendingPlayerAchievement.f.equalsIgnoreCase("coins")) {
                    al.coins += BPApplication.pendingPlayerAchievement.e;
                    i(BPApplication.pendingPlayerAchievement.e);
                }
            } else if (!al.isBaitUnlocked(BPApplication.b.f289a)) {
                this.ak.a(7);
                f(5);
                al.currentBait = PlayerData.DEFAULT_BAIT;
            } else if (al.getUnlockedFish().size() == 1 && al.needRunOneTimeTutorial(8)) {
                TutorialTipState.a(8);
                al.setTutorialState(8);
                f(99);
            } else if (aG && al.needRunOneTimeTutorial(2)) {
                aG = false;
                al.setTutorialState(2);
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
                this.ak.a(4);
                f(13);
            } else if (bA) {
                bA = false;
                this.ak.a(7);
                f(14);
            } else if (al.level >= (PlayerData.XP_TO_NEXT_LEVEL.length - 1) + com.bionicpanda.aquapets.game.ae.b() || al.level >= 998) {
                this.D.setVisibility(0);
            } else if (al.askForRate == 1) {
                f(19);
            } else if (al.askForReview == 1) {
                f(20);
            } else if (al.askForFBLike == 1) {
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
        this.u.setText(PlayerData.csf + (al.level + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aH() {
        al.fillEnergy();
        this.E.setMax(al.maxEnergy());
        this.E.setProgress(al.energy);
        this.G.setText(al.energy + "/" + al.maxEnergy());
        this.H.setVisibility(4);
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

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.f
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

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.f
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
        if (al.askForReview == 1) {
            al.askForReview = 3;
        }
        if (al.askForRate == 1) {
            al.askForRate = 3;
        }
        if (al.askForFBLike == 1) {
            al.askForFBLike = 3;
        }
        if (this.aI) {
            d();
            this.I.setVisibility(4);
            this.J.setVisibility(4);
            this.K.setBackgroundDrawable(this.am.getDrawable(R.drawable.icon_luck));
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected android.app.Dialog onCreateDialog(int r11) {
        /*
            Method dump skipped, instructions count: 3532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.GameMainMenuActivity.onCreateDialog(int):android.app.Dialog");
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
            if (al.bragAlbumID == null || at.a(al.bragAlbumID)) {
                this.aM.a(this.am.getString(R.string.ap_catch_album_name), new l(this));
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
        Bitmap a2 = a(this.am, this.am.getIdentifier(this.aO.e, "drawable", getPackageName()));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        this.T = byteArrayOutputStream.toByteArray();
        this.aM.a(String.format(this.am.getString(R.string.brag_facebook_upload_message), this.aO.b, "http://bit.ly/ICWv9q"), this.T, al.bragAlbumID, new o(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aL() {
        this.r.setText(this.am.getString(R.string.twitter_uploading_message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM() {
        this.r.setText(this.am.getString(R.string.fb_uploading_message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aN() {
        new Thread() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.55
            /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    r6 = this;
                    r1 = 1
                    r2 = 0
                    com.bionicpanda.aquapets.game.PlayerData r0 = com.bionicpanda.aquapets.activity.GameMainMenuActivity.aj()
                    java.lang.String r0 = r0.getTwitterToken()
                    com.bionicpanda.aquapets.game.PlayerData r3 = com.bionicpanda.aquapets.activity.GameMainMenuActivity.ak()
                    java.lang.String r3 = r3.getTwitterTokenSecret()
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    r4.<init>()
                    java.lang.String r5 = "TOKEN, SECRET: "
                    java.lang.StringBuilder r4 = r4.append(r5)
                    java.lang.StringBuilder r4 = r4.append(r0)
                    java.lang.String r5 = ","
                    java.lang.StringBuilder r4 = r4.append(r5)
                    java.lang.StringBuilder r4 = r4.append(r3)
                    java.lang.String r4 = r4.toString()
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    com.bionicpanda.aquapets.utilities.LogUtil.a(r4, r5)
                    if (r0 == 0) goto L83
                    if (r3 == 0) goto L83
                    java.lang.String r4 = "null"
                    boolean r4 = r0.equals(r4)
                    if (r4 != 0) goto L83
                    java.lang.String r4 = "null"
                    boolean r4 = r3.equals(r4)
                    if (r4 != 0) goto L83
                    twitter4j.auth.AccessToken r4 = new twitter4j.auth.AccessToken
                    r4.<init>(r0, r3)
                    twitter4j.TwitterFactory r0 = new twitter4j.TwitterFactory
                    r0.<init>()
                    twitter4j.Twitter r0 = r0.getInstance()
                    java.lang.String r3 = "SkHu6LESTetaqdVv7MoZ9w"
                    java.lang.String r5 = "ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao"
                    r0.setOAuthConsumer(r3, r5)
                    r0.setOAuthAccessToken(r4)
                    r0.getAccountSettings()     // Catch: twitter4j.TwitterException -> L6c
                    r0 = r1
                L64:
                    if (r0 == 0) goto L85
                    com.bionicpanda.aquapets.activity.GameMainMenuActivity r0 = com.bionicpanda.aquapets.activity.GameMainMenuActivity.this
                    com.bionicpanda.aquapets.activity.GameMainMenuActivity.T(r0)
                L6b:
                    return
                L6c:
                    r0 = move-exception
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder
                    r3.<init>()
                    java.lang.String r4 = "TWITTER ERROR: "
                    java.lang.StringBuilder r3 = r3.append(r4)
                    java.lang.StringBuilder r0 = r3.append(r0)
                    java.lang.String r0 = r0.toString()
                    com.bionicpanda.aquapets.utilities.LogUtil.c(r0)
                L83:
                    r0 = r2
                    goto L64
                L85:
                    java.lang.String r0 = "GOT HERE! TWITTER AUTH FAIL TRY TO START ACTIVITY"
                    java.lang.Object[] r3 = new java.lang.Object[r2]
                    com.bionicpanda.aquapets.utilities.LogUtil.a(r0, r3)
                    com.bionicpanda.aquapets.activity.GameMainMenuActivity.d(r2)
                    com.bionicpanda.aquapets.activity.GameMainMenuActivity.Q = r1
                    android.content.Intent r0 = new android.content.Intent
                    com.bionicpanda.aquapets.activity.GameMainMenuActivity r1 = com.bionicpanda.aquapets.activity.GameMainMenuActivity.this
                    android.content.Context r1 = r1.getApplicationContext()
                    java.lang.Class<com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity> r2 = com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity.class
                    r0.<init>(r1, r2)
                    java.lang.String r1 = com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity.f162a
                    java.lang.String r2 = com.bionicpanda.aquapets.activity.PrepareTwitterOAuthActivity.b
                    r0.putExtra(r1, r2)
                    com.bionicpanda.aquapets.activity.GameMainMenuActivity r1 = com.bionicpanda.aquapets.activity.GameMainMenuActivity.this
                    r2 = 65536(0x10000, float:9.18355E-41)
                    android.content.Intent r0 = r0.addFlags(r2)
                    r1.startActivity(r0)
                    goto L6b
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.GameMainMenuActivity.AnonymousClass55.run():void");
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aO() {
        Bitmap a2 = a(this.am, this.am.getIdentifier(this.aO.e, "drawable", getPackageName()));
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
                configurationBuilder.setOAuthConsumerKey("SkHu6LESTetaqdVv7MoZ9w").setOAuthConsumerSecret("ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao").setOAuthAccessToken(GameMainMenuActivity.al.getTwitterToken()).setOAuthAccessTokenSecret(GameMainMenuActivity.al.getTwitterTokenSecret()).setMediaProvider(MediaProvider.TWITPIC.name()).setMediaProviderAPIKey("cb5cc197d749c6d25d14b729ac9d4fed");
                Configuration build = configurationBuilder.build();
                ImageUpload imageUploadFactory = new ImageUploadFactory(build).getInstance(MediaProvider.TWITPIC);
                try {
                    new TwitterFactory(build).getInstance().updateStatus(String.format(GameMainMenuActivity.this.am.getString(R.string.brag_twitter_upload_message), imageUploadFactory.upload("lala", new ByteArrayInputStream(GameMainMenuActivity.this.T), String.format(GameMainMenuActivity.this.am.getString(R.string.brag_twitpic_upload_message), GameMainMenuActivity.this.aO.b, "http://bit.ly/Ho7VN3")), "http://bit.ly/Ho7VN3"));
                    GameMainMenuActivity.this.ar.post(GameMainMenuActivity.this.ad);
                } catch (Exception e) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Verification Return from Twitter (with saved access token) FAIL: " + e.toString(), new Object[0]);
                    GameMainMenuActivity.this.ar.post(GameMainMenuActivity.this.ae);
                }
            }
        }.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x06e9  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onPrepareDialog(int r12, android.app.Dialog r13) {
        /*
            Method dump skipped, instructions count: 2222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.GameMainMenuActivity.onPrepareDialog(int, android.app.Dialog):void");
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
        if (this.g != null) {
            this.g.removeAllViews();
            this.g.clearDisappearingChildren();
        }
        if (BPApplication.h) {
            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), null, al.toJson(), com.bionicpanda.aquapets.servercommunication.SessionState.a(), al.level, com.bionicpanda.aquapets.servercommunication.SessionState.e(), al.getDefaultTankJson());
        }
        this.x.setVisibility(4);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("main menu pause - Memory Used: %d KB", Integer.valueOf((int) (Debug.getNativeHeapAllocatedSize() / 1024))));
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.O = null;
        ((BPApplication) getApplication()).b(al);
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
        a(this.f74a);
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
    public void a(af afVar, int i) {
        if (afVar.c() == ag.FISH) {
            al.unlockFish(afVar.b(), null);
            al.addFishToInventory(afVar.b(), i);
            return;
        }
        if (afVar.c() == ag.BAIT) {
            al.addBaitToInventory(afVar.b(), i);
            return;
        }
        if (afVar.c() == ag.PEARL) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("PEARL!");
            al.pearls += i;
            j(i);
            return;
        }
        if (afVar.c() == ag.COIN) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("COIN!");
            al.coins += i;
            i(i);
        }
    }

    @Override // com.tinidream.ngage.nGageListener
    public void nGageReward(int i) {
        if (i > 0) {
            al.pearls += i;
            this.aL = PlayerData.csf + i;
            ((BPApplication) getApplication()).b(al);
            runOnUiThread(new Runnable() { // from class: com.bionicpanda.aquapets.activity.GameMainMenuActivity.69
                @Override // java.lang.Runnable
                public void run() {
                    GameMainMenuActivity.this.t.setText(PlayerData.csf + GameMainMenuActivity.al.pearls);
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

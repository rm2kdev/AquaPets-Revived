package com.bionicpanda.aquapets.activity;

import com.bionicpanda.aquapets.utilities.PlatformUtil;

import android.app.Dialog;
import android.app.ListActivity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.telephony.SmsManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.RodCatalog;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.SocialFacebookHelper;
import com.bionicpanda.aquapets.utilities.StringUtil;
import com.flurry.android.FlurryAgent;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;
import twitter4j.Status;
import twitter4j.Twitter;
import twitter4j.TwitterException;
import twitter4j.TwitterFactory;
import twitter4j.auth.AccessToken;
import twitter4j.conf.ConfigurationBuilder;

/* loaded from: classes.dex */
public class SocialActivity extends ListActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, com.bionicpanda.aquapets.utilities.ApiResponseCallback {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f179a;
    private static ArrayList<com.bionicpanda.aquapets.game.InviteContact> aA;
    private static ArrayList<com.bionicpanda.aquapets.game.InviteContact> aB;
    private static ArrayList<com.bionicpanda.aquapets.game.InviteContact> aC;
    private static boolean aE;
    private static RodCatalog af;
    private static ArrayList<String> ag;
    private static ArrayList<String> FishingIconResolver;
    private static ArrayList<String> ai;
    private static boolean aj;
    private static boolean ak;
    private static boolean al;
    private static boolean am;
    private static boolean an;
    private static boolean ao;
    private static boolean ap;
    private static String RodCatalog;
    private static String ar;
    private static ArrayList<String> as;
    private static Resources at;
    private static com.bionicpanda.aquapets.game.FriendProfile aw;
    private static com.bionicpanda.aquapets.game.InviteContact az;
    public static boolean b;
    private TextView A;
    private TextView B;
    private TextView C;
    private TextView D;
    private TextView E;
    private TextView F;
    private TextView G;
    private TextView H;
    private TextView I;
    private ImageView J;
    private ImageView K;
    private ImageView L;
    private ImageView M;
    private ImageView N;
    private ImageView O;
    private ImageView P;
    private ImageView Q;
    private ImageView R;
    private ImageView S;
    private ImageView T;
    private ImageView U;
    private ImageView V;
    private ImageView W;
    private ImageView X;
    private EditText Y;
    private EditText Z;
    private SocialInviteContactAdapter aD;
    private EditText aa;
    private EditText ab;
    private Button ac;
    private Button ad;
    private ListView ae;
    private Handler av;
    private ArrayList<com.bionicpanda.aquapets.game.FriendProfile> ax;
    private SocialFriendListAdapter ay;
    public boolean c = false;
    int d = 0;
    private com.bionicpanda.aquapets.game.ScreenshotHelper e;
    private PlayerData f;
    private RelativeLayout g;
    private RelativeLayout h;
    private RelativeLayout i;
    private RelativeLayout j;
    private RelativeLayout k;
    private RelativeLayout l;
    private RelativeLayout m;
    private RelativeLayout n;
    private RelativeLayout o;
    private RelativeLayout p;
    private RelativeLayout q;
    private RelativeLayout r;
    private RelativeLayout s;
    private RelativeLayout t;
    private RelativeLayout u;
    private RelativeLayout v;
    private RelativeLayout w;
    private RelativeLayout x;
    private TextView y;
    private TextView z;
    private static int ParallaxLayer = 0;
    private static boolean aF = false;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        at = getApplicationContext().getResources();
        super.onCreate(bundle);
        setContentView(R.layout.social);
        this.f = BPApplication.b();
        this.y = (TextView) findViewById(R.id.cointext);
        this.y.setTypeface(BPApplication.a());
        this.z = (TextView) findViewById(R.id.pearltext);
        this.z.setTypeface(BPApplication.a());
        this.J = (ImageView) findViewById(R.id.socialBack);
        this.J.setOnClickListener(this);
        this.K = (ImageView) findViewById(R.id.helpButton);
        this.K.setOnClickListener(this);
        this.g = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.g.setOnClickListener(this);
        this.A = (TextView) findViewById(R.id.leveltext);
        this.A.setTypeface(BPApplication.a());
        this.k = (RelativeLayout) findViewById(R.id.friendsButton);
        this.B = (TextView) findViewById(R.id.friendsText);
        this.L = (ImageView) findViewById(R.id.friendsButtonBackground);
        this.B.setTypeface(BPApplication.a());
        this.k.setOnClickListener(this);
        this.l = (RelativeLayout) findViewById(R.id.inviteButton);
        this.C = (TextView) findViewById(R.id.inviteText);
        this.M = (ImageView) findViewById(R.id.inviteButtonBackground);
        this.C.setTypeface(BPApplication.a());
        this.l.setOnClickListener(this);
        this.m = (RelativeLayout) findViewById(R.id.youButton);
        this.D = (TextView) findViewById(R.id.youText);
        this.N = (ImageView) findViewById(R.id.youButtonBackground);
        this.D.setTypeface(BPApplication.a());
        this.m.setOnClickListener(this);
        this.s = (RelativeLayout) findViewById(R.id.contactsButton);
        this.G = (TextView) findViewById(R.id.contactsTabText);
        this.T = (ImageView) findViewById(R.id.contactsButtonBackground);
        this.G.setTypeface(BPApplication.a());
        this.s.setOnClickListener(this);
        this.t = (RelativeLayout) findViewById(R.id.facebookButton);
        this.H = (TextView) findViewById(R.id.facebookTabText);
        this.U = (ImageView) findViewById(R.id.facebookButtonBackgroun);
        this.H.setTypeface(BPApplication.a());
        this.t.setOnClickListener(this);
        this.u = (RelativeLayout) findViewById(R.id.nicknameButton);
        this.I = (TextView) findViewById(R.id.nicknameTabText);
        this.V = (ImageView) findViewById(R.id.nicknameButtonBackgroun);
        this.I.setTypeface(BPApplication.a());
        this.u.setOnClickListener(this);
        this.ae = getListView();
        this.ae.setOnItemClickListener(this);
        this.ae.setVisibility(0);
        this.O = (ImageView) findViewById(R.id.arrowUp);
        this.P = (ImageView) findViewById(R.id.arrowDown);
        this.n = (RelativeLayout) findViewById(R.id.inviteBar);
        this.o = (RelativeLayout) findViewById(R.id.emailBar);
        this.v = (RelativeLayout) findViewById(R.id.inviteButtonLayout);
        this.S = (ImageView) findViewById(R.id.searchButton);
        this.S.setOnClickListener(this);
        this.Y = (EditText) findViewById(R.id.searchContact);
        this.Y.addTextChangedListener(new TextWatcher() { // from class: com.bionicpanda.aquapets.activity.SocialActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.length() == 0) {
                    boolean unused = SocialActivity.aE = false;
                    SocialActivity.this.aD = new SocialInviteContactAdapter(SocialActivity.this);
                    SocialActivity.this.setListAdapter(SocialActivity.this.aD);
                } else if (editable.length() > 0) {
                    ArrayList unused2 = SocialActivity.aC = com.bionicpanda.aquapets.game.InviteContactDirectory.a(editable.toString(), SocialActivity.ParallaxLayer == 4);
                    boolean unused3 = SocialActivity.aE = true;
                    SocialActivity.this.aD = new SocialInviteContactAdapter(SocialActivity.this);
                    SocialActivity.this.setListAdapter(SocialActivity.this.aD);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        this.Z = (EditText) findViewById(R.id.emailBox);
        this.aa = (EditText) findViewById(R.id.emailBoxForEmptyList);
        this.r = (RelativeLayout) findViewById(R.id.nicknameLayout);
        this.ab = (EditText) findViewById(R.id.nicknameBox);
        this.w = (RelativeLayout) findViewById(R.id.inviteTabLayout);
        this.ac = (Button) findViewById(R.id.sendInvitesButton);
        this.ac.setTypeface(BPApplication.a());
        this.ac.setOnClickListener(this);
        this.ad = (Button) findViewById(R.id.randomButton);
        this.ad.setTypeface(BPApplication.a());
        this.ad.setOnClickListener(this);
        this.h = (RelativeLayout) findViewById(R.id.friendScrollParent);
        this.i = (RelativeLayout) findViewById(R.id.emailBarForEmptyList);
        this.i.setVisibility(8);
        this.j = (RelativeLayout) findViewById(R.id.youTab);
        ((TextView) findViewById(R.id.nicknameTitle)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.inviteEmail)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.inviteNickname)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.socialTitle)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.inviteBy)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.shareBy)).setTypeface(BPApplication.a());
        this.E = (TextView) findViewById(R.id.nickname);
        this.E.setText(com.bionicpanda.aquapets.servercommunication.SessionState.c());
        this.E.setTypeface(BPApplication.a());
        this.F = (TextView) findViewById(R.id.iconTitle);
        this.F.setTypeface(BPApplication.a());
        this.F.setId(5001);
        this.q = new RelativeLayout(getApplicationContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(15);
        this.R = new ImageView(getApplicationContext());
        this.R.setImageResource(R.drawable.icon_blue_shop_square);
        this.q.addView(this.R, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(15);
        this.Q = new ImageView(getApplicationContext());
        this.Q.setImageResource(at.getIdentifier(C(), "drawable", getApplicationContext().getPackageName()));
        this.q.addView(this.Q, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(1, this.F.getId());
        layoutParams3.addRule(3, this.E.getId());
        this.j.addView(this.q, layoutParams3);
        this.x = (RelativeLayout) findViewById(R.id.shareTabLayout);
        this.x.setVisibility(0);
        this.W = (ImageView) findViewById(R.id.fbIcon);
        this.W.setOnClickListener(this);
        this.X = (ImageView) findViewById(R.id.twIcon);
        this.X.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.p = (RelativeLayout) findViewById(R.id.loadingFriends);
        af = new SocialFacebookHelper(this);
        ao = false;
        ap = false;
        aj = false;
        ak = false;
        am = false;
        ag = new ArrayList<>();
        FishingIconResolver = new ArrayList<>();
        ai = new ArrayList<>();
        w();
        a(0);
        setListAdapter(this.ay);
        as = new ArrayList<>();
        an = true;
        if (getApplicationContext().checkCallingOrSelfPermission("android.permission.SEND_SMS") != 0) {
            an = false;
        }
        BPApplication bPApplication = (BPApplication) getApplication();
        bPApplication.b(1);
        if (bPApplication.i() || System.currentTimeMillis() - com.bionicpanda.aquapets.game.FriendList.c() > TapjoyConstants.PAID_APP_TIME) {
            com.bionicpanda.aquapets.servercommunication.ApiClient.c(bPApplication, this);
            bPApplication.j();
            bPApplication.l();
        }
        f179a = false;
        b = false;
        this.av = new Handler();
    }

    private void a(int i) {
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 0:
                this.k.requestFocus();
                this.n.setVisibility(8);
                this.o.setVisibility(8);
                this.v.setVisibility(8);
                this.j.setVisibility(8);
                this.w.setVisibility(8);
                this.r.setVisibility(8);
                this.O.setVisibility(0);
                this.P.setVisibility(0);
                this.h.setVisibility(0);
                this.x.setVisibility(0);
                this.i.setVisibility(8);
                this.L.setImageResource(R.drawable.button_submenu_yellow);
                this.M.setImageResource(R.drawable.button_submenu_blue);
                this.N.setImageResource(R.drawable.button_submenu_blue);
                u();
                setListAdapter(this.ay);
                break;
            case 1:
                this.l.requestFocus();
                this.w.setVisibility(0);
                this.h.setVisibility(0);
                this.n.setVisibility(0);
                this.o.setVisibility(0);
                this.v.setVisibility(0);
                this.O.setVisibility(0);
                this.P.setVisibility(0);
                this.j.setVisibility(8);
                this.r.setVisibility(8);
                this.x.setVisibility(8);
                this.M.setImageResource(R.drawable.button_submenu_yellow);
                this.L.setImageResource(R.drawable.button_submenu_blue);
                this.N.setImageResource(R.drawable.button_submenu_blue);
                this.T.setImageResource(R.drawable.button_submenu_yellow);
                this.U.setImageResource(R.drawable.button_submenu_blue);
                this.V.setImageResource(R.drawable.button_submenu_blue);
                ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(at.getString(R.string.loadingFrndz));
                this.p.setVisibility(0);
                ao = true;
                setListAdapter(null);
                new SocialRefreshTask(this).execute(new Object[0]);
                break;
            case 2:
                this.m.requestFocus();
                this.r.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                this.o.setVisibility(8);
                this.v.setVisibility(8);
                this.w.setVisibility(8);
                this.x.setVisibility(8);
                this.j.setVisibility(0);
                this.i.setVisibility(8);
                this.N.setImageResource(R.drawable.button_submenu_yellow);
                this.L.setImageResource(R.drawable.button_submenu_blue);
                this.M.setImageResource(R.drawable.button_submenu_blue);
                setListAdapter(null);
                break;
            case 3:
                this.r.setVisibility(8);
                this.O.setVisibility(0);
                this.P.setVisibility(0);
                this.n.setVisibility(0);
                this.o.setVisibility(0);
                this.v.setVisibility(0);
                this.S.setVisibility(0);
                this.Y.setVisibility(0);
                this.T.setImageResource(R.drawable.button_submenu_yellow);
                this.U.setImageResource(R.drawable.button_submenu_blue);
                this.V.setImageResource(R.drawable.button_submenu_blue);
                x();
                d(false);
                setListAdapter(this.aD);
                break;
            case 4:
                this.r.setVisibility(8);
                this.o.setVisibility(8);
                this.p.setVisibility(0);
                this.O.setVisibility(0);
                this.P.setVisibility(0);
                this.n.setVisibility(0);
                this.S.setVisibility(0);
                this.Y.setVisibility(0);
                this.i.setVisibility(8);
                this.U.setImageResource(R.drawable.button_submenu_yellow);
                this.T.setImageResource(R.drawable.button_submenu_blue);
                this.V.setImageResource(R.drawable.button_submenu_blue);
                ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(at.getString(R.string.loadingFrndz));
                if (!at.a(this.f.fbId) && !com.bionicpanda.aquapets.game.InviteContactDirectory.b && !am) {
                    this.p.setVisibility(0);
                    ao = true;
                }
                if (!af.c()) {
                    com.bionicpanda.aquapets.utilities.LogUtil.c(" AUTHORIZING FACEBOOK");
                    af.a();
                    break;
                } else {
                    com.bionicpanda.aquapets.utilities.LogUtil.c("START FACEBOOK TASK");
                    new SocialFacebookFriendsTask(this).execute(new Object[0]);
                    break;
                }
                break;
            case 5:
                this.V.setImageResource(R.drawable.button_submenu_yellow);
                this.U.setImageResource(R.drawable.button_submenu_blue);
                this.T.setImageResource(R.drawable.button_submenu_blue);
                this.O.setVisibility(8);
                this.P.setVisibility(8);
                this.n.setVisibility(8);
                this.o.setVisibility(8);
                this.v.setVisibility(0);
                this.S.setVisibility(8);
                this.Y.setVisibility(8);
                this.p.setVisibility(8);
                this.r.setVisibility(0);
                this.i.setVisibility(8);
                setListAdapter(null);
                break;
        }
        ParallaxLayer = i;
        if (ParallaxLayer == 1) {
            ParallaxLayer = 3;
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ((BPApplication) getApplication()).b(this.f);
        if (this.e != null) {
            this.e.d();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        FlurryAgent.onStartSession(this, "SF8WFZVDN8HF266R2TX9");
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f = BPApplication.b();
        a();
        this.e = ((BPApplication) getApplicationContext()).k;
        this.e.a(this, R.raw.aquapets_shopping_v1);
        this.e.a(0.2f, 0.2f);
        this.e.a(true);
        if (this.f.musicOn && hasWindowFocus()) {
            this.e.a();
        }
        this.y.setText(PlayerData.csf + this.f.coins);
        this.A.setText(PlayerData.csf + (this.f.level + 1));
        this.z.setText(PlayerData.csf + this.f.pearls);
        this.Q.setImageResource(at.getIdentifier(C(), "drawable", getApplicationContext().getPackageName()));
        w();
        if (f179a && b) {
            e();
        }
    }

    private void u() {
        this.ax.get(this.d).a(com.bionicpanda.aquapets.servercommunication.SessionState.c());
        this.ax.get(this.d).b(String.valueOf(this.f.level + 1));
        this.ax.get(this.d).c(com.bionicpanda.aquapets.servercommunication.SessionState.e());
        this.ax.get(this.d).d(PlayerData.csf);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        this.f = BPApplication.b();
        if (hasFocus && this.f.musicOn) {
            this.e.a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!ao) {
            if (view == this.J) {
                finish();
                return;
            }
            if (view == this.K) {
                TutorialTipState.a(0);
                b(99);
                return;
            }
            if (view == this.g) {
                startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
                return;
            }
            if (view == this.k) {
                a(0);
                return;
            }
            if (view == this.l) {
                a(1);
                return;
            }
            if (view == this.m) {
                a(2);
                return;
            }
            if (view == this.s) {
                a(3);
                return;
            }
            if (view == this.t) {
                a(4);
                return;
            }
            if (view == this.u) {
                a(5);
                return;
            }
            if (view == this.ac) {
                if (ParallaxLayer == 4) {
                    if (ai.size() > 0) {
                        B();
                    }
                } else if (ParallaxLayer == 5) {
                    if (this.ab.getText().length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        ar = this.ab.getText().toString();
                        if (ar.compareTo(com.bionicpanda.aquapets.servercommunication.SessionState.c()) != 0) {
                            if (com.bionicpanda.aquapets.game.FriendList.c(ar)) {
                                showDialog(12);
                            } else {
                                arrayList.add(ar);
                                this.p.setVisibility(0);
                                ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(at.getString(R.string.loadingEmail));
                                ((TextView) findViewById(R.id.friendsLoadingMsg)).setTextColor(-12303292);
                                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, "username", (ArrayList<String>) arrayList);
                            }
                        } else {
                            showDialog(8);
                        }
                        this.ab.setText(PlayerData.csf);
                    }
                } else {
                    if (this.Z.getText().length() > 0) {
                        String obj = this.Z.getText().toString();
                        if (!obj.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.a())) {
                            FishingIconResolver.add(obj);
                        }
                        this.Z.setText(PlayerData.csf);
                    }
                    if (this.aa.getText().length() > 0) {
                        String obj2 = this.aa.getText().toString();
                        if (!obj2.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.a())) {
                            FishingIconResolver.add(obj2);
                        }
                        this.aa.setText(PlayerData.csf);
                    }
                    if (ag.size() > 0) {
                        aj = true;
                        z();
                    }
                    if (FishingIconResolver.size() > 0) {
                        if (!aj) {
                            A();
                        } else {
                            ak = true;
                        }
                    }
                }
                if (ParallaxLayer != 5) {
                    D();
                    this.aD = new SocialInviteContactAdapter(this);
                    setListAdapter(this.aD);
                    return;
                }
                return;
            }
            if (view == this.S) {
                aC = com.bionicpanda.aquapets.game.InviteContactDirectory.a(this.Y.getText().toString(), ParallaxLayer == 4);
                aE = true;
                this.aD = new SocialInviteContactAdapter(this);
                setListAdapter(this.aD);
                return;
            }
            if (view == this.q) {
                startActivity(new Intent(getApplicationContext(), (Class<?>) IconSelectionActivity.class));
                return;
            }
            if (view == this.W) {
                c();
                return;
            }
            if (view == this.X) {
                com.bionicpanda.aquapets.utilities.LogUtil.d("+++++++++++++++++++++++++++ twitter");
                d();
            } else if (view == this.ad) {
                b();
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        v();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (aj) {
            aj = false;
            if (ak) {
                ak = false;
                A();
            }
        }
        if (al) {
            al = false;
        }
    }

    private void b(int i) {
        if (!isFinishing()) {
            showDialog(i);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        return false;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        af.a(i, i2, intent);
    }

    public void a() {
        this.z.setText(PlayerData.csf + this.f.pearls);
        this.y.setText(PlayerData.csf + this.f.coins);
        this.A.setText(PlayerData.csf + (this.f.level + 1));
    }

    public void a(String str) {
        this.p.setVisibility(0);
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(String.format(at.getString(R.string.loadingFrndzTank), str));
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setTextColor(-12303292);
        com.bionicpanda.aquapets.servercommunication.ApiClient.f((BPApplication) getApplication(), this, str);
    }

    public void b(String str) {
        this.p.setVisibility(0);
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(String.format(at.getString(R.string.loadingFrndzWall), str));
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setTextColor(-12303292);
        com.bionicpanda.aquapets.servercommunication.ApiClient.k((BPApplication) getApplication(), this, str);
    }

    public void b() {
        this.p.setVisibility(0);
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(String.format(at.getString(R.string.loadingRandomTank), new Object[0]));
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setTextColor(-12303292);
        com.bionicpanda.aquapets.servercommunication.ApiClient.e((BPApplication) getApplication(), this);
    }

    private void v() {
        if (aF) {
            b(99);
            aF = false;
        }
        a();
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 3:
                cVar.b(at.getString(R.string.invitedTitle)).a(String.format(at.getString(R.string.fbPosted), Integer.valueOf(ai.size())));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 4:
                cVar.b(at.getString(R.string.invitedTitle)).a(String.format(at.getString(R.string.SMSSent), Integer.valueOf(ag.size())));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 5:
                cVar.b(at.getString(R.string.invitedTitle)).a(String.format(at.getString(R.string.emailSent), Integer.valueOf(FishingIconResolver.size())));
                a2 = cVar.a();
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                cVar.b(at.getString(R.string.bpapi_server_unavailable_title)).a(String.format(at.getString(R.string.noFrndTank), aw.a()));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 7:
                cVar.b(at.getString(R.string.invitedTitle)).a(String.format(at.getString(R.string.frndReqSent), ar));
                a2 = cVar.a();
                break;
            case 8:
                cVar.b(at.getString(R.string.bpapi_server_unavailable_title)).a(at.getString(R.string.inviteSelf));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 9:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar2 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar2.b(at.getString(R.string.bpapi_username_not_found_title)).a(String.format(at.getString(R.string.bpapi_username_not_found_text), ar, ar)).a(at.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar2.a();
                break;
            case 10:
                cVar.b(PlayerData.csf).a(String.format(at.getString(R.string.fbSelfPosted), new Object[0]));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 11:
                cVar.b(PlayerData.csf).a(String.format(at.getString(R.string.twPosted), new Object[0]));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 12:
                cVar.b(at.getString(R.string.alreadyFrndTitle)).a(String.format(at.getString(R.string.alreadyFrndMsg), ar));
                a2 = cVar.a();
                a2.setOnDismissListener(this);
                break;
            case 13:
                com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar3 = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
                cVar3.b(at.getString(R.string.bpapi_random_not_found_title)).a(String.format(at.getString(R.string.bpapi_random_not_found_text), new Object[0])).a(at.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar3.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(at.getDrawable(at.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(at.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.SocialActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        SocialActivity.this.c = true;
                        TutorialTipState.d();
                        boolean unused = SocialActivity.aF = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(at.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.SocialActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        SocialActivity.this.c = true;
                        TutorialTipState.e();
                        boolean unused = SocialActivity.aF = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                    }
                });
                a2 = cVar.a();
                break;
            default:
                a2 = null;
                break;
        }
        if (a2 != null) {
            a2.setCancelable(true);
            a2.setCanceledOnTouchOutside(true);
            a2.setOnDismissListener(this);
            a2.setOnCancelListener(this);
        }
        return a2;
    }

    @Override // android.app.Activity
    protected void onPrepareDialog(int i, Dialog dialog) {
        switch (i) {
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(at.getString(R.string.invitedTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(at.getString(R.string.fbPosted), Integer.valueOf(ai.size())));
                break;
            case 4:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(at.getString(R.string.invitedTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(at.getString(R.string.SMSSent), Integer.valueOf(ag.size())));
                break;
            case 5:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(at.getString(R.string.invitedTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(at.getString(R.string.emailSent), Integer.valueOf(FishingIconResolver.size())));
                break;
            case 7:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(at.getString(R.string.invitedTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(at.getString(R.string.frndReqSent), ar));
                break;
            case 9:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(at.getString(R.string.bpapi_username_not_found_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(at.getString(R.string.bpapi_username_not_found_text), ar, ar));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(TutorialTipState.a());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(TutorialTipState.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(at.getDrawable(at.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
                break;
            default:
                dialog = null;
                break;
        }
        if (dialog != null) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(this);
        }
    }

    private void w() {
        com.bionicpanda.aquapets.utilities.LogUtil.a("POPULATING FRIENDS", new Object[0]);
        this.f = BPApplication.b();
        this.ax = new ArrayList<>(com.bionicpanda.aquapets.game.FriendList.a());
        com.bionicpanda.aquapets.game.FriendProfile adVar = new com.bionicpanda.aquapets.game.FriendProfile();
        adVar.a(com.bionicpanda.aquapets.servercommunication.SessionState.c());
        adVar.b(String.valueOf(this.f.level + 1));
        adVar.c(com.bionicpanda.aquapets.servercommunication.SessionState.e());
        adVar.d(PlayerData.csf);
        this.ax.add(adVar);
        Collections.sort(this.ax, Collections.reverseOrder());
        this.d = this.ax.indexOf(adVar);
        this.ay = new SocialFriendListAdapter(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        aA = new ArrayList<>();
        aB = new ArrayList<>();
        aE = false;
        com.bionicpanda.aquapets.game.InviteContactDirectory.a(getContentResolver(), an);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (at.a(this.f.fbId)) {
            RodCatalog = af.b();
            HashMap hashMap = new HashMap();
            hashMap.put("fbid", RodCatalog);
            com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, hashMap);
        }
        Iterator<String> it = as.iterator();
        while (it.hasNext()) {
            if (!com.bionicpanda.aquapets.game.FriendList.b(it.next())) {
                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, as);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(boolean z) {
        if (!z) {
            aA = com.bionicpanda.aquapets.game.InviteContactDirectory.a(z);
            if (aA.size() > 0) {
                Collections.sort(aA);
                this.aD = new SocialInviteContactAdapter(this);
                ap = false;
                return;
            }
            ap = true;
            this.o.setVisibility(8);
            this.O.setVisibility(8);
            this.P.setVisibility(8);
            this.S.setVisibility(8);
            this.Y.setVisibility(8);
            this.i.setVisibility(0);
            return;
        }
        aB = com.bionicpanda.aquapets.game.InviteContactDirectory.a(z);
        Collections.sort(aB);
        this.aD = new SocialInviteContactAdapter(this);
    }

    private void z() {
        SmsManager smsManager = SmsManager.getDefault();
        for (int i = 0; i < ag.size(); i++) {
            smsManager.sendTextMessage(ag.get(i), null, String.format(at.getString(R.string.SMSBody), com.bionicpanda.aquapets.servercommunication.SessionState.c()) + at.getString(R.string.inviteLink), null, null);
        }
        showDialog(4);
        ag.clear();
    }

    private void A() {
        if (!al) {
            al = true;
        }
        this.p.setVisibility(0);
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setText(at.getString(R.string.loadingEmail));
        ((TextView) findViewById(R.id.friendsLoadingMsg)).setTextColor(-12303292);
        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, "email", FishingIconResolver);
        al = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        af.a("http://bit.ly/ICWv9q", String.format(at.getString(R.string.wallPostBody), com.bionicpanda.aquapets.servercommunication.SessionState.c()), ai);
        showDialog(3);
        for (int size = ai.size(); size > 0; size--) {
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Facebook");
        }
        ai.clear();
    }

    public void c() {
        af.a("http://bit.ly/ICWv9q", String.format(at.getString(R.string.fbSelfWall), com.bionicpanda.aquapets.servercommunication.SessionState.c()));
        showDialog(10);
    }

    public void d() {
        new Thread() { // from class: com.bionicpanda.aquapets.activity.SocialActivity.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                boolean z = false;
                String twitterToken = SocialActivity.this.f.getTwitterToken();
                String twitterTokenSecret = SocialActivity.this.f.getTwitterTokenSecret();
                com.bionicpanda.aquapets.utilities.LogUtil.a("TOKEN, SECRET: " + twitterToken + "," + twitterTokenSecret, new Object[0]);
                if (twitterToken != null && twitterTokenSecret != null && !twitterToken.equals(DataFileConstants.NULL_CODEC) && !twitterTokenSecret.equals(DataFileConstants.NULL_CODEC)) {
                    AccessToken accessToken = new AccessToken(twitterToken, twitterTokenSecret);
                    Twitter twitterFactory = new TwitterFactory().getInstance();
                    twitterFactory.setOAuthConsumer("SkHu6LESTetaqdVv7MoZ9w", "ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao");
                    twitterFactory.setOAuthAccessToken(accessToken);
                    try {
                        twitterFactory.getAccountSettings();
                        z = true;
                    } catch (TwitterException e) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("TWITTER ERROR: " + e);
                    }
                }
                if (z) {
                    SocialActivity.this.e();
                    return;
                }
                SocialActivity.f179a = true;
                Intent intent = new Intent(SocialActivity.this.getApplicationContext(), (Class<?>) PrepareTwitterOAuthActivity.class);
                intent.putExtra(PrepareTwitterOAuthActivity.f162a, PrepareTwitterOAuthActivity.d);
                SocialActivity.this.startActivity(intent.addFlags(65536));
            }
        }.start();
    }

    public void e() {
        new Thread() { // from class: com.bionicpanda.aquapets.activity.SocialActivity.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                ConfigurationBuilder configurationBuilder = new ConfigurationBuilder();
                configurationBuilder.setOAuthConsumerKey("SkHu6LESTetaqdVv7MoZ9w").setOAuthConsumerSecret("ECEqPgFRl36VjuavHel7u9j1ZJLBeplsPk2HJoOao").setOAuthAccessToken(SocialActivity.this.f.getTwitterToken()).setOAuthAccessTokenSecret(SocialActivity.this.f.getTwitterTokenSecret());
                try {
                    Status updateStatus = new TwitterFactory(configurationBuilder.build()).getInstance().updateStatus(String.format(SocialActivity.at.getString(R.string.fbSelfWall), com.bionicpanda.aquapets.servercommunication.SessionState.c()));
                    if (updateStatus.getId() != 0) {
                        SocialActivity.this.av.post(new Runnable() { // from class: com.bionicpanda.aquapets.activity.SocialActivity.5.1
                            @Override // java.lang.Runnable
                            public void run() {
                                SocialActivity.this.showDialog(11);
                            }
                        });
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("Return from Twitter FAILED: " + updateStatus.toString(), new Object[0]);
                    }
                } catch (Exception e) {
                    com.bionicpanda.aquapets.utilities.LogUtil.a("Verification Return from Twitter (with saved access token) FAIL: " + e.toString(), new Object[0]);
                }
            }
        }.start();
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        String str2;
        String str3;
        JSONException e;
        com.bionicpanda.aquapets.utilities.LogUtil.c("RETURNED TO UI SUCCESS WITH CODE: " + i + "  " + str + "  " + jSONObject);
        switch (i) {
            case 20000:
                if ("bpapi_success_get_friend_list".equalsIgnoreCase(str)) {
                    com.bionicpanda.aquapets.utilities.LogUtil.c("SocialActivity -- Updating Friends List with new data from server.");
                    w();
                    if (ParallaxLayer == 0) {
                        a(0);
                        break;
                    }
                } else if ("bpapi_success_send_friend_req".equalsIgnoreCase(str)) {
                    try {
                        String string = jSONObject.getString("invite_id");
                        if (ParallaxLayer == 3) {
                            if (FishingIconResolver != null && FishingIconResolver.size() > 0) {
                                Intent intent = new Intent("android.intent.action.SEND");
                                String a2 = at.a(FishingIconResolver, ",");
                                String format = String.format("%s %s%s%s%s%s", String.format(getString(R.string.invite_copy), com.bionicpanda.aquapets.servercommunication.SessionState.c()), getString(R.string.referral_url_email), "%2526", "invite_id", "%253D", string);
                                com.bionicpanda.aquapets.utilities.LogUtil.c("=====================================================");
                                com.bionicpanda.aquapets.utilities.LogUtil.c("CREATING INVITE EMAIL TO: " + a2);
                                com.bionicpanda.aquapets.utilities.LogUtil.c("BODY:" + format);
                                com.bionicpanda.aquapets.utilities.LogUtil.c("=====================================================");
                                intent.setType("plain/text");
                                intent.putExtra("android.intent.extra.SUBJECT", at.getString(R.string.emailSubject));
                                intent.putExtra("android.intent.extra.TEXT", format);
                                intent.putExtra("android.intent.extra.EMAIL", (String[]) FishingIconResolver.toArray(new String[FishingIconResolver.size()]));
                                startActivity(Intent.createChooser(intent, "Sending emails..."));
                                for (int size = FishingIconResolver.size(); size > 0; size--) {
                                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Email");
                                }
                                FishingIconResolver.clear();
                                this.p.setVisibility(8);
                            }
                        } else if (ParallaxLayer == 5 && !at.a(ar)) {
                            this.p.setVisibility(8);
                            showDialog(7);
                            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Username");
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    al = false;
                    break;
                } else if ("bpapi_success_set_profile_data".equalsIgnoreCase(str)) {
                    if (!at.a(RodCatalog)) {
                        this.f.fbId = RodCatalog;
                        RodCatalog = null;
                        break;
                    }
                } else if (str.equalsIgnoreCase("bpapi_success_get_friend_tank")) {
                    this.p.setVisibility(8);
                    String str4 = PlayerData.csf;
                    try {
                        if (jSONObject.has("tank_data")) {
                            str4 = jSONObject.getString("tank_data");
                        }
                        if (jSONObject.has(TapjoyConstants.TJC_TIMESTAMP)) {
                            this.f.checkNewVisit(((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000);
                        }
                    } catch (JSONException e3) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR PARSING JSON FROM SERVER: " + e3.toString());
                    }
                    if (str4 == null || str4.length() <= 0 || str4.equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
                        b(6);
                        break;
                    } else {
                        Intent intent2 = new Intent(getApplicationContext(), (Class<?>) FriendTankActivity.class);
                        intent2.addFlags(536870912);
                        intent2.putExtra("friendName", aw.a());
                        intent2.putExtra("tankData", str4);
                        intent2.putExtra("isRandom", false);
                        intent2.putExtra("canAddAsFriend", false);
                        startActivity(intent2.addFlags(65536));
                        break;
                    }
                } else if (str.equalsIgnoreCase("bpapi_success_get_random_tank")) {
                    this.p.setVisibility(8);
                    try {
                        if (!jSONObject.has("username")) {
                            str2 = PlayerData.csf;
                        } else {
                            str2 = jSONObject.getString("username");
                        }
                        try {
                            if (!jSONObject.has("tank_data")) {
                                str3 = PlayerData.csf;
                            } else {
                                str3 = jSONObject.getString("tank_data");
                            }
                            try {
                                if (jSONObject.has(TapjoyConstants.TJC_TIMESTAMP)) {
                                    this.f.checkNewVisit(((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000);
                                }
                            } catch (JSONException e4) {
                                e = e4;
                                com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR PARSING JSON FROM SERVER: " + e.toString());
                                if (!str2.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.c())) {
                                }
                                b();
                                return;
                            }
                        } catch (JSONException e5) {
                            str3 = PlayerData.csf;
                            e = e5;
                        }
                    } catch (JSONException e6) {
                        str2 = PlayerData.csf;
                        str3 = PlayerData.csf;
                        e = e6;
                    }
                    if (!str2.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.c()) || com.bionicpanda.aquapets.game.FriendList.c(str2) || str2 == null || str2.length() <= 0 || str2.equalsIgnoreCase(DataFileConstants.NULL_CODEC) || str3 == null || str3.length() <= 0 || str3.equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
                        b();
                    } else {
                        Intent intent3 = new Intent(getApplicationContext(), (Class<?>) FriendTankActivity.class);
                        intent3.addFlags(536870912);
                        intent3.putExtra("friendName", str2);
                        intent3.putExtra("tankData", str3);
                        intent3.putExtra("isRandom", true);
                        intent3.putExtra("canAddAsFriend", true);
                        startActivity(intent3.addFlags(65536));
                        break;
                    }
                } else if ("bpapi_success_send_muted_user".equalsIgnoreCase(str)) {
                    com.bionicpanda.aquapets.game.FriendList.a(aw.a(), true);
                    aw.a(true);
                    break;
                } else if ("bpapi_success_send_unmuted_user".equalsIgnoreCase(str)) {
                    com.bionicpanda.aquapets.game.FriendList.a(aw.a(), false);
                    aw.a(false);
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_get_wall")) {
                    this.p.setVisibility(8);
                    Intent intent4 = new Intent(getApplicationContext(), (Class<?>) TankWallActivity.class);
                    intent4.addFlags(536870912);
                    intent4.putExtra("isSelf", false);
                    intent4.putExtra("isFriend", true);
                    intent4.putExtra("owner", aw.a());
                    startActivity(intent4.addFlags(65536));
                    break;
                }
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject, String str2) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("RETURNED TO UI FAILURE WITH CODE: " + i + "  " + str + "  " + jSONObject);
        this.p.setVisibility(8);
        this.h.setVisibility(0);
        switch (i) {
            case 50001:
                b(13);
                break;
            case 60009:
                al = false;
                b(9);
                break;
        }
    }

    private String C() {
        String e = com.bionicpanda.aquapets.servercommunication.SessionState.e();
        if (e.length() == 0) {
            Map<String, Integer> unlockedFish = this.f.getUnlockedFish();
            Iterator<Map.Entry<String, Integer>> it = unlockedFish.entrySet().iterator();
            int size = unlockedFish.size();
            if (size == 0) {
                e = "angelfish01";
            } else {
                int nextInt = new Random().nextInt(size);
                for (int i = 0; i < nextInt; i++) {
                    it.next();
                }
                e = it.next().getKey();
            }
            com.bionicpanda.aquapets.servercommunication.SessionState.d("fish_icon_" + e);
            BPApplication.b().userIcon = com.bionicpanda.aquapets.servercommunication.SessionState.e();
        }
        return e;
    }

    private void D() {
        int i = 0;
        while (true) {
            if (i < (ParallaxLayer == 4 ? aB.size() : aA.size())) {
                if (ParallaxLayer == 4) {
                    aB.get(i).a(false);
                } else {
                    aA.get(i).a(false);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public boolean f() {
        return ParallaxLayer == 0;
    }

    public void g() {
        new SocialFacebookFriendsTask(this).execute(new Object[0]);
    }
}

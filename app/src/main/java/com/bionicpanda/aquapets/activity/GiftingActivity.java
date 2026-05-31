package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.af;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.BPListActivity;
import com.bionicpanda.aquapets.utilities.at;
import com.facebook.widget.PlacePickerFragment;
import com.flurry.org.codehaus.jackson.util.BufferRecycler;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class GiftingActivity extends BPListActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, Animation.AnimationListener {
    private static int M = 0;
    private static boolean R;
    private com.bionicpanda.aquapets.utilities.aa B;
    private String[] C;
    private HashMap<String, af> D;
    private q H;
    private q I;
    private r J;
    private String N;
    private String O;
    private HashMap<String, Long> P;
    private HashMap<String, Long> Q;
    private long S;
    private int T;
    private int U;
    private int V;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f148a;
    AlphaAnimation b;
    AlphaAnimation c;
    AlphaAnimation d;
    AlphaAnimation e;
    AlphaAnimation f;
    AlphaAnimation g;
    private EditText m;
    private EditText n;
    private Button o;
    private Button p;
    private Button q;
    private Button r;
    private Button s;
    private TextView t;
    private RelativeLayout u;
    private ProgressBar v;
    private ProgressBar w;
    private int x;
    private int y = -1;
    private int z = 0;
    private int A = 0;
    private ArrayList<com.bionicpanda.aquapets.game.InviteContact> E = new ArrayList<>();
    private ArrayList<com.bionicpanda.aquapets.game.ad> F = new ArrayList<>();
    private ArrayList<com.bionicpanda.aquapets.game.InviteContact> G = new ArrayList<>();
    private boolean K = false;
    private boolean L = false;
    private boolean W = false;

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n();
        setContentView(R.layout.gifting);
        Intent intent = getIntent();
        R = false;
        if (intent.hasExtra("receiver")) {
            this.N = intent.getStringExtra("receiver");
            if (!this.N.equalsIgnoreCase("unknown")) {
                R = true;
            } else {
                this.N = null;
            }
        }
        if (intent.hasExtra(TapjoyConstants.TJC_TIMESTAMP)) {
            this.S = intent.getLongExtra(TapjoyConstants.TJC_TIMESTAMP, 0L);
            com.bionicpanda.aquapets.utilities.LogUtil.a("currTime = " + new Date(this.S), new Object[0]);
        }
        this.u = (RelativeLayout) findViewById(R.id.userSelectionLayout);
        if (R) {
            this.u.setVisibility(8);
        }
        this.s = (Button) findViewById(R.id.buttonSendKnown);
        this.s.setOnClickListener(this);
        if (R) {
            this.s.setVisibility(0);
            setListAdapter(null);
        }
        this.o = (Button) findViewById(R.id.tabContacts);
        this.o.setTypeface(BPApplication.a());
        this.o.setOnClickListener(this);
        this.p = (Button) findViewById(R.id.tabFacebook);
        this.p.setTypeface(BPApplication.a());
        this.p.setOnClickListener(this);
        this.q = (Button) findViewById(R.id.tabNickname);
        this.q.setTypeface(BPApplication.a());
        this.q.setOnClickListener(this);
        this.r = (Button) findViewById(R.id.buttonSend);
        this.r.setTypeface(BPApplication.a());
        this.r.setOnClickListener(this);
        this.v = (ProgressBar) findViewById(R.id.progressLoading);
        this.w = (ProgressBar) findViewById(R.id.progressGifting);
        this.m = (EditText) findViewById(R.id.searchEntry);
        this.m.setTypeface(BPApplication.a());
        this.m.addTextChangedListener(new TextWatcher() { // from class: com.bionicpanda.aquapets.activity.GiftingActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String obj = editable.toString();
                switch (GiftingActivity.this.x) {
                    case 1:
                        GiftingActivity.this.E = com.bionicpanda.aquapets.game.InviteContactDirectory.a(obj, false);
                        GiftingActivity.this.I.a(GiftingActivity.this.E);
                        break;
                    case 2:
                        GiftingActivity.this.G = com.bionicpanda.aquapets.game.InviteContactDirectory.a(obj, true);
                        GiftingActivity.this.H.a(GiftingActivity.this.G);
                        break;
                    case 3:
                        GiftingActivity.this.F = com.bionicpanda.aquapets.game.ae.d(obj);
                        GiftingActivity.this.J.a(GiftingActivity.this.F);
                        break;
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        this.n = (EditText) findViewById(R.id.textEntry);
        this.n.setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.giftingTitle)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textUsing)).setTypeface(BPApplication.a());
        this.t = (TextView) findViewById(R.id.textEntryPrompt);
        this.t.setTypeface(BPApplication.a());
        ((ImageView) findViewById(R.id.backButton)).setOnClickListener(this);
        ((Button) findViewById(R.id.buttonSend)).setOnClickListener(this);
        ((ImageView) findViewById(R.id.helpButton)).setOnClickListener(this);
        h();
        g();
        a();
        this.I = new q(this, this.E);
        this.H = new q(this, this.G);
        this.J = new r(this, this.F);
        o();
        b(1);
        this.W = false;
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        j();
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        n();
        i();
        if (R && !a(com.bionicpanda.aquapets.game.ae.d(this.N).get(0))) {
            a(7);
        }
        this.h = ((BPApplication) getApplicationContext()).k;
        this.h.a(getApplicationContext(), R.raw.aquapets_shopping_v1);
        this.h.a(0.2f, 0.2f);
        this.h.a(true);
        if (j.musicOn && hasWindowFocus()) {
            this.h.a();
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    private void b(int i) {
        switch (i) {
            case 1:
                this.o.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_yellow));
                this.p.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_blue));
                this.q.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_blue));
                if (this.x != i) {
                    this.m.setText(PlayerData.csf);
                    this.t.setVisibility(0);
                    this.t.setText(this.k.getString(R.string.gifting_textentry_email));
                    this.n.setVisibility(0);
                    this.n.setText(PlayerData.csf);
                }
                this.I.a();
                setListAdapter(this.I);
                break;
            case 2:
                this.p.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_yellow));
                this.o.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_blue));
                this.q.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_blue));
                if (this.x != i) {
                    this.m.setText(PlayerData.csf);
                    this.t.setVisibility(4);
                    this.n.setVisibility(4);
                }
                if (!this.B.c()) {
                    this.B.a();
                } else {
                    new s(this).execute(new Object[0]);
                }
                this.H.a();
                setListAdapter(this.H);
                this.H.notifyDataSetChanged();
                break;
            case 3:
                this.q.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_yellow));
                this.p.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_blue));
                this.o.setBackgroundDrawable(this.k.getDrawable(R.drawable.button_submenu_blue));
                if (this.x != i) {
                    this.m.setText(PlayerData.csf);
                    this.t.setVisibility(4);
                    this.n.setVisibility(4);
                }
                this.J.a();
                setListAdapter(this.J);
                break;
        }
        this.x = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (M == 0 && !this.K) {
            int id = view.getId();
            if (id >= 10000 && id <= this.D.size() + 10000) {
                c(id);
                return;
            }
            switch (id) {
                case R.id.helpButton /* 2131230764 */:
                    this.i.a(5);
                    TutorialTipState.a(7);
                    a(99);
                    break;
                case R.id.backButton /* 2131230857 */:
                    finish();
                    break;
                case R.id.buttonSendKnown /* 2131230865 */:
                    if (at.a(this.N)) {
                        a(7);
                        break;
                    } else if (this.y < 0) {
                        a(5);
                        break;
                    } else if (!a(String.format("%d|%s", 3000, this.N))) {
                        a(7);
                        break;
                    } else {
                        M = 3000;
                        com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, this.C[this.y], "username", this.N);
                        break;
                    }
                case R.id.buttonSend /* 2131230868 */:
                    if (this.y < 0) {
                        a(5);
                        break;
                    } else {
                        switch (this.x) {
                            case 1:
                                f();
                                break;
                            case 2:
                                e();
                                break;
                            case 3:
                                e();
                                break;
                        }
                    }
                case R.id.tabContacts /* 2131230879 */:
                    if (this.x != 1) {
                        b(1);
                        break;
                    }
                    break;
                case R.id.tabFacebook /* 2131230880 */:
                    if (this.x != 2) {
                        b(2);
                        break;
                    }
                    break;
                case R.id.tabNickname /* 2131230881 */:
                    if (this.x != 3) {
                        b(3);
                        break;
                    }
                    break;
            }
        }
    }

    private void e() {
        af afVar = this.D.get(this.C[this.y]);
        switch (this.x) {
            case 1:
                if (M == 1000) {
                    com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, afVar.a(), "email", this.N);
                    break;
                } else {
                    com.bionicpanda.aquapets.servercommunication.ApiClient.h((BPApplication) getApplication(), this, afVar.a());
                    break;
                }
            case 2:
                com.bionicpanda.aquapets.game.InviteContact b = this.H.b();
                if (b == null) {
                    a(6);
                    break;
                } else {
                    this.N = b.a();
                    if (!a(String.format("%d|%s", Integer.valueOf(BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN), this.N))) {
                        a(7);
                        break;
                    } else {
                        M = BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN;
                        com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, afVar.a(), "facebook", this.N);
                        k();
                        break;
                    }
                }
            case 3:
                com.bionicpanda.aquapets.game.ad b2 = this.J.b();
                if (b2 == null) {
                    a(6);
                    break;
                } else {
                    this.N = b2.a();
                    if (!a(String.format("%d|%s", 3000, this.N))) {
                        a(7);
                        break;
                    } else {
                        M = 3000;
                        com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, afVar.a(), "username", this.N);
                        k();
                        break;
                    }
                }
        }
    }

    private void f() {
        switch (this.x) {
            case 1:
                this.N = this.n.getText().toString().trim();
                M = PlacePickerFragment.DEFAULT_RADIUS_IN_METERS;
                if (at.a(this.N)) {
                    com.bionicpanda.aquapets.game.InviteContact b = this.I.b();
                    if (b == null) {
                        a(6);
                        M = 0;
                        break;
                    } else {
                        this.N = b.d();
                        if (at.a(this.N)) {
                            this.N = b.c();
                            M = 1500;
                        }
                    }
                }
                if (this.N.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.a())) {
                    a(8);
                    this.N = null;
                    M = 0;
                    break;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.N);
                    if (M == 1000) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, "email", (ArrayList<String>) arrayList);
                    } else {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, "sms", (ArrayList<String>) arrayList);
                    }
                    k();
                    break;
                }
            case 2:
                com.bionicpanda.aquapets.game.InviteContact b2 = this.H.b();
                if (b2 == null) {
                    a(6);
                    break;
                } else {
                    this.N = b2.a();
                    M = BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(this.N);
                    com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, "facebook", (ArrayList<String>) arrayList2);
                    k();
                    break;
                }
        }
    }

    private void g() {
        TextView textView = (TextView) findViewById(R.id.pearltext);
        textView.setTypeface(BPApplication.a());
        textView.setText(PlayerData.csf + j.pearls);
        TextView textView2 = (TextView) findViewById(R.id.cointext);
        textView2.setTypeface(BPApplication.a());
        textView2.setText(PlayerData.csf + j.coins);
        TextView textView3 = (TextView) findViewById(R.id.leveltext);
        textView3.setTypeface(BPApplication.a());
        textView3.setText(PlayerData.csf + (j.level + 1));
    }

    private void h() {
        this.B = new com.bionicpanda.aquapets.utilities.aa(this);
    }

    protected void a() {
        new t(this).execute(new Object[0]);
        this.F = com.bionicpanda.aquapets.game.ae.a();
        Collections.sort(this.F, Collections.reverseOrder());
    }

    private void i() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.giftSelectionLayout);
        LayoutInflater layoutInflater = (LayoutInflater) getSystemService("layout_inflater");
        this.D = ((BPApplication) getApplication()).v().a(true, false);
        this.C = ((BPApplication) getApplication()).v().b(true, false);
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("aqua_pets_PREFS", 0);
        this.P = new HashMap<>();
        if (sharedPreferences.contains("gifts")) {
            String string = sharedPreferences.getString("gifts", PlayerData.csf);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Gifting -- Parsing Gift history", new Object[0]);
            for (String str : string.split("\\&")) {
                if (!at.a(str)) {
                    String[] split = str.split("\\=");
                    String str2 = split[0];
                    long parseLong = Long.parseLong(split[1]);
                    boolean z = false;
                    Date date = new Date(this.S);
                    Date date2 = new Date(parseLong);
                    if (date.getDate() > date2.getDate() && date.getMonth() >= date2.getMonth() && date.getYear() >= date2.getYear()) {
                        z = true;
                    } else if (date.getMonth() > date2.getMonth() && date.getYear() == date2.getYear()) {
                        z = true;
                    } else if (date.getYear() > date2.getYear()) {
                        z = true;
                    }
                    if (!z) {
                        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("\t%s: %dms remaining", str2, Long.valueOf(this.S - parseLong)), new Object[0]);
                        this.P.put(str2, Long.valueOf(parseLong));
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("\t%s: READY!!", str2), new Object[0]);
                    }
                }
            }
        }
        this.Q = new HashMap<>();
        if (sharedPreferences.contains("giftReceivers")) {
            String string2 = sharedPreferences.getString("giftReceivers", PlayerData.csf);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Gifting -- Parsing Gift Receiver history", new Object[0]);
            for (String str3 : string2.split("\\&")) {
                if (!at.a(str3)) {
                    String[] split2 = str3.split("\\=");
                    String str4 = split2[0];
                    long parseLong2 = Long.parseLong(split2[1]);
                    boolean z2 = false;
                    Date date3 = new Date(this.S);
                    Date date4 = new Date(parseLong2);
                    if (date3.getDate() > date4.getDate() && date3.getMonth() >= date4.getMonth() && date3.getYear() >= date4.getYear()) {
                        z2 = true;
                    } else if (date3.getMonth() > date4.getMonth() && date3.getYear() == date4.getYear()) {
                        z2 = true;
                    } else if (date3.getYear() > date4.getYear()) {
                        z2 = true;
                    }
                    if (!z2) {
                        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("\t%s: %dms remaining", str4, Long.valueOf(this.S - parseLong2)), new Object[0]);
                        this.Q.put(str4, Long.valueOf(parseLong2));
                    } else {
                        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("\t%s: READY!!", str4), new Object[0]);
                    }
                }
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("========================================================", new Object[0]);
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("GIFTING -- # of Gifts: %d", Integer.valueOf(this.C.length)), new Object[0]);
        linearLayout.removeAllViews();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.C.length) {
                String str5 = this.C[i2];
                af afVar = this.D.get(str5);
                com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("\tGift[%s]: %s", str5, afVar), new Object[0]);
                View a2 = afVar.a(layoutInflater);
                if (j.level + 1 < afVar.d()) {
                    ((RelativeLayout) a2.findViewById(R.id.lockLayout)).setVisibility(0);
                } else if (com.bionicpanda.aquapets.game.ae.b() < afVar.k()) {
                    ((ImageView) a2.findViewById(R.id.imageLock)).setImageResource(R.drawable.icon_social_lock);
                    ((TextView) a2.findViewById(R.id.textLevel)).setText(PlayerData.csf + afVar.k());
                    ((RelativeLayout) a2.findViewById(R.id.lockLayout)).setVisibility(0);
                } else {
                    ((RelativeLayout) a2.findViewById(R.id.lockLayout)).setVisibility(8);
                }
                if (this.P.containsKey(str5)) {
                    ((ImageView) a2.findViewById(R.id.imageGiftBackground)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
                    ((ImageView) a2.findViewById(R.id.imageGift)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
                }
                a2.setId(i2 + 10000);
                a2.setOnClickListener(this);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(5);
                layoutParams.setMargins(20, 0, 0, 0);
                linearLayout.addView(a2, layoutParams);
                i = i2 + 1;
            } else {
                com.bionicpanda.aquapets.utilities.LogUtil.a("========================================================", new Object[0]);
                return;
            }
        }
    }

    private void j() {
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("aqua_pets_PREFS", 0);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : this.P.keySet()) {
            if (z) {
                z = !z;
            } else {
                sb.append("&");
            }
            sb.append(String.format("%s=%d", str, this.P.get(str)));
        }
        String sb2 = sb.toString();
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("Saving Gift History: %s", sb2), new Object[0]);
        StringBuilder sb3 = new StringBuilder();
        boolean z2 = true;
        for (String str2 : this.Q.keySet()) {
            if (z2) {
                z2 = !z2;
            } else {
                sb3.append("&");
            }
            sb3.append(String.format("%s=%d", str2, this.Q.get(str2)));
        }
        String sb4 = sb3.toString();
        com.bionicpanda.aquapets.utilities.LogUtil.a(String.format("Saving Gift Receiver History: %s", sb4), new Object[0]);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("gifts", sb2);
        edit.putString("giftReceivers", sb4);
        edit.commit();
    }

    private void c(int i) {
        if (i >= 10000 && i <= this.D.size() + 10000) {
            int i2 = i - 10000;
            af afVar = this.D.get(this.C[i2]);
            if (this.y >= 0) {
                ((ImageView) findViewById(this.y + 10000).findViewById(R.id.imageSelected)).setVisibility(8);
            }
            if (this.y == i2) {
                this.y = -1;
                return;
            }
            this.z = afVar.d();
            this.A = afVar.k();
            if (this.z > j.level + 1) {
                a(4);
                return;
            }
            if (afVar.k() > com.bionicpanda.aquapets.game.ae.b()) {
                this.T = i2;
                a(9);
                return;
            }
            if (afVar.i().equalsIgnoreCase("coins") && afVar.j() > j.coins) {
                this.T = i2;
                a(10);
            } else if (afVar.i().equalsIgnoreCase("pearls") && afVar.j() > j.pearls) {
                this.T = i2;
                a(10);
            } else if (this.P.containsKey(afVar.a())) {
                a(3);
            } else {
                ((ImageView) findViewById(i).findViewById(R.id.imageSelected)).setVisibility(0);
                this.y = i2;
            }
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, com.bionicpanda.aquapets.utilities.f
    public void a(int i, String str, JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("GiftingActivity - Network Success: CODE=%d MSG=%s BODY=%s", Integer.valueOf(i), str, jSONObject));
        if ("bpapi_success_shorten_url".equalsIgnoreCase(str)) {
            try {
                String string = jSONObject.getString("id");
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Newly shortened URL: %s", string));
                switch (M) {
                    case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                    case 1500:
                        String format = String.format("%s %s", String.format(this.k.getString(R.string.gifting_copy), com.bionicpanda.aquapets.servercommunication.SessionState.c()), string);
                        af afVar = this.D.get(this.C[this.y]);
                        String insertImage = MediaStore.Images.Media.insertImage(getContentResolver(), afVar.a(this.k), "title", afVar.a((BPApplication) getApplication()));
                        Intent intent = new Intent("android.intent.action.SEND");
                        if (!at.a(insertImage)) {
                            intent.putExtra("android.intent.extra.STREAM", Uri.parse(insertImage));
                            intent.setType("image/png");
                        } else {
                            intent.setType("plain/text");
                        }
                        intent.putExtra("android.intent.extra.SUBJECT", this.k.getString(R.string.gifting_header));
                        intent.putExtra("android.intent.extra.TEXT", format);
                        if (M == 1000) {
                            intent.putExtra("android.intent.extra.EMAIL", new String[]{this.N});
                        } else {
                            intent.putExtra("sms-body", format);
                        }
                        startActivity(Intent.createChooser(intent, "Sending emails..."));
                        a(afVar);
                        String str2 = "SMS";
                        if (M == 2000) {
                            str2 = "Facebook";
                        } else if (M == 3000) {
                            str2 = "Username";
                        } else if (M == 1000) {
                            str2 = "Email";
                        }
                        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a(String.format("Gift/%s", str2));
                        com.bionicpanda.aquapets.utilities.FlurryAnalytics.b(str2, afVar.a());
                        a(2);
                        this.i.a(4);
                        a(true);
                        break;
                    case BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN /* 2000 */:
                        String format2 = String.format(this.k.getString(R.string.gifting_copy), com.bionicpanda.aquapets.servercommunication.SessionState.c());
                        af afVar2 = this.D.get(this.C[this.y]);
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Sending Gift to Facebook Friend: ID=%s URL=%s, MSG=%s, PIC=%s", this.N, string, format2, afVar2.a(this.k)));
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Posting Invite+Gift to wall.  Result = %s", this.B.a(this.N, string, format2, afVar2.b(this.k))));
                        a(afVar2);
                        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Gift/Facebook");
                        com.bionicpanda.aquapets.utilities.FlurryAnalytics.b("Facebook", afVar2.a());
                        a(2);
                        this.i.a(4);
                        a(true);
                        break;
                    case 3000:
                        l();
                        break;
                }
            } catch (JSONException e) {
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("ERROR: Error attempting to get shortened URL from response. JSON=%s", jSONObject));
                com.bionicpanda.aquapets.utilities.LogUtil.a(e);
                a(1);
                this.i.a(7);
                a(false);
                return;
            }
        }
        if ("bpapi_success_send_gift".equalsIgnoreCase(str)) {
            switch (M) {
                case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                case 1500:
                case BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN /* 2000 */:
                    try {
                        StringBuilder sb = new StringBuilder();
                        if (M == 1500) {
                            sb.append(this.k.getString(R.string.referral_url_mmsgift));
                        } else if (M == 1000) {
                            sb.append(this.k.getString(R.string.referral_url_emailgift));
                        } else {
                            sb.append(this.k.getString(R.string.referral_url_facebookgift));
                        }
                        if (M != 2000) {
                            sb.append(String.format("%s%s%s%s", "%2526", "invite_id", "%253D", this.O));
                        }
                        sb.append(String.format("%s%s%s%s", "%2526", "gift_id", "%253D", jSONObject.getJSONObject("gift").getString("uuid")));
                        com.bionicpanda.aquapets.servercommunication.ApiClient.j((BPApplication) getApplication(), this, sb.toString());
                        break;
                    } catch (JSONException e2) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("ERROR: Error when attempting to parse Gift ID from response.  JSON=%s", jSONObject));
                        com.bionicpanda.aquapets.utilities.LogUtil.a(e2);
                        a(1);
                        this.i.a(7);
                        a(false);
                        return;
                    }
                case 3000:
                    af afVar3 = this.D.get(this.C[this.y]);
                    a(afVar3);
                    a(2);
                    this.i.a(4);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.b("Friend", afVar3.a());
                    a(true);
                    break;
            }
        }
        if ("bpapi_success_send_friend_req".equalsIgnoreCase(str)) {
            switch (M) {
                case PlacePickerFragment.DEFAULT_RADIUS_IN_METERS /* 1000 */:
                case 1500:
                    try {
                        this.O = jSONObject.getString("invite_id");
                        e();
                        break;
                    } catch (JSONException e3) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR: JSON Exception while attempting to get Invite ID for gifting via sms/email/facebook");
                        com.bionicpanda.aquapets.utilities.LogUtil.a(e3);
                        a(1);
                        this.i.a(7);
                        a(false);
                        return;
                    }
                default:
                    a(false);
                    break;
            }
        }
    }

    private void k() {
        this.r.setBackgroundResource(R.drawable.button_buy_or_sell_press);
        this.w.setVisibility(0);
        this.m.setFocusable(false);
        this.m.setFocusableInTouchMode(false);
        this.n.setFocusable(false);
        this.n.setFocusableInTouchMode(false);
    }

    private void a(boolean z) {
        if (z && this.D.get(this.C[this.y]).l()) {
            this.P.put(this.C[this.y], Long.valueOf(this.S));
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(this.y + 10000);
            ((ImageView) relativeLayout.findViewById(R.id.imageGiftBackground)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            ((ImageView) relativeLayout.findViewById(R.id.imageGift)).setColorFilter(-7829368, PorterDuff.Mode.MULTIPLY);
            this.Q.put(String.format("%d|%s", Integer.valueOf(M), this.N), Long.valueOf(this.S));
            if (this.x == 1) {
                this.I.notifyDataSetChanged();
            } else if (this.x == 2) {
                this.H.notifyDataSetChanged();
            } else {
                this.J.notifyDataSetChanged();
            }
        }
        this.r.setBackgroundResource(R.drawable.button_buy_or_sell);
        this.m.setFocusable(true);
        this.m.setFocusableInTouchMode(true);
        this.n.setFocusable(true);
        this.n.setFocusableInTouchMode(true);
        this.w.setVisibility(4);
        M = 0;
        this.N = null;
        this.O = null;
        l();
    }

    private void l() {
        this.I.a();
        this.H.a();
        this.J.a();
        if (this.y >= 0) {
            c(this.y + 10000);
        }
    }

    public void b() {
        if (this.x == 2) {
            this.v.setVisibility(4);
        }
        this.K = false;
        this.L = true;
    }

    @Override // com.bionicpanda.aquapets.utilities.BPListActivity, com.bionicpanda.aquapets.utilities.f
    public void a(int i, String str, JSONObject jSONObject, String str2) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("GiftingActivity - Network Failure: err(%d) MSG=%s BODY=%s", Integer.valueOf(i), str, jSONObject));
        switch (i) {
            case 50000:
                a(1);
                this.i.a(7);
                a(false);
                break;
        }
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar = null;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 1:
                cVar.b(this.k.getString(R.string.gifting_networkfail_title)).a(this.k.getString(R.string.gifting_networkfail_text)).a(this.k.getDrawable(R.drawable.icon_character_crying));
                bVar = cVar.a();
                break;
            case 2:
                cVar.b(this.k.getString(R.string.gifting_success_title)).a(this.k.getString(R.string.gifting_success_text)).a(this.k.getDrawable(R.drawable.icon_level_star));
                if (R) {
                    cVar.a(this.k.getString(R.string.button_ok), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GiftingActivity.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            GiftingActivity.this.finish();
                        }
                    });
                }
                bVar = cVar.a();
                break;
            case 3:
                cVar.b(this.k.getString(R.string.gifting_alreadysent_title)).a(this.k.getDrawable(R.drawable.icon_sendgift)).a(this.k.getString(R.string.gifting_alreadysent_text));
                bVar = cVar.a();
                break;
            case 4:
                cVar.b(this.k.getString(R.string.gifting_lowlevel_title)).a(this.k.getDrawable(R.drawable.icon_level_star)).a(String.format(this.k.getString(R.string.gifting_lowlevel_text), Integer.valueOf(this.z)));
                bVar = cVar.a();
                break;
            case 5:
                cVar.b(this.k.getString(R.string.gifting_nogift_title)).a(this.k.getDrawable(R.drawable.icon_checkmark)).a(this.k.getString(R.string.gifting_nogift_text));
                bVar = cVar.a();
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                cVar.b(this.k.getString(R.string.gifting_nocontact_title)).a(this.k.getDrawable(this.D.get(this.C[this.y]).e()));
                if (this.x == 1) {
                    cVar.a(this.k.getString(R.string.gifting_noemail));
                } else if (this.x == 2) {
                    cVar.a(this.k.getString(R.string.gifting_nofacebook));
                } else {
                    cVar.a(this.k.getString(R.string.gifting_nofriend));
                }
                bVar = cVar.a();
                break;
            case 7:
                cVar.b(this.k.getString(R.string.gifting_userlocked_title)).a(this.k.getString(R.string.gifting_userlocked_text)).a(this.k.getDrawable(R.drawable.icon_sendgift));
                if (R) {
                    cVar.a(this.k.getString(R.string.button_ok), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GiftingActivity.5
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            GiftingActivity.this.finish();
                        }
                    });
                }
                bVar = cVar.a();
                break;
            case 8:
                cVar.b(this.k.getString(R.string.gifting_selfgift_title)).a(this.k.getString(R.string.gifting_selfgift_text)).a(this.k.getDrawable(R.drawable.icon_social));
                bVar = cVar.a();
                break;
            case 9:
                cVar.b(this.k.getString(R.string.gifting_morefriends_title)).a(this.k.getDrawable(R.drawable.icon_level_star)).a(String.format(this.k.getString(R.string.gifting_morefriends_text), Integer.valueOf(this.A)));
                bVar = cVar.a();
                break;
            case 10:
                this.W = true;
                cVar.b(String.format(this.k.getString(R.string.rodshop_nocurrency_title), this.D.get(this.C[this.T]).i())).a(String.format(this.k.getString(R.string.rodshop_nocurrency_text), this.D.get(this.C[this.T]).i())).a(this.k.getDrawable(R.drawable.icon_character_crying));
                bVar = cVar.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.k.getDrawable(this.k.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.k.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GiftingActivity.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.d();
                        GiftingActivity.this.f148a = true;
                        dialogInterface.dismiss();
                        GiftingActivity.this.i.a(5);
                    }
                }).b(this.k.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.GiftingActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        TutorialTipState.e();
                        GiftingActivity.this.f148a = true;
                        dialogInterface.dismiss();
                        GiftingActivity.this.i.a(6);
                    }
                });
                bVar = cVar.a();
                break;
        }
        if (bVar != null) {
            bVar.setCancelable(true);
            bVar.setCanceledOnTouchOutside(true);
            bVar.setOnDismissListener(this);
            bVar.setOnCancelListener(this);
        }
        return bVar;
    }

    @Override // android.app.Activity
    protected void onPrepareDialog(int i, Dialog dialog) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar = (com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog;
        switch (i) {
            case 4:
                bVar.c(String.format(this.k.getString(R.string.gifting_lowlevel_text), Integer.valueOf(this.z)));
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                bVar.a(this.k.getDrawable(this.D.get(this.C[this.y]).e()));
                if (this.x == 1) {
                    bVar.c(this.k.getString(R.string.gifting_noemail));
                    break;
                } else if (this.x == 2) {
                    bVar.c(this.k.getString(R.string.gifting_nofacebook));
                    break;
                } else {
                    bVar.c(this.k.getString(R.string.gifting_nofriend));
                    break;
                }
            case 9:
                bVar.c(String.format(this.k.getString(R.string.gifting_morefriends_text), Integer.valueOf(this.A)));
                break;
            case 10:
                this.W = true;
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(String.format(this.k.getString(R.string.rodshop_nocurrency_title), this.D.get(this.C[this.T]).i()));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.k.getString(R.string.rodshop_nocurrency_text), this.D.get(this.C[this.T]).i()));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.k.getDrawable(R.drawable.icon_character_crying));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                bVar.b(TutorialTipState.a());
                bVar.c(TutorialTipState.b());
                bVar.a(this.k.getDrawable(this.k.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
                break;
        }
        if (bVar != null) {
            bVar.setCancelable(true);
            bVar.setCanceledOnTouchOutside(true);
            bVar.setOnDismissListener(this);
            bVar.setOnCancelListener(this);
        }
    }

    public boolean a(com.bionicpanda.aquapets.game.InviteContact oVar) {
        if (oVar == null) {
            return false;
        }
        String str = PlayerData.csf;
        if (oVar.e()) {
            str = String.format("%d|%s", Integer.valueOf(BufferRecycler.DEFAULT_WRITE_CONCAT_BUFFER_LEN), oVar.a());
        } else if (!at.a(oVar.d())) {
            str = String.format("%d|%s", Integer.valueOf(PlacePickerFragment.DEFAULT_RADIUS_IN_METERS), oVar.d());
        } else if (!at.a(oVar.c())) {
            str = String.format("%d|%s", 1500, oVar.c());
        }
        return a(str);
    }

    public boolean a(com.bionicpanda.aquapets.game.ad adVar) {
        if (adVar == null) {
            return false;
        }
        return a(String.format("%d|%s", 3000, adVar.a()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(java.lang.String r9) {
        /*
            r8 = this;
            r1 = 1
            r2 = 0
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r8.Q
            boolean r0 = r0.containsKey(r9)
            if (r0 == 0) goto L4e
            boolean r0 = r8.c()
            if (r0 == 0) goto L4e
            r3 = r1
        L11:
            if (r3 == 0) goto L74
            java.util.Date r4 = new java.util.Date
            long r5 = r8.S
            r4.<init>(r5)
            java.util.Date r5 = new java.util.Date
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r8.Q
            java.lang.Object r0 = r0.get(r9)
            java.lang.Long r0 = (java.lang.Long) r0
            long r6 = r0.longValue()
            r5.<init>(r6)
            int r0 = r4.getDate()
            int r6 = r5.getDate()
            if (r0 <= r6) goto L50
            int r0 = r4.getMonth()
            int r6 = r5.getMonth()
            if (r0 < r6) goto L50
            int r0 = r4.getYear()
            int r6 = r5.getYear()
            if (r0 < r6) goto L50
            r0 = r2
        L4a:
            if (r0 != 0) goto L72
            r0 = r1
        L4d:
            return r0
        L4e:
            r3 = r2
            goto L11
        L50:
            int r0 = r4.getMonth()
            int r6 = r5.getMonth()
            if (r0 <= r6) goto L66
            int r0 = r4.getYear()
            int r6 = r5.getYear()
            if (r0 != r6) goto L66
            r0 = r2
            goto L4a
        L66:
            int r0 = r4.getYear()
            int r4 = r5.getYear()
            if (r0 <= r4) goto L74
            r0 = r2
            goto L4a
        L72:
            r0 = r2
            goto L4d
        L74:
            r0 = r3
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bionicpanda.aquapets.activity.GiftingActivity.a(java.lang.String):boolean");
    }

    public boolean c() {
        return this.y > 0 && this.D.get(this.C[this.y]).l();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m();
    }

    private void m() {
        if (this.f148a) {
            a(99);
            this.f148a = false;
        } else if (this.W) {
            this.W = false;
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
        }
        if (R && !at.a(this.N)) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("*****************************", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("Arrived here!!!!  !!!!!! !!!!", new Object[0]);
            com.bionicpanda.aquapets.utilities.LogUtil.a("*****************************", new Object[0]);
            if (!a(com.bionicpanda.aquapets.game.ae.d(this.N).get(0))) {
                a(7);
            }
        }
        g();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.B.a(i, i2, intent);
    }

    private void n() {
        if (!((BPApplication) getApplication()).r) {
            ((BPApplication) getApplication()).getAchievementCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).m().a(getResources());
            ((BPApplication) getApplication()).p().a(getResources());
            ((BPApplication) getApplication()).q().a(getResources());
            ((BPApplication) getApplication()).getRodLootTableRegistry().loadRodTableIds(getResources());
            ((BPApplication) getApplication()).s().a(getResources());
            ((BPApplication) getApplication()).getDailyTipCatalog().loadFromResources(getResources());
            ((BPApplication) getApplication()).u().a(getResources());
            ((BPApplication) getApplication()).v().a((BPApplication) getApplication(), getResources());
            ((BPApplication) getApplication()).r = true;
        }
        if (!j.fishOfTypePresent()) {
            j.initializeFishMetaData(((BPApplication) getApplication()).m());
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        TextView textView = (TextView) findViewById(R.id.cointext);
        TextView textView2 = (TextView) findViewById(R.id.pearltext);
        if (animation.equals(this.c)) {
            textView.clearAnimation();
            this.f.reset();
            textView.setText((this.U > 0 ? "+" : PlayerData.csf) + this.U);
            textView.startAnimation(this.f);
        }
        if (animation.equals(this.e)) {
            textView2.clearAnimation();
            this.g.reset();
            textView2.setText((this.V > 0 ? "+" : PlayerData.csf) + this.V);
            textView2.startAnimation(this.g);
        }
        if (animation.equals(this.f)) {
            textView.clearAnimation();
            this.b.reset();
            textView.setText(PlayerData.csf + j.coins);
            textView.startAnimation(this.b);
        }
        if (animation.equals(this.g)) {
            textView2.clearAnimation();
            this.d.reset();
            textView2.setText(PlayerData.csf + j.pearls);
            textView2.startAnimation(this.d);
        }
    }

    private void d(int i) {
        TextView textView = (TextView) findViewById(R.id.cointext);
        this.U = i;
        this.c.reset();
        textView.clearAnimation();
        textView.startAnimation(this.c);
    }

    private void e(int i) {
        TextView textView = (TextView) findViewById(R.id.pearltext);
        this.V = i;
        this.e.reset();
        textView.clearAnimation();
        textView.startAnimation(this.e);
    }

    private void a(af afVar) {
        int j = afVar.j();
        if (j > 0) {
            if (afVar.i().equalsIgnoreCase("coins")) {
                j.coins -= j;
                d(-j);
            } else if (afVar.i().equals("pearls")) {
                j.pearls -= j;
                e(-j);
            }
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Gift Purchase", afVar.a(), afVar.i(), afVar.j());
        }
    }

    private void o() {
        this.b = new AlphaAnimation(0.0f, 1.0f);
        this.b.setDuration(700L);
        this.b.setFillAfter(true);
        this.c = new AlphaAnimation(1.0f, 0.0f);
        this.c.setDuration(700L);
        this.c.setFillAfter(true);
        this.d = new AlphaAnimation(0.0f, 1.0f);
        this.d.setDuration(700L);
        this.d.setFillAfter(true);
        this.e = new AlphaAnimation(1.0f, 0.0f);
        this.e.setDuration(700L);
        this.e.setFillAfter(true);
        this.f = new AlphaAnimation(0.0f, 1.0f);
        this.f.setDuration(700L);
        this.f.setFillAfter(true);
        this.f.setRepeatMode(2);
        this.f.setRepeatCount(1);
        this.g = new AlphaAnimation(0.0f, 1.0f);
        this.g.setDuration(700L);
        this.g.setFillAfter(true);
        this.g.setRepeatMode(2);
        this.g.setRepeatCount(1);
        this.b.setAnimationListener(this);
        this.c.setAnimationListener(this);
        this.d.setAnimationListener(this);
        this.e.setAnimationListener(this);
        this.f.setAnimationListener(this);
        this.g.setAnimationListener(this);
    }
}

package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.app.ListActivity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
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
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.game.TankWallCommentStore;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.StringUtil;
import com.flurry.android.FlurryAgent;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TankWallActivity extends ListActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, com.bionicpanda.aquapets.utilities.ApiResponseCallback {
    private static Resources g;
    private static boolean h;
    private static boolean i;
    private static String j;
    private static boolean l;
    private static String m;
    private static boolean o = false;

    /* renamed from: a, reason: collision with root package name */
    TankWallCommentStore f209a;
    public boolean b = false;
    private com.bionicpanda.aquapets.game.ScreenshotHelper c;
    private PlayerData d;
    private ListView e;
    private EditText f;
    private RelativeLayout k;
    private com.bionicpanda.aquapets.game.TankWallComment n;
    private com.bionicpanda.aquapets.game.TankWallComment p;
    private ArrayList<com.bionicpanda.aquapets.game.TankWallComment> q;
    private TankWallCommentAdapter r;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tankwall);
        g = getApplicationContext().getResources();
        this.d = BPApplication.b();
        ((TextView) findViewById(R.id.cointext)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.pearltext)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.leveltext)).setTypeface(BPApplication.a());
        ((ImageView) findViewById(R.id.tankWallBack)).setOnClickListener(this);
        ((ImageView) findViewById(R.id.helpButton)).setOnClickListener(this);
        ((RelativeLayout) findViewById(R.id.currencyBar)).setOnClickListener(this);
        this.k = (RelativeLayout) findViewById(R.id.loadingMessages);
        Intent intent = getIntent();
        h = false;
        if (intent.hasExtra("isSelf")) {
            h = intent.getBooleanExtra("isSelf", false);
        }
        i = false;
        if (!h) {
            if (intent.hasExtra("isFriend")) {
                i = intent.getBooleanExtra("isFriend", false);
            }
        } else {
            this.d.lastWallVisitedTime = System.currentTimeMillis();
        }
        this.f209a = new TankWallCommentStore();
        if (intent.hasExtra("owner")) {
            j = intent.getStringExtra("owner");
            com.bionicpanda.aquapets.servercommunication.ApiClient.k((BPApplication) getApplication(), this, j);
            this.k.setVisibility(0);
        }
        this.f = (EditText) findViewById(R.id.commentBox);
        this.f.setGravity(51);
        this.f.setOnKeyListener(new View.OnKeyListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.1
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return keyEvent.getAction() == 0 && i2 == 66;
            }
        });
        if (!h && !i) {
            this.f.setVisibility(8);
        }
        if (!h && !i) {
            ((Button) findViewById(R.id.postButton)).setVisibility(8);
        } else {
            ((Button) findViewById(R.id.postButton)).setOnClickListener(this);
        }
        this.e = getListView();
        this.e.setOnItemClickListener(this);
        this.e.setVisibility(0);
        l = false;
        m = PlayerData.csf;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        ((BPApplication) getApplication()).b(this.d);
        if (this.c != null) {
            this.c.d();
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
        if (h) {
            this.d.lastWallVisitedTime = System.currentTimeMillis();
        }
        FlurryAgent.onEndSession(this);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.d = BPApplication.b();
        a();
        this.c = ((BPApplication) getApplicationContext()).k;
        this.c.a(this, R.raw.aquapets_shopping_v1);
        this.c.a(0.2f, 0.2f);
        this.c.a(true);
        if (this.d.musicOn && hasWindowFocus()) {
            this.c.a();
        }
        ((TextView) findViewById(R.id.cointext)).setText(PlayerData.csf + this.d.coins);
        ((TextView) findViewById(R.id.leveltext)).setText(PlayerData.csf + (this.d.level + 1));
        ((TextView) findViewById(R.id.pearltext)).setText(PlayerData.csf + this.d.pearls);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.helpButton /* 2131230764 */:
                TutorialTipState.a(0);
                a(99);
                break;
            case R.id.tankWallBack /* 2131231135 */:
                finish();
                break;
            case R.id.currencyBar /* 2131231136 */:
                startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
                break;
            case R.id.postButton /* 2131231141 */:
                if (this.f.getText().length() > 0) {
                    String a2 = at.a(this.f.getText().toString(), true);
                    this.n = new com.bionicpanda.aquapets.game.TankWallComment(Long.valueOf(System.currentTimeMillis()), a2, com.bionicpanda.aquapets.servercommunication.SessionState.d(), com.bionicpanda.aquapets.servercommunication.SessionState.e());
                    com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, j, a2);
                    this.k.setVisibility(0);
                    break;
                }
                break;
        }
    }

    public void a() {
        ((TextView) findViewById(R.id.pearltext)).setText(PlayerData.csf + this.d.pearls);
        ((TextView) findViewById(R.id.cointext)).setText(PlayerData.csf + this.d.coins);
        ((TextView) findViewById(R.id.leveltext)).setText(PlayerData.csf + (this.d.level + 1));
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        b();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
    }

    private void b() {
        if (o) {
            a(99);
            o = false;
        }
        a();
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i2) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog bVar = null;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i2) {
            case 1:
                cVar.b(3).b(g.getString(R.string.deleteTitle)).a(g.getString(R.string.deleteBody)).a((Drawable) null).a(h, false, com.bionicpanda.aquapets.game.FriendList.c(this.p.b())).c(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.12
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(TankWallActivity.this.p.b());
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) TankWallActivity.this.getApplication(), TankWallActivity.this, "username", (ArrayList<String>) arrayList);
                        TankWallActivity.this.k.setVisibility(0);
                        dialogInterface.dismiss();
                    }
                }).d(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.11
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TankWallActivity.this.a(TankWallActivity.this.p.b());
                        dialogInterface.dismiss();
                    }
                }).e(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.10
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) TankWallActivity.this.getApplication(), (com.bionicpanda.aquapets.utilities.ApiResponseCallback) TankWallActivity.this, TankWallActivity.this.p.e(), false);
                        boolean unused = TankWallActivity.l = false;
                        TankWallActivity.this.k.setVisibility(0);
                        dialogInterface.dismiss();
                    }
                }).f(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.9
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.b((BPApplication) TankWallActivity.this.getApplication(), TankWallActivity.this, TankWallActivity.this.p.b(), true);
                        TankWallActivity.this.k.setVisibility(0);
                        dialogInterface.dismiss();
                        TankWallActivity.this.a(4);
                    }
                });
                bVar = cVar.a();
                break;
            case 2:
                cVar.b(g.getString(R.string.bpapi_server_unavailable_title)).a(String.format(g.getString(R.string.noFrndTank), this.p.b()));
                bVar = cVar.a();
                bVar.setOnDismissListener(this);
                break;
            case 3:
                cVar.b(3).b(g.getString(R.string.deleteTitle)).a(g.getString(R.string.deleteBody)).a((Drawable) null).a(h, true, true).c(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        dialogInterface.dismiss();
                    }
                }).d(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        dialogInterface.dismiss();
                    }
                }).e(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.14
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) TankWallActivity.this.getApplication(), (com.bionicpanda.aquapets.utilities.ApiResponseCallback) TankWallActivity.this, TankWallActivity.this.p.e(), false);
                        boolean unused = TankWallActivity.l = false;
                        TankWallActivity.this.k.setVisibility(0);
                        dialogInterface.dismiss();
                    }
                }).f(new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.13
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        dialogInterface.dismiss();
                    }
                });
                bVar = cVar.a();
                break;
            case 4:
                cVar.b(g.getString(R.string.delete_all_messages_title)).a(String.format(g.getString(R.string.delete_all_messages_body), this.p.b())).a(g.getDrawable(R.drawable.icon_socialize_mute)).a((Boolean) true).a(g.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TankWallActivity.this.b = true;
                        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) TankWallActivity.this.getApplication(), (com.bionicpanda.aquapets.utilities.ApiResponseCallback) TankWallActivity.this, TankWallActivity.this.p.e(), true);
                        boolean unused = TankWallActivity.l = true;
                        String unused2 = TankWallActivity.m = TankWallActivity.this.p.b();
                        TankWallActivity.this.k.setVisibility(0);
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(g.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TankWallActivity.this.b = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                    }
                });
                bVar = cVar.a();
                bVar.setOnDismissListener(this);
                break;
            case 5:
                cVar.b(g.getString(R.string.bpapi_server_unavailable_title)).a(g.getString(R.string.bpapi_failure_server_not_available)).a(g.getDrawable(R.drawable.icon_character_crying));
                bVar = cVar.a();
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                cVar.b(g.getString(R.string.bpapi_not_allowed_to_comment_title)).a(g.getString(R.string.bpapi_not_allowed_to_comment_body)).a(g.getDrawable(R.drawable.icon_character_crying));
                bVar = cVar.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(g.getDrawable(g.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(g.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.8
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TankWallActivity.this.b = true;
                        TutorialTipState.d();
                        boolean unused = TankWallActivity.o = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                    }
                }).b(g.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.7
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        TankWallActivity.this.b = true;
                        TutorialTipState.e();
                        boolean unused = TankWallActivity.o = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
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
    protected void onPrepareDialog(int i2, Dialog dialog) {
        switch (i2) {
            case 1:
                boolean c = com.bionicpanda.aquapets.game.FriendList.c(this.p.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(g.getString(R.string.deleteTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(g.getString(R.string.deleteBody));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(c);
                break;
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(g.getString(R.string.deleteTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(g.getString(R.string.deleteBody));
                break;
            case 4:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(g.getString(R.string.deleteTitle));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(g.getString(R.string.delete_all_messages_body), this.p.b()));
                break;
            case 5:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(g.getString(R.string.bpapi_server_unavailable_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(g.getString(R.string.bpapi_failure_server_not_available));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(g.getDrawable(R.drawable.icon_character_crying));
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(g.getString(R.string.bpapi_not_allowed_to_comment_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(g.getString(R.string.bpapi_not_allowed_to_comment_body));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(g.getDrawable(R.drawable.icon_character_crying));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(TutorialTipState.a());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(TutorialTipState.b());
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(g.getDrawable(g.getIdentifier(TutorialTipState.c(), "drawable", getPackageName())));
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

    private void c() {
        this.q = this.f209a.a();
        Collections.sort(this.q, Collections.reverseOrder());
        this.r = new TankWallCommentAdapter(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        if (!isFinishing()) {
            showDialog(i2);
        }
    }

    public void a(String str) {
        com.bionicpanda.aquapets.servercommunication.ApiClient.f((BPApplication) getApplication(), this, str);
        this.k.setVisibility(0);
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i2, String str, JSONObject jSONObject) {
        this.k.setVisibility(8);
        if (str.equalsIgnoreCase("bpapi_success_get_friend_tank")) {
            String str2 = PlayerData.csf;
            try {
                if (jSONObject.has("tank_data")) {
                    str2 = jSONObject.getString("tank_data");
                }
                if (jSONObject.has(TapjoyConstants.TJC_TIMESTAMP)) {
                    this.d.checkNewVisit(((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000);
                }
            } catch (JSONException e) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR PARSING JSON FROM SERVER: " + e.toString());
            }
            if (str2 == null || str2.length() <= 0 || str2.equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
                a(2);
                return;
            }
            Intent intent = new Intent(getApplicationContext(), (Class<?>) FriendTankActivity.class);
            intent.addFlags(536870912);
            intent.putExtra("friendName", this.p.b());
            intent.putExtra("tankData", str2);
            intent.putExtra("isRandom", false);
            intent.putExtra("canAddAsFriend", com.bionicpanda.aquapets.game.FriendList.c(this.p.b()) ? false : true);
            startActivity(intent.addFlags(65536));
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_send_muted_user") || str.equalsIgnoreCase("bpapi_success_send_unmuted_user")) {
            com.bionicpanda.aquapets.game.FriendList.a(this.p.b(), true);
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_send_removed_comments")) {
            if (l) {
                this.f209a.b(m);
            } else {
                this.f209a.b(this.p);
            }
            c();
            setListAdapter(this.r);
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_get_wall")) {
            c();
            setListAdapter(this.r);
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_send_new_comment")) {
            this.f209a.a(this.n);
            this.f.setText(PlayerData.csf);
            c();
            setListAdapter(this.r);
            String str3 = "Random Tank";
            if (h) {
                str3 = "Own Tank";
            } else if (i) {
                str3 = "Friend's Tank";
            }
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.b(str3);
            return;
        }
        if (str.equalsIgnoreCase("bpapi_success_send_friend_req")) {
            com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Tank Message");
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i2, String str, JSONObject jSONObject, String str2) {
        this.k.setVisibility(8);
        if (i2 == 50000) {
            a(5);
        } else if (i2 == 60010) {
            a(6);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        setIntent(intent);
        a(intent);
    }

    private void a(Intent intent) {
        if (intent.hasExtra("isSelf")) {
            h = intent.getBooleanExtra("isSelf", false);
        }
        i = false;
        if (!h && intent.hasExtra("isFriend")) {
            i = intent.getBooleanExtra("isFriend", false);
        }
        this.f209a = new TankWallCommentStore();
        if (intent.hasExtra("owner")) {
            j = intent.getStringExtra("owner");
            com.bionicpanda.aquapets.servercommunication.ApiClient.k((BPApplication) getApplication(), this, j);
            this.k.setVisibility(0);
        }
        this.f = (EditText) findViewById(R.id.commentBox);
        this.f.setOnKeyListener(new View.OnKeyListener() { // from class: com.bionicpanda.aquapets.activity.TankWallActivity.6
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return keyEvent.getAction() == 0 && i2 == 66;
            }
        });
        if (!h && !i) {
            this.f.setVisibility(8);
        }
        if (!h && !i) {
            ((Button) findViewById(R.id.postButton)).setVisibility(8);
        } else {
            ((Button) findViewById(R.id.postButton)).setOnClickListener(this);
        }
        this.e = getListView();
        this.e.setOnItemClickListener(this);
        this.e.setVisibility(0);
        l = false;
    }
}

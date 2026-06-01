package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.telephony.TelephonyManager;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TutorialTipState;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.NotificationService;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class SettingsActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener, com.bionicpanda.aquapets.utilities.ApiResponseCallback {
    private static boolean K = false;
    private Button A;
    private Button B;
    private Button C;
    private Button D;
    private Button E;
    private Button F;
    private Button G;
    private Button H;
    private ProgressBar I;
    boolean c;
    private RelativeLayout e;
    private ImageView f;
    private ImageView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private TextView k;
    private TextView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private TextView u;
    private TextView v;
    private TextView w;
    private Button x;
    private Button y;
    private Button z;

    /* renamed from: a, reason: collision with root package name */
    Messenger f175a = null;
    final Messenger b = new Messenger(new SettingsMessengerHandler(this));
    private final ServiceConnection J = new ServiceConnection() { // from class: com.bionicpanda.aquapets.activity.SettingsActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SettingsActivity.this.f175a = new Messenger(iBinder);
            try {
                Message obtain = Message.obtain((Handler) null, 1);
                obtain.replyTo = SettingsActivity.this.b;
                SettingsActivity.this.f175a.send(obtain);
            } catch (RemoteException e) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SettingsActivity.this.f175a = null;
        }
    };
    public boolean d = false;

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.settings);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING SETTINGS ACTIVITY", new Object[0]);
        this.h = (TextView) findViewById(R.id.cointext);
        this.h.setTypeface(BPApplication.a());
        this.i = (TextView) findViewById(R.id.pearltext);
        this.i.setTypeface(BPApplication.a());
        this.k = (TextView) findViewById(R.id.settingsTitle);
        this.k.setTypeface(BPApplication.a());
        this.k.setTextColor(-1);
        this.l = (TextView) findViewById(R.id.leveltext);
        this.l.setTypeface(BPApplication.a());
        this.f = (ImageView) findViewById(R.id.settingsBack);
        this.f.setOnClickListener(this);
        this.g = (ImageView) findViewById(R.id.helpButton);
        this.g.setOnClickListener(this);
        this.e = (RelativeLayout) findViewById(R.id.CurrencyBar);
        this.e.setOnClickListener(this);
        this.m = (TextView) findViewById(R.id.statusTitle);
        this.m.setTypeface(BPApplication.a());
        this.m.setTextColor(-1);
        this.o = (TextView) findViewById(R.id.audioTitle);
        this.o.setTypeface(BPApplication.a());
        this.o.setTextColor(-1);
        this.q = (TextView) findViewById(R.id.newFAcceptedTitle);
        this.q.setTypeface(BPApplication.a());
        this.q.setTextColor(-1);
        this.p = (TextView) findViewById(R.id.newFRequestTitle);
        this.p.setTypeface(BPApplication.a());
        this.p.setTextColor(-1);
        this.s = (TextView) findViewById(R.id.newGiftRefundTitle);
        this.s.setTypeface(BPApplication.a());
        this.s.setTextColor(-1);
        this.n = (TextView) findViewById(R.id.vibrationTitle);
        this.n.setTypeface(BPApplication.a());
        this.n.setTextColor(-1);
        this.u = (TextView) findViewById(R.id.happyFishTxt);
        this.u.setTypeface(BPApplication.a());
        this.u.setTextColor(-1);
        this.t = (TextView) findViewById(R.id.checkForNotificationsTxt);
        this.t.setTypeface(BPApplication.a());
        this.t.setTextColor(-1);
        this.v = (TextView) findViewById(R.id.musicTxt);
        this.v.setTypeface(BPApplication.a());
        this.v.setTextColor(-1);
        this.w = (TextView) findViewById(R.id.soundEffectsTxt);
        this.w.setTypeface(BPApplication.a());
        this.w.setTextColor(-1);
        this.r = (TextView) findViewById(R.id.newMessageTitle);
        this.r.setTypeface(BPApplication.a());
        this.r.setTextColor(-1);
        this.x = (Button) findViewById(R.id.checkForNotificationsButton);
        this.x.setOnClickListener(this);
        this.y = (Button) findViewById(R.id.happyFishButton);
        this.y.setOnClickListener(this);
        this.z = (Button) findViewById(R.id.musicButton);
        this.z.setOnClickListener(this);
        this.A = (Button) findViewById(R.id.soundButton);
        this.A.setOnClickListener(this);
        this.B = (Button) findViewById(R.id.vibrationButton);
        this.B.setOnClickListener(this);
        this.C = (Button) findViewById(R.id.feedbackButton);
        this.C.setOnClickListener(this);
        this.D = (Button) findViewById(R.id.saveGameButton);
        this.D.setOnClickListener(this);
        this.E = (Button) findViewById(R.id.newFRequestButton);
        this.E.setOnClickListener(this);
        this.F = (Button) findViewById(R.id.newFAcceptedButton);
        this.F.setOnClickListener(this);
        this.G = (Button) findViewById(R.id.newGiftRefundButton);
        this.G.setOnClickListener(this);
        this.H = (Button) findViewById(R.id.newMessageButton);
        this.H.setOnClickListener(this);
        this.j = (TextView) findViewById(R.id.emailText);
        switch (com.bionicpanda.aquapets.servercommunication.SessionState.h()) {
            case 0:
                this.D.setText(this.am.getString(R.string.settings_save_button_text_link));
                break;
            case 1:
                this.D.setText(this.am.getString(R.string.settings_save_button_text_load));
                break;
            default:
                this.D.setText(this.am.getString(R.string.settings_save_button_text_save));
                break;
        }
        this.I = (ProgressBar) findViewById(R.id.networkSpinner);
        a();
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING SETTINGS ACTIVITY DONE", new Object[0]);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((BPApplication) getApplication()).b(playerData);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        playerData = BPApplication.b();
        d();
        a();
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() != 0) {
            this.j.setText(String.format(this.am.getString(R.string.settings_email_link_text), com.bionicpanda.aquapets.servercommunication.SessionState.a()));
            this.j.setTypeface(BPApplication.a());
        } else {
            this.j.setVisibility(4);
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.c) {
            c();
        }
    }

    public void a() {
        this.i.setText(PlayerData.csf + playerData.pearls);
        this.h.setText(PlayerData.csf + playerData.coins);
        this.l.setText(PlayerData.csf + (playerData.level + 1));
        String string = this.am.getString(R.string.button_on);
        String string2 = this.am.getString(R.string.button_off);
        if (playerData.musicOn) {
            this.z.setText(string);
        } else {
            this.z.setText(string2);
        }
        if (playerData.soundOn) {
            this.A.setText(string);
        } else {
            this.A.setText(string2);
        }
        if (playerData.vibrationOn) {
            this.B.setText(string);
        } else {
            this.B.setText(string2);
        }
        if (playerData.notifyHappyFish) {
            this.y.setText(string);
        } else {
            this.y.setText(string2);
        }
        if (playerData.notifyScheduleTimeMinutes == 30) {
            this.x.setText(this.am.getString(R.string.settings_checktime_halfhour));
        } else if (playerData.notifyScheduleTimeMinutes == 15) {
            this.x.setText(this.am.getString(R.string.settings_checktime_quarterhour));
        } else if (playerData.notifyScheduleTimeMinutes == 12) {
            this.x.setText(this.am.getString(R.string.settings_checktime_halfday));
        } else if (playerData.notifyScheduleTimeMinutes == 24) {
            this.x.setText(this.am.getString(R.string.settings_checktime_fullday));
        } else {
            this.x.setText(this.am.getString(R.string.settings_checktime_onehour));
        }
        if (playerData.notifyFriendRequests) {
            this.E.setText(string);
        } else {
            this.E.setText(string2);
        }
        if (playerData.notifyRequestsAccepted) {
            this.F.setText(string);
        } else {
            this.F.setText(string2);
        }
        if (playerData.notifyGiftsReceived) {
            this.G.setText(string);
        } else {
            this.G.setText(string2);
        }
        if (playerData.notifyMessageReceived) {
            this.H.setText(string);
        } else {
            this.H.setText(string2);
        }
    }

    private void d() {
        if (NotificationService.b()) {
            com.bionicpanda.aquapets.utilities.LogUtil.b("SERVICE IS RUNNING, BIND IT", new Object[0]);
            b();
        } else {
            getApplicationContext().startService(new Intent(getApplicationContext(), (Class<?>) NotificationService.class));
            b();
            com.bionicpanda.aquapets.utilities.LogUtil.b("SERVICE IS NOT RUNNING", new Object[0]);
        }
    }

    void b() {
        bindService(new Intent(getApplicationContext(), (Class<?>) NotificationService.class), this.J, 1);
        this.c = true;
    }

    void c() {
        if (this.c) {
            if (this.f175a != null) {
                try {
                    this.f175a.send(Message.obtain((Handler) null, 2));
                } catch (RemoteException e) {
                }
            }
            unbindService(this.J);
            this.c = false;
        }
    }

    private void a(int i) {
        if (this.f175a != null) {
            try {
                Message obtain = Message.obtain((Handler) null, i);
                obtain.replyTo = this.b;
                this.f175a.send(obtain);
                com.bionicpanda.aquapets.utilities.LogUtil.b("SENT CHECK NOTIFICATION MESSAGE", new Object[0]);
            } catch (RemoteException e) {
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String string = this.am.getString(R.string.button_on);
        String string2 = this.am.getString(R.string.button_off);
        if (view == this.f) {
            this.ar.a(6);
            finish();
            return;
        }
        if (view == this.g) {
            this.ar.a(5);
            TutorialTipState.a(0);
            f(99);
            return;
        }
        if (view == this.e) {
            startActivity(new Intent(getApplicationContext(), (Class<?>) CurrencyShopActivity.class).addFlags(65536));
            return;
        }
        if (view == this.x) {
            this.ar.a(5);
            if (playerData.notifyScheduleTimeMinutes == 30) {
                this.x.setText(this.am.getString(R.string.settings_checktime_onehour));
                playerData.notifyScheduleTimeMinutes = 60;
            } else if (playerData.notifyScheduleTimeMinutes == 15) {
                this.x.setText(this.am.getString(R.string.settings_checktime_halfhour));
                playerData.notifyScheduleTimeMinutes = 30;
            } else if (playerData.notifyScheduleTimeMinutes == 60) {
                this.x.setText(this.am.getString(R.string.settings_checktime_halfday));
                playerData.notifyScheduleTimeMinutes = 12;
            } else if (playerData.notifyScheduleTimeMinutes == 12) {
                this.x.setText(this.am.getString(R.string.settings_checktime_fullday));
                playerData.notifyScheduleTimeMinutes = 24;
            } else {
                this.x.setText(this.am.getString(R.string.settings_checktime_quarterhour));
                playerData.notifyScheduleTimeMinutes = 15;
            }
            a(5);
            return;
        }
        if (view == this.y) {
            playerData.notifyHappyFish = !playerData.notifyHappyFish;
            if (playerData.notifyHappyFish) {
                this.ar.a(5);
                this.y.setText(string);
                return;
            } else {
                this.ar.a(6);
                this.y.setText(string2);
                return;
            }
        }
        if (view == this.z) {
            playerData.musicOn = playerData.musicOn ? false : true;
            if (playerData.musicOn) {
                this.ar.a(5);
                this.z.setText(string);
                this.aj.a();
                return;
            } else {
                this.ar.a(6);
                this.z.setText(string2);
                this.aj.c();
                return;
            }
        }
        if (view == this.A) {
            playerData.soundOn = playerData.soundOn ? false : true;
            this.ar.a(playerData.soundOn);
            if (playerData.soundOn) {
                this.ar.a(5);
                this.A.setText(string);
                return;
            } else {
                this.A.setText(string2);
                return;
            }
        }
        if (view == this.B) {
            playerData.vibrationOn = playerData.vibrationOn ? false : true;
            if (playerData.vibrationOn) {
                this.ar.a(5);
                this.B.setText(string);
                return;
            } else {
                this.ar.a(6);
                this.B.setText(string2);
                return;
            }
        }
        if (view == this.E) {
            playerData.notifyFriendRequests = playerData.notifyFriendRequests ? false : true;
            this.E.setText(playerData.notifyFriendRequests ? string : string2);
            return;
        }
        if (view == this.F) {
            playerData.notifyRequestsAccepted = playerData.notifyRequestsAccepted ? false : true;
            Button button = this.F;
            if (!playerData.notifyRequestsAccepted) {
                string = string2;
            }
            button.setText(string);
            return;
        }
        if (view == this.G) {
            playerData.notifyGiftsReceived = playerData.notifyGiftsReceived ? false : true;
            Button button2 = this.G;
            if (!playerData.notifyGiftsReceived) {
                string = string2;
            }
            button2.setText(string);
            return;
        }
        if (view == this.H) {
            playerData.notifyMessageReceived = playerData.notifyMessageReceived ? false : true;
            Button button3 = this.H;
            if (!playerData.notifyMessageReceived) {
                string = string2;
            }
            button3.setText(string);
            return;
        }
        if (view == this.C) {
            an = ((TelephonyManager) getSystemService("phone")).getDeviceId();
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("plain/text");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{"support@bionicpandagames.com"});
            intent.putExtra("android.intent.extra.SUBJECT", this.am.getString(R.string.settings_feedback_subject));
            if (com.bionicpanda.aquapets.servercommunication.SessionState.c().isEmpty()) {
                intent.putExtra("android.intent.extra.TEXT", String.format(this.am.getString(R.string.settings_feedback_content), Build.MANUFACTURER, Build.MODEL, playerData.getUUID(), ((BPApplication) getApplication()).d()));
            } else {
                intent.putExtra("android.intent.extra.TEXT", String.format(this.am.getString(R.string.settings_feedback_content_with_username), com.bionicpanda.aquapets.servercommunication.SessionState.c(), Build.MANUFACTURER, Build.MODEL, playerData.getUUID(), ((BPApplication) getApplication()).d()));
            }
            startActivity(Intent.createChooser(intent, this.am.getString(R.string.settings_feedback_thanks)).setFlags(65536));
            return;
        }
        if (view == this.D) {
            int h = com.bionicpanda.aquapets.servercommunication.SessionState.h();
            if (h == -1 || h == 3) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("CLICKING SAVE BUTTON!");
                this.I.setVisibility(0);
                this.D.setVisibility(4);
                String json = playerData.toJson();
                com.bionicpanda.aquapets.utilities.LogUtil.c("pdString = " + json);
                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, json, com.bionicpanda.aquapets.servercommunication.SessionState.a(), playerData.level, com.bionicpanda.aquapets.servercommunication.SessionState.e(), playerData.getDefaultTankJson());
                return;
            }
            if (h == 2) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("CLICKING SAVE BUTTON!");
                this.I.setVisibility(0);
                this.D.setVisibility(4);
                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, playerData);
                return;
            }
            startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
        }
    }

    private void e() {
        if (K) {
            f(99);
            K = false;
        }
        a();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("DIALOG CANCELLED", new Object[0]);
        e();
        this.d = false;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.bionicpanda.aquapets.utilities.LogUtil.a("DIALOG DISMISSED!", new Object[0]);
        e();
        this.d = false;
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 1:
                cVar.b(this.am.getString(R.string.bpapi_save_upload_success_title)).a(this.am.getString(R.string.bpapi_save_upload_success_message));
                a2 = cVar.a();
                break;
            case 2:
                cVar.b(this.am.getString(R.string.bpapi_server_unavailable_title)).a(this.am.getString(R.string.bpapi_failure_server_not_available)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 3:
                cVar.b(this.am.getString(R.string.bpapi_session_invalid_title)).a(this.am.getString(R.string.bpapi_session_invalid_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 4:
                cVar.b(this.am.getString(R.string.bpapi_email_invalid_title)).a(this.am.getString(R.string.bpapi_email_invalid_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 5:
                cVar.b(this.am.getString(R.string.bpapi_illegal_save_title)).a(this.am.getString(R.string.bpapi_illegal_save_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                cVar.b(this.am.getString(R.string.bpapi_invalid_signature_title)).a(this.am.getString(R.string.bpapi_invalid_signature_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 7:
                cVar.b(this.am.getString(R.string.bpapi_maintenance_mode_title)).a(this.am.getString(R.string.bpapi_maintenance_mode_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 8:
                cVar.b(this.am.getString(R.string.bpapi_generic_failure_title)).a(this.am.getString(R.string.bpapi_generic_failure_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                cVar.a();
            case 9:
                cVar.b(this.am.getString(R.string.bpapi_default_failure_title)).a(this.am.getString(R.string.bpapi_default_failure_message)).a(this.am.getDrawable(R.drawable.icon_character_crying));
                a2 = cVar.a();
                break;
            case 99:
                cVar.b(TutorialTipState.a()).a(TutorialTipState.b()).a(this.am.getDrawable(this.am.getIdentifier(TutorialTipState.c(), "drawable", getPackageName()))).a((Boolean) true).a(this.am.getString(R.string.button_next), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.SettingsActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        SettingsActivity.this.d = true;
                        TutorialTipState.d();
                        boolean unused = SettingsActivity.K = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" YES CLICKED ", new Object[0]);
                        SettingsActivity.this.ar.a(5);
                    }
                }).b(this.am.getString(R.string.button_previous), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.SettingsActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        SettingsActivity.this.d = true;
                        TutorialTipState.e();
                        boolean unused = SettingsActivity.K = true;
                        dialogInterface.dismiss();
                        com.bionicpanda.aquapets.utilities.LogUtil.a(" NO CLICKED ", new Object[0]);
                        SettingsActivity.this.ar.a(6);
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
            case 1:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_save_upload_success_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_save_upload_success_message));
                break;
            case 2:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_server_unavailable_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_failure_server_not_available));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 3:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_session_invalid_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_session_invalid_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 4:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_email_invalid_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_email_invalid_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 5:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_illegal_save_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_illegal_save_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_invalid_signature_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_invalid_signature_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 7:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_maintenance_mode_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_maintenance_mode_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 8:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_generic_failure_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_generic_failure_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
            case 9:
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).b(this.am.getString(R.string.bpapi_default_failure_title));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(this.am.getString(R.string.bpapi_default_failure_message));
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).a(this.am.getDrawable(R.drawable.icon_character_crying));
                break;
            case 99:
                com.bionicpanda.aquapets.utilities.LogUtil.a(TutorialTipState.a(), new Object[0]);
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
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        this.I.setVisibility(4);
        this.D.setVisibility(0);
        switch (i) {
            case 20000:
                if (str.equalsIgnoreCase("bpapi_success_save_game")) {
                    this.ar.a(4);
                    f(1);
                }
                if (str.equalsIgnoreCase("bpapi_success_get_token")) {
                    String json = playerData.toJson();
                    com.bionicpanda.aquapets.utilities.LogUtil.c("pdString = " + json);
                    com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, json, com.bionicpanda.aquapets.servercommunication.SessionState.a(), playerData.level, com.bionicpanda.aquapets.servercommunication.SessionState.e(), playerData.getDefaultTankJson());
                    break;
                }
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject, String str2) {
        this.I.setVisibility(4);
        this.D.setVisibility(0);
        switch (i) {
            case 50000:
                f(8);
                break;
            case 50001:
                f(2);
                break;
            case 50002:
                f(7);
                break;
            case 60002:
                f(3);
                break;
            case 60003:
                f(4);
                break;
            case 60104:
                f(5);
                break;
            case 60105:
                f(6);
                break;
            default:
                f(9);
                break;
        }
    }
}

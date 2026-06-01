package com.bionicpanda.aquapets.activity;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.utilities.BPActivity;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.StringUtil;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class RegistrationActivity extends BPActivity implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, View.OnClickListener {
    private static String H;
    private static String I;
    private static boolean x = false;
    private static boolean y = false;
    private static boolean z = false;
    private TextView C;
    private ImageView D;
    private Button E;
    private EditText F;

    /* renamed from: a, reason: collision with root package name */
    ImageView f163a;
    int b;
    private TextView c;
    private TextView d;
    private TextView e;
    private RelativeLayout f;
    private Button g;
    private Button h;
    private Button i;
    private Button j;
    private Button k;
    private Button l;
    private Button m;
    private ProgressBar n;
    private ProgressBar o;
    private TextView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private EditText t;
    private EditText u;
    private int v = 0;
    private String w = null;
    private boolean A = false;
    private boolean B = false;
    private String G = PlayerData.csf;

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bionicpanda.aquapets.stubs.SocialUnavailableHelper.showCloudSaveUnavailable(this);
        switch (com.bionicpanda.aquapets.servercommunication.SessionState.h()) {
            case 0:
                b();
                break;
            case 1:
                d();
                break;
            case 2:
            default:
                a(this.am.getString(R.string.register_welcome_noname), this.am.getString(R.string.bpapi_success_default_message), true);
                break;
            case 3:
                a(false);
                break;
            case 4:
                a(this.am.getString(R.string.registered_unconfirmed_email_title), this.am.getString(R.string.registered_unconfirmed_email_message), this.am.getString(R.string.register_unconfirmed_email_submessage));
                break;
        }
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING REGISTRATION EMAIL LINKING ACTIVITY DONE", new Object[0]);
    }

    private void a() {
        Account[] accountsByType = AccountManager.get(this).getAccountsByType("com.google");
        if (accountsByType.length > 0) {
            String[] strArr = new String[accountsByType.length];
            com.bionicpanda.aquapets.servercommunication.SessionState.b(true);
            for (int i = 0; i < accountsByType.length; i++) {
                strArr[i] = accountsByType[i].name;
            }
            Context applicationContext = getApplicationContext();
            Resources resources = applicationContext.getResources();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                RelativeLayout relativeLayout = new RelativeLayout(applicationContext);
                relativeLayout.setId(i2 + 12300);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(5);
                layoutParams.setMargins(this.am.getDimensionPixelOffset(R.dimen.email_field_marginTop), this.am.getDimensionPixelOffset(R.dimen.email_field_marginBottom), 0, 0);
                Button button = new Button(applicationContext);
                button.setId(56000);
                button.setBackgroundDrawable(resources.getDrawable(R.drawable.button_gray_dialog));
                button.setOnClickListener(this);
                relativeLayout.addView(button, layoutParams);
                ImageView imageView = new ImageView(applicationContext);
                imageView.setBackgroundDrawable(resources.getDrawable(R.drawable.icon_checkmark));
                imageView.setId(59000 + i2);
                imageView.setVisibility(4);
                imageView.setTag(strArr[i2]);
                relativeLayout.addView(imageView, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.setMargins(15, 0, 0, 0);
                layoutParams2.addRule(1, 56000);
                layoutParams2.addRule(15);
                TextView textView = new TextView(applicationContext);
                textView.setText(strArr[i2]);
                textView.setTextSize(this.am.getDimension(R.dimen.email_textSize));
                textView.setTypeface(BPApplication.a());
                textView.setTextColor(-1);
                relativeLayout.addView(textView, layoutParams2);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.addRule(5);
                layoutParams3.setMargins(20, 0, 0, 0);
                if (i2 > 0) {
                    layoutParams3.addRule(3, this.f.getChildAt(i2 - 1).getId());
                }
                this.f.addView(relativeLayout, layoutParams3);
            }
            return;
        }
        com.bionicpanda.aquapets.servercommunication.SessionState.b(false);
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
        this.aj = ((BPApplication) getApplicationContext()).k;
        this.aj.a(this, R.raw.aquapets_shopping_v1);
        this.aj.a(0.2f, 0.2f);
        this.aj.a(true);
        if (playerData.musicOn && hasWindowFocus()) {
            this.aj.a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        if (view == this.g) {
            if (getParent() == null && !x) {
                startActivity(new Intent(getApplicationContext(), (Class<?>) GameMainMenuActivity.class));
            }
            finish();
            return;
        }
        if (view == this.h) {
            if (this.v == 0 && this.t.getText().toString().length() > 0) {
                this.w = this.t.getText().toString();
                H = this.w;
                I = this.w;
                y = false;
                com.bionicpanda.aquapets.servercommunication.SessionState.b(false);
            } else if (this.v > 0) {
                y = true;
            } else {
                Toast.makeText(getApplicationContext(), this.am.getString(R.string.register_select_email), 0).show();
            }
            if (this.v != 0 || this.w != null) {
                this.g.setVisibility(4);
                this.h.setVisibility(4);
                this.n.setVisibility(0);
                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, this.w, playerData.toJson(), playerData.level, com.bionicpanda.aquapets.servercommunication.SessionState.e(), playerData.getDefaultTankJson(), y);
                return;
            }
            Toast.makeText(getApplicationContext(), this.am.getString(R.string.register_select_email), 0).show();
            return;
        }
        if (view == this.i) {
            H = com.bionicpanda.aquapets.servercommunication.SessionState.a();
            e();
            return;
        }
        if (view.getId() == 56000) {
            int id = ((View) view.getParent()).getId() - 12300;
            if (findViewById(59000 + id).getVisibility() == 4) {
                findViewById(59000 + id).setVisibility(0);
                if (this.v != 0) {
                    findViewById(this.v).setVisibility(4);
                }
                this.v = id + 59000;
                this.w = (String) findViewById(this.v).getTag();
                this.t.setText(this.w);
                com.bionicpanda.aquapets.utilities.LogUtil.a(PlayerData.csf + this.w, new Object[0]);
                return;
            }
            if (findViewById(59000 + id).getVisibility() == 0) {
                findViewById(id + 59000).setVisibility(4);
                this.t.setText(PlayerData.csf);
                this.v = 0;
                this.w = null;
                return;
            }
            return;
        }
        if (view == this.k) {
            if (StringUtil.a(this.u.getText())) {
                Toast.makeText(getApplicationContext(), this.am.getString(R.string.register_enter_code), 0).show();
                return;
            }
            if (StringUtil.a(com.bionicpanda.aquapets.servercommunication.SessionState.a())) {
                str2 = !StringUtil.a(H) ? H : I;
            } else {
                str2 = com.bionicpanda.aquapets.servercommunication.SessionState.a();
            }
            if (com.bionicpanda.aquapets.servercommunication.SessionState.g()) {
                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, str2, com.bionicpanda.aquapets.servercommunication.SessionState.b(), this.u.getText().toString());
                this.n.setVisibility(0);
                this.k.setVisibility(4);
                this.k.setOnClickListener(null);
                return;
            }
            this.n.setVisibility(0);
            this.k.setVisibility(4);
            this.k.setOnClickListener(null);
            com.bionicpanda.aquapets.servercommunication.SessionState.a(!StringUtil.a(H) ? H : I);
            com.bionicpanda.aquapets.servercommunication.ApiClient.b((BPApplication) getApplication(), this, str2, com.bionicpanda.aquapets.servercommunication.SessionState.b(), this.u.getText().toString());
            return;
        }
        if (view == this.j) {
            if (com.bionicpanda.aquapets.servercommunication.SessionState.b(System.currentTimeMillis())) {
                this.j.setVisibility(4);
                this.o.setVisibility(0);
                if (this.B) {
                    this.A = true;
                }
                this.j.setOnClickListener(null);
                if (com.bionicpanda.aquapets.servercommunication.SessionState.a().length() > 0) {
                    str = com.bionicpanda.aquapets.servercommunication.SessionState.a();
                } else {
                    str = !StringUtil.a(H) ? H : I;
                }
                com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, str);
                return;
            }
            Toast.makeText(getApplicationContext(), this.am.getString(R.string.sent_recovery_email_already), 1).show();
            return;
        }
        if (view == this.l) {
            f(1);
            return;
        }
        if (view == this.m) {
            f(2);
            return;
        }
        if (view == this.f163a) {
            switch (this.b) {
                case 0:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_failure_server_not_available"), false);
                    this.b = 1;
                    break;
                case 1:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_failure_server_maintenance"), false);
                    this.b = 2;
                    break;
                case 2:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_account_locked"), false);
                    this.b = 3;
                    break;
                case 3:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_exceeded_pin_recovery_attempts"), false);
                    this.b = 4;
                    break;
                case 4:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_recovery_limit_exceeded"), false);
                    this.b = 5;
                    break;
                case 5:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_exceeded_pin_recovery_time_limit"), false);
                    this.b = 6;
                    break;
                case com.facebook.android.R.styleable.com_facebook_picker_fragment_done_button_background /* 6 */:
                    e();
                    this.b = 7;
                    break;
                case 7:
                    a(this.am.getString(R.string.account_retrieval_title), StringUtil.a(getApplicationContext(), "bpapi_invalid_recovery_pin"), this.am.getString(R.string.incorrect_pin_submessage));
                    this.b = 8;
                    break;
                case 8:
                    a(this.am.getString(R.string.account_retrieval_title), StringUtil.a(getApplicationContext(), "bpapi_account_no_recovery"), this.am.getString(R.string.no_pin_submessage));
                    this.b = 9;
                    break;
                case 9:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_aquapets_no_save"), false);
                    this.b = 10;
                    break;
                case 10:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_invalid_signature_message"), false);
                    this.b = 11;
                    break;
                case 11:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_illegal_save_message"), false);
                    this.b = 12;
                    break;
                case 12:
                    a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_session_invalid_message"), false);
                    this.b = 13;
                    break;
                case 13:
                    f();
                    this.b = 0;
                    break;
            }
            return;
        }
        if (view == this.E) {
            this.G = this.F.getText().toString().trim();
            if (!Pattern.compile("\\A[a-zA-Z0-9]\\w{3,14}[a-zA-Z0-9]\\z").matcher(this.G).matches()) {
                Toast.makeText(getApplicationContext(), this.am.getString(R.string.nickname_invalid_message), 1).show();
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("NICKNAME '%s' INVALID", this.G));
            } else {
                f(3);
            }
        }
    }

    private void b() {
        setContentView(R.layout.registration_link_account);
        com.bionicpanda.aquapets.utilities.LogUtil.a("OPENING REGISTRATION EMAIL LINKING", new Object[0]);
        this.n = (ProgressBar) findViewById(R.id.networkSpinner);
        this.n.setVisibility(4);
        this.c = (TextView) findViewById(R.id.textJoinParty);
        this.c.setTypeface(BPApplication.a());
        this.c.setTextColor(-1);
        this.d = (TextView) findViewById(R.id.textEmailExplanation);
        this.d.setTypeface(BPApplication.a());
        this.d.setTextColor(-1);
        this.e = (TextView) findViewById(R.id.chooseEmail);
        this.e.setTypeface(BPApplication.a());
        this.e.setTextColor(-1);
        this.g = (Button) findViewById(R.id.cancelButton);
        this.g.setTypeface(BPApplication.a());
        this.g.setOnClickListener(this);
        this.h = (Button) findViewById(R.id.linkButton);
        this.h.setTypeface(BPApplication.a());
        this.h.setOnClickListener(this);
        this.h.setVisibility(0);
        this.p = (TextView) findViewById(R.id.textLetsPlay);
        this.p.setTypeface(BPApplication.a());
        this.p.setTextColor(-1);
        this.f = (RelativeLayout) findViewById(R.id.emailSelectionArea);
        if (!getResources().getBoolean(R.bool.is_device_kindle)) {
            a();
        }
        c();
    }

    private void c() {
        this.t = new EditText(getApplicationContext());
        this.t.setBackgroundDrawable(this.am.getDrawable(R.drawable.rounded_edittext));
        this.t.setInputType(33);
        this.t.setTypeface(BPApplication.a());
        this.t.setSingleLine();
        this.t.setTextColor(-16777216);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.am.getDimensionPixelOffset(R.dimen.email_edittext_width), this.am.getDimensionPixelOffset(R.dimen.emailTextHeight));
        layoutParams.addRule(14);
        layoutParams.setMargins(0, this.am.getDimensionPixelOffset(R.dimen.email_field_marginTop), 0, 0);
        if (this.f.getChildCount() <= 0) {
            RelativeLayout relativeLayout = new RelativeLayout(getApplicationContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(5);
            layoutParams2.setMargins(20, 0, 0, 0);
            this.f.addView(relativeLayout, layoutParams2);
            this.e.setText(this.am.getString(R.string.enterEmail));
        }
        layoutParams.addRule(3, this.f.getChildAt(this.f.getChildCount() - 1).getId());
        this.f.addView(this.t, layoutParams);
    }

    private void a(String str, String str2, boolean z2) {
        setContentView(R.layout.registration_welcome);
        ((TextView) findViewById(R.id.textTitle)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textTitle)).setTextColor(-1);
        ((TextView) findViewById(R.id.textTitle)).setText(str);
        ((TextView) findViewById(R.id.textMessage)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textMessage)).setTextColor(-1);
        ((TextView) findViewById(R.id.textMessage)).setText(str2);
        ((TextView) findViewById(R.id.textLetsPlay)).setTypeface(BPApplication.a());
        if (!z2) {
            ((TextView) findViewById(R.id.textLetsPlay)).setVisibility(4);
        }
        ((TextView) findViewById(R.id.textLetsPlay)).setTextColor(-1);
        this.g = (Button) findViewById(R.id.playButton);
        if (x) {
            this.g.setText(this.am.getString(R.string.button_exit));
        }
        this.g.setTypeface(BPApplication.a());
        this.g.setOnClickListener(this);
    }

    private void d() {
        setContentView(R.layout.registration_new_device);
        ((TextView) findViewById(R.id.titleText)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.titleText)).setTextColor(-1);
        ((TextView) findViewById(R.id.infoText)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.infoText)).setTextColor(-1);
        this.i = (Button) findViewById(R.id.continueButton);
        this.i.setTypeface(BPApplication.a());
        this.i.setOnClickListener(this);
    }

    private void e() {
        setContentView(R.layout.registration_retrieval);
        this.n = (ProgressBar) findViewById(R.id.networkSpinner);
        this.n.setVisibility(4);
        this.o = (ProgressBar) findViewById(R.id.sendCodeSpinner);
        this.o.setVisibility(4);
        ((TextView) findViewById(R.id.titleText)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.titleText)).setTextColor(-1);
        ((TextView) findViewById(R.id.titleText)).setText(this.am.getString(R.string.account_retrieval_title));
        this.r = (TextView) findViewById(R.id.infoText);
        this.r.setTypeface(BPApplication.a());
        this.r.setTextColor(-1);
        this.s = (TextView) findViewById(R.id.infoTextB);
        this.s.setTypeface(BPApplication.a());
        this.s.setTextColor(-1);
        this.u = (EditText) findViewById(R.id.enterCode);
        this.u.setTextColor(-16777216);
        this.u.setTypeface(BPApplication.a());
        this.k = (Button) findViewById(R.id.playButton);
        this.k.setTypeface(BPApplication.a());
        this.k.setOnClickListener(this);
        this.k.setVisibility(0);
        this.j = (Button) findViewById(R.id.sendCodeButton);
        this.j.setTypeface(BPApplication.a());
        this.j.setOnClickListener(this);
    }

    private void f() {
        setContentView(R.layout.registration_retrieval_success);
        com.bionicpanda.aquapets.utilities.LogUtil.c("Recover success view");
        this.l = (Button) findViewById(R.id.saveButton);
        this.l.setVisibility(0);
        this.l.setTypeface(BPApplication.a());
        this.l.setTextColor(-1);
        this.l.setOnClickListener(this);
        this.m = (Button) findViewById(R.id.loadButton);
        this.m.setVisibility(0);
        this.m.setTypeface(BPApplication.a());
        this.m.setTextColor(-1);
        this.m.setOnClickListener(this);
        ((TextView) findViewById(R.id.textTitle)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textTitle)).setTextColor(-1);
        ((TextView) findViewById(R.id.textMessage)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textMessage)).setTextColor(-1);
        this.n = (ProgressBar) findViewById(R.id.networkSpinner);
        this.n.setVisibility(4);
    }

    private void a(String str, String str2, String str3) {
        setContentView(R.layout.registration_retrieval_fail);
        this.n = (ProgressBar) findViewById(R.id.networkSpinner);
        this.n.setVisibility(4);
        ((TextView) findViewById(R.id.titleText)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.titleText)).setTextColor(-1);
        ((TextView) findViewById(R.id.titleText)).setText(str);
        ((TextView) findViewById(R.id.infoText)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.infoText)).setTextColor(-1);
        ((TextView) findViewById(R.id.infoText)).setText(str2);
        ((TextView) findViewById(R.id.infoTextB)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.infoTextB)).setTextColor(-1);
        ((TextView) findViewById(R.id.infoTextB)).setText(str3);
        this.q = (TextView) findViewById(R.id.tryAgainText);
        this.q.setTypeface(BPApplication.a());
        this.q.setTextColor(-1);
        this.u = (EditText) findViewById(R.id.enterCode);
        this.u.setTextColor(-16777216);
        this.u.setTypeface(BPApplication.a());
        this.k = (Button) findViewById(R.id.submitButton);
        this.k.setTypeface(BPApplication.a());
        this.k.setOnClickListener(this);
        this.k.setVisibility(0);
        this.j = (Button) findViewById(R.id.sendCodeButton);
        this.j.setVisibility(0);
        this.j.setTypeface(BPApplication.a());
        this.o = (ProgressBar) findViewById(R.id.sendCodeSpinner);
        this.o.setVisibility(4);
        com.bionicpanda.aquapets.utilities.LogUtil.a("SWITCH TO SAVE FAIL RETRIEVE " + this.A + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.B, new Object[0]);
        if (this.A && this.B) {
            this.j.setVisibility(4);
            this.q.setText(this.am.getString(R.string.bpapi_another_pin_sent));
        } else {
            this.j.setOnClickListener(this);
        }
        this.B = true;
    }

    private void a(boolean z2) {
        setContentView(R.layout.registration_set_nickname);
        this.n = (ProgressBar) findViewById(R.id.networkSpinner);
        this.n.setVisibility(4);
        this.C = (TextView) findViewById(R.id.textNicknameInvalid);
        this.C.setTypeface(BPApplication.a());
        this.C.setTextColor(-65536);
        this.C.setVisibility(z2 ? 0 : 4);
        this.D = (ImageView) findViewById(R.id.imageNicknameInvalid);
        this.D.setVisibility(z2 ? 0 : 4);
        this.E = (Button) findViewById(R.id.nameButton);
        this.E.setTypeface(BPApplication.a());
        this.E.setVisibility(0);
        this.E.setOnClickListener(this);
        this.g = (Button) findViewById(R.id.cancelButton);
        this.g.setTypeface(BPApplication.a());
        this.g.setVisibility(0);
        this.g.setOnClickListener(this);
        if (this.G == null || this.G.length() <= 0) {
            com.bionicpanda.aquapets.utilities.LogUtil.d("temp email: " + com.bionicpanda.aquapets.servercommunication.SessionState.a());
            this.G = com.bionicpanda.aquapets.servercommunication.SessionState.a().split("@")[0];
            Matcher matcher = Pattern.compile("[^\\w]").matcher(this.G);
            Random random = new Random();
            this.G = matcher.replaceAll(PlayerData.csf);
            this.G = String.format("%s%5d", this.G, Integer.valueOf(random.nextInt(100000)));
            if (this.G.length() > 16) {
                this.G = this.G.substring(0, 16);
            }
        }
        this.F = (EditText) findViewById(R.id.editNickname);
        this.F.setText(this.G);
        this.F.setTypeface(BPApplication.a());
        this.F.setTextColor(-16777216);
        this.F.clearFocus();
        ((TextView) findViewById(R.id.textJoinParty)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textJoinParty)).setTextColor(-1);
        ((TextView) findViewById(R.id.textNicknameExplanation)).setTypeface(BPApplication.a());
        ((TextView) findViewById(R.id.textNicknameExplanation)).setTextColor(-1);
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("RETURNED TO UI SUCCESS WITH CODE: " + i + "  " + str + "  " + jSONObject);
        com.bionicpanda.aquapets.utilities.LogUtil.d("RETURNED TO UI SUCCESS WITH CODE: " + i + " message:  " + str + "  " + jSONObject);
        if (this.n != null) {
            this.n.setVisibility(4);
        }
        if (this.o != null) {
            this.o.setVisibility(4);
        }
        switch (i) {
            case 20000:
                com.bionicpanda.aquapets.utilities.LogUtil.c("MESSAGE = " + str);
                if (str.equalsIgnoreCase("bpapi_success_recovering_account")) {
                    if (com.bionicpanda.aquapets.servercommunication.SessionState.g()) {
                        f();
                    } else if (z) {
                        a(String.format(this.am.getString(R.string.register_welcome_name), com.bionicpanda.aquapets.servercommunication.SessionState.c()), StringUtil.a(getApplicationContext(), str, this.am.getString(R.string.bpapi_success_default_message)), true);
                    } else {
                        a(false);
                    }
                }
                if (str.equalsIgnoreCase("bpapi_success_check_secret_code")) {
                    com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, playerData);
                }
                if (str.equalsIgnoreCase("bpapi_success_get_token_unconfirmed_email")) {
                    com.bionicpanda.aquapets.servercommunication.SessionState.b(true);
                    if (!z) {
                        a(false);
                        break;
                    } else {
                        f();
                        break;
                    }
                } else if (str.equalsIgnoreCase("bpapi_success_set_recover")) {
                    com.bionicpanda.aquapets.servercommunication.SessionState.a(System.currentTimeMillis());
                    if (this.r != null) {
                        this.r.setText(this.am.getString(R.string.bpapi_another_pin_sent));
                    }
                    if (this.q != null) {
                        this.q.setText(this.am.getString(R.string.bpapi_another_pin_sent));
                        break;
                    }
                } else if (str.equalsIgnoreCase("bpapi_success_registration")) {
                    a(false);
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_send_unconfirmed_email")) {
                    com.bionicpanda.aquapets.servercommunication.SessionState.a(this.w);
                    a(this.am.getString(R.string.registered_unconfirmed_email_title), this.am.getString(R.string.registered_unconfirmed_email_message), this.am.getString(R.string.register_unconfirmed_email_submessage));
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_set_nickname")) {
                    x = false;
                    com.bionicpanda.aquapets.servercommunication.SessionState.c(this.G);
                    a(String.format(this.am.getString(R.string.register_welcome_name), com.bionicpanda.aquapets.servercommunication.SessionState.c()), StringUtil.a(getApplicationContext(), str, this.am.getString(R.string.bpapi_success_default_message)), true);
                    PlayerData b = BPApplication.b();
                    String str2 = b.referrerId;
                    String str3 = b.giftId;
                    if (!StringUtil.a(str2)) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.e((BPApplication) getApplication(), this, str2);
                    }
                    if (!StringUtil.a(str3)) {
                        com.bionicpanda.aquapets.servercommunication.ApiClient.i((BPApplication) getApplication(), this, str3);
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("Date", new Date(System.currentTimeMillis()).toString());
                        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Registration", jSONObject2);
                    } catch (JSONException e) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR trying to send event: %s", "Registration");
                        com.bionicpanda.aquapets.utilities.LogUtil.c(e);
                    }
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Name", com.bionicpanda.aquapets.servercommunication.SessionState.c());
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_accept_friend_req")) {
                    BPApplication.b().referrerId = PlayerData.csf;
                    ((BPApplication) getApplication()).b(BPApplication.b());
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_accept_gift")) {
                    BPApplication.b().giftId = PlayerData.csf;
                    ((BPApplication) getApplication()).b(BPApplication.b());
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_save_game") || str.equalsIgnoreCase("bpapi_success_load_game")) {
                    x = false;
                    playerData = BPApplication.b();
                    if (com.bionicpanda.aquapets.servercommunication.SessionState.a().length() <= 0 && H.length() > 0) {
                        com.bionicpanda.aquapets.servercommunication.SessionState.a(!StringUtil.a(H) ? H : I);
                    }
                    a(this.am.getString(R.string.register_welcome_noname), StringUtil.a(getApplicationContext(), str, this.am.getString(R.string.bpapi_success_default_message)), true);
                    com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this);
                    SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("aqua_pets_PREFS", 0);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(playerData.firstSessionEverRecorded);
                    String str4 = null;
                    try {
                        Context applicationContext = getApplicationContext();
                        str4 = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                    } catch (Exception e2) {
                    }
                    String str5 = sharedPreferences.getString("utm_source", PlayerData.csf) + "-" + sharedPreferences.getString("utm_medium", PlayerData.csf);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Install Year-Month-Day", calendar.get(1) + "-" + (calendar.get(2) + 1) + "-" + (calendar.get(5) + 1));
                    if (str5.equals("-")) {
                        str5 = PlayerData.csf;
                    }
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Install Source-Medium", str5);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Name", com.bionicpanda.aquapets.servercommunication.SessionState.c());
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Player Level", playerData.level);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("APK Version", str4);
                    break;
                }
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.BPActivity, com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject, String str2) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("RETURNED TO UI FAILURE WITH CODE: " + i + "  " + str + "  " + jSONObject);
        com.bionicpanda.aquapets.utilities.LogUtil.d("RETURNED TO UI FAILURE WITH CODE: " + i + "  " + str + "  " + jSONObject);
        this.n.setVisibility(4);
        switch (i) {
            case 50000:
            case 50001:
            case 50002:
            case 60005:
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), str), false);
                break;
            case 50004:
                x = true;
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_failure_deprecated_client"), false);
                break;
            case 50005:
                x = true;
                a(this.am.getString(R.string.str_error), str, false);
                break;
            case 60000:
            case 60004:
                com.bionicpanda.aquapets.utilities.LogUtil.c("Platform " + com.bionicpanda.aquapets.servercommunication.SessionState.a());
                z = true;
                H = com.bionicpanda.aquapets.servercommunication.SessionState.a();
                com.bionicpanda.aquapets.servercommunication.SessionState.a(PlayerData.csf);
                ((BPApplication) getApplication()).b(playerData);
                e();
                break;
            case 60001:
            case 60003:
            case 60101:
            case 60102:
                x = true;
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), str), false);
                break;
            case 60002:
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_session_invalid_message"), false);
                break;
            case 60007:
                a(com.bionicpanda.aquapets.servercommunication.SessionState.g() ? this.am.getString(R.string.account_retrieval_title) : this.am.getString(R.string.unconfirmed_email_failed_pin_title), com.bionicpanda.aquapets.servercommunication.SessionState.g() ? StringUtil.a(getApplicationContext(), str) : StringUtil.a(getApplicationContext(), "bpapi_invalid_recovery_pin"), com.bionicpanda.aquapets.servercommunication.SessionState.g() ? this.am.getString(R.string.no_pin_submessage) : this.am.getString(R.string.incorrect_pin_submessage));
                break;
            case 60008:
                a(true);
                break;
            case 60103:
                a(com.bionicpanda.aquapets.servercommunication.SessionState.g() ? this.am.getString(R.string.account_retrieval_fail_title) : this.am.getString(R.string.unconfirmed_email_failed_pin_title), StringUtil.a(getApplicationContext(), str), this.am.getString(R.string.incorrect_pin_submessage));
                break;
            case 60104:
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_illegal_save_message"), false);
                break;
            case 60105:
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_invalid_signature_message"), false);
                break;
            case 60106:
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), str), false);
                break;
            case 60107:
                a(this.am.getString(R.string.str_error), StringUtil.a(getApplicationContext(), "bpapi_failure_save_version_newer"), false);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.l.setVisibility(4);
        this.m.setVisibility(4);
        this.n.setVisibility(0);
        com.bionicpanda.aquapets.servercommunication.ApiClient.a((BPApplication) getApplication(), this, playerData.toJson(), !StringUtil.a(H) ? H : I, playerData.level, com.bionicpanda.aquapets.servercommunication.SessionState.e(), playerData.getDefaultTankJson());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.l.setVisibility(4);
        this.m.setVisibility(4);
        this.n.setVisibility(0);
        com.bionicpanda.aquapets.utilities.LogUtil.c("TEMPORARY EMAIL = " + H);
        com.bionicpanda.aquapets.utilities.LogUtil.d("TEMPORARY EMAIL = " + H);
        com.bionicpanda.aquapets.servercommunication.ApiClient.b((BPApplication) getApplication(), this, !StringUtil.a(H) ? H : I);
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        switch (i) {
            case 1:
                cVar.b(this.am.getString(R.string.recovery_save_precusor_title)).a(this.am.getString(R.string.recovery_save_precusor_message)).b(1).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RegistrationActivity.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        RegistrationActivity.this.g();
                        dialogInterface.dismiss();
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RegistrationActivity.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                    }
                });
                a2 = cVar.a();
                break;
            case 2:
                cVar.b(this.am.getString(R.string.recovery_load_precusor_title)).a(this.am.getString(R.string.recovery_load_precusor_message)).b(1).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RegistrationActivity.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        RegistrationActivity.this.h();
                        dialogInterface.dismiss();
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RegistrationActivity.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
                    }
                });
                a2 = cVar.a();
                break;
            case 3:
                cVar.b(this.am.getString(R.string.register_confirmname_title)).a(String.format(this.am.getString(R.string.register_confirmname_text), this.G)).b(1).a(this.am.getString(R.string.button_yes), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RegistrationActivity.6
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        RegistrationActivity.this.n.setVisibility(0);
                        RegistrationActivity.this.E.setVisibility(4);
                        RegistrationActivity.this.g.setVisibility(4);
                        RegistrationActivity.this.D.setVisibility(4);
                        RegistrationActivity.this.C.setVisibility(4);
                        com.bionicpanda.aquapets.servercommunication.ApiClient.d((BPApplication) RegistrationActivity.this.getApplication(), RegistrationActivity.this, RegistrationActivity.this.G);
                        dialogInterface.dismiss();
                    }
                }).b(this.am.getString(R.string.button_no), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.RegistrationActivity.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        dialogInterface.dismiss();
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
                ((com.bionicpanda.aquapets.widgets.AquaPetsDialog) dialog).c(String.format(this.am.getString(R.string.register_confirmname_text), this.G));
                break;
        }
        if (dialog != null) {
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
            dialog.setOnDismissListener(this);
            dialog.setOnCancelListener(this);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }
}

package com.bionicpanda.aquapets.activity;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bionicpanda.aquapets.R;
import com.bionicpanda.aquapets.game.BaseGameCanvas;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.TankBackgroundDefinition;
import com.bionicpanda.aquapets.game.TankData;
import com.bionicpanda.aquapets.game.TankSceneController;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FriendTankActivity extends BaseGameCanvas implements com.bionicpanda.aquapets.utilities.ApiResponseCallback, com.bionicpanda.aquapets.utilities.FriendTankEventListener, com.bionicpanda.aquapets.utilities.FriendTankSceneListener {
    String l;
    TankData m;
    boolean n;
    boolean o;
    boolean p;

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent.hasExtra("friendName")) {
            this.l = intent.getStringExtra("friendName");
        }
        if (intent.hasExtra("tankData")) {
            this.m = new com.google.gson.GsonBuilder().setVersion(1.0319).create().fromJson(intent.getStringExtra("tankData"), TankData.class);
        }
        this.o = false;
        this.p = false;
        if (intent.hasExtra("isRandom")) {
            this.o = intent.getBooleanExtra("isRandom", false);
        }
        if (intent.hasExtra("canAddAsFriend")) {
            this.p = intent.getBooleanExtra("canAddAsFriend", false);
        }
        if (!c.friendsTreasureCollected(this.l) && !this.p) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("TURNING ON TREASURE", new Object[0]);
            this.tankSceneController.enableDailyPearlChest();
        }
        if (intent.hasExtra("invited")) {
            this.tankSceneController.setInvitedFriendMode(intent.getBooleanExtra("invited", false));
        }
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.activity.BaseGameActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public void a() {
        this.n = false;
        super.a();
        this.n = this.tankSceneController.loadFishIntoTank(this.m.getFishInTank());
        TankBackgroundDefinition a2 = TankSceneController.resolveTankBackground(
                this.application.getTankBackgroundCatalog(), this.m.getBackground());
        if (a2 != null && this.m.getBackground() != null && !this.m.getBackground().trim().equals(a2.d)) {
            this.n = true;
        }
        this.tankSceneController.loadTankBackground(a2);
        if (this.p) {
            this.tankSceneController.setInvitedFriendMode(this.o);
        } else {
            this.tankSceneController.loadGiftTankHudIcons();
        }
        if (this.n) {
            showDialog(1);
        }
        this.tankSceneController.uploadTexturesToGpu(this.i.h(), this.i.i());
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, org.anddev.andengine.ui.a
    public org.anddev.andengine.d.c.b b() {
        return this.tankSceneController.createSceneWithFriend(3, this.l);
    }

    @Override // com.bionicpanda.aquapets.utilities.FriendTankSceneListener
    public void a_() {
        com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, "bpapi_success_get_time_check");
    }

    @Override // com.bionicpanda.aquapets.game.BaseGameCanvas, com.bionicpanda.aquapets.utilities.TankEventListener
    public void a(int i) {
        c.coins += i;
    }

    @Override // com.bionicpanda.aquapets.utilities.FriendTankEventListener
    public void d() {
        c.collectTreasureFromFriend(this.l);
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i) {
        com.bionicpanda.aquapets.widgets.AquaPetsDialog a2;
        com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder cVar = new com.bionicpanda.aquapets.widgets.AquaPetsDialogBuilder(this);
        com.bionicpanda.aquapets.utilities.LogUtil.a("CREATING DIALOG", new Object[0]);
        try {
            switch (i) {
                case 1:
                    this.n = false;
                    cVar.b(getResources().getString(R.string.unknown_items_detected_title)).a(getResources().getString(R.string.unknown_items_detected_body)).a(getResources().getDrawable(R.drawable.icon)).a(getResources().getString(R.string.unknown_items_positive_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.FriendTankActivity.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            com.bionicpanda.aquapets.utilities.LogUtil.c("GOING TO MARKET");
                            FriendTankActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://market.android.com/details?id=com.bionicpanda.aquapets")));
                            dialogInterface.dismiss();
                            FriendTankActivity.this.finish();
                        }
                    }).b(getResources().getString(R.string.unknown_items_negative_button), new DialogInterface.OnClickListener() { // from class: com.bionicpanda.aquapets.activity.FriendTankActivity.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i2) {
                            dialogInterface.dismiss();
                        }
                    });
                    a2 = cVar.a();
                    break;
                case 2:
                    cVar.b(getResources().getString(R.string.invitedTitle)).a(String.format(getResources().getString(R.string.frndReqSent), this.l)).a(getResources().getDrawable(R.drawable.icon));
                    a2 = cVar.a();
                    break;
                default:
                    a2 = null;
                    break;
            }
            if (a2 != null) {
                a2.setCancelable(true);
                a2.setCanceledOnTouchOutside(true);
            }
            return a2;
        } catch (Exception e) {
            return null;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject) {
        String str2;
        String str3;
        JSONException e;
        com.bionicpanda.aquapets.utilities.LogUtil.c("RETURNED TO UI SUCCESS WITH CODE: " + i + "  " + str + "  " + jSONObject);
        switch (i) {
            case 20000:
                if (str.equalsIgnoreCase("bpapi_success_send_friend_req")) {
                    showDialog(2);
                    com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Random Tank");
                    break;
                } else if (str.equalsIgnoreCase("bpapi_success_get_random_tank")) {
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
                        } catch (JSONException e2) {
                            str3 = PlayerData.csf;
                            e = e2;
                        }
                    } catch (JSONException e3) {
                        str2 = PlayerData.csf;
                        str3 = PlayerData.csf;
                        e = e3;
                    }
                    try {
                        if (jSONObject.has(TapjoyConstants.TJC_TIMESTAMP)) {
                            c.checkNewVisit(((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000);
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR PARSING JSON FROM SERVER: " + e.toString());
                        if (!str2.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.c())) {
                        }
                        e();
                        return;
                    }
                    if (!str2.equalsIgnoreCase(com.bionicpanda.aquapets.servercommunication.SessionState.c()) || com.bionicpanda.aquapets.game.FriendList.c(str2) || str2 == null || str2.length() <= 0 || str2.equalsIgnoreCase(DataFileConstants.NULL_CODEC) || str3 == null || str3.length() <= 0 || str3.equalsIgnoreCase(DataFileConstants.NULL_CODEC)) {
                        e();
                    } else {
                        getIntent();
                        finish();
                        Intent intent = new Intent(this, (Class<?>) FriendTankActivity.class);
                        intent.putExtra("friendName", str2);
                        intent.putExtra("tankData", str3);
                        intent.putExtra("isRandom", true);
                        intent.putExtra("canAddAsFriend", true);
                        startActivity(intent.addFlags(65536));
                        break;
                    }
                } else if (str.equalsIgnoreCase("bpapi_success_get_time_check")) {
                    long j = 0;
                    try {
                        j = ((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000;
                    } catch (JSONException e5) {
                        com.bionicpanda.aquapets.utilities.LogUtil.a("timestamp value not available!", new Object[0]);
                    }
                    Intent intent2 = new Intent(getApplicationContext(), (Class<?>) GiftingActivity.class);
                    intent2.putExtra("receiver", this.l);
                    intent2.putExtra(TapjoyConstants.TJC_TIMESTAMP, j);
                    startActivity(intent2.addFlags(65536));
                    break;
                }
                break;
        }
    }

    @Override // com.bionicpanda.aquapets.utilities.ApiResponseCallback
    public void a(int i, String str, JSONObject jSONObject, String str2) {
    }

    @Override // com.bionicpanda.aquapets.utilities.FriendTankSceneListener
    public void e() {
        com.bionicpanda.aquapets.servercommunication.ApiClient.e(this.application, this);
    }

    @Override // com.bionicpanda.aquapets.utilities.FriendTankSceneListener
    public void f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.l);
        com.bionicpanda.aquapets.servercommunication.ApiClient.a(this.application, this, "username", (ArrayList<String>) arrayList);
        getIntent().putExtra("invited", true);
        this.tankSceneController.hideOffscreenHudButtons();
    }

    @Override // com.bionicpanda.aquapets.utilities.FriendTankSceneListener
    public void a(boolean z, boolean z2) {
        if (com.bionicpanda.aquapets.servercommunication.SessionState.h() == -1) {
            Intent intent = new Intent(getApplicationContext(), (Class<?>) TankWallActivity.class);
            intent.addFlags(536870912);
            intent.putExtra("isSelf", z);
            intent.putExtra("isFriend", z2);
            intent.putExtra("owner", this.l);
            startActivity(intent.addFlags(65536));
            return;
        }
        startActivity(new Intent(getApplicationContext(), (Class<?>) RegistrationActivity.class));
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        finish();
        startActivity(intent.addFlags(65536));
    }
}

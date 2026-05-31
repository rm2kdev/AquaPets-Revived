package com.bionicpanda.aquapets.utilities;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.facebook.FacebookException;
import com.facebook.Request;
import com.facebook.Response;
import com.facebook.Session;
import com.facebook.SessionState;
import com.facebook.model.GraphUser;
import com.facebook.widget.WebDialog;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public abstract class FacebookLoginHelper {
    private static final List<String> e = Arrays.asList("publish_actions", "user_photos");

    /* renamed from: a, reason: collision with root package name */
    protected final SharedPreferences f355a;
    protected final Activity b;
    private JSONArray d = null;
    public Session.StatusCallback c = new FacebookSessionCallback(this);
    private WebDialog.OnCompleteListener f = new WebDialog.OnCompleteListener() { // from class: com.bionicpanda.aquapets.utilities.FacebookLoginHelper.2
        @Override // com.facebook.widget.WebDialog.OnCompleteListener
        public void onComplete(Bundle bundle, FacebookException facebookException) {
        }
    };

    public abstract void a(Bundle bundle);

    public FacebookLoginHelper(Activity activity) {
        this.b = activity;
        this.f355a = this.b.getPreferences(0);
    }

    public void a(Activity activity) {
        Session activeSession = Session.getActiveSession();
        if (activeSession == null) {
            activeSession = new Session(activity);
            Session.setActiveSession(activeSession);
        }
        if (!activeSession.isOpened() && !activeSession.isClosed()) {
            activeSession.openForPublish(new Session.OpenRequest(activity).setCallback(this.c).setPermissions(e));
        } else {
            Session.openActiveSession(activity, true, this.c);
        }
    }

    public void a() {
        Session activeSession = Session.getActiveSession();
        if (activeSession == null || !activeSession.isOpened()) {
            a(this.b);
        }
    }

    public void a(int i, int i2, Intent intent) {
        Session.getActiveSession().onActivityResult(this.b, i, i2, intent);
    }

    public JSONArray a(int i) {
        if (!c()) {
            a();
        }
        Request.newMyFriendsRequest(Session.getActiveSession(), new Request.GraphUserListCallback() { // from class: com.bionicpanda.aquapets.utilities.FacebookLoginHelper.1
            @Override // com.facebook.Request.GraphUserListCallback
            public void onCompleted(List<GraphUser> list, Response response) {
                try {
                    FacebookLoginHelper.this.d = response.getGraphObject().getInnerJSONObject().getJSONArray(com.bionicpanda.aquapets.servercommunication.ApiRequestTask.JSON_DATA_TAG);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }).executeAndWait();
        return this.d;
    }

    public String a(String str, String str2, String str3) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str3);
        return a(str, str2, arrayList);
    }

    public String a(String str, String str2, ArrayList<String> arrayList) {
        try {
            String str3 = arrayList.get(0);
            Bundle bundle = new Bundle();
            bundle.putString(TapjoyConstants.TJC_EVENT_IAP_NAME, "Aqua Pets");
            bundle.putString("to", str3);
            bundle.putString("description", str2);
            bundle.putString("link", str);
            bundle.putString("picture", "https://dl.dropboxusercontent.com/u/172880309/icon.png");
            b(bundle);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return PlayerData.csf;
    }

    private void b(Bundle bundle) {
        new WebDialog.FeedDialogBuilder(this.b, Session.getActiveSession(), bundle).setOnCompleteListener(this.f).build().show();
    }

    public String a(String str, String str2) {
        if (!c()) {
            a();
        }
        try {
            Bundle bundle = new Bundle();
            if (str != null && !StringUtil.a(str)) {
                bundle.putString("link", str);
            }
            if (str2 != null && !StringUtil.a(str2)) {
                bundle.putString("description", str2);
            }
            bundle.putString("picture", "https://dl.dropboxusercontent.com/u/172880309/icon.png");
            b(bundle);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return PlayerData.csf;
    }

    public String a(String str, Bitmap bitmap, Request.Callback callback) {
        if (!c()) {
            a();
        }
        try {
            Request.newUploadPhotoRequest(Session.getActiveSession(), bitmap, callback).executeAsync();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return PlayerData.csf;
    }

    public String b() {
        if (!c()) {
            a();
        }
        try {
            return Request.newMeRequest(Session.getActiveSession(), new Request.GraphUserCallback() { // from class: com.bionicpanda.aquapets.utilities.FacebookLoginHelper.3
                @Override // com.facebook.Request.GraphUserCallback
                public void onCompleted(GraphUser graphUser, Response response) {
                }
            }).executeAndWait().getGraphObject().getInnerJSONObject().getString("id");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean c() {
        return Session.getActiveSession() != null && Session.getActiveSession().getState() == SessionState.OPENED;
    }
}

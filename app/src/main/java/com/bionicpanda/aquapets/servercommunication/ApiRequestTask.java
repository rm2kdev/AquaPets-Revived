package com.bionicpanda.aquapets.servercommunication;

import android.content.pm.PackageManager;
import org.apache.http.impl.client.DefaultHttpClient;
import android.os.AsyncTask;
import android.os.Build;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.game.FriendList;
import com.bionicpanda.aquapets.game.TankWallCommentStore;
import com.bionicpanda.aquapets.utilities.BPApplication;
import com.bionicpanda.aquapets.utilities.NotificationService;
import com.bionicpanda.aquapets.servercommunication.HttpMethod;
import com.bionicpanda.aquapets.utilities.StringUtil;
import com.facebook.android.FacebookError;
import com.facebook.android.Util;
import com.flurry.org.apache.avro.file.DataFileConstants;
import com.flurry.org.apache.http.entity.mime.MIME;
import com.flurry.org.codehaus.jackson.util.MinimalPrettyPrinter;
import com.google.gson.GsonBuilder;
import com.tapjoy.TapjoyConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.entity.StringEntity;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import com.bionicpanda.aquapets.utilities.HttpResponseCode;
import com.bionicpanda.aquapets.stubs.SocialUnavailableHelper;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* loaded from: classes.dex */
public class ApiRequestTask extends AsyncTask<Object, Integer, Object> {
    public static final String JSON_BODY_TAG = "body";
    public static final String JSON_CODE_TAG = "code";
    public static final String JSON_DATA_TAG = "data";
    public static final String JSON_MESSAGE_TAG = "message";
    public static final String JSON_OLD_SUCCESS_TAG = "success";
    public static final String JSON_SUCCESS_TAG = "status";

    /* renamed from: a, reason: collision with root package name */
    WeakReference<com.bionicpanda.aquapets.utilities.ApiResponseCallback> f333a;
    WeakReference<BPApplication> b;
    String c;
    HttpMethod f;
    JSONObject j;
    List<NameValuePair> l;
    boolean d = false;
    boolean e = false;
    int g = 0;
    String h = PlayerData.csf;
    String i = PlayerData.csf;
    AsyncTask<Object, Integer, Object> k = null;

    ApiRequestTask() {
    }

    public void setup(BPApplication bPApplication, HttpMethod jVar, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, List<NameValuePair> list, AsyncTask<Object, Integer, Object> asyncTask) {
        this.f333a = new WeakReference<>(fVar);
        this.c = str;
        this.k = asyncTask;
        this.l = list;
        this.b = new WeakReference<>(bPApplication);
        this.f = jVar;
    }

    public void setup(BPApplication bPApplication, HttpMethod jVar, com.bionicpanda.aquapets.utilities.ApiResponseCallback fVar, String str, List<NameValuePair> list) {
        this.f333a = new WeakReference<>(fVar);
        this.c = str;
        this.l = list;
        this.b = new WeakReference<>(bPApplication);
        this.f = jVar;
    }

    public void addParameter(NameValuePair nameValuePair) {
        this.l.add(nameValuePair);
    }

    public void setMessage(String str) {
        this.h = str;
        this.i = new String(str);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        if (!SocialUnavailableHelper.CLOUD_API_ENABLED) {
            Log.d("ApiRequestTask", "Cloud API disabled; skipping request: " + this.c);
            final BPApplication app = this.b != null ? this.b.get() : null;
            if (app != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public void run() {
                        SocialUnavailableHelper.showCloudSaveUnavailable(app);
                    }
                });
            }
            return null;
        }
        String str;
        String a2;
        try {
            str = this.b.get().getPackageManager().getPackageInfo(this.b.get().getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            str = "well... crap";
        }
        DefaultHttpClient newInstance = new DefaultHttpClient();
        try {
            switch (this.f) {
                case POST:
                    HttpPost httpPost = new HttpPost(this.c);
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("URLConnections - Running AsyncTask [POST] on url: %s", this.c));
                    for (NameValuePair nameValuePair : this.l) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("\t%s: %s", nameValuePair.getName(), nameValuePair.getValue()));
                    }
                    httpPost.setEntity(new UrlEncodedFormEntity(this.l));
                    a2 = StringUtil.a(newInstance.execute(httpPost).getEntity().getContent());
                    break;
                case JSON_POST:
                    HttpPost httpPost2 = new HttpPost(this.c);
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("URLConnections - Running AsyncTask [POST] on url: %s", this.c));
                    JSONObject jSONObject = new JSONObject();
                    for (NameValuePair nameValuePair2 : this.l) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("\t%s: %s", nameValuePair2.getName(), nameValuePair2.getValue()));
                        jSONObject.put(nameValuePair2.getName(), nameValuePair2.getValue());
                    }
                    httpPost2.setEntity(new StringEntity(jSONObject.toString()));
                    httpPost2.setHeader(MIME.CONTENT_TYPE, "application/json");
                    a2 = StringUtil.a(newInstance.execute(httpPost2).getEntity().getContent());
                    break;
                default:
                    if (this.l != null) {
                        this.c += "?" + URLEncodedUtils.format(this.l, "utf-8");
                    }
                    com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("URLConnections - Running AsyncTask [GET] on url: %s", this.c));
                    a2 = StringUtil.a(newInstance.execute(new HttpGet(this.c)).getEntity().getContent());
                    break;
            }
            com.bionicpanda.aquapets.utilities.LogUtil.c("RESPONSE = " + a2);
            JSONObject parseJson = Util.parseJson(a2);
            if (parseJson.has(JSON_SUCCESS_TAG)) {
                this.d = parseJson.getBoolean(JSON_SUCCESS_TAG);
            }
            if (parseJson.has(JSON_OLD_SUCCESS_TAG)) {
                this.d = parseJson.getBoolean(JSON_OLD_SUCCESS_TAG);
            }
            if (!this.d && parseJson.has(JSON_MESSAGE_TAG)) {
                this.h = parseJson.getString(JSON_MESSAGE_TAG);
            }
            if (parseJson.has(JSON_CODE_TAG)) {
                this.g = parseJson.getInt(JSON_CODE_TAG);
            }
            if (parseJson.has(JSON_BODY_TAG)) {
                this.j = parseJson.getJSONObject(JSON_BODY_TAG);
                a(this.j);
            }
            if (parseJson.has(JSON_DATA_TAG)) {
                this.j = parseJson.getJSONObject(JSON_DATA_TAG);
                a(this.j);
            }
            if (this.f == HttpMethod.JSON_POST) {
                this.d = !parseJson.has("error");
                this.j = parseJson;
            }
        } catch (FacebookError e2) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("Error parsing string into JSON object " + e2);
            this.d = false;
            this.g = 50001;
            this.h = "Error interpreting data from server. Please try again.";
            this.j = null;
        } catch (Exception e3) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("SERVER NOT AVAILABLE EXCEPTION " + e3);
            com.bionicpanda.aquapets.utilities.LogUtil.b(e3);
            this.d = false;
            this.g = 50001;
            this.h = "Unable to connect to server, please try again.";
            this.j = null;
        }
        newInstance.getConnectionManager().shutdown();
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        if (this.d) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("ASYNCTASK COMPLETE, OPERATION SUCCESS USING URL " + this.c);
            a();
            if (this.k != null) {
                com.bionicpanda.aquapets.utilities.LogUtil.a("DISPATCHING CHAINED NETWORK TASK", new Object[0]);
                this.k.execute(new Object[0]);
                return;
            } else {
                b();
                return;
            }
        }
        com.bionicpanda.aquapets.utilities.LogUtil.c("ASYNCTASK COMPLETE, OPERATION FAILED USING URL " + this.c);
        a(this.g);
        c();
    }

    private void b() {
        com.bionicpanda.aquapets.utilities.LogUtil.c("RUN UI SUCCESS CASE IN ASYNCTASK?");
        if (this.f333a != null && this.f333a.get() != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("NETWORK CALLBACK PRESENT. RUN UI SUCCESS CASE.");
            this.f333a.get().a(this.g, this.h, this.j);
        }
    }

    private void c() {
        com.bionicpanda.aquapets.utilities.LogUtil.c("RUN UI FAILURE CASE IN ASYNCTASK?");
        if (this.f333a != null && this.f333a.get() != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("NETWORK CALLBACK PRESENT. RUN UI FAILURE CASE.");
            this.f333a.get().a(this.g, this.h, this.j, this.i);
        }
    }

    protected void a() {
    }

    protected void a(int i) {
    }

    private void a(JSONObject jSONObject) {
        boolean z;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String lowerCase = keys.next().toLowerCase();
            try {
                com.bionicpanda.aquapets.utilities.LogUtil.c("UrlConnections.handleBody() - Handling Field: " + lowerCase);
                String[] strArr = {"token", "game_data", "player_username", "invites", "friendlist", "accepted_invites", "gifts", "comments"};
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    if (lowerCase.equalsIgnoreCase(strArr[i]) && !jSONObject.getString(lowerCase).equals(DataFileConstants.NULL_CODEC)) {
                        Method method = ApiRequestTask.class.getMethod("dispatch" + lowerCase, String.class);
                        com.bionicpanda.aquapets.utilities.LogUtil.c("\tJust before method is created");
                        com.bionicpanda.aquapets.utilities.LogUtil.c("\t" + jSONObject.toString() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + jSONObject.getString(lowerCase));
                        method.invoke(this, jSONObject.getString(lowerCase));
                        z = true;
                        break;
                    }
                    com.bionicpanda.aquapets.utilities.LogUtil.c(lowerCase + " received but had null value, dispatcher not run");
                    i++;
                }
                if (!z && !jSONObject.getString(lowerCase).equals(DataFileConstants.NULL_CODEC)) {
                    Method method2 = ApiRequestTask.class.getMethod("dispatch" + lowerCase, JSONObject.class);
                    com.bionicpanda.aquapets.utilities.LogUtil.c("\tJust before method is created: " + lowerCase);
                    com.bionicpanda.aquapets.utilities.LogUtil.c("\t" + jSONObject.toString());
                    method2.invoke(this, jSONObject.getJSONObject(lowerCase));
                } else {
                    com.bionicpanda.aquapets.utilities.LogUtil.c(lowerCase + " received but had null value, dispatcher not run");
                }
            } catch (NoSuchMethodException e) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("FAILED TO FIND DISPATCHER FOR: " + lowerCase);
            } catch (JSONException e2) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("JSON EXCEPTION");
                com.bionicpanda.aquapets.utilities.LogUtil.a(e2);
            } catch (Exception e3) {
                com.bionicpanda.aquapets.utilities.LogUtil.c("OTHER FAILURE FIND DISPATCHING: " + lowerCase);
                com.bionicpanda.aquapets.utilities.LogUtil.a(e3);
            }
        }
    }

    public void dispatchgame_data(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("DISPATCHING SAVE GAME");
        PlayerData playerData = new GsonBuilder().setVersion(1.0319).create().fromJson(str, PlayerData.class);
        if (playerData.apkVersion > BPApplication.m) {
            this.d = false;
            this.g = 60107;
            this.h = "bpapi_failure_save_version_newer";
        } else {
            this.b.get().a(playerData);
            this.b.get().b(playerData);
            SessionState.d(playerData.userIcon);
        }
        BPApplication.h = false;
    }

    public void dispatchversion(JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("DISPATCHING VERSION!!!");
        try {
            String string = jSONObject.getString("aqua_pets");
            com.bionicpanda.aquapets.utilities.LogUtil.c("VERSION NUM PRIOR TO PARSE " + string);
            double parseDouble = Double.parseDouble(string.replace(".", PlayerData.csf));
            com.bionicpanda.aquapets.utilities.LogUtil.c("VERSION NUM: " + parseDouble + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + BPApplication.m);
            if (parseDouble > BPApplication.m) {
                NotificationService.a("0001", new VersionUpdateEvent());
            }
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("BAD VERSION IN DISPATCHER");
        }
    }

    public void dispatchtoken(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("SETTING TOKEN: " + str);
        SessionState.e(str);
        if (this.k != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("TOKEN GET! NOW PREPARING TO EXECUTE BY ADDING TOKEN TAG", new Object[0]);
            ((ApiRequestTask) this.k).addParameter(new BasicNameValuePair("user[token]", str));
        }
    }

    public void dispatchfriendlist(String str) {
        FriendList.a(str);
        com.bionicpanda.aquapets.utilities.FlurryAnalytics.a("Friends", FriendList.b());
        if (this.k != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("TOKEN GET! NOW PREPARING TO EXECUTE BY ADDING TOKEN TAG", new Object[0]);
        }
    }

    public void dispatchcomments(String str) {
        new TankWallCommentStore();
        boolean a2 = TankWallCommentStore.a(str);
        if (this.k != null) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("TOKEN GET! NOW PREPARING TO EXECUTE BY ADDING TOKEN TAG", new Object[0]);
        }
        if (a2) {
            Long valueOf = Long.valueOf(BPApplication.b().lastWallVisitedTime);
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    MessageEvent dVar = new MessageEvent();
                    dVar.a(jSONObject);
                    if (!StringUtil.a(SessionState.d()) && !dVar.f.equalsIgnoreCase(SessionState.d()) && dVar.e.longValue() > valueOf.longValue()) {
                        NotificationService.a(dVar.f331a, dVar);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void dispatchnotifications(JSONObject jSONObject) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("NEWS DISPATCHER FOR: " + jSONObject.toString());
        try {
            BPApplication.b().lastNotificationCheckTime = ((long) jSONObject.getDouble(TapjoyConstants.TJC_TIMESTAMP)) * 1000;
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("BLAH " + e);
            e.printStackTrace();
        }
        if (jSONObject.has("system")) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("system");
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String string = jSONObject2.getString("action");
                    com.bionicpanda.aquapets.utilities.LogUtil.c("HANDLING A SYSTEM NOTIFICATION ITEM : " + i);
                    com.bionicpanda.aquapets.utilities.LogUtil.c("Handling: " + jSONObject2);
                    if ("news_action".equalsIgnoreCase(string)) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("has news action tag");
                        NewsEvent eVar = new NewsEvent();
                        eVar.a(jSONObject2);
                        NotificationService.a(eVar.f331a, eVar);
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void dispatchinvites(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("INVITE DISPATCHER FOR " + str);
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Friend Request: %s", jSONObject.toString()));
                FriendRequestEvent cVar = new FriendRequestEvent();
                cVar.a(jSONObject);
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Parsed Friend: %s", cVar.e.toString()));
                NotificationService.a(cVar.f331a, cVar);
            }
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR PARSING INVITES");
            com.bionicpanda.aquapets.utilities.LogUtil.a(e);
        }
    }

    public void dispatchaccepted_invites(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.c("ACCEPTED INVITE DISPATCHER FOR " + str);
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Accepted Friend Request: %s", jSONObject.toString()));
                FriendRequestEvent cVar = new FriendRequestEvent();
                cVar.b = HttpResponseCode.UNAUTHORIZED;
                cVar.a(jSONObject);
                com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("Parsed Friend: %s", cVar.e.toString()));
                NotificationService.a(cVar.f331a, cVar);
            }
        } catch (JSONException e) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("ERROR PARSING ACCEPTED INVITES");
        }
    }

    public void dispatchevents(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONObject("tapjoy").getJSONArray("pearls");
            if (jSONArray != null) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        TapjoyPearlEvent kVar = new TapjoyPearlEvent();
                        kVar.a(jSONObject2);
                        com.bionicpanda.aquapets.utilities.LogUtil.c("Adding an event of " + kVar.f + " pearls");
                        NotificationService.a(kVar.f331a, kVar);
                    } catch (JSONException e) {
                        com.bionicpanda.aquapets.utilities.LogUtil.c("Reading JSONArray broke down: " + e.toString());
                        return;
                    }
                }
            }
        } catch (JSONException e2) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("Reading JSON Exception: " + e2.toString());
        }
    }

    public void dispatchplayer_username(String str) {
        com.bionicpanda.aquapets.utilities.LogUtil.c(String.format("OBTAINING USERNAME FROM RESULTS: %s", str));
        SessionState.c(str);
    }

    public void dispatchgifts(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                GiftEvent hVar = new GiftEvent();
                hVar.a(jSONObject);
                NotificationService.a(hVar.f331a, hVar);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}

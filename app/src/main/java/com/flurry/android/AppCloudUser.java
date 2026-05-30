package com.flurry.android;

import android.text.TextUtils;
import android.util.Log;
import com.flurry.android.responses.AppCloudApplyOperationResonseHandler;
import com.flurry.android.responses.AppCloudCommonOperationResponseHandler;
import com.flurry.android.responses.AppCloudError;
import com.flurry.android.responses.AppCloudGetUserByIDResponseHandler;
import com.flurry.android.responses.AppCloudLoginResponseHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;
import twitter4j.conf.PropertyConfiguration;
import twitter4j.internal.http.HttpResponseCode;

/* loaded from: classes.dex */
public class AppCloudUser extends cx {
    private static AppCloudUser cN = null;

    static /* synthetic */ AppCloudUser V() {
        cN = null;
        return null;
    }

    @Override // com.flurry.android.cx, com.flurry.android.AppCloudObserver
    public /* bridge */ /* synthetic */ boolean containsObserver() {
        return super.containsObserver();
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ String get(String str) {
        return super.get(str);
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ float getFloat(String str) {
        return super.getFloat(str);
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ String getId() {
        return super.getId();
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ int getInt(String str) {
        return super.getInt(str);
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ Vector getKeyValues() {
        return super.getKeyValues();
    }

    @Override // com.flurry.android.cx, com.flurry.android.AppCloudObserver
    public /* bridge */ /* synthetic */ boolean isAutoSyncEnabled() {
        return super.isAutoSyncEnabled();
    }

    @Override // com.flurry.android.cx, com.flurry.android.AppCloudObserver
    public /* bridge */ /* synthetic */ boolean removeAllObservers() {
        return super.removeAllObservers();
    }

    @Override // com.flurry.android.cx, com.flurry.android.AppCloudObserver
    public /* bridge */ /* synthetic */ boolean removeObserver(AppCloudValueUpdateHandler appCloudValueUpdateHandler) {
        return super.removeObserver(appCloudValueUpdateHandler);
    }

    @Override // com.flurry.android.cx, com.flurry.android.AppCloudObserver
    public /* bridge */ /* synthetic */ boolean removeObserverForKey(String str) {
        return super.removeObserverForKey(str);
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ void saveToCache() {
        super.saveToCache();
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ void set(String str, Object obj) {
        super.set(str, obj);
    }

    @Override // com.flurry.android.cx, com.flurry.android.AppCloudObserver
    public /* bridge */ /* synthetic */ boolean setAutoSyncEnabled(boolean z) {
        return super.setAutoSyncEnabled(z);
    }

    @Override // com.flurry.android.cx
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public AppCloudUser() {
    }

    public AppCloudUser(String str, String str2, String str3) {
        this.mUsername = str;
        this.mEmail = str2;
        this.password = str3;
    }

    AppCloudUser(JSONObject jSONObject) {
        createUser(jSONObject);
    }

    public String getEmail() {
        return this.mEmail;
    }

    public void setEmail(String str) {
        this.mEmail = str;
    }

    public String getUsername() {
        return this.mUsername;
    }

    public void setUsername(String str) {
        this.mUsername = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public static AppCloudUser getCurrentUser() {
        return cN;
    }

    protected static void setCurrentUser(AppCloudUser appCloudUser) {
        cN = appCloudUser;
    }

    protected static AppCloudSearch Search() {
        if (getCurrentUser() == null) {
            return null;
        }
        return new AppCloudSearch();
    }

    public static void loginWithEmail(String str, String str2, AppCloudLoginResponseHandler appCloudLoginResponseHandler) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(str, et.bb()) && TextUtils.equals(str2, et.bc()) && !TextUtils.isEmpty(et.aZ())) {
            arrayList.add(new BasicNameValuePair("userid", et.aZ()));
            arrayList.add(new BasicNameValuePair(PropertyConfiguration.PASSWORD, str2));
        } else {
            arrayList.add(new BasicNameValuePair("email", str));
            arrayList.add(new BasicNameValuePair(PropertyConfiguration.PASSWORD, str2));
        }
        a(arrayList, str2, appCloudLoginResponseHandler);
    }

    private static void a(String str, String str2, AppCloudLoginResponseHandler appCloudLoginResponseHandler) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(str, et.ba()) && TextUtils.equals(str2, et.bc()) && !TextUtils.isEmpty(et.aZ())) {
            arrayList.add(new BasicNameValuePair("userid", et.aZ()));
            arrayList.add(new BasicNameValuePair(PropertyConfiguration.PASSWORD, str2));
        } else {
            arrayList.add(new BasicNameValuePair("username", str));
            arrayList.add(new BasicNameValuePair(PropertyConfiguration.PASSWORD, str2));
        }
        a(arrayList, str2, appCloudLoginResponseHandler);
    }

    private static void a(List<NameValuePair> list, String str, AppCloudLoginResponseHandler appCloudLoginResponseHandler) {
        try {
            FlurryAppCloudRequestManager.Get("v1/user/login", list, new dg(str, appCloudLoginResponseHandler));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void loginUserWithName(String str, String str2, String str3, boolean z, AppCloudLoginResponseHandler appCloudLoginResponseHandler) {
        if (TextUtils.isEmpty(str)) {
            appCloudLoginResponseHandler.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "User name is not set."));
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            appCloudLoginResponseHandler.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Password is not set."));
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            appCloudLoginResponseHandler.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Email is not set."));
            return;
        }
        try {
            if (!z) {
                a(str, str2, appCloudLoginResponseHandler);
            } else {
                a(str, str2, new cz(appCloudLoginResponseHandler, str, str3, str2));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.flurry.android.cx
    public void saveOrCreateWithCompletionHandler(AppCloudApplyOperationResonseHandler appCloudApplyOperationResonseHandler) {
        super.saveOrCreateWithCompletionHandler(new dd(this, appCloudApplyOperationResonseHandler));
    }

    public void loginCreatingIfNewWithCompletionHandler(AppCloudLoginResponseHandler appCloudLoginResponseHandler) {
        try {
            loginUserWithName(et.ba(), et.bc(), et.bb(), true, appCloudLoginResponseHandler);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void logoutWithCompletionHandler(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        FlurryAppCloudRequestManager.fInternalApi = true;
        Log.i("AppCloudUser", "Logout, mId = " + this.mId);
        FlurryAppCloudRequestManager.Put("v1/user/logout", null, new de(appCloudCommonOperationResponseHandler));
    }

    public void resendSignupValidationEmailWithCompletionHandler(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        FlurryAppCloudRequestManager.fInternalApi = true;
        FlurryAppCloudRequestManager.Post("v1/user/" + this.mId + "/resend", null, new df(appCloudCommonOperationResponseHandler));
    }

    public static void resetPasswordForUserViaUsername(String str, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        a(str, (String) null, appCloudCommonOperationResponseHandler);
    }

    public static void resetPasswordForUserViaEmail(String str, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        a((String) null, str, appCloudCommonOperationResponseHandler);
    }

    public void resetPasswordWithCompletionHandler(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        if (TextUtils.isEmpty(this.mUsername) && TextUtils.isEmpty(this.mEmail)) {
            appCloudCommonOperationResponseHandler.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Current user has neither username nor email"));
        } else if (!TextUtils.isEmpty(this.mEmail)) {
            a((String) null, this.mEmail, appCloudCommonOperationResponseHandler);
        } else {
            a(this.mUsername, (String) null, appCloudCommonOperationResponseHandler);
        }
    }

    private static void a(String str, String str2, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        try {
            ArrayList arrayList = new ArrayList();
            if (str != null) {
                arrayList.add(new BasicNameValuePair("username", str));
            } else if (str2 != null) {
                arrayList.add(new BasicNameValuePair("email", str2));
            }
            FlurryAppCloudRequestManager.fInternalApi = true;
            FlurryAppCloudRequestManager.Post("v1/user/forgot", arrayList, new di(appCloudCommonOperationResponseHandler));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getUserById(String str, AppCloudGetUserByIDResponseHandler appCloudGetUserByIDResponseHandler) {
        AppCloudUser appCloudUser = new AppCloudUser();
        appCloudUser.setId(str);
        appCloudUser.getObjectOrUser(new dj(appCloudGetUserByIDResponseHandler));
    }

    public void getWithCompletionHandler(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        if (TextUtils.isEmpty(this.mId)) {
            AppCloudResponse appCloudResponse = new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Please assign an object id.\"}"));
            appCloudCommonOperationResponseHandler.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
        } else {
            getObjectOrUser(new dk(appCloudCommonOperationResponseHandler));
        }
    }

    public void deleteWithCompletionHandler(AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        try {
            if (TextUtils.isEmpty(this.mId)) {
                AppCloudResponse appCloudResponse = new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Please assign an object id.\"}"));
                appCloudCommonOperationResponseHandler.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
            } else {
                delete(new dl(this, appCloudCommonOperationResponseHandler));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void increment(String str, int i, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        if (TextUtils.isEmpty(this.mId)) {
            AppCloudResponse appCloudResponse = new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Please assign an object id.\"}"));
            appCloudCommonOperationResponseHandler.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
        } else {
            super.increment(str, String.valueOf(i), appCloudCommonOperationResponseHandler);
        }
    }

    public void increment(String str, float f, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        if (TextUtils.isEmpty(this.mId)) {
            AppCloudResponse appCloudResponse = new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Please assign an object id.\"}"));
            appCloudCommonOperationResponseHandler.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
        } else {
            super.increment(str, String.valueOf(f), appCloudCommonOperationResponseHandler);
        }
    }

    public void decrement(String str, int i, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        if (TextUtils.isEmpty(this.mId)) {
            AppCloudResponse appCloudResponse = new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Please assign an object id.\"}"));
            appCloudCommonOperationResponseHandler.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
        } else {
            super.decrement(str, String.valueOf(i), appCloudCommonOperationResponseHandler);
        }
    }

    public void decrement(String str, float f, AppCloudCommonOperationResponseHandler appCloudCommonOperationResponseHandler) {
        if (TextUtils.isEmpty(this.mId)) {
            AppCloudResponse appCloudResponse = new AppCloudResponse(new JSONObject("{code:\"400\",note:\"Please assign an object id.\"}"));
            appCloudCommonOperationResponseHandler.onError(new AppCloudError(appCloudResponse.getHTTPResponseCode(), appCloudResponse.getResponseMessage()));
        } else {
            super.decrement(str, String.valueOf(f), appCloudCommonOperationResponseHandler);
        }
    }

    @Override // com.flurry.android.AppCloudObserver
    public void addObserverForKey(String str, AppCloudValueUpdateHandler appCloudValueUpdateHandler) {
        if (TextUtils.isEmpty(this.mId)) {
            Log.i("AppCloudUser", "mId of user is  = " + this.mId);
            appCloudValueUpdateHandler.onError(new AppCloudError(HttpResponseCode.BAD_REQUEST, "Please assign an object id."));
        } else {
            r.a(this.mId, str, appCloudValueUpdateHandler);
        }
    }
}

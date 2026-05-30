package com.flurry.android;

import android.util.Log;
import java.util.HashMap;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class fw extends a {
    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(JSONObject jSONObject) {
        try {
            AppCloudResponse appCloudResponse = new AppCloudResponse(jSONObject);
            if (this.d != null) {
                this.d.handleResponse(appCloudResponse, this.c, gq.METHOD_GET, this.e);
            } else {
                this.c.handleResponse(appCloudResponse);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject doInBackground(HashMap<String, Object>... hashMapArr) {
        try {
            this.c = (AppCloudResponseHandler) hashMapArr[0].get("del");
            this.d = (AppCloudResponseRequestManagerHandler) hashMapArr[0].get("del_internal");
            this.e = hashMapArr[0];
            String str = "https://" + FlurryAppCloud.I() + "/" + ((String) hashMapArr[0].get(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL));
            HttpGet httpGet = new HttpGet(str);
            Log.w("GET_OPERATION", "URL = " + str);
            a(httpGet, hashMapArr[0]);
            JSONObject jSONObject = new JSONObject(EntityUtils.toString(this.f392a.execute(this.b, httpGet, new BasicHttpContext()).getEntity()).toString());
            if (jSONObject.getInt(com.bionicpanda.aquapets.servercommunication.i.JSON_CODE_TAG) != 400 && jSONObject.has("APPCLOUD_USER_SESSION")) {
                FlurryAppCloudRequestManager.UserSession = jSONObject.getString("APPCLOUD_USER_SESSION");
                return jSONObject;
            }
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

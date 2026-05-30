package com.flurry.android;

import com.bionicpanda.aquapets.game.PlayerData;
import java.util.HashMap;
import java.util.List;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class bt extends a {
    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(JSONObject jSONObject) {
        try {
            AppCloudResponse appCloudResponse = new AppCloudResponse(jSONObject);
            if (this.d != null) {
                this.d.handleResponse(appCloudResponse, this.c, gq.METHOD_PUT, this.e);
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
            HttpPut httpPut = new HttpPut("https://" + FlurryAppCloud.I() + "/" + ((String) hashMapArr[0].get(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL)));
            a(httpPut, hashMapArr[0]);
            httpPut.setEntity(new UrlEncodedFormEntity((List) hashMapArr[0].get(com.bionicpanda.aquapets.servercommunication.i.JSON_DATA_TAG)));
            String str = EntityUtils.toString(this.f392a.execute(this.b, httpPut, new BasicHttpContext()).getEntity()).toString();
            if (((String) hashMapArr[0].get(FlurryFullscreenTakeoverActivity.EXTRA_KEY_URL)).matches(".*v1/user/.*/logout.*")) {
                FlurryAppCloudRequestManager.UserSession = PlayerData.csf;
            }
            return new JSONObject(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

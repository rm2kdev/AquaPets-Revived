package com.bionicpanda.aquapets.utilities;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.bionicpanda.aquapets.game.PlayerData;
import com.bionicpanda.aquapets.stubs.SocialUnavailableHelper;
import com.facebook.Request;
import org.json.JSONArray;
import java.util.ArrayList;

/** No-op Facebook helper; shows unavailable message instead of calling SDK. */
public abstract class FacebookLoginHelper {

    protected final SharedPreferences f355a;
    protected final Activity b;
    public Object c;

    public abstract void a(Bundle bundle);

    public FacebookLoginHelper(Activity activity) {
        this.b = activity;
        this.f355a = this.b.getPreferences(0);
    }

    public void a(Activity activity) {
        SocialUnavailableHelper.showSocialUnavailable(activity);
    }

    public void a() {
        SocialUnavailableHelper.showSocialUnavailable(this.b);
    }

    public void a(int i, int i2, Intent intent) {}

    public JSONArray a(int i) {
        SocialUnavailableHelper.showSocialUnavailable(this.b);
        return null;
    }

    public String a(String str, String str2, String str3) {
        SocialUnavailableHelper.showSocialUnavailable(this.b);
        return PlayerData.csf;
    }

    public String a(String str, String str2, ArrayList<String> arrayList) {
        SocialUnavailableHelper.showSocialUnavailable(this.b);
        return PlayerData.csf;
    }

    public String a(String str, String str2) {
        SocialUnavailableHelper.showSocialUnavailable(this.b);
        return PlayerData.csf;
    }

    public String a(String str, Bitmap bitmap, Request.Callback callback) {
        SocialUnavailableHelper.showSocialUnavailable(this.b);
        return PlayerData.csf;
    }

    public String b() {
        return null;
    }

    public boolean c() {
        return false;
    }
}
